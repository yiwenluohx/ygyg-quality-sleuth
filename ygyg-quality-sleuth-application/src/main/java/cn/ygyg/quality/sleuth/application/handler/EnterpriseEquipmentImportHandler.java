package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.utils.DateUtils;
import cn.quality.framework.redis.utils.CacheUtils;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.EnterpriseInfoModel;
import cn.ygyg.quality.sleuth.application.model.bo.DictBo;
import cn.ygyg.quality.sleuth.application.model.bo.EquipmentImportBo;
import cn.ygyg.quality.sleuth.application.model.cmd.EnterpriseEquipmentExcelCmd;
import cn.ygyg.quality.sleuth.common.enums.EnterpriseIdentityEnum;
import cn.ygyg.quality.sleuth.common.enums.EnterpriseTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.EnterpriseEquipment;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.service.api.EnterpriseEquipmentService;
import com.alibaba.fastjson.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/23 11:11
 * @menu
 */
@Component
public class EnterpriseEquipmentImportHandler {
    private final static Logger logger = LoggerFactory.getLogger(EnterpriseEquipmentImportHandler.class);

    private static final String DICT_CODE = "quality_sleuth";

    private static final String CHILDREN_DICT_CODE = "equipment_class";
    private static final String PLATFORM_EQUIPMENT_KEY = "quality_check_sleuth:platform:equipment:";
    @Autowired
    private DictHandler dictHandler;
    @Autowired
    private SnowflakeHandler snowflakeHandler;
    @Autowired
    private EnterpriseEquipmentService equipmentService;
    @Autowired
    private CustomerHandler customerHandler;


    public Map<Integer, List<String>> initExcelHead(Integer type) {
        List<DictBo> dictList = getDictList();
        if (YesOrNo._0.getCode() == type) {
            return new HashMap<Integer, List<String>>() {
                {
                    put(3, dictList.stream().map(x -> x.getDictName()).collect(Collectors.toList()));

                }
            };
        } else {
            return new HashMap<Integer, List<String>>() {
                {
                    put(2, dictList.stream().map(x -> x.getDictName()).collect(Collectors.toList()));

                }
            };
        }

    }

    /**
     * 获取字典数据
     *
     * @param
     * @return
     */
    List<DictBo> getDictList() {
        List<DictBo> dictList = dictHandler.getDictList(DICT_CODE, CHILDREN_DICT_CODE);
        if (CollectionUtils.isEmpty(dictList)) {
            throw new ServiceException("设备分类接口查询异常");
        }
        return dictList;
    }

    public EquipmentImportBo equipmentHandle(List<EnterpriseEquipmentExcelCmd> dataList, Integer type) {
        logger.info("equipmentHandle-dataList:{},type:{}", JSONObject.toJSONString(dataList), type);

        EquipmentImportBo equipmentImportBo = new EquipmentImportBo();
        List<EnterpriseEquipmentExcelCmd> equipmentExcelCmds = new ArrayList<>();
        //校验
        List<EnterpriseEquipmentExcelCmd> equipmentExcelCmdList = check(dataList, type);
        equipmentImportBo.setTotal(dataList.size());

        List<Long> eidList = equipmentExcelCmdList.stream().map(EnterpriseEquipmentExcelCmd::getEnterpriseId).collect(Collectors.toList());
        List<EnterpriseEquipment> enterpriseEquipments = new ArrayList<>();
        if (YesOrNo._0.getCode() == type) {
            //平台导入时查询平台和所有企业的设备信息
            enterpriseEquipments = equipmentService.selectEquipmentList(eidList.stream().distinct().collect(Collectors.toList()));

        } else {
            EnterpriseEquipment enterpriseEquipment = new EnterpriseEquipment();
            enterpriseEquipment.setEnterpriseId(LocalContext.getEid());
            enterpriseEquipment.setDeleteFlag(YesOrNo._0.getCode());
            enterpriseEquipments = equipmentService.selectList(enterpriseEquipment);
        }

        Map<String, EnterpriseEquipment> enterpriseEquipmentMap = new HashMap<>();
        if (!CollectionUtils.isEmpty(enterpriseEquipments)) {
            enterpriseEquipmentMap = enterpriseEquipments.stream().collect(Collectors.toMap(a -> a.getEnterpriseId() + a.getEquipmentCode(), b -> b));

        }
        //过滤库里同一企业相同的设备编号的数据
        Map<String, EnterpriseEquipment> finalEnterpriseEquipmentMap = enterpriseEquipmentMap;
        equipmentExcelCmdList.stream().forEach(x -> {
            if (Objects.isNull(finalEnterpriseEquipmentMap.get(x.getEnterpriseId() + x.getEquipmentCode()))) {
                equipmentExcelCmds.add(x);
            }
        });
        //组装数据并插入
        EquipmentImportBo equipmentImportBos = assemblyData(equipmentExcelCmds);

        equipmentImportBo.setFailedCount(equipmentImportBo.getTotal() - equipmentImportBos.getSuccessCount());
        equipmentImportBo.setSuccessCount(equipmentImportBos.getSuccessCount());
        return equipmentImportBo;
    }

    private EquipmentImportBo assemblyData(List<EnterpriseEquipmentExcelCmd> equipmentExcelCmdList) {
        EquipmentImportBo equipmentImportBo = new EquipmentImportBo();
        //获取设备单位
        List<DictBo> dictList = getDictList();
        Map<String, String> dictMap = dictList.stream().collect(Collectors.toMap(d -> d.getDictName(), a -> a.getDictCode()));
        //组装数据
        List<EnterpriseEquipment> enterpriseEquipments = new ArrayList();
        equipmentExcelCmdList.stream().forEach(equipments -> {
            if (!StringUtils.isEmpty(dictMap.get(equipments.getEquipmentClassifyName()))) {
                if (equipments.getEnterpriseId() == null) {
                    equipments.setEnterpriseId(0l);
                }
                EnterpriseEquipment enterpriseEquipment = new EnterpriseEquipment();
                enterpriseEquipment.setEnterpriseEquipmentId(snowflakeHandler.nextId());
                enterpriseEquipment.setEnterpriseId(equipments.getEnterpriseId());
                enterpriseEquipment.setEnterpriseName(equipments.getEnterpriseName() == null ? "" : equipments.getEnterpriseName());
                enterpriseEquipment.setEquipmentType(equipments.getEnterpriseId() == 0l ? YesOrNo._0.getCode() : YesOrNo._1.getCode());
                enterpriseEquipment.setEquipmentCode(equipments.getEquipmentCode());
                enterpriseEquipment.setEquipmentName(equipments.getEquipmentName());
                enterpriseEquipment.setIpAddress(equipments.getIpAddress() == null ? "" : equipments.getIpAddress());
                enterpriseEquipment.setMacCode(equipments.getMacCode() == null ? "" : equipments.getMacCode());
                enterpriseEquipment.setPublishDate(StringUtils.isEmpty(equipments.getPublishDate()) ? null : DateUtil.parseToDate(equipments.getPublishDate(), DateUtil.FMT_DEFAULT_DATA));
                enterpriseEquipment.setRemark(equipments.getRemark() == null ? "" : equipments.getRemark());
                enterpriseEquipment.setEquipmentClassifyCode(dictMap.get(equipments.getEquipmentClassifyName()));
                enterpriseEquipment.setEquipmentClassifyName(equipments.getEquipmentClassifyName());
                enterpriseEquipment.setDeleteFlag(YesOrNo._0.getCode());
                enterpriseEquipment.setCreateByEnterpriseId(LocalContext.getEid());
                enterpriseEquipment.setUpdateByUserId(LocalContext.getUserId());
                enterpriseEquipment.setUpdateByEnterpriseId(LocalContext.getEid());
                enterpriseEquipment.setCreateByUserId(LocalContext.getUserId());
                enterpriseEquipments.add(enterpriseEquipment);
            }
        });
        if (!CollectionUtils.isEmpty(enterpriseEquipments)) {
            Integer integer = equipmentService.insertList(enterpriseEquipments);
            if (integer == null) {
                integer = 0;
            }
            equipmentImportBo.setSuccessCount(integer);
        } else {
            equipmentImportBo.setSuccessCount(YesOrNo._0.getCode());
        }
        return equipmentImportBo;
    }


    private List<EnterpriseEquipmentExcelCmd> check(List<EnterpriseEquipmentExcelCmd> dataList, Integer type) {
        if (CollectionUtils.isEmpty(dataList)) {
            throw new ServiceException("导入内容为空，请重新导入", Level.INFO);
        }
        if (dataList.size() > 1000) {
            throw new ServiceException("文件数据太大不符合要求，请分批导入", Level.INFO);
        }
        List<EnterpriseEquipmentExcelCmd> equipmentExcelCmds = new ArrayList<>();
        //过滤必填参数没有填的数据
        List<EnterpriseEquipmentExcelCmd> equipmentExcelCmdList = checkParam(dataList);
        //区分平台或者供应商导入的入口补全企业信息
        if (YesOrNo._0.getCode() == type) {
            //平台运营导入
            equipmentExcelCmdList.stream().forEach(x -> {
                EnterpriseEquipmentExcelCmd enterpriseEquipmentExcelCmd = BeanMapperUtils.copyProperties(x, EnterpriseEquipmentExcelCmd.class);
                if (!StringUtils.isEmpty(x.getEnterpriseName())) {
                    String enterpriseKey = PLATFORM_EQUIPMENT_KEY + x.getEnterpriseName();
                    Object eId = CacheUtils.get(enterpriseKey);
                    //判断redis是否有存如果有值直接赋值如果没有调用接口获取再存进redis
                    if (Objects.isNull(eId) || Long.parseLong(String.valueOf(eId)) == 0l) {
                        PagedResultVo<EnterpriseInfoModel> pagedResultVo = customerHandler.queryEnterpriseIdentityInfo(EnterpriseTypeEnum.SUPPLIER, EnterpriseIdentityEnum.PRODUCER,
                                x.getEnterpriseName(), null, null, 1, 1);
                        if (!CollectionUtils.isEmpty(pagedResultVo.getRecords())) {
                            enterpriseEquipmentExcelCmd.setEnterpriseId(pagedResultVo.getRecords().get(0).getEnterpriseId());
                            CacheUtils.set(enterpriseKey, pagedResultVo.getRecords().get(0).getEnterpriseId(), 60 * 1000);
                        }
                    } else {
                        enterpriseEquipmentExcelCmd.setEnterpriseId(Long.parseLong(String.valueOf(eId)));
                    }
                }
                if (StringUtils.isEmpty(x.getPublishDate())) {
                    equipmentExcelCmds.add(enterpriseEquipmentExcelCmd);
                } else {
                    try {
                        Date date = DateUtil.parseToDate(x.getPublishDate(), "yyyy/MM/dd");
                        enterpriseEquipmentExcelCmd.setPublishDate(DateUtil.format(date, DateUtils.FMT_DEFAULT_DATA));
                        equipmentExcelCmds.add(enterpriseEquipmentExcelCmd);
                    } catch (Exception e) {

                    }
                }
            });
        } else {
            //供应商导入
            String entName = customerHandler.entName(LocalContext.getEid());
            equipmentExcelCmdList.stream().forEach(x -> {
                EnterpriseEquipmentExcelCmd enterpriseEquipmentExcelCmd = BeanMapperUtils.copyProperties(x, EnterpriseEquipmentExcelCmd.class);

                enterpriseEquipmentExcelCmd.setEnterpriseName(entName);
                enterpriseEquipmentExcelCmd.setEnterpriseId(LocalContext.getEid());
                //过滤时间格式不正确的数据
                if (StringUtils.isEmpty(x.getPublishDate())) {
                    equipmentExcelCmds.add(enterpriseEquipmentExcelCmd);
                } else {
                    try {
                        Date date = DateUtil.parseToDate(x.getPublishDate(), "yyyy/MM/dd");
                        enterpriseEquipmentExcelCmd.setPublishDate(DateUtil.format(date, DateUtils.FMT_DEFAULT_DATA));
                        equipmentExcelCmds.add(enterpriseEquipmentExcelCmd);
                    } catch (Exception e) {
                    }
                }
            });
        }
        //过滤企业信息为空的数据
        List<EnterpriseEquipmentExcelCmd> collect = equipmentExcelCmds.stream().filter(e -> e.getEnterpriseId() != null && !StringUtils.isEmpty(e.getEnterpriseName()) && e.getEnterpriseId() != 0l).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(collect)) {
            return collect;
        }
        //同一个企业下设备编码唯一去重
        List<EnterpriseEquipmentExcelCmd> enterpriseEquipmentList = collect.stream()
                .collect(Collectors.collectingAndThen(Collectors.toCollection(()
                        -> new TreeSet<>(Comparator.comparing(u -> u.getEnterpriseId() + u.getEquipmentCode()))), ArrayList::new));

        return enterpriseEquipmentList;
    }

    private List<EnterpriseEquipmentExcelCmd> checkParam(List<EnterpriseEquipmentExcelCmd> dataList) {
        List<EnterpriseEquipmentExcelCmd> equipmentExcelCmdList = dataList.stream()
                .filter(x -> !StringUtils.isEmpty(x.getEquipmentCode()) && !StringUtils.isEmpty(x.getEquipmentName()) && !StringUtils.isEmpty(x.getEquipmentClassifyName())).collect(Collectors.toList());
        //过滤字段长度
        if (!CollectionUtils.isEmpty(equipmentExcelCmdList)) {
            equipmentExcelCmdList.removeIf(x -> x.getEquipmentCode().length() > 20);
            equipmentExcelCmdList.removeIf(x -> !x.getEquipmentCode().matches("^[0-9a-zA-Z$_]+$"));
            equipmentExcelCmdList.removeIf(x -> x.getEquipmentName().length() > 30);

        }
        if (!CollectionUtils.isEmpty(equipmentExcelCmdList)) {
            equipmentExcelCmdList.removeIf(x -> !StringUtils.isEmpty(x.getIpAddress()) && x.getIpAddress().length() > 50);
        }
        if (!CollectionUtils.isEmpty(equipmentExcelCmdList)) {
            equipmentExcelCmdList.removeIf(x -> !StringUtils.isEmpty(x.getMacCode()) && x.getMacCode().length() > 50);
        }
        if (!CollectionUtils.isEmpty(equipmentExcelCmdList)) {
            equipmentExcelCmdList.removeIf(x -> !StringUtils.isEmpty(x.getRemark()) && x.getRemark().length() > 200);
        }
        return equipmentExcelCmdList;
    }
}
