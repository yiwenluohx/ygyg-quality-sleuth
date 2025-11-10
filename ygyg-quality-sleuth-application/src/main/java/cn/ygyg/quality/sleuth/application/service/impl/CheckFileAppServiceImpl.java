package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.utils.DateUtils;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.model.AttachmentModel;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import cn.ygyg.quality.sleuth.application.service.api.CheckFileAppService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.enums.config.ComputeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.FileStateEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.common.util.StringUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.*;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CategoryFileBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckFileCatetorySearchResultBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckFileSearchResultBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CategoryFileSearchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckFileCatetoryCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckFileCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckFileStandardCmd;
import cn.ygyg.quality.sleuth.core.domain.service.api.*;
import com.alibaba.fastjson.JSON;
import com.github.pagehelper.Page;
import com.google.common.collect.Lists;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:57
 * @menu
 */
@Service
public class CheckFileAppServiceImpl implements CheckFileAppService {
    @Autowired
    private QasleuthCheckFileService qasleuthCheckFileService;
    @Autowired
    private QasleuthCheckFileCategoryService qualityCheckFileCategoryService;
    @Autowired
    private GoodsDataHandler goodsDataHandler;
    @Autowired
    private SnowflakeHandler snowflakeHandler;
    @Autowired
    private SleuthCheckFileStandardItemService checkFileStandardItemService;
    @Autowired
    private SleuthFileStandardItemSettingService fileStandardItemSettingService;
    @Autowired
    private SleuthPlatformStandardService sleuthPlatformStandardService;

    @Override
    public PagedResultVo<CheckFileSearchBo> searchCheckFileList(CheckFileSearchCmd checkFileSearchCmd) {

        CheckFileCmd checkFileSearchResultCmd = BeanMapperUtils.copyProperties(checkFileSearchCmd, CheckFileCmd.class);
        //创建结束日期
        checkFileSearchResultCmd.setEndCtime(null == checkFileSearchCmd.getEndCtime() ? null : DateUtils.getEndOfDayToDate(checkFileSearchCmd.getEndCtime()));
        // 去空白
        checkFileSearchResultCmd.setFileName(StringUtils.trimWhitespace(checkFileSearchCmd.getFileName()));

        Page<QasleuthCheckFile> page = qasleuthCheckFileService.searchCheckFileList(checkFileSearchResultCmd);
        // 页面是否为空
        if (page.isEmpty()) {
            return PageConverter.pagedResult(checkFileSearchCmd.getPageNum(), checkFileSearchCmd.getPageSize());
        }
        List<CheckFileSearchResultBo> checkFileSearchResultBos = BeanMapperUtils.copyProperties(page.getResult(), CheckFileSearchResultBo.class);
        // 批量获取文件关联的类目数量
        List<Long> fileIds = checkFileSearchResultBos.stream().map(CheckFileSearchResultBo::getCheckFileId).collect(Collectors.toList());
        Map<Long, Long> fileIdMapCount = qualityCheckFileCategoryService.countCategoryByFileIds(fileIds)
                .stream().collect(Collectors.toMap(item -> item.getFileId(), item -> item.getFileCategoryCount(), (k1, k2) -> k1));

        // 返回数据
        List<CheckFileSearchBo> voList = new ArrayList<>();
        checkFileSearchResultBos.stream().forEach(checkFile -> {
            Long categoryCount = fileIdMapCount.containsKey(checkFile.getCheckFileId()) ? fileIdMapCount.get(checkFile.getCheckFileId()) : 0L;
            CheckFileSearchBo checkFileSearchBo = BeanMapperUtils.copyProperties(checkFile, CheckFileSearchBo.class);
            checkFileSearchBo.setState(null != checkFile.getInvalidDate() && checkFile.getInvalidDate().getTime() <= System.currentTimeMillis() ? "无效" : "有效");
            checkFileSearchBo.setFileCategoryCount(categoryCount);
            voList.add(checkFileSearchBo);
        });
        //封装返回
        PagedResultVo<CheckFileSearchBo> checkFileSearchVOPagedResultVo = new PagedResultVo<>(page, voList);
        checkFileSearchVOPagedResultVo.setTotal(page.getTotal());
        return checkFileSearchVOPagedResultVo;
    }

    @Override
    public PagedResultVo<CheckFileCatetorySearchBo> searchCheckFileByCategory(CheckFileCatetorySearchCmd checkFileCatetorySearchCmd) {

        CheckFileCatetoryCmd checkFileCatetoryCmd = BeanMapperUtils.copyProperties(checkFileCatetorySearchCmd, CheckFileCatetoryCmd.class);
        Page<CheckFileCatetorySearchResultBo> page = qasleuthCheckFileService.searchCheckFileByCategory(checkFileCatetoryCmd);
        // 页面是否为空
        if (page.isEmpty()) {
            return PageConverter.pagedResult(checkFileCatetorySearchCmd.getPageNum(), checkFileCatetorySearchCmd.getPageSize());
        }
        // 批量获取类目Id
        List<String> categoryCodes = page.getResult().stream().map(it -> it.getCategoryUniqueCode()).collect(Collectors.toList());
        //获取完整末级名称、类目id、类目编号
        List<CategoryBaseBo> categoryResDtos = goodsDataHandler.selectCategoryByUniqueCodes(categoryCodes);
        List<CheckFileCatetorySearchBo> categroyFileCountVoList = new ArrayList<>();
        page.getResult().stream().forEach(category -> {
            CheckFileCatetorySearchBo checkFileCatetorySearchBo = BeanMapperUtils.copyProperties(category, CheckFileCatetorySearchBo.class);
            if (!CollectionUtils.isEmpty(categoryResDtos)) {
                categoryResDtos.stream().forEach(x -> {
                    if (category.getCategoryUniqueCode().equals(x.getCategoryUniqueCode())) {
                        checkFileCatetorySearchBo.setCategoryCode(x.getCategoryCode());
                        checkFileCatetorySearchBo.setCategoryName(x.getCategoryNamePath());
                    }
                });
            }
            categroyFileCountVoList.add(checkFileCatetorySearchBo);
        });
        //封装返回
        PagedResultVo<CheckFileCatetorySearchBo> checkFileCatetorySearchVOPagedResultVo = new PagedResultVo<>(page, categroyFileCountVoList);
        checkFileCatetorySearchVOPagedResultVo.setTotal(page.getTotal());
        return checkFileCatetorySearchVOPagedResultVo;
    }

    @Override
    @Transactional
    public void createCheckFile(CheckFileCreateCmd checkFileCreateParam, Long userId) {
        // 校验质量文件的日期
        checkFileDate(checkFileCreateParam.getFileLevelUnit(), checkFileCreateParam.getInvalidDate(), checkFileCreateParam.getExecuteDate(), checkFileCreateParam.getPublishDate());
        StringBuilder resourceIds = new StringBuilder();

        // 转换插入对象
        QasleuthCheckFile qualityCheckFile = BeanMapperUtils.copyProperties(checkFileCreateParam, QasleuthCheckFile.class);
        qualityCheckFile.setCheckFileId(snowflakeHandler.nextId());
        qualityCheckFile.setAttachment(JSON.toJSONString(checkFileCreateParam.getFileInfo()));
        //校验名称、编号是否重复
        checkSameFile(qualityCheckFile, null);
        qualityCheckFile.setCreateByEnterpriseId(LocalContext.getEid());
        qualityCheckFile.setCreateByUserId(userId);
        qualityCheckFile.setDeleteFlag(YesOrNo._0.getCode());
        qualityCheckFile.setUpdateByEnterpriseId(LocalContext.getEid());
        qualityCheckFile.setUpdateByUserId(userId);

        Long id = qasleuthCheckFileService.insert(qualityCheckFile);
        if (id == null || id == 0l) {
            throw new ServiceException("创建质量文件失败", Level.INFO);
        }
    }

    @Override
    public CheckFileCategoryNameBo getCategoryName(String categoryUniqueCode) {
        CategoryBaseBo categoryResDto = null;
        //调用类目接口
        List<CategoryBaseBo> categoryResDtos = goodsDataHandler.selectCategoryByUniqueCodes(Arrays.asList(categoryUniqueCode));
        if (!CollectionUtils.isEmpty(categoryResDtos)) {
            categoryResDto = categoryResDtos.get(0);
        }
        if (null == categoryResDto) throw new ServiceException("类目id不存在", Level.INFO);
        return new CheckFileCategoryNameBo(categoryResDto.getCategoryUniqueCode(), categoryResDto.getCategoryNamePath());
    }

    @Override
    @Transactional
    public void updateCheckFile(CheckFileUpdateCmd checkFileUpdateParam, Long userId) {
        // 校验质量文件的日期
        checkFileDate(checkFileUpdateParam.getFileLevelUnit(), checkFileUpdateParam.getInvalidDate(), checkFileUpdateParam.getExecuteDate(), checkFileUpdateParam.getPublishDate());

        QasleuthCheckFile checkFile = qasleuthCheckFileService.selectById(checkFileUpdateParam.getCheckFileId());
        if (null == checkFile) throw new ServiceException("质量文件不存在", Level.INFO);

        QasleuthCheckFile qualityCheckFile = BeanMapperUtils.copyProperties(checkFileUpdateParam, QasleuthCheckFile.class);

        if (checkFile.getDeleteFlag() == YesOrNo._1.getCode()) {
            throw new ServiceException("质检文件不存在，无法编辑");
        } else {
            if (null != checkFile.getInvalidDate() && System.currentTimeMillis() > checkFile.getInvalidDate().getTime()) {
                throw new ServiceException("质检文件编辑前为无效状态，不能编辑");
            }
            checkSameFile(qualityCheckFile, qualityCheckFile.getCheckFileId());
        }
        qualityCheckFile.setCheckFileId(checkFile.getCheckFileId());
        qualityCheckFile.setUpdateByUserId(userId);
        qualityCheckFile.setUpdateByEnterpriseId(LocalContext.getEid());
        qualityCheckFile.setAttachment(JSON.toJSONString(checkFileUpdateParam.getFileInfo()));
        // 更新质量文件
        if (0 >= qasleuthCheckFileService.update(qualityCheckFile)) {
            throw new ServiceException("文件编辑失败，程序异常");
        }

    }

    @Override
    public CheckFileGetBo getCheckFileDetail(Long qualityCheckFileId) {

        QasleuthCheckFile qualityCheckFile = qasleuthCheckFileService.selectById(qualityCheckFileId);
        if (null == qualityCheckFile) return null;
        // 有效
        int state = FileStateEnum.VALID.getType();
        // 存在废止日期 且早于当前日期，显示无效
        if (null != qualityCheckFile && null != qualityCheckFile.getInvalidDate() && qualityCheckFile.getInvalidDate().getTime() <= new Date().getTime()) {
            state = FileStateEnum.INVALID.getType();
        }
        // 翻译类目名称
        String ategoryNamePath = "";
        QasleuthCheckFileCategory qualityCheckFileCategory = new QasleuthCheckFileCategory();
        qualityCheckFileCategory.setCheckFileId(qualityCheckFile.getCheckFileId());
        qualityCheckFileCategory.setDeleteFlag(YesOrNo._0.getCode());
        List<QasleuthCheckFileCategory> qualityCheckFileCategories = qualityCheckFileCategoryService.selectList(qualityCheckFileCategory);
        if (!CollectionUtils.isEmpty(qualityCheckFileCategories)) {
            List<String> collect = qualityCheckFileCategories.stream().map(QasleuthCheckFileCategory::getCategoryUniqueCode).collect(Collectors.toList());
            List<CategoryBaseBo> categoryResDtos = goodsDataHandler.selectCategoryByUniqueCodes(collect);

            if (!CollectionUtils.isEmpty(categoryResDtos)) {
                CategoryBaseBo categoryResDto = categoryResDtos.get(0);
                // 完整类目名称
                ategoryNamePath = categoryResDto.getCategoryNamePath();
            }
        }

        // 获取详情
        CheckFileGetBo checkFileGetBo = BeanMapperUtils.copyProperties(qualityCheckFile, CheckFileGetBo.class);
        checkFileGetBo.setCategoryName(ategoryNamePath);
        checkFileGetBo.setState(null != qualityCheckFile.getInvalidDate() && qualityCheckFile.getInvalidDate().getTime() <= System.currentTimeMillis() ? 0 : 1);

        // 获取附件信息
        if (!StringUtils.isEmpty(qualityCheckFile.getAttachment())) {
            checkFileGetBo.setFileInfo(JsonUtil.toList(qualityCheckFile.getAttachment(), AttachmentModel.class));
        }
        return checkFileGetBo;
    }

    @Override
    public List<FileCategoryInfoBo> queryFileCategory(Long qualityCheckFileId) {
        /*******  查询关联类目 ***/
        QasleuthCheckFileCategory query = new QasleuthCheckFileCategory();
        query.setCheckFileId(qualityCheckFileId);
        query.setDeleteFlag(YesOrNo._0.getCode());
        List<QasleuthCheckFileCategory> qualityCheckFileCategories = qualityCheckFileCategoryService.selectList(query);
        if (CollectionUtils.isEmpty(qualityCheckFileCategories)) {
            return Lists.newArrayList();
        }
        /******* 查询类目信息 ***/
        return goodsDataHandler.selectCategoryByUniqueCodes(qualityCheckFileCategories.stream().map(it -> it.getCategoryUniqueCode()).collect(Collectors.toList())).stream()
                .map(it -> {
                    FileCategoryInfoBo vo = new FileCategoryInfoBo();
                    /******* 设置 ***/
                    vo.setCategoryCode(it.getCategoryCode());
                    /******* 设置 ***/

                    vo.setCategoryUniqueCode(it.getCategoryUniqueCode());
                    /******* 设置 ***/
                    vo.setCategoryName(it.getCategoryName());
                    /******* 设置 ***/
                    vo.setCategoryNamePath(it.getCategoryNamePath());
                    vo.setCheckFileId(qualityCheckFileId);
                    /******* 返回 ***/
                    return vo;
                }).collect(Collectors.toList());

    }

    @Override
    @Transactional
    public Long addFileCategory(CheckFileAddCategoryCmd checkFileAddCategoryParam) {

        Long fileId = checkFileAddCategoryParam.getCheckFileId();
        /******* 修改类目  ***/
        List<String> categoryUniqueCodes = checkFileAddCategoryParam.getCategoryUniqueCodes();
        if (CollectionUtils.isEmpty(categoryUniqueCodes)) {
            //删除文件下所有类目
            qualityCheckFileCategoryService.updateCategoryFileDeleted(fileId, Lists.newArrayList());
        } else {
            qualityCheckFileCategoryService.updateForDeletedWithOutCategoryId(fileId, categoryUniqueCodes);

            List<String> existCateGoryList = qualityCheckFileCategoryService.findByFileIdAndCategoryIds(checkFileAddCategoryParam.getCheckFileId(), categoryUniqueCodes)
                    .stream().map(QasleuthCheckFileCategory::getCategoryUniqueCode).distinct().collect(Collectors.toList());

            List<String> addCategoryUniqueCodes = categoryUniqueCodes.stream().filter(item -> !existCateGoryList.contains(item)).collect(Collectors.toList());
            if (CollectionUtils.isEmpty(addCategoryUniqueCodes)) {
                return fileId;
            }
            /*******  查询关联类目 ***/
            QasleuthCheckFileCategory query = new QasleuthCheckFileCategory();
            query.setCheckFileId(checkFileAddCategoryParam.getCheckFileId());
            query.setDeleteFlag(YesOrNo._1.getCode());
            List<QasleuthCheckFileCategory> qualityCheckFileCategories = qualityCheckFileCategoryService.selectList(query);

            /******* 插入db ***/
            List<QasleuthCheckFileCategory> saveOrUpdateDb = Lists.newArrayList();

            /*******  ***/
            Iterator<String> iterator = addCategoryUniqueCodes.iterator();
            while (iterator.hasNext()) {
                QasleuthCheckFileCategory qc = new QasleuthCheckFileCategory();
                qc.setFileCategoryId(getFileCategoryId(qualityCheckFileCategories));
                qc.setCategoryUniqueCode(iterator.next());
                qc.setCheckFileId(checkFileAddCategoryParam.getCheckFileId());
                qc.setUpdateByEnterpriseId(LocalContext.getEid());
                qc.setUpdateByUserId(LocalContext.getUserId());
                qc.setCreateByUserId(LocalContext.getUserId());
                qc.setCreateByEnterpriseId(LocalContext.getEid());
                qc.setDeleteFlag(YesOrNo._0.getCode());
                saveOrUpdateDb.add(qc);
            }
            /*******  批量修改添加 ***/
            qualityCheckFileCategoryService.saveOrUpdateList(saveOrUpdateDb);
            //删除多余
            if (!CollectionUtils.isEmpty(qualityCheckFileCategories)) {
                qualityCheckFileCategoryService.deleteLogicById(qualityCheckFileCategories.stream().map(it -> it.getFileCategoryId()).collect(Collectors.toList()));
            }
        }
        return fileId;
    }

    @Override
    @Transactional
    public void deleteFileCategory(Long qualityCheckFileId, String categoryUniqueCode) {
        QasleuthCheckFileCategory query = new QasleuthCheckFileCategory();
        query.setCheckFileId(qualityCheckFileId);
        query.setDeleteFlag(YesOrNo._0.getCode());
        query.setCategoryUniqueCode(categoryUniqueCode);
        QasleuthCheckFileCategory qasleuthCheckFileCategory = qualityCheckFileCategoryService.selectOne(query);

        if (qasleuthCheckFileCategory == null) {
            throw new ServiceException("文件无此类目", Level.INFO);
        }
        //已被指标项引用的类目不能删除
        SleuthCheckFileStandardItem param = new SleuthCheckFileStandardItem();
        param.setCheckFileId(qualityCheckFileId);
        param.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthCheckFileStandardItem> sleuthCheckFileStandardItems = checkFileStandardItemService.selectList(param);
        if (CollectionUtils.isEmpty(sleuthCheckFileStandardItems)) {
            qualityCheckFileCategoryService.deleteLogicById(Lists.newArrayList(qasleuthCheckFileCategory.getFileCategoryId()));
            return;
        }
        List<Long> fileStandardItems = sleuthCheckFileStandardItems.stream().map(SleuthCheckFileStandardItem::getFileStandardItemId).collect(Collectors.toList());
        List<SleuthFileStandardItemSetting> sleuthFileStandardItemSettings = fileStandardItemSettingService.selectFileItemSettings(fileStandardItems);
        List<String> categoryUniqueCodeList = sleuthFileStandardItemSettings.stream().filter(a -> !StringUtils.isEmpty(a.getCategoryUniqueCode())).map(SleuthFileStandardItemSetting::getCategoryUniqueCode).collect(Collectors.toList());
        if (categoryUniqueCodeList.contains(categoryUniqueCode)) {
            throw new ServiceException("此类目已被指标项引用不能删除");
        } else {
            qualityCheckFileCategoryService.deleteLogicById(Lists.newArrayList(qasleuthCheckFileCategory.getFileCategoryId()));
        }
    }

    @Override
    public PagedResultVo<CheckFileStandardSearchBo> searchCheckFileStandardList(CheckFileStandardSearchCmd checkFileStandardSearchParam) {
        CheckFileStandardCmd query = BeanMapperUtils.copyProperties(checkFileStandardSearchParam, CheckFileStandardCmd.class);

        query.setEndCtime(null == checkFileStandardSearchParam.getEndCtime() ? null : DateUtils.getEndOfDayToDate(checkFileStandardSearchParam.getEndCtime()));
        Page<QasleuthCheckFile> page = qasleuthCheckFileService.searchCheckFileStandardList(query);
        // 页面是否为空
        if (page.isEmpty()) {
            return PageConverter.pagedResult(query.getPageNum(), query.getPageSize());
        }
        //封装返回对象
        List<CheckFileStandardSearchBo> voList = BeanMapperUtils.copyProperties(page.getResult(), CheckFileStandardSearchBo.class);
        voList.stream().forEach(x -> {
            x.setState(null != x.getInvalidDate() && x.getInvalidDate().getTime() <= System.currentTimeMillis() ? "无效" : "有效");
        });
        PagedResultVo<CheckFileStandardSearchBo> checkFileStandardSearchBoPagedResultVo = new PagedResultVo<>(page, voList);
        checkFileStandardSearchBoPagedResultVo.setTotal(page.getTotal());
        return checkFileStandardSearchBoPagedResultVo;
    }

    @Override
    public List<CheckFileStandardQueryBo> queryCheckFileStandardList(String categoryUniqueCode) {
        List<CheckFileStandardQueryBo> checkFileStandardQueryBos = new ArrayList<>();

        QasleuthCheckFileCategory query = new QasleuthCheckFileCategory();
        query.setDeleteFlag(YesOrNo._0.getCode());
        query.setCategoryUniqueCode(categoryUniqueCode);
        List<QasleuthCheckFileCategory> qasleuthCheckFileCategories = qualityCheckFileCategoryService.selectList(query);
        if (CollectionUtils.isEmpty(qasleuthCheckFileCategories)) {
            return checkFileStandardQueryBos;
        }
        List<Long> fileIds = qasleuthCheckFileCategories.stream().map(QasleuthCheckFileCategory::getCheckFileId).collect(Collectors.toList());

        List<QasleuthCheckFile> qasleuthCheckFiles = qasleuthCheckFileService.selectValidList(fileIds);
        //过滤，废弃时间小于当天时间的数据其他保留
        if (!CollectionUtils.isEmpty(qasleuthCheckFiles)) {
            checkFileStandardQueryBos = BeanMapperUtils.copyProperties(qasleuthCheckFiles, CheckFileStandardQueryBo.class);
        }
        return checkFileStandardQueryBos;
    }

    @Override
    public CheckFileItemSettingBo fileItemSettingQuery(Long itemId) {
        //查询文件质标项相关信息
        SleuthCheckFileStandardItem sleuthCheckFileStandardItems = checkFileStandardItemService.selectById(itemId);

        //查询文件相关信息
        QasleuthCheckFile qasleuthCheckFile = qasleuthCheckFileService.selectById(sleuthCheckFileStandardItems.getCheckFileId());
        CheckFileItemSettingBo checkFileItemSettingBo = BeanMapperUtils.copyProperties(qasleuthCheckFile, CheckFileItemSettingBo.class);

        CheckFileItemBo checkFileItemBo = BeanMapperUtils.copyProperties(sleuthCheckFileStandardItems, CheckFileItemBo.class);
        //获取所有文件指标项主键去查询相关配置
        SleuthFileStandardItemSetting settingParam = new SleuthFileStandardItemSetting();
        settingParam.setFileStandardItemId(sleuthCheckFileStandardItems.getFileStandardItemId());
        settingParam.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthFileStandardItemSetting> fileStandardItemSettingList = fileStandardItemSettingService.selectList(settingParam);

        SleuthFileStandardItemSetting setting = fileStandardItemSettingList.get(0);
        checkFileItemBo.setCategoryUniqueCode(setting.getCategoryUniqueCode());
        CategoryBaseBo categoryBaseBo = goodsDataHandler.selectCategoryByUniqueCode(setting.getCategoryUniqueCode());
        if (Objects.nonNull(categoryBaseBo)) {
            checkFileItemBo.setCategoryPathName(categoryBaseBo.getCategoryNamePath());
        }
        checkFileItemBo.setStandardType(setting.getStandardType());
        checkFileItemBo.setComputeType(setting.getComputeType());
        if (setting.getStandardType() == StandardTypeEnum.RATION.getType()) {
            if (setting.getComputeType() == ComputeTypeEnum.STANDARD.getCode()) {
                StandardRationSetting standardRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), StandardRationSetting.class);
                checkFileItemBo.setStandardRationSetting(standardRationSetting);
            }
            if (setting.getComputeType() == ComputeTypeEnum.ATTR.getCode()) {
                AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), AttrSetRationSetting.class);
                checkFileItemBo.setAttrSetRationSetting(attrSetRationSetting);
            }
        }
        if (setting.getStandardType() == StandardTypeEnum.PROPERTY.getType()) {
            QualitativeSetting qualitativeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), QualitativeSetting.class);
            checkFileItemBo.setQualitativeSetting(qualitativeSetting);
        }
        if (setting.getStandardType() == StandardTypeEnum.YES_NO.getType()) {
            JudgeSetting judgeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), JudgeSetting.class);
            checkFileItemBo.setJudgeSetting(judgeSetting);
        }
        if (setting.getStandardType() == StandardTypeEnum.ENUMS.getType()) {
            EnumsSetting enumsSetting = JsonUtil.toBean(setting.getStandardItemDetail(), EnumsSetting.class);
            checkFileItemBo.setEnumsSetting(enumsSetting);
        }


        checkFileItemSettingBo.setCheckFileItemVos(checkFileItemBo);
        return checkFileItemSettingBo;
    }

    @Override
    public PagedResultVo<CategoryFileSearchBo> categoryFileSearch(CategoryFileCmd categoryFileCmd) {
        SleuthPlatformStandard sleuthPlatformStandard = sleuthPlatformStandardService.selectById(categoryFileCmd.getPlatformStandardId());
        CategoryFileSearchCmd categoryFileSearchCmd = BeanMapperUtils.copyProperties(categoryFileCmd, CategoryFileSearchCmd.class);
        if (!StringUtils.isEmpty(sleuthPlatformStandard.getCheckFileIds())) {
            List<Long> fileIdList = Arrays.stream(StringUtil.stringArray2LongArray(sleuthPlatformStandard.getCheckFileIds().split(","))).collect(Collectors.toList());
            categoryFileSearchCmd.setFileIds(fileIdList);
        }

        Page<CategoryFileBo> categoryFileSearchBos = qasleuthCheckFileService.categoryFileSearch(categoryFileSearchCmd);
        // 页面是否为空
        if (categoryFileSearchBos.isEmpty()) {
            return PageConverter.pagedResult(categoryFileCmd.getPageNum(), categoryFileCmd.getPageSize());
        }
        //封装返回对象
        List<CategoryFileSearchBo> categoryFileSearchBosList = BeanMapperUtils.copyProperties(categoryFileSearchBos.getResult(), CategoryFileSearchBo.class);

        PagedResultVo<CategoryFileSearchBo> fileSearchBoPagedResultVo = new PagedResultVo<>(categoryFileSearchBos, categoryFileSearchBosList);
        fileSearchBoPagedResultVo.setTotal(categoryFileSearchBos.getTotal());
        return fileSearchBoPagedResultVo;
    }

    @Override
    public List<CategoryFileSearchBo> categoryFileQuery(String categoryUniqueCode) {
        List<CategoryFileSearchBo> categoryFileSearchResultBos = new ArrayList<>();
        QasleuthCheckFileCategory param = new QasleuthCheckFileCategory();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setCategoryUniqueCode(categoryUniqueCode);
        List<QasleuthCheckFileCategory> qasleuthCheckFileCategories = qualityCheckFileCategoryService.selectList(param);
        if (CollectionUtils.isEmpty(qasleuthCheckFileCategories)) {
            return categoryFileSearchResultBos;
        }
        List<Long> fileIds = qasleuthCheckFileCategories.stream().map(QasleuthCheckFileCategory::getCheckFileId).collect(Collectors.toList());

        List<QasleuthCheckFile> qasleuthCheckFiles = qasleuthCheckFileService.selectList(fileIds);
        categoryFileSearchResultBos = BeanMapperUtils.copyProperties(qasleuthCheckFiles, CategoryFileSearchBo.class);
        return categoryFileSearchResultBos;
    }

    @Override
    public List<CheckFileItemBo> fileItemSearch(FileStandardCmd fileStandardCmd) {
        SleuthCheckFileStandardItem param = new SleuthCheckFileStandardItem();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setCheckFileId(fileStandardCmd.getCheckFileId());
        List<SleuthCheckFileStandardItem> sleuthCheckFileStandardItems = checkFileStandardItemService.selectList(param);
        List<CheckFileItemBo> checkFileItemBoList = new ArrayList<>();
        if (CollectionUtils.isEmpty(sleuthCheckFileStandardItems)) {
            return checkFileItemBoList;
        }
        Map<Long, SleuthCheckFileStandardItem> itemMap = sleuthCheckFileStandardItems.stream().collect(Collectors.toMap(a -> a.getFileStandardItemId(), b -> b));
        List<Long> standardItemIds = sleuthCheckFileStandardItems.stream().map(SleuthCheckFileStandardItem::getFileStandardItemId).collect(Collectors.toList());
        List<SleuthFileStandardItemSetting> settings = fileStandardItemSettingService.selectFileItemSettings(standardItemIds);

            for(SleuthFileStandardItemSetting setting:settings){
            if(setting.getCategoryUniqueCode().equals(fileStandardCmd.getCategoryUniqueCode())||StringUtils.isEmpty(setting.getCategoryUniqueCode())){
                SleuthCheckFileStandardItem sleuthCheckFileStandardItem = itemMap.get(setting.getFileStandardItemId());
                CheckFileItemBo checkFileItemBo = BeanMapperUtils.copyProperties(sleuthCheckFileStandardItem, CheckFileItemBo.class);
                checkFileItemBo.setCategoryUniqueCode(setting.getCategoryUniqueCode());
                CategoryBaseBo categoryBaseBo = goodsDataHandler.selectCategoryByUniqueCode(setting.getCategoryUniqueCode());
                if (Objects.nonNull(categoryBaseBo)) {
                    checkFileItemBo.setCategoryPathName(categoryBaseBo.getCategoryNamePath());
                }
                checkFileItemBo.setFileStandardItemSettingId(setting.getFileStandardItemSettingId());
                checkFileItemBo.setStandardType(setting.getStandardType());
                checkFileItemBo.setComputeType(setting.getComputeType());
                if (setting.getStandardType() == StandardTypeEnum.RATION.getType()) {
                    if (setting.getComputeType() == ComputeTypeEnum.STANDARD.getCode()) {
                        StandardRationSetting standardRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), StandardRationSetting.class);
                        checkFileItemBo.setStandardRationSetting(standardRationSetting);
                    }
                    if (setting.getComputeType() == ComputeTypeEnum.ATTR.getCode()) {
                        AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), AttrSetRationSetting.class);
                        checkFileItemBo.setAttrSetRationSetting(attrSetRationSetting);
                    }
                }
                if (setting.getStandardType() == StandardTypeEnum.PROPERTY.getType()) {
                    QualitativeSetting qualitativeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), QualitativeSetting.class);
                    checkFileItemBo.setQualitativeSetting(qualitativeSetting);
                }
                if (setting.getStandardType() == StandardTypeEnum.YES_NO.getType()) {
                    JudgeSetting judgeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), JudgeSetting.class);
                    checkFileItemBo.setJudgeSetting(judgeSetting);
                }
                if (setting.getStandardType() == StandardTypeEnum.ENUMS.getType()) {
                    EnumsSetting enumsSetting = JsonUtil.toBean(setting.getStandardItemDetail(), EnumsSetting.class);
                    checkFileItemBo.setEnumsSetting(enumsSetting);
                }
                checkFileItemBoList.add(checkFileItemBo);
            }
            }
        return checkFileItemBoList;
    }

    @Override
    public List<String> fileItemGroupQuery(Long checkFileId) {
        List<String> fileItemGroupList= checkFileStandardItemService.fileItemGroupQuery(checkFileId);
        return fileItemGroupList;
    }

    /**
     * 校验文件名称
     *
     * @param qualityCheckFile
     * @param checkFileId
     */
    private void checkSameFile(QasleuthCheckFile qualityCheckFile, Long checkFileId) {
        QasleuthCheckFile query = new QasleuthCheckFile();
        query.setFileName(qualityCheckFile.getFileName());
        query.setFileNo(qualityCheckFile.getFileNo());
        QasleuthCheckFile result = qasleuthCheckFileService.selectOne(query);
        if (checkFileId == null) {
            if (Objects.nonNull(result)) {
                throw new ServiceException("文件名称或编码重复");
            }
        } else {
            if (null != result && !result.getCheckFileId().equals(checkFileId)) {
                if (qualityCheckFile.getFileName().equals(result.getFileName())) {
                    throw new ServiceException("文件名称重复");
                }
                if (qualityCheckFile.getFileNo().equals(result.getFileNo())) {
                    throw new ServiceException("文件编号重复");
                }
            }
        }

    }

    /**
     * 校验质量文件的日期
     *
     * @param fileLevel
     * @param invalidDate 废止日期
     * @param executeDate 实施日期
     * @param publishDate 发布日期
     */
    private void checkFileDate(String fileLevel, Date invalidDate, Date executeDate, Date publishDate) {
        if (StringUtils.isEmpty(fileLevel)) {
            throw new ServiceException("文件级别非合法值，请检查输入", Level.INFO);
        }
        // 废止日期有值
        if (null != invalidDate) {
            // 实施日期有值
            if (null != executeDate) {
                // 废止日期不能早于实施日期
                if (invalidDate.getTime() <= executeDate.getTime()) {
                    throw new ServiceException("废止日期必须晚于实施日期", Level.INFO);
                }
                // 实施日期不能早于发布日期
                if (executeDate.getTime() < publishDate.getTime()) {
                    throw new ServiceException("实施日期不能早于发布日期", Level.INFO);
                }
            } else {
                if (invalidDate.getTime() <= publishDate.getTime()) {
                    throw new ServiceException("废止日期必须晚于发布日期", Level.INFO);
                }
            }
            //废止日期无值
        } else {
            // 实施日期有值
            if (null != executeDate) {
                if (executeDate.getTime() < publishDate.getTime()) {
                    throw new ServiceException("实施日期不能早于发布日期", Level.INFO);
                }
            }
        }
    }

    private Long getFileCategoryId(List<QasleuthCheckFileCategory> oldSItem) {
        if (CollectionUtils.isEmpty(oldSItem)) {
            return snowflakeHandler.nextId();
        }
        QasleuthCheckFileCategory qualityCheckStandardItem = oldSItem.stream().findFirst().orElse(null);
        oldSItem.remove(qualityCheckStandardItem);
        return qualityCheckStandardItem.getFileCategoryId();
    }
}
