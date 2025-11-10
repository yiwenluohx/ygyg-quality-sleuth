package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.redis.utils.CacheUtils;
import cn.ygyg.quality.sleuth.application.model.bo.DictBo;
import cn.ygyg.quality.sleuth.application.model.bo.PlatItemImportBo;
import cn.ygyg.quality.sleuth.application.model.cmd.FileStandItemExcelCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.FileStandardItemExcelError;
import cn.ygyg.quality.sleuth.common.constant.CommonConstant;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.enums.config.*;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.*;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.bo.excel.FileItemExportBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.excel.StandardItemListBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.FileItemExportCmd;
import cn.ygyg.quality.sleuth.core.domain.service.api.*;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Lists;
import org.apache.commons.lang3.tuple.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 平台指标项导入处理
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/14 16:10
 */
@Component
public class FileItemImportHandler {

    private static final String DICT_CODE = "quality_check";

    private static final String DICT_UNIT_CODE = "data_unit";

    private static final String PLATFORM_KEY = "quality_check_sleuth:file:standard:";

    private static String MAX_MIN_REGEX = "(^-?[1-9]\\d*\\.\\d+$|^-?0\\.\\d+$|^-?[1-9]\\d*$|^0$)";


    private static int EXPORT_LIMIT = 1000;


    private static Logger logger = LoggerFactory.getLogger(FileItemImportHandler.class);

    @Autowired
    SnowflakeHandler snowflakeHandler;

    @Autowired
    QasleuthCheckFileService checkFileService;

    @Autowired
    SleuthCheckFileStandardItemService checkFileStandardItemService;

    @Autowired
    SleuthFileStandardItemSettingService fileStandardItemSettingService;

    @Autowired
    DictHandler dictHandler;




    /**
     * 模板选项初始化
     * @return
     */
    public Map<Integer, List<String>> initExcelHead() {
        return new HashMap<Integer, List<String>>() {
            {
                put(2, Arrays.stream(StandardClassifyEnum.values()).map(x -> x.getDesc()).collect(Collectors.toList()));
                put(3, Arrays.stream(TargetObjectEnum.values()).map(x -> x.getDesc()).collect(Collectors.toList()));
                put(4, Arrays.stream(CheckContentEnum.values()).map(x -> x.getDesc()).collect(Collectors.toList()));
                put(5, Arrays.stream(StandardTypeEnum.values()).map(x -> x.getDesc()).collect(Collectors.toList()));
                put(6, Lists.newArrayList(JudgeTypeEnum.NO.getDesc()));
                put(7, dataUnit());
                put(9, Lists.newArrayList(JudgeTypeEnum.YES.getDesc(), JudgeTypeEnum.NO.getDesc()));
                put(11, Lists.newArrayList(JudgeTypeEnum.YES.getDesc(), JudgeTypeEnum.NO.getDesc()));
                put(13, Arrays.stream(JudgeTypeEnum.values()).map(x -> x.getDesc()).collect(Collectors.toList()));
            }
        };
    }

    /**
     * 字典单位查询
     *
     * @return
     */
    List<String> dataUnit() {
        List<String> dataUnitNameList = dictHandler.getDictList(DICT_CODE, DICT_UNIT_CODE).stream().map(x -> x.getDictName()).distinct().collect(Collectors.toList());
        if (CollectionUtils.isEmpty(dataUnitNameList)) {
            throw new ServiceException("单位接口查询异常");
        }
        return dataUnitNameList;
    }

    /**
     * 处理表格数据
     * @param cmdList
     * @param checkFileId
     * @return
     */
    @Transactional
    public PlatItemImportBo handle(List<FileStandItemExcelCmd> cmdList, Long checkFileId) {
        List<DictBo> dictBoList = dictHandler.getDictList(DICT_CODE, DICT_UNIT_CODE);
        //表格数据校验
        Pair<List<FileStandItemExcelCmd>,List<FileStandardItemExcelError>> pairList = verify(cmdList,dictBoList,checkFileId);
        List<FileStandItemExcelCmd> existsList = pairList.getKey();
        List<FileStandardItemExcelError> errorList = pairList.getValue();
        //保存平台标准项
        initAndSave(existsList, dictBoList,checkFileId);
        //保存校验失败的数据
        String key = saveErrorData(errorList);

        PlatItemImportBo platItemImportBo = new PlatItemImportBo();
        platItemImportBo.setTotal(Long.valueOf(cmdList.size()));
        platItemImportBo.setFailedCount(Long.valueOf(errorList.size()));
        platItemImportBo.setSuccessCount(Long.valueOf(existsList.size()));
        platItemImportBo.setDownloadUrl(key);
        return platItemImportBo;
    }

    /**
     * 表格数据校验
     * @param cmdList
     * @param dictBoList
     * @param checkFileId
     * @return
     */
    private Pair<List<FileStandItemExcelCmd>,List<FileStandardItemExcelError>> verify(List<FileStandItemExcelCmd> cmdList, List<DictBo> dictBoList, Long checkFileId){
        List<FileStandardItemExcelError> errorList = Lists.newArrayList();
        if (CollectionUtils.isEmpty(cmdList)) {
            throw new ServiceException("表格内容为空",Level.INFO);
        }
        if(cmdList.size()>EXPORT_LIMIT){
            throw new ServiceException("一次导入最多支持1000条",Level.INFO);
        }
        QasleuthCheckFile qasleuthCheckFile = checkFileService.selectById(checkFileId);
        if(Objects.isNull(qasleuthCheckFile)||qasleuthCheckFile.getDeleteFlag()==YesOrNo._1.getCode()){
            throw new ServiceException("数字文件不存在", Level.INFO);
        }
        if(qasleuthCheckFile.getInvalidDate()!=null && qasleuthCheckFile.getInvalidDate().compareTo(new Date())<0){
            throw new ServiceException("数字文件已过期，不允许导入指标项");
        }
        //校验单个记录
        cmdList = cmdList.stream().filter(x -> verifyAndCovert(x,dictBoList, errorList)).collect(Collectors.toList());

        List<String> dbItemNames = checkFileStandardItemService.selectByFileIds(Lists.newArrayList(checkFileId))
                .stream().map(x->x.getItemName()).collect(Collectors.toList());
        List<String> sameItemNameList = cmdList.stream().filter(x->dbItemNames.contains(x.getItemName())).map(x->x.getItemName()).collect(Collectors.toList());
        List<String> otherSameList = cmdList.stream().collect(Collectors.groupingBy(x -> x.getItemName().trim(), Collectors.counting()))
                .entrySet().stream().filter(itemEntry -> itemEntry.getValue() > 1L)
                .map(x -> x.getKey()).collect(Collectors.toList());
        sameItemNameList.addAll(otherSameList);
        if (!CollectionUtils.isEmpty(sameItemNameList)) {
            //存在相同名称的指标项
            logger.info("FileItemImportHandler 指标项名称重复:{}", JSON.toJSONString(sameItemNameList));
            errorList.addAll(cmdList.stream().filter(x -> sameItemNameList.contains(x.getItemName().trim()))
                    .map(x -> {
                        FileStandardItemExcelError excelError = BeanMapperUtils.copyProperties(x, FileStandardItemExcelError.class);
                        excelError.setErrorDesc("指标项名称重复");
                        return excelError;
                    }).collect(Collectors.toList()));
            //过滤出名称重复的
            cmdList = cmdList.stream().filter(x->!sameItemNameList.contains(x.getItemName().trim())).collect(Collectors.toList());
        }
        return Pair.of(cmdList,errorList);
    }

    /**
     * 保存校验失败的数据
     * @param errorList
     * @return
     */
    private String saveErrorData(List<FileStandardItemExcelError> errorList){
        if(CollectionUtils.isEmpty(errorList)){
            return "";
        }
        String errorDataKey = PLATFORM_KEY+snowflakeHandler.nextId()+"_"+System.currentTimeMillis();
        Boolean flag = CacheUtils.set(errorDataKey, JsonUtil.toJson(errorList),30*60*1000);
        logger.info("saveErrorData Key:{},result:{}",errorDataKey,flag);
        return errorDataKey;
    }



    public List<FileStandardItemExcelError> getErrorData(String key){
        logger.info("excel verify error data key:{}",key);
        try {
            String jsonString = (String) CacheUtils.get(key);
            return JsonUtil.toList(jsonString, FileStandardItemExcelError.class);
        }catch (Exception e){
            logger.info("query data from cache error:{}",e);
            throw new ServiceException("请稍后重试");
        }
    }


    /**
     * 保存平台指标项和项配置
     * @param dataList
     * @param dictBoList
     * @param checkFileId
     */
    private void initAndSave(List<FileStandItemExcelCmd> dataList, List<DictBo>dictBoList, Long checkFileId) {
        if (CollectionUtils.isEmpty(dataList)) {
            return;
        }
        dataList = dataList.stream().map(x -> covert(x, dictBoList)).collect(Collectors.toList());
        List<SleuthCheckFileStandardItem> itemList = Lists.newArrayList();
        List<SleuthFileStandardItemSetting> settingList = Lists.newArrayList();
        dataList.stream().forEach(item -> {
            //平台标准项
            SleuthCheckFileStandardItem standardItem = initItem(item, checkFileId);
            //平台标准项配置
            SleuthFileStandardItemSetting itemSetting = initItemSetting(item, standardItem);
            itemList.add(standardItem);
            settingList.add(itemSetting);
        });

        checkFileStandardItemService.insertList(itemList);
        fileStandardItemSettingService.insertList(settingList);
    }

    /**
     * 转化平台标准项
     *
     * @param item
     * @return
     */
    private SleuthCheckFileStandardItem initItem(FileStandItemExcelCmd item, Long platformStandardId) {
        SleuthCheckFileStandardItem standardItem = BeanMapperUtils.copyProperties(item, SleuthCheckFileStandardItem.class);
        standardItem.setFileStandardItemId(snowflakeHandler.nextId());
        standardItem.setCheckFileId(platformStandardId);
        standardItem.setDeleteFlag(YesOrNo._0.getCode());
        standardItem.setCreateByUserId(LocalContext.getUserId()==null?0L:LocalContext.getUserId());
        standardItem.setUpdateByUserId(LocalContext.getUserId()==null?0L:LocalContext.getUserId());
        standardItem.setUpdateByEnterpriseId(LocalContext.getEid()==null?0L:LocalContext.getEid());
        standardItem.setCreateByEnterpriseId(LocalContext.getEid()==null?0L:LocalContext.getEid());
        return standardItem;
    }

    /**
     * 平台标准项配置
     *
     * @param item
     * @param standardItem
     * @return
     */
    private SleuthFileStandardItemSetting initItemSetting(FileStandItemExcelCmd item, SleuthCheckFileStandardItem standardItem) {
        SleuthFileStandardItemSetting itemSetting = BeanMapperUtils.copyProperties(item, SleuthFileStandardItemSetting.class);
        itemSetting.setFileStandardItemSettingId(snowflakeHandler.nextId());
        itemSetting.setFileStandardItemId(standardItem.getFileStandardItemId());
        itemSetting.setCategoryUniqueCode("");
        itemSetting.setStandardItemDetail(JsonUtil.toJson(item.getSetting()));
        itemSetting.setDeleteFlag(YesOrNo._0.getCode());
        itemSetting.setCreateByUserId(LocalContext.getUserId()==null?0L:LocalContext.getUserId());
        itemSetting.setUpdateByUserId(LocalContext.getUserId()==null?0L:LocalContext.getUserId());
        itemSetting.setCreateByEnterpriseId(LocalContext.getEid()==null?0L:LocalContext.getEid());
        itemSetting.setUpdateByEnterpriseId(LocalContext.getEid()==null?0L:LocalContext.getEid());
        return itemSetting;
    }


    public FileStandItemExcelCmd covert(FileStandItemExcelCmd cmd, List<DictBo> dictBoList) {
        FileStandItemExcelCmd copyCmd = BeanMapperUtils.copyProperties(cmd, FileStandItemExcelCmd.class);
        //指标类型
        StandardClassifyEnum classifyEnum = StandardClassifyEnum.getByDesc(cmd.getStandardClassify());
        copyCmd.setStandardClassify(String.valueOf(classifyEnum.getType()));
        //指标对象
        TargetObjectEnum targetObjectEnum = TargetObjectEnum.getByDesc(cmd.getTargetObjectType());
        copyCmd.setTargetObjectType(String.valueOf(targetObjectEnum.getType()));
        //检测内容
        CheckContentEnum checkContentEnum = CheckContentEnum.getByDesc(cmd.getCheckContentType());
        copyCmd.setCheckContentType(String.valueOf(checkContentEnum.getType()));
        //标准数据类型
        StandardTypeEnum standardTypeEnum = StandardTypeEnum.getByDesc(cmd.getStandardType());
        copyCmd.setStandardType(String.valueOf(standardTypeEnum.getType()));
        //区分商品规格
        copyCmd.setComputeType(standardTypeEnum.getType() == StandardTypeEnum.RATION.getType() ? String.valueOf(ComputeTypeEnum.STANDARD.getCode()) : "0");
        //数据单位
        DictBo dictBo = dictBoList.stream().filter(x -> Objects.equals(x.getDictName(), cmd.getDataUnitName())).findAny().orElse(null);
        //单位
        copyCmd.setDataUnit(dictBo==null?"":dictBo.getDictCode());

        if(standardTypeEnum.getType()==StandardTypeEnum.YES_NO.getType()){
            JudgeTypeEnum judgeTypeEnum = JudgeTypeEnum.parseByDesc(cmd.getJudgeValue());
            copyCmd.setJudgeValue(String.valueOf(judgeTypeEnum.getCode()));
        }

        return copyCmd;
    }


    /**
     * 属性字段值转化
     *
     * @param cmd
     * @param errorList
     * @return
     */
    private Boolean verifyAndCovert(FileStandItemExcelCmd cmd,List<DictBo> dictBoList, List<FileStandardItemExcelError> errorList) {
        FileStandardItemExcelError excelError = BeanMapperUtils.copyProperties(cmd, FileStandardItemExcelError.class);
        //指标项名称
        if(StringUtils.isEmpty(cmd.getItemName())){
            excelError.setErrorDesc("指标项名称必填");
            errorList.add(excelError);
            return false;
        }
        if(cmd.getItemName().length()>30){
            excelError.setErrorDesc("指标项名称最多支持30字符");
            errorList.add(excelError);
            return false;
        }
        if(StringUtils.isEmpty(cmd.getItemGroup())){
            excelError.setErrorDesc("指标项分组必填");
            errorList.add(excelError);
            return false;
        }
        if(cmd.getItemGroup().length()>30){
            excelError.setErrorDesc("指标分组最多支持30字符");
            errorList.add(excelError);
            return false;
        }
        //指标类型
        StandardClassifyEnum classifyEnum = StandardClassifyEnum.getByDesc(cmd.getStandardClassify());
        if(Objects.isNull(classifyEnum)){
            excelError.setErrorDesc("指标类型没填或填写错误");
            errorList.add(excelError);
            return false;
        }
        //指标对象
        TargetObjectEnum targetObjectEnum = TargetObjectEnum.getByDesc(cmd.getTargetObjectType());
        if(Objects.isNull(targetObjectEnum)){
            excelError.setErrorDesc("指标对象没填或填写错误");
            errorList.add(excelError);
            return false;
        }
        //检测内容
        CheckContentEnum checkContentEnum = CheckContentEnum.getByDesc(cmd.getCheckContentType());
        if(Objects.isNull(checkContentEnum)){
            excelError.setErrorDesc("检测内容没填或填写错误");
            errorList.add(excelError);
            return false;
        }
        //标准数据类型
        StandardTypeEnum standardTypeEnum = StandardTypeEnum.getByDesc(cmd.getStandardType());
        if(Objects.isNull(standardTypeEnum)){
            excelError.setErrorDesc("标准类型没填或填写错误");
            errorList.add(excelError);
            return false;
        }

        if(standardTypeEnum.getType()==StandardTypeEnum.YES_NO.getType()){
            JudgeTypeEnum judgeTypeEnum = JudgeTypeEnum.parseByDesc(cmd.getJudgeValue());
            if(Objects.isNull(judgeTypeEnum)){
                excelError.setErrorDesc("判定描述为空");
                errorList.add(excelError);
                return false;
            }
        }
        if(standardTypeEnum.getType()==StandardTypeEnum.ENUMS.getType()){
            if(StringUtils.isEmpty(cmd.getEnumValue())){
                excelError.setErrorDesc("枚举类型对应的枚举值不能为空");
                errorList.add(excelError);
                return false;
            }
            List<String> arrays = Arrays.stream(cmd.getEnumValue().split(",|，")).map(x->x.trim())
                    .filter(x->!StringUtils.isEmpty(x))
                    .collect(Collectors.toList());
            if(CollectionUtils.isEmpty(arrays)){
                excelError.setErrorDesc("枚举类型对应的枚举值不能为空");
                errorList.add(excelError);
                return false;
            }
            List<String> uniqueList = arrays.stream().distinct().collect(Collectors.toList());
            Boolean itemEnumValueToLong = arrays.stream().anyMatch(x->x.length()>10);
            if(itemEnumValueToLong){
                excelError.setErrorDesc("单个枚举值长度过长（最多10个字符）");
                errorList.add(excelError);
                return false;
            }
            if(arrays.size()!=uniqueList.size()){
                excelError.setErrorDesc("枚举类型对应的枚举值存在重复");
                errorList.add(excelError);
                return false;
            }
            if(arrays.size()>5){
                excelError.setErrorDesc("枚举值最多支持5个");
                errorList.add(excelError);
                return false;
            }
        }

        if (standardTypeEnum.getType() == StandardTypeEnum.PROPERTY.getType()) {
            if(StringUtils.isEmpty(cmd.getQualitativeValue())){
                excelError.setErrorDesc("定性标准的定性描述必填");
                errorList.add(excelError);
                return false;
            }
            if(cmd.getQualitativeValue().trim().length()>200){
                excelError.setErrorDesc("定性标准的定性描述最多200字符");
                errorList.add(excelError);
                return false;
            }
        }
        if (standardTypeEnum.getType() == StandardTypeEnum.RATION.getType()) {
            if(!Objects.equals(cmd.getComputeType(),"否")){
                excelError.setErrorDesc("区间数据类型是否区分商品规格没填或填写错误");
                errorList.add(excelError);
                return false;
            }
            //数据单位
            DictBo dictBo = dictBoList.stream().filter(x -> Objects.equals(x.getDictName(), cmd.getDataUnitName())).findAny().orElse(null);
            if(Objects.isNull(dictBo)){
                excelError.setErrorDesc("数据单位错误");
                errorList.add(excelError);
                return false;
            }
            //最大值，最小值得输入校验规则
            List<String> borders = Lists.newArrayList(YesOrNo._1.getDesc(),YesOrNo._0.getDesc());
            if (StringUtils.isEmpty(cmd.getMax()) && StringUtils.isEmpty(cmd.getMin())) {
                excelError.setErrorDesc("区间类型最大或者最小值至少填一项");
                errorList.add(excelError);
                return false;
            }
            if(!StringUtils.isEmpty(cmd.getMax())){
                //最大值不为空
                if(!cmd.getMax().matches(MAX_MIN_REGEX)) {
                    excelError.setErrorDesc("区间类型最大值输入错误");
                    errorList.add(excelError);
                    return false;
                }
                BigDecimal max = new BigDecimal(cmd.getMax());
                if(max.compareTo(CommonConstant.max)>0){
                    excelError.setErrorDesc("最大值不能大于9999999.99999");
                    errorList.add(excelError);
                    return false;
                }
                if(max.compareTo(CommonConstant.min)<0){
                    excelError.setErrorDesc("最大值不能小于-9999999.99999");
                    errorList.add(excelError);
                    return false;
                }
                if(StringUtils.isEmpty(cmd.getMaxBorder())||!borders.contains(cmd.getMaxBorder())){
                    excelError.setErrorDesc("是否包含最大值设置错误");
                    errorList.add(excelError);
                    return false;
                }
            }

            if(!StringUtils.isEmpty(cmd.getMin())){
                if(!cmd.getMin().matches(MAX_MIN_REGEX)) {
                    excelError.setErrorDesc("区间类型最小值输入错误");
                    errorList.add(excelError);
                    return false;
                }
                BigDecimal min = new BigDecimal(cmd.getMin());
                if(min.compareTo(CommonConstant.max)>0){
                    excelError.setErrorDesc("最小值不能大于9999999.99999");
                    errorList.add(excelError);
                    return false;
                }
                if (min.compareTo(CommonConstant.min) < 0) {
                    excelError.setErrorDesc("最小值不能小于-9999999.99999");
                    errorList.add(excelError);
                    return false;
                }
                if(StringUtils.isEmpty(cmd.getMinBorder())||!borders.contains(cmd.getMinBorder())){
                    excelError.setErrorDesc("是否包含最小值设置错误");
                    errorList.add(excelError);
                    return false;
                }
            }

            cmd.setMax(refreshValue(cmd.getMax()));
            cmd.setMin(refreshValue(cmd.getMin()));
            if(!StringUtils.isEmpty(cmd.getMin())&&!StringUtils.isEmpty(cmd.getMax())){
                BigDecimal maxValue = new BigDecimal(cmd.getMax());
                BigDecimal minValue = new BigDecimal(cmd.getMin());
                if(maxValue.compareTo(minValue)==0){
                    //最大值和最小值设置相同
                    Boolean flag = Objects.equals(cmd.getMaxBorder(),cmd.getMinBorder()) && Objects.equals(cmd.getMaxBorder(),"是");
                    if(!flag){
                        excelError.setErrorDesc("最大值或最小值的开闭区间设置错误");
                        errorList.add(excelError);
                        return false;
                    }
                }else if(minValue.compareTo(maxValue)>0){
                    excelError.setErrorDesc("最大、最小值设置错误");
                    errorList.add(excelError);
                    return false;
                }
            }
        }
        return true;
    }

    private String refreshValue(String value){
        if(StringUtils.isEmpty(value)){
            return "";
        }
        BigDecimal param = new BigDecimal(100000);
        return new BigDecimal(value).multiply(param).setScale(0,BigDecimal.ROUND_DOWN).divide(param).toString();
    }


    public List<FileItemExportBo> handleItemListExport(FileItemExportCmd exportCmd){
        List<StandardItemListBo> itemListBos = checkFileStandardItemService.itemListExport(exportCmd);
        if(CollectionUtils.isEmpty(itemListBos)){
            return Lists.newArrayList();
        }
        return itemListBos.stream().map(item->{
            FileItemExportBo fileItemExportBo = BeanMapperUtils.copyProperties(item, FileItemExportBo.class);
            fileItemExportBo.initSetting();
            String standardClassify = StandardClassifyEnum.getByType(Integer.valueOf(item.getStandardClassify()));
            fileItemExportBo.setStandardClassify(standardClassify);
            String targetObject = TargetObjectEnum.getByType(Integer.valueOf(item.getTargetObjectType()));
            fileItemExportBo.setTargetObjectType(targetObject);
            String checkContent = CheckContentEnum.getByType(Integer.valueOf(item.getCheckContentType()));
            fileItemExportBo.setCheckContentType(checkContent);
            String standardType = StandardTypeEnum.getByType(Integer.valueOf(item.getStandardType()));
            fileItemExportBo.setStandardType(standardType);
            fileItemExportBo.setComputeType("否");
            return fileItemExportBo;
        }).collect(Collectors.toList());
    }
}
