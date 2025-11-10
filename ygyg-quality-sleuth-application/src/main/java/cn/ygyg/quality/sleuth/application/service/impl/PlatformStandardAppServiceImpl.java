package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.Assert;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.utils.DateUtils;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.CustomerHandler;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.handler.UserInfoHandler;
import cn.ygyg.quality.sleuth.application.model.EnterpriseInfoModel;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.application.service.api.SleuthProjectAppService;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.core.domain.model.bo.QuoteStandardItem;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import cn.ygyg.quality.sleuth.application.service.api.CheckFileAppService;
import cn.ygyg.quality.sleuth.application.service.api.PlatformStandardAppService;
import cn.ygyg.quality.sleuth.application.standarditem.ItemHandleAbstractService;
import cn.ygyg.quality.sleuth.application.standarditem.PlatformStandardItemHandle;
import cn.ygyg.quality.sleuth.common.enums.config.*;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.common.util.StringUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.*;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CategoryFileBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlatformStandardQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CategoryFileSearchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformStandardInfo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformStandardItemCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformStandardQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ProjectItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.StandardItemSetting;
import cn.ygyg.quality.sleuth.core.domain.service.api.*;
import cn.ygyg.user.client.dto.userinfo.vo.UserInfoDubboVO;
import com.alibaba.fastjson.JSON;
import com.github.pagehelper.Page;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/11 上午11:34
 * @menu
 */
@Service
public class PlatformStandardAppServiceImpl implements PlatformStandardAppService {
    protected static final Logger logger = LoggerFactory.getLogger(PlatformStandardAppServiceImpl.class);
    @Autowired
    private SleuthPlatformStandardService sleuthPlatformStandardService;
    @Autowired
    private GoodsDataHandler goodsDataHandler;

    @Autowired
    private SleuthPlatformStandardItemService platformStandardItemService;

    @Autowired
    private CheckFileAppService checkFileAppService;

    @Autowired
    private SleuthPlatformStandardItemModifyLogService modifyLogService;

    @Autowired
    private SleuthEnterpriseStandardService enterpriseStandardService;

    @Autowired
    private SnowflakeHandler snowflakeHandler;

    @Autowired
    private CustomerHandler customerHandler;
    @Autowired
    private UserInfoHandler userInfoHandler;
    @Autowired
    private QasleuthCheckFileCategoryService checkFileCategoryService;
    @Autowired
    private SleuthPlatformStandardItemSettingService standardItemSettingService;
    @Autowired
    private SleuthCheckFileStandardItemService fileStandardItemService;

    @Autowired
    private QasleuthCheckFileService checkFileService;

    @Autowired
    private SleuthFileStandardItemSettingService fileStandardItemSettingService;
    @Autowired
    private SleuthCheckPlanNodeSettingService planNodeSettingService;
    @Autowired
    private SleuthCheckPlanService checkPlanService;
    @Autowired
    private SleuthCheckProjectItemRuleService itemRuleService;
    @Autowired
    private SleuthCheckProjectService sleuthProjectService;

    @Override
    @Transactional
    public String delete(Long platformStandardId) {
        return sleuthPlatformStandardService.deletePlatformStandard(platformStandardId);
    }

    @Override
    public String undo(Long platformStandardId) {
        SleuthPlatformStandard sleuthPlatformStandard = sleuthPlatformStandardService.selectOne(platformStandardId);
        if (sleuthPlatformStandard == null || sleuthPlatformStandard.getState() != StandardStateEnum.WAIT_VALID.getCode()) {
            throw new ServiceException("只能撤销待生效标准,请刷新页面");
        }
        sleuthPlatformStandardService.undo(sleuthPlatformStandard);
        return sleuthPlatformStandard.getPlatformStandardUniqueCode();
    }

    @Override
    @Transactional
    public String publish(Long platformStandardId, Date effectiveDate) {
        SleuthPlatformStandard sleuthPlatformStandard = sleuthPlatformStandardService.selectOne(platformStandardId);
        if (sleuthPlatformStandard == null || sleuthPlatformStandard.getState() != StandardStateEnum.DRAFT.getCode()) {
            throw new ServiceException("此标准不能发布,请刷新页面");
        }

        if (sleuthPlatformStandard.getScope() == StandardScopeEnum.NOT_SETTING.getCode()) {
            throw new ServiceException("请先设置影响范围");
        }

        //生效时间
        // ## 将生效的时间设置成默认发布时间 20230302
        effectiveDate = new Date();
        sleuthPlatformStandard.setEffectiveDate(effectiveDate);
        sleuthPlatformStandard.setPublishDate(new Date());

        PlatformStandardInfo platformStandardInfo = platformStandardItemService.queryStandardInfo(sleuthPlatformStandard);

        if (CollectionUtils.isEmpty(platformStandardInfo.getItemDic()) || CollectionUtils.isEmpty(platformStandardInfo.getItemSettings()) || platformStandardInfo.getItemDic().size() != platformStandardInfo.getItemSettings().size()) {
            throw new ServiceException("标准项未配置或者配置不完整");
        }
        // 验证已经引用的方案中是否存在被删除的标准项，获取所有引用该标准的code
        List<QuoteStandardItem> planRealStandardItems = planNodeSettingService.getStandardItemUniqueCodeList(platformStandardInfo.getSleuthPlatformStandard().getPlatformStandardUniqueCode());
        // 引用保准不为空
        if (!CollectionUtils.isEmpty(planRealStandardItems)) {
            // 待发布的标准项
            List<String> itemCodes = platformStandardInfo.getItemDic().values().stream().map(x -> x.getItemUniqueCode()).collect(Collectors.toList());
            List<String> planRealItemCodes = planRealStandardItems.stream()
                    .filter(x -> !CollectionUtils.isEmpty(x.getItemUniqueCodeList()))
                    .map(x -> x.getItemUniqueCodeList()).flatMap(List::stream)
                    .distinct()
                    .filter(x -> StringUtils.isNotBlank(x))
                    .collect(Collectors.toList());
            planRealItemCodes.removeAll(itemCodes);
            // 如果引用标准不为空，则代表发布的删除项已经被引用，抛出异常
            Assert.isTrue(planRealItemCodes.size() == 0, "标准所删除的质检项已被方案引用", Level.INFO);
        }


        //名字不能重复
        final String[] error = {""};
        platformStandardInfo.getItemDic().values().stream().collect(Collectors.toMap(it -> it.getItemName(), it -> it, (o1, o2) -> {
            error[0] = o1.getItemName() + "重复";
            return o1;
        }));
        if (StringUtils.isNotBlank(error[0])) {
            throw new ServiceException(error[0]);
        }

        //未生效
        if (effectiveDate.after(new Date())) {
            sleuthPlatformStandard.setState(StandardStateEnum.WAIT_VALID.getCode());
        } else {
            // 增加修改日志对比
            modifyLogService.log(platformStandardInfo);
            sleuthPlatformStandard.setState(StandardStateEnum.VALID.getCode());
            sleuthPlatformStandard.setLatestFlag(YesOrNo._1.getCode());
            SleuthPlatformStandard upVersionPlatformStandard = sleuthPlatformStandardService.selectValidOne(platformStandardInfo.getSleuthPlatformStandard().getPlatformStandardUniqueCode());
            if (upVersionPlatformStandard != null) {
                //修改上个版本
                upVersionPlatformStandard.setState(StandardStateEnum.NO_VALID.getCode());
                upVersionPlatformStandard.setLatestFlag(YesOrNo._0.getCode());
                sleuthPlatformStandardService.update(upVersionPlatformStandard);
                // 将上一个版本对应的指标项设置为非最后一个版本 20230302
                this.platformStandardItemService.changeLatestFlagByStandardId(upVersionPlatformStandard.getPlatformStandardId(),
                        YesOrNo._0, LocalContext.getEid(), LocalContext.getUserId());
            }
        }

        //修改状态
        sleuthPlatformStandard.setUpdateByEnterpriseId(LocalContext.getEid());
        sleuthPlatformStandard.setUpdateByUserId(LocalContext.getUserId());
        sleuthPlatformStandardService.update(sleuthPlatformStandard);
        // 将当发布的标准的标准项修改为最后一个版本 20230302
        this.platformStandardItemService.changeLatestFlagByStandardId(platformStandardId, YesOrNo._1, LocalContext.getEid(), LocalContext.getUserId());

      /*  SleuthPlatformStandard a = null;
        a.getPlatformStandardId();*/

        return sleuthPlatformStandard.getPlatformStandardUniqueCode();
    }

    @Override
    public List<StandardNameBo> standardNameQuery(String categoryUniqueCode) {
        List<SleuthPlatformStandard> sleuthPlatformStandards = queryStandardByCategoryUniqueCode(categoryUniqueCode);
        List<StandardNameBo> standardNameBos = BeanMapperUtils.copyProperties(sleuthPlatformStandards, StandardNameBo.class);
        return standardNameBos;
    }

    /**
     * 根据类目编码查询生效标准
     *
     * @param categoryUniqueCode
     * @return
     */
    private List<SleuthPlatformStandard> queryStandardByCategoryUniqueCode(String categoryUniqueCode) {
        SleuthPlatformStandard param = new SleuthPlatformStandard();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setLatestFlag(YesOrNo._1.getCode());
        param.setState(StandardStateEnum.VALID.getCode());
        param.setCategoryUniqueCode(categoryUniqueCode);
        List<SleuthPlatformStandard> sleuthPlatformStandards = sleuthPlatformStandardService.selectList(param);
        return sleuthPlatformStandards;
    }

    @Override
    public List<StandardInfoBo> queryStandard(String categoryUniqueCode) {
        List<SleuthPlatformStandard> platformStandardList = queryStandardByCategoryUniqueCode(categoryUniqueCode);
        return BeanMapperUtils.copyProperties(platformStandardList, StandardInfoBo.class);
    }


    @Override
    public StandardDetailBo standardDetailQuery(StandardDetailCmd standardDetailCmd) {
        SleuthPlatformStandard param = new SleuthPlatformStandard();
        param.setPlatformStandardUniqueCode(standardDetailCmd.getPlatformStandardUniqueCode());
        param.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthPlatformStandard> sleuthPlatformStandards = sleuthPlatformStandardService.selectList(param, "create_time desc");
        if (CollectionUtils.isEmpty(sleuthPlatformStandards)) {
            throw new ServiceException("此标准不存在");
        }
        //先获取生效版本
        SleuthPlatformStandard platformStandard = null;
        if (!Integer.valueOf(StandardStateEnum.DRAFT.getCode()).equals(standardDetailCmd.getState())) {
            platformStandard = sleuthPlatformStandards.stream().filter(x -> StandardStateEnum.VALID.getCode() == x.getState()
                    && YesOrNo._1.getCode().equals(x.getLatestFlag())).findFirst().orElse(null);
        }
        //没有则获取草稿版本
        if (platformStandard == null) {
            platformStandard = sleuthPlatformStandards.stream().filter(x -> StandardStateEnum.DRAFT.getCode() == x.getState()
                    && YesOrNo._1.getCode().equals(x.getLatestFlag())).findFirst().get();
        }
        StandardDetailBo standardDetailBo = BeanMapperUtils.copyProperties(platformStandard, StandardDetailBo.class);
        standardDetailBo.setCreateTime(DateUtil.format(platformStandard.getCreateTime(), DateUtil.FMT_Y_M_D_HM_POINT));
        standardDetailBo.setEffectiveDate(platformStandard.getEffectiveDate() == null ? "" : DateUtil.format(platformStandard.getEffectiveDate(), DateUtil.FMT_DEFAULT_DATA));
        standardDetailBo.setPublishDate(platformStandard.getPublishDate() == null ? "" : DateUtil.format(platformStandard.getPublishDate(), DateUtil.FMT_Y_M_D_HM_POINT));
        CategoryBaseBo categoryBaseBo = goodsDataHandler.selectCategoryByUniqueCode(platformStandard.getCategoryUniqueCode());
        if (Objects.nonNull(categoryBaseBo)) {
            standardDetailBo.setCategoryNamePath(categoryBaseBo.getCategoryNamePath());
        }
        //设置版本信息
        List<SleuthPlatformStandard> versionList = sleuthPlatformStandards.stream().filter(x -> YesOrNo._1.getCode().equals(x.getLatestFlag()))
                .sorted(Comparator.comparing(SleuthPlatformStandard::getState).reversed()).collect(Collectors.toList());
        List<StandardVersionBo> versionVoList = BeanMapperUtils.copyProperties(versionList, StandardVersionBo.class);
        standardDetailBo.setVersionVoList(versionVoList);
        //获取文件信息
        if (!StringUtils.isEmpty(platformStandard.getCheckFileIds())) {
            //根据ids查询所有文件信息
            String[] fileIds = platformStandard.getCheckFileIds().split(",");
            Long[] longs = StringUtil.stringArray2LongArray(fileIds);
            List<QasleuthCheckFile> qasleuthCheckFiles = checkFileService.selectList(Arrays.asList(longs));
            List<CheckFileBo> checkFileBos = BeanMapperUtils.copyProperties(qasleuthCheckFiles, CheckFileBo.class);
            //获取标准项信息判断文件有没有关联
            SleuthPlatformStandardItem query = new SleuthPlatformStandardItem();
            query.setPlatformStandardId(platformStandard.getPlatformStandardId());
            query.setDeleteFlag(YesOrNo._0.getCode());
            List<SleuthPlatformStandardItem> sleuthPlatformStandardItems = platformStandardItemService.selectList(query);
            Map<Long, List<SleuthPlatformStandardItem>> StandardItemCollect = sleuthPlatformStandardItems.stream().collect(Collectors.groupingBy(SleuthPlatformStandardItem::getCheckFileId));
            //获取当前类目下关联的所有的文件
            QasleuthCheckFileCategory checkFileCategory = new QasleuthCheckFileCategory();
            checkFileCategory.setCategoryUniqueCode(platformStandard.getCategoryUniqueCode());
            checkFileCategory.setDeleteFlag(YesOrNo._0.getCode());
            List<QasleuthCheckFileCategory> qasleuthCheckFileCategories = checkFileCategoryService.selectList(checkFileCategory);
            List<Long> categoriesIds = new ArrayList<>();
            if (!CollectionUtils.isEmpty(qasleuthCheckFileCategories)) {
                categoriesIds = qasleuthCheckFileCategories.stream().map(QasleuthCheckFileCategory::getCheckFileId).collect(Collectors.toList());
            }
            List<Long> finalCategoriesIds = categoriesIds;
            checkFileBos.forEach(x -> {
                if (CollectionUtils.isEmpty(sleuthPlatformStandardItems)) {
                    x.setStatus(YesOrNo._0.getCode());
                }
                if (CollectionUtils.isEmpty(StandardItemCollect.get(x.getCheckFileId()))) {
                    x.setStatus(YesOrNo._0.getCode());
                }
                //当前类目下文件和已引用文件不能删除
                if (!CollectionUtils.isEmpty(StandardItemCollect.get(x.getCheckFileId()))) {
                    x.setStatus(YesOrNo._1.getCode());
                }
                if (!CollectionUtils.isEmpty(qasleuthCheckFileCategories) && finalCategoriesIds.contains(x.getCheckFileId())) {
                    x.setStatus(YesOrNo._1.getCode());
                }
            });
            standardDetailBo.setFileVoList(checkFileBos);
        }
        //变更记录
        List<SleuthPlatformStandard> standardList = sleuthPlatformStandards.stream().filter(x -> StandardStateEnum.DRAFT.getCode() != x.getState()).collect(Collectors.toList());
        List<StandardDetailBo.ChangeRecord> changeRecordList = new ArrayList<>();
        for (SleuthPlatformStandard standard : standardList) {
            StandardDetailBo.ChangeRecord changeRecord = new StandardDetailBo.ChangeRecord();
            changeRecord.setCreateTime(standard.getPublishDate());
            changeRecord.setCreateByUserId(standard.getCreateByUserId());
            changeRecordList.add(changeRecord);
        }
        List<Long> userIds = changeRecordList.stream().map(x -> x.getCreateByUserId()).distinct().collect(Collectors.toList());
        List<UserInfoDubboVO> userInfoByIds = userInfoHandler.getUserInfoByIds(userIds);
        Map<Long, String> map = userInfoByIds.stream().collect(Collectors.toMap(x -> x.getUserId(), x -> x.getRealUserName()));
        changeRecordList.forEach(x -> {
            x.setCreateByUserName(map.get(x.getCreateByUserId()));
        });
        standardDetailBo.setChangeRecordList(changeRecordList);
        return standardDetailBo;
    }

    @Override
    public SleuthPlatformStandard versionAdd(String platformStandardUniqueCode) {
        SleuthPlatformStandard maxVersion = sleuthPlatformStandardService.findMaxVersion(platformStandardUniqueCode);
        if (maxVersion == null) {
            throw new ServiceException("状态已发生变化,请退出当前页面");
        }
        if (maxVersion.getState() == StandardStateEnum.DRAFT.getCode()) {
            return maxVersion;
        } else if (maxVersion.getState() == StandardStateEnum.WAIT_VALID.getCode()) {
            throw new ServiceException("此版本不能新增了,请刷新页面");
        }


        //查询文件
        String fileIds = queryValidFile(maxVersion.getCategoryUniqueCode());
        PlatformStandardInfo platformStandardInfo = platformStandardItemService.queryStandardInfo(maxVersion);
        return copyInsert(platformStandardInfo, maxVersion.getStandardName(), fileIds, true);
    }

    /**
     * 查询生效文文件ids
     *
     * @param categoryUniqueCode
     */
    private String queryValidFile(String categoryUniqueCode) {
        CategoryFileSearchCmd categoryFileSearchCmd = new CategoryFileSearchCmd();
        categoryFileSearchCmd.setCategoryUniqueCode(categoryUniqueCode);
        List<CategoryFileBo> categoryFileBos = checkFileService.categoryFileQuery(categoryFileSearchCmd);
        return categoryFileBos.stream().map(it -> it.getCheckFileId() + "").collect(Collectors.joining(","));
    }

    @Override
    @Transactional
    public SleuthPlatformStandard create(String categoryUniqueCode, String standardName, Long copyStandardId) {

        if (sleuthPlatformStandardService.selectLatestOneByNameAndCategory(categoryUniqueCode, standardName) != null) {
            throw new ServiceException("名字已被使用");
        }

        //查询文件
        String fileIds = queryValidFile(categoryUniqueCode);
        if (copyStandardId != null) {
            SleuthPlatformStandard platformStandard = sleuthPlatformStandardService.selectOne(copyStandardId);
            if (platformStandard.getState() == StandardStateEnum.DRAFT.getCode()) {
                throw new ServiceException("草稿状态不能复制,请刷新页面");
            }
            PlatformStandardInfo platformStandardInfo = platformStandardItemService.queryStandardInfo(platformStandard);
            return copyInsert(platformStandardInfo, standardName, fileIds, false);
        }

        SleuthPlatformStandard standardNew = new SleuthPlatformStandard();
        long standardUniqueCode = snowflakeHandler.nextId();
        standardNew.setCheckFileIds(fileIds);
        standardNew.setCategoryUniqueCode(categoryUniqueCode);
        standardNew.setStandardName(standardName);
        standardNew.setScope(StandardScopeEnum.NOT_SETTING.getCode());
        standardNew.setState(StandardStateEnum.DRAFT.getCode());
        standardNew.setLatestFlag(YesOrNo._1.getCode());
        standardNew.setPlatformStandardUniqueCode(standardUniqueCode + "");
        standardNew.setPlatformStandardId(snowflakeHandler.nextId());
        standardNew.setCreateByEnterpriseId(LocalContext.getEid());
        standardNew.setCreateByUserId(LocalContext.getUserId());
        standardNew.setUpdateByEnterpriseId(LocalContext.getEid());
        standardNew.setUpdateByUserId(LocalContext.getUserId());
        standardNew.setDataVersion(1);

        sleuthPlatformStandardService.insert(standardNew);

        return standardNew;

    }

    @Transactional
    public SleuthPlatformStandard copyInsert(PlatformStandardInfo standardInfo, String standardName, String fileIds, boolean versionAdd) {

        SleuthPlatformStandard copyStandard = standardInfo.getSleuthPlatformStandard();
        copyStandard.setStandardName(standardName);
        copyStandard.setLatestFlag(YesOrNo._1.getCode());
        copyStandard.setState(StandardStateEnum.DRAFT.getCode());
        copyStandard.setEffectiveDate(null);
        copyStandard.setPublishDate(null);
        if (!versionAdd) {
            copyStandard.setPlatformStandardUniqueCode(snowflakeHandler.nextId() + "");
            copyStandard.setScope(StandardScopeEnum.NOT_SETTING.getCode());
            //copyStandard.setCheckFileIds(fileIds);
        }
        copyStandard.setPlatformStandardId(snowflakeHandler.nextId());
        copyStandard.setCreateByEnterpriseId(LocalContext.getEid());
        copyStandard.setCreateByUserId(LocalContext.getUserId());
        copyStandard.setUpdateByEnterpriseId(LocalContext.getEid());
        copyStandard.setUpdateByUserId(LocalContext.getUserId());
        if (!versionAdd) {
            copyStandard.setDataVersion(1);
        } else {
            copyStandard.setDataVersion(copyStandard.getDataVersion() + 1);
        }

        sleuthPlatformStandardService.insert(copyStandard);
        Map<Long, List<SleuthPlatformStandardItemSetting>> settingDics = standardInfo.getItemSettings().values().stream().collect(Collectors.groupingBy(it -> it.getPlatformStandardItemId()));

        Map<Long, Long> dic = Maps.newHashMap();
        Collection<SleuthPlatformStandardItem> items = standardInfo.getItemDic().values();
        items.forEach(it -> {
            if (!versionAdd) {
                it.setItemUniqueCode(snowflakeHandler.nextId() + "");
            }
            it.setCreateByEnterpriseId(LocalContext.getEid());
            it.setCreateByUserId(LocalContext.getUserId());
            it.setUpdateByEnterpriseId(LocalContext.getEid());
            it.setUpdateByUserId(LocalContext.getUserId());
            it.setLatestFlag(YesOrNo._0.getCode());
            it.setPlatformStandardId(copyStandard.getPlatformStandardId());
            SleuthPlatformStandardItemSetting sleuthPlatformStandardItemSetting = settingDics.get(it.getPlatformStandardItemId()).get(0);
            it.setPlatformStandardItemId(snowflakeHandler.nextId());
            dic.put(sleuthPlatformStandardItemSetting.getPlatformStandardItemSettingId(), it.getPlatformStandardItemId());
        });

        platformStandardItemService.insertList(Lists.newArrayList(items));

        Collection<SleuthPlatformStandardItemSetting> settings = standardInfo.getItemSettings().values();
        settings.forEach(it -> {
            it.setCreateByEnterpriseId(LocalContext.getEid());
            it.setCreateByUserId(LocalContext.getUserId());
            it.setUpdateByEnterpriseId(LocalContext.getEid());
            it.setUpdateByUserId(LocalContext.getUserId());
            it.setPlatformStandardId(copyStandard.getPlatformStandardId());
            it.setPlatformStandardItemId(dic.get(it.getPlatformStandardItemSettingId()));
            it.setPlatformStandardItemSettingId(snowflakeHandler.nextId());
        });
        standardItemSettingService.insertList(Lists.newArrayList(settings));
        return copyStandard;
    }

    @Override
    public Page<PlatformStandardQueryBo> queryWithPage(PlatformStandardQueryCmd cmd) {
        Page<PlatformStandardQueryBo> queryBos = sleuthPlatformStandardService.queryWithPage(cmd);
        if (!queryBos.isEmpty()) {
            List<String> unionCodes = queryBos.getResult().stream().map(PlatformStandardQueryBo::getCategoryUniqueCode).collect(Collectors.toList());
            //通过类目codes获取类目名称全路径
            List<CategoryBaseBo> categoryBaseBos = goodsDataHandler.selectCategoryByUniqueCodes(unionCodes);
            queryBos.getResult().forEach(k -> {
                k.setCategoryNamePath("--");
                Optional<CategoryBaseBo> optFirst = categoryBaseBos.stream().filter(j -> j.getCategoryUniqueCode().equals(k.getCategoryUniqueCode())).findFirst();
                if (optFirst.isPresent()) {
                    k.setCategoryNamePath(optFirst.get().getCategoryNamePath());
                }
            });
        }
        return queryBos;
    }


    @Override
    public void setScope(StandardScopeCmd scopeCmd) {
        List<SleuthPlatformStandard> platformStandardList = getPlatformStandards(scopeCmd.getPlatformStandardUniqueCode());
        //如果没有已生效的版本  可以修改适用范围
        if (platformStandardList.stream().filter(x -> StandardStateEnum.VALID.getCode() == x.getState()).count() == 0) {
            List<SleuthPlatformStandard> updateList = Lists.newArrayList();
            platformStandardList.forEach(x -> {
                SleuthPlatformStandard platformStandard = new SleuthPlatformStandard();
                platformStandard.setPlatformStandardId(x.getPlatformStandardId());
                platformStandard.setScope(scopeCmd.getScope());
                updateList.add(platformStandard);
            });
            if (org.apache.commons.collections4.CollectionUtils.isNotEmpty(updateList)) {
                sleuthPlatformStandardService.updateList(updateList);
            }
        }
        List<Long> eidList = scopeCmd.getEidList();
        List<SleuthEnterpriseStandard> enterpriseStandardList = Lists.newArrayList();
        //下发标准到企业 先查询已经存在有效的
        Long eidContext = LocalContext.getEid();
        Long userId = LocalContext.getUserId();
        SleuthEnterpriseStandard query = new SleuthEnterpriseStandard();
        query.setDeleteFlag(YesOrNo._0.getCode());
        query.setPlatformStandardUniqueCode(scopeCmd.getPlatformStandardUniqueCode());
        List<SleuthEnterpriseStandard> standardList = enterpriseStandardService.selectList(query);
        List<Long> existEidList = standardList.stream().map(x -> x.getEnterpriseId()).collect(Collectors.toList());
        for (Long eid : eidList) {
            //过滤没修改的
            if (existEidList.contains(eid)) {
                continue;
            }
            SleuthEnterpriseStandard enterpriseStandard = new SleuthEnterpriseStandard();
            enterpriseStandard.setEnterpriseStandardId(snowflakeHandler.nextId());
            enterpriseStandard.setEnterpriseId(eid);
            enterpriseStandard.setPlatformStandardUniqueCode(scopeCmd.getPlatformStandardUniqueCode());
            enterpriseStandard.setCategoryUniqueCode(platformStandardList.get(0).getCategoryUniqueCode());
            enterpriseStandard.setSource(StandardSourceEnum.PLATFORMSHARE.getCode());
            enterpriseStandard.setDeleteFlag(YesOrNo._0.getCode());
            enterpriseStandard.setCreateByEnterpriseId(eidContext);
            enterpriseStandard.setCreateByUserId(userId);
            enterpriseStandard.setUpdateByEnterpriseId(eidContext);
            enterpriseStandard.setUpdateByUserId(userId);
            enterpriseStandardList.add(enterpriseStandard);
        }
        //过滤出需要删除的
        List<Long> deleteIdList = standardList.stream().filter(x -> !eidList.contains(x.getEnterpriseId())).map(x ->
                x.getEnterpriseStandardId()).collect(Collectors.toList());
        //先删除 后插入
        if (!CollectionUtils.isEmpty(deleteIdList)) {
            enterpriseStandardService.deleteLogicById(deleteIdList);
        }
        if (!CollectionUtils.isEmpty(enterpriseStandardList)) {
            enterpriseStandardService.insertList(enterpriseStandardList);
        }
    }

    /**
     * 查询有效的平台标准
     *
     * @param platformStandardUniqueCode
     * @return
     */
    private List<SleuthPlatformStandard> getPlatformStandards(String platformStandardUniqueCode) {
        SleuthPlatformStandard platformStandardParam = new SleuthPlatformStandard();
        platformStandardParam.setDeleteFlag(YesOrNo._0.getCode());
        platformStandardParam.setPlatformStandardUniqueCode(platformStandardUniqueCode);
        List<SleuthPlatformStandard> platformStandardList = sleuthPlatformStandardService.selectList(platformStandardParam);
        if (org.apache.commons.collections4.CollectionUtils.isEmpty(platformStandardList)) {
            throw new ServiceException("不存在的平台标准数据");
        }
        return platformStandardList;
    }

    @Override
    public StandardScopeBo queryScope(String platformStandardUniqueCode) {
        List<SleuthPlatformStandard> platformStandardList = getPlatformStandards(platformStandardUniqueCode);
        StandardScopeBo standardScopeBo = BeanMapperUtils.copyProperties(platformStandardList.get(0), StandardScopeBo.class);
        //如果设置过  查询设置过的企业
        SleuthEnterpriseStandard param = new SleuthEnterpriseStandard();
        param.setPlatformStandardUniqueCode(standardScopeBo.getPlatformStandardUniqueCode());
        param.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthEnterpriseStandard> standardList = enterpriseStandardService.selectList(param);
        List<Long> eidList = standardList.stream().map(x -> x.getEnterpriseId()).collect(Collectors.toList());
        standardScopeBo.setEidList(eidList);
        List<EnterpriseInfoModel> enterpriseInfoModelList = Lists.newArrayList();
        Map<Long, EnterpriseInfoModel> map = new HashMap<>();
        //再查询企业信息回显
        if (!CollectionUtils.isEmpty(eidList)) {
            PagedResultVo<EnterpriseInfoModel> pagedResultVo = customerHandler.queryEnterpriseIdentityInfo(EnterpriseTypeEnum.BUYER,
                    null, null, null, eidList, 1, eidList.size());
            map = pagedResultVo.getRecords().stream().collect(Collectors.toMap(x -> x.getEnterpriseId(), x -> x, (x1, x2) -> x1));
        }
        for (Long eid : eidList) {
            EnterpriseInfoModel enterpriseInfoModel = new EnterpriseInfoModel();
            enterpriseInfoModel.setEnterpriseId(eid);
            if (map.get(eid) != null) {
                enterpriseInfoModel.setEnterpriseName(map.get(eid).getEnterpriseName());
                enterpriseInfoModel.setEnterpriseCode(map.get(eid).getEnterpriseCode());
            }
            enterpriseInfoModelList.add(enterpriseInfoModel);
        }
        standardScopeBo.setEnterpriseInfoModelList(enterpriseInfoModelList);
        return standardScopeBo;
    }

    private void loadUpdateItem(List<SleuthPlatformStandardItem> platformItems, SleuthPlatformStandard platformStandard) {
        List<SleuthPlatformStandardItem> itemList = platformItems.stream().filter(x -> ValueSourceEnum.COPY.getType() == x.getValueSourceType()).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(itemList)) {
            return;
        }
        List<Long> fileIds = itemList.stream().map(x -> x.getCheckFileId()).collect(Collectors.toList());
        ;
        List<Long> fileItemIds = itemList.stream().map(x -> x.getFileStandardItemId()).collect(Collectors.toList());
        List<Long> platItemIds = itemList.stream().map(x -> x.getPlatformStandardItemId()).collect(Collectors.toList());

        Map<Long, QasleuthCheckFile> fileIdMapFile = checkFileService.selectFileLists(fileIds)
                .stream().collect(Collectors.toMap(x -> x.getCheckFileId(), Function.identity(), (k1, k2) -> k1));
        Map<Long, SleuthPlatformStandardItemSetting> platItemSetting = standardItemSettingService.selectPlatformItemSettings(platItemIds)
                .stream().collect(Collectors.toMap(x -> x.getPlatformStandardItemId(), Function.identity(), (k1, k2) -> k1));

        List<SleuthFileStandardItemSetting> fileSettings = fileStandardItemSettingService.selectFileItemSettings(fileItemIds);
        //和平台标准类目不一样的区间属性指标项id
        List<Long> otherCategoryFileItemIds = fileSettings.stream()
                .filter(item -> item.getStandardType() == StandardTypeEnum.RATION.getType() && item.getComputeType() == ComputeTypeEnum.ATTR.getCode() && !Objects.equals(item.getCategoryUniqueCode(), platformStandard.getCategoryUniqueCode()))
                .map(x -> x.getFileStandardItemId()).collect(Collectors.toList());
        Map<Long, SleuthFileStandardItemSetting> itemIdMapSetting = fileSettings
                .stream().filter(x -> !otherCategoryFileItemIds.contains(x.getFileStandardItemId()))
                .collect(Collectors.toMap(x -> x.getFileStandardItemId(), Function.identity(), (k1, k2) -> k1));

        Map<Long, SleuthCheckFileStandardItem> itemIdMapItem = fileStandardItemService.selectByItemIds(fileItemIds).stream()
                .filter(x -> !otherCategoryFileItemIds.contains(x.getFileStandardItemId()))
                .collect(Collectors.toMap(x -> x.getFileStandardItemId(), Function.identity(), (k1, k2) -> k1));


        List<SleuthPlatformStandardItem> updateItems = Lists.newArrayList();
        List<SleuthPlatformStandardItemSetting> updateSetting = Lists.newArrayList();

        itemList.forEach(item -> {
            QasleuthCheckFile checkFile = fileIdMapFile.get(item.getCheckFileId());
            if (Objects.nonNull(checkFile)) {
                item.setFileNo(checkFile.getFileNo());
                item.setFileName(checkFile.getFileName());
            }
            SleuthCheckFileStandardItem fileItem = itemIdMapItem.get(item.getFileStandardItemId());
            if (Objects.nonNull(fileItem)) {
                item.setStandardClassify(fileItem.getStandardClassify());
                item.setTargetObjectType(fileItem.getTargetObjectType());
                item.setCheckContentType(fileItem.getCheckContentType());
                item.setItemName(fileItem.getItemName());
                item.setItemGroup(fileItem.getItemGroup());
            }
            updateItems.add(item);

            SleuthPlatformStandardItemSetting ItemSetting = platItemSetting.get(item.getPlatformStandardItemId());
            SleuthFileStandardItemSetting fileITemSetting = itemIdMapSetting.get(item.getFileStandardItemId());
            if (Objects.nonNull(ItemSetting) && Objects.nonNull(fileITemSetting)) {
                ItemSetting.setStandardType(fileITemSetting.getStandardType());
                ItemSetting.setComputeType(fileITemSetting.getComputeType());
                ItemSetting.setStandardItemDetail(fileITemSetting.getStandardItemDetail());

                updateSetting.add(ItemSetting);
            }
        });

        if (!CollectionUtils.isEmpty(updateItems)) {
            platformStandardItemService.updateList(updateItems);
            standardItemSettingService.updateList(updateSetting);
        }
    }


    @Override
    @Transactional
    public List<String> loadFileItems(StandardFileCmd fileCmd) {
        //标准校验
        SleuthPlatformStandard sleuthPlatformStandard = checkStandard(fileCmd.getPlatformStandardId(), "当前状态已变更，不允许加载文件指标项");
        List<String> expireList = checkFileService.selectStaleDatedList(fileCmd.getCheckFileIds())
                .stream().map(x -> x.getFileNo() + "|" + x.getFileLevelName() + "|" + x.getFileName())
                .collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(expireList)) {
            return expireList;
        }
        //平台标准关联的类目
        String platformCategoryUniqueCode = sleuthPlatformStandard.getCategoryUniqueCode();
        List<SleuthPlatformStandardItem> platformItems = platformStandardItemService.selectByPlatformStandardIds(Lists.newArrayList(fileCmd.getPlatformStandardId()));
        List<Long> fileItemIds = platformItems.stream().map(SleuthPlatformStandardItem::getFileStandardItemId).collect(Collectors.toList());

        //更新覆盖引用类型的指标项
        loadUpdateItem(platformItems, sleuthPlatformStandard);

        //文件指标项
        List<SleuthCheckFileStandardItem> standardItems = fileStandardItemService.selectByFileIds(fileCmd.getCheckFileIds())
                .stream().filter(item -> !fileItemIds.contains(item.getFileStandardItemId())).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(standardItems)) {
            //选中文件中的项都已加载到标准中
            return Lists.newArrayList();
        }
        List<Long> standardItemIds = standardItems.stream().map(x -> x.getFileStandardItemId()).collect(Collectors.toList());
        Map<Long, QasleuthCheckFile> fileIdMapFile = checkFileService.selectFileLists(fileCmd.getCheckFileIds())
                .stream().collect(Collectors.toMap(QasleuthCheckFile::getCheckFileId, Function.identity(), (k1, k2) -> k1));
        //key-->standardItemId,value-->setting
        Map<Long, SleuthFileStandardItemSetting> standardItemIdMapSetting = fileStandardItemSettingService.selectFileItemSettings(standardItemIds).stream()
                .collect(Collectors.toMap(x -> x.getFileStandardItemId(), Function.identity(), (k1, k2) -> k1));

        //设置合格判定规则默认值
        this.setCheckNumRuleDefaultValue(standardItemIdMapSetting);

        //已设置类目的和当前平台标准的类目不同的文件指标项id
        List<Long> otherCategoryUniqueCodeFileItemIds = standardItemIdMapSetting.values().stream().filter(x -> StringUtils.isNoneBlank(x.getCategoryUniqueCode()))
                .filter(x -> !Objects.equals(x.getCategoryUniqueCode(), platformCategoryUniqueCode))
                .map(x -> x.getFileStandardItemId()).collect(Collectors.toList());

        List<SleuthPlatformStandardItemSetting> settingList = Lists.newArrayList();

        List<SleuthPlatformStandardItem> standardItemList = standardItems.stream()
                .filter(x -> !otherCategoryUniqueCodeFileItemIds.contains(x.getFileStandardItemId()))
                .map(item -> {
                    SleuthPlatformStandardItem standardItem = BeanMapperUtils.copyProperties(item, SleuthPlatformStandardItem.class);
                    standardItem.setPlatformStandardItemId(snowflakeHandler.nextId());
                    standardItem.setValueSourceType(ValueSourceEnum.COPY.getType());
                    standardItem.setItemUniqueCode(String.valueOf(snowflakeHandler.nextId()));
                    standardItem.setPlatformStandardId(fileCmd.getPlatformStandardId());
                    standardItem.setCheckFileId(item.getCheckFileId());
                    QasleuthCheckFile checkFile = fileIdMapFile.getOrDefault(item.getCheckFileId(), new QasleuthCheckFile());
                    standardItem.setFileNo(checkFile.getFileNo());
                    standardItem.setFileName(checkFile.getFileName());
                    standardItem.setDeleteFlag(YesOrNo._0.getCode());
                    standardItem.setCreateByUserId(LocalContext.getUserId());
                    standardItem.setUpdateByUserId(LocalContext.getUserId());
                    standardItem.setCreateByEnterpriseId(LocalContext.getEid());
                    standardItem.setUpdateByEnterpriseId(LocalContext.getEid());
                    standardItem.setLatestFlag(YesOrNo._0.getCode());
                    settingList.add(initSetting(standardItem, standardItemIdMapSetting.get(item.getFileStandardItemId())));
                    return standardItem;
                }).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(standardItemList)) {
            platformStandardItemService.insertList(standardItemList);

            standardItemSettingService.insertList(settingList);
        }
        return Lists.newArrayList();
    }

    /**
     * 标准为区间、枚举 设置合格判断规则默认值
     * zhangjiyuan
     * @param standardItemIdMapSetting
     */
    private void setCheckNumRuleDefaultValue (Map<Long, SleuthFileStandardItemSetting> standardItemIdMapSetting){
        //添加默认合格判断规则
        for (Long itemId:standardItemIdMapSetting.keySet()) {
            //标准类型为区间
            if(standardItemIdMapSetting.get(itemId).getStandardType().equals(StandardTypeEnum.RATION.getType())){
                //通用标准
                if(standardItemIdMapSetting.get(itemId).getComputeType().equals(ComputeTypeEnum.STANDARD.getCode())){
                    StandardRationSetting setting = JsonUtil.toBean(standardItemIdMapSetting.get(itemId).getStandardItemDetail(),StandardRationSetting.class);
                    setting.setCheckNumRule(CheckNumRuleEnum.ANY_ITEM.getCode());
                    standardItemIdMapSetting.get(itemId).setStandardItemDetail(JsonUtil.toJson(setting));
                }
                if(standardItemIdMapSetting.get(itemId).getComputeType().equals(ComputeTypeEnum.ATTR.getCode())){
                    AttrSetRationSetting setting = JsonUtil.toBean(standardItemIdMapSetting.get(itemId).getStandardItemDetail(),AttrSetRationSetting.class);
                    setting.setCheckNumRule(CheckNumRuleEnum.ANY_ITEM.getCode());
                    standardItemIdMapSetting.get(itemId).setStandardItemDetail(JsonUtil.toJson(setting));
                }
            }
            //标准类型为枚举
            if(standardItemIdMapSetting.get(itemId).getStandardType().equals(StandardTypeEnum.ENUMS.getType())){
                EnumsSetting enumsSetting = JsonUtil.toBean(standardItemIdMapSetting.get(itemId).getStandardItemDetail(),EnumsSetting.class);
                enumsSetting.setCheckNumRule(EnumCheckNumRuleEnum.ANY_ITEM.getCode());
                standardItemIdMapSetting.get(itemId).setStandardItemDetail(JsonUtil.toJson(enumsSetting));
            }
        }
    }

    private SleuthPlatformStandard checkStandard(Long platformStandardId, String msg) {
        String desc = StringUtils.isBlank(msg) ? "当前状态已变更,不允许编辑" : msg;
        SleuthPlatformStandard sleuthPlatformStandard = sleuthPlatformStandardService.selectOne(platformStandardId);
        if (Objects.isNull(sleuthPlatformStandard) || sleuthPlatformStandard.getDeleteFlag() == YesOrNo._1.getCode()) {
            throw new ServiceException("平台标准不存在", Level.INFO);
        }
        if (sleuthPlatformStandard.getState() != StandardStateEnum.DRAFT.getCode()) {
            throw new ServiceException(desc);
        }
        return sleuthPlatformStandard;
    }

    private SleuthPlatformStandardItemSetting initSetting(SleuthPlatformStandardItem standardItem, SleuthFileStandardItemSetting setting) {
        SleuthPlatformStandardItemSetting itemSetting = new SleuthPlatformStandardItemSetting();
        itemSetting.setPlatformStandardItemSettingId(snowflakeHandler.nextId());
        itemSetting.setPlatformStandardItemId(standardItem.getPlatformStandardItemId());
        itemSetting.setPlatformStandardId(standardItem.getPlatformStandardId());
        itemSetting.setStandardType(setting.getStandardType());
        itemSetting.setComputeType(setting.getComputeType());
        itemSetting.setStandardItemDetail(setting.getStandardItemDetail());
        itemSetting.setDeleteFlag(YesOrNo._0.getCode());
        itemSetting.setCreateByUserId(LocalContext.getUserId());
        itemSetting.setUpdateByUserId(LocalContext.getUserId());
        itemSetting.setCreateByEnterpriseId(LocalContext.getEid());
        itemSetting.setUpdateByEnterpriseId(LocalContext.getEid());
        return itemSetting;
    }


    @Override
    public void removeFileItem(StandardFileCmd fileCmd) {
        //校验标准状态
        checkStandard(fileCmd.getPlatformStandardId(), "当前状态已变更，不允许移除文件指标项");
        fileCmd.getCheckFileIds().forEach(item -> {
            SleuthPlatformStandardItem standardItem = new SleuthPlatformStandardItem();
            standardItem.setPlatformStandardId(fileCmd.getPlatformStandardId());
            standardItem.setCheckFileId(item);
            standardItem.setDeleteFlag(YesOrNo._0.getCode());
            //移除文件中引用的
            standardItem.setValueSourceType(ValueSourceEnum.COPY.getType());
            List<Long> itemIds = platformStandardItemService.selectList(standardItem).stream().map(x -> x.getPlatformStandardItemId()).collect(Collectors.toList());
            //逻辑删除平台标准项配置
            standardItemSettingService.deleteBatchByItemIds(itemIds);
            //逻辑删除平台标准项
            platformStandardItemService.updateDeleteBatchByItemIds(itemIds);
        });

    }

    @Override
    public List<String> removePlatformItem(Long itemId) {
        SleuthPlatformStandardItem standardItem1 = platformStandardItemService.selectById(itemId);
        if (Objects.isNull(standardItem1)) {
            throw new ServiceException("指标项不存在");
        }
        //校验标准
        SleuthPlatformStandard platformStandard = checkStandard(standardItem1.getPlatformStandardId(), "当前状态已变更，不允许移除指标项");
        //增加校验是否被方案引用
        List<String> checkResult = checkItem(Collections.singletonList(standardItem1.getItemUniqueCode()), platformStandard.getPlatformStandardUniqueCode());
        if (org.apache.commons.collections4.CollectionUtils.isNotEmpty(checkResult)) {
            return checkResult;
        }
        SleuthPlatformStandardItem standardItem = new SleuthPlatformStandardItem();
        standardItem.setPlatformStandardItemId(itemId);
        standardItem.setDeleteFlag(YesOrNo._1.getCode());
        platformStandardItemService.update(standardItem);
        List<SleuthPlatformStandardItemSetting> list = standardItemSettingService.selectPlatformItemSettings(Lists.newArrayList(itemId))
                .stream().map(x -> {
                    SleuthPlatformStandardItemSetting setting = new SleuthPlatformStandardItemSetting();
                    setting.setPlatformStandardItemSettingId(x.getPlatformStandardItemSettingId());
                    setting.setDeleteFlag(YesOrNo._1.getCode());
                    return setting;
                }).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(list)) {
            standardItemSettingService.updateList(list);
        }
        return checkResult;
    }

    /**
     * 校验指标项是否被方案引用
     *
     * @param itemUniqueCodeList
     * @param platformStandardUniqueCode
     * @return
     */
    private List<String> checkItem(List<String> itemUniqueCodeList, String platformStandardUniqueCode) {
        List<QuoteStandardItem> planRealStandardItems = planNodeSettingService.getStandardItemUniqueCodeList(platformStandardUniqueCode);
        if (org.apache.commons.collections4.CollectionUtils.isNotEmpty(planRealStandardItems)) {
            List<String> list = planRealStandardItems.stream().map(x -> x.getItemUniqueCodeList() + "-" + x.getPlanId()).collect(Collectors.toList());
            List<Long> planIdList = new ArrayList<>();
            for (String s : list) {
                for (String s1 : itemUniqueCodeList) {
                    if (s.contains(s1)) {
                        planIdList.add(Long.valueOf(s.split("-")[1]));
                    }
                }
            }
            //取出方案id
            if (!CollectionUtils.isEmpty(planIdList)) {
                List<SleuthCheckPlan> checkPlanList = checkPlanService.selectList(planIdList);
                return checkPlanList.stream().filter(x -> PlanStateEnum.INVALID.getCode() != x.getState() && YesOrNo._0.getCode().equals(x.getDeleteFlag()))
                        .map(x -> x.getPlanName()).distinct().collect(Collectors.toList());
            }
        }
        return null;
    }

    @Override
    @Transactional
    public Boolean removeFile(FileRemoveCmd fileRemoveCmd) {
        logger.info("removeFileParam", JSON.toJSONString(fileRemoveCmd));
        SleuthPlatformStandardItem param = new SleuthPlatformStandardItem();
        param.setPlatformStandardId(fileRemoveCmd.getPlatformStandardId());
        param.setCheckFileId(fileRemoveCmd.getCheckFileId());
        param.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthPlatformStandardItem> sleuthPlatformStandardItems = platformStandardItemService.selectList(param);
        if (!CollectionUtils.isEmpty(sleuthPlatformStandardItems)) {
            throw new ServiceException("此文件已被引用，不能删除");
        }

        SleuthPlatformStandard sleuthPlatformStandard = sleuthPlatformStandardService.selectById(fileRemoveCmd.getPlatformStandardId());
        if (sleuthPlatformStandard.getState() != StandardStateEnum.DRAFT.getCode()) {
            throw new ServiceException("该标准非草稿状态，不能删除文件");
        }
        //增加校验是否被方案引用
        if (org.apache.commons.collections4.CollectionUtils.isNotEmpty(sleuthPlatformStandardItems)) {
            List<String> itemUniqueCodeList = sleuthPlatformStandardItems.stream().map(x -> x.getItemUniqueCode()).collect(Collectors.toList());
            List<String> checkResult = checkItem(itemUniqueCodeList, sleuthPlatformStandard.getPlatformStandardUniqueCode());
            if (org.apache.commons.collections4.CollectionUtils.isNotEmpty(checkResult)) {
                throw new ServiceException("标准已被" + checkResult.stream().collect(Collectors.joining(","))
                        + "引用，因此无法直接删除，请先进入质控方案详情删除指定指标项，再次操作。");
            }
        }
        List<Long> fileIdList = Arrays.stream(StringUtil.stringArray2LongArray(sleuthPlatformStandard.getCheckFileIds().split(","))).collect(Collectors.toList());
        boolean result = fileIdList.removeIf(x -> x.equals(fileRemoveCmd.getCheckFileId()));
        if (result) {
            sleuthPlatformStandard.setCheckFileIds(fileIdList.stream().map(String::valueOf).collect(Collectors.joining(",")));
            sleuthPlatformStandardService.update(sleuthPlatformStandard);
        }
        return result;
    }


    @Override
    public void saveOrUpdate(PlatformItemCmd itemCmd) {
        ItemHandleAbstractService.getService(PlatformStandardItemHandle.class).execute(itemCmd);
    }


    @Override
    public PagedResultVo<PlatformStandardItemBo> platformStandardItemService(StandardItemQueryCmd standardItemQueryCmd) {
        //查询最新版本标准
        SleuthPlatformStandard sleuthPlatformStandard = new SleuthPlatformStandard();
        /********当不用标准ID进行查询时，进行以下操作判断前端是否传标准ID***********/
        if (null == standardItemQueryCmd.getPlatformStandardId()) {
            if (null == standardItemQueryCmd.getDateVersion()) {
                sleuthPlatformStandard = sleuthPlatformStandardService.findMaxVersion(standardItemQueryCmd.getPlatformStandardUniqueCode());
            } else {
                SleuthPlatformStandard standard = new SleuthPlatformStandard();
                standard.setDeleteFlag(YesOrNo._0.getCode());
                standard.setDataVersion(standardItemQueryCmd.getDateVersion());
                standard.setPlatformStandardUniqueCode(standardItemQueryCmd.getPlatformStandardUniqueCode());
                sleuthPlatformStandard = sleuthPlatformStandardService.selectOne(standard);
            }
            if (null == sleuthPlatformStandard) {
                return new PagedResultVo<PlatformStandardItemBo>();
            }
        } else {
            sleuthPlatformStandard = sleuthPlatformStandardService.selectOne(standardItemQueryCmd.getPlatformStandardId());
        }
        //查询该标准下类目信息，设置类目名称
        CategoryBaseBo categoryBaseBo = goodsDataHandler.selectCategoryByUniqueCode(sleuthPlatformStandard.getCategoryUniqueCode());
        //平台标准项参数转换
        PlatformStandardItemCmd platformStandardItemCmd = new PlatformStandardItemCmd();
        SleuthPlatformStandardItem sleuthPlatformStandardItem = BeanMapperUtils.copyProperties(standardItemQueryCmd, SleuthPlatformStandardItem.class);
        sleuthPlatformStandardItem.setPlatformStandardId(sleuthPlatformStandard.getPlatformStandardId());
        sleuthPlatformStandardItem.setDeleteFlag(YesOrNo._0.getCode());
        platformStandardItemCmd.setSleuthPlatformStandardItem(sleuthPlatformStandardItem);
        platformStandardItemCmd.setPageNum(standardItemQueryCmd.getPageNum());
        platformStandardItemCmd.setPageSize(standardItemQueryCmd.getPageSize());

        //查询 平台质量标准项列表
        Page<SleuthPlatformStandardItem> platformStandardItems = platformStandardItemService.queryListByCondition(platformStandardItemCmd);
        for (SleuthPlatformStandardItem item : platformStandardItems) {
            if (item.getCheckFileId() == 0) {
                item.setCheckFileId(null);
                item.setFileStandardItemId(null);
            }
        }
        //判空
        if (CollectionUtils.isEmpty(platformStandardItems)) {
            return new PagedResultVo<PlatformStandardItemBo>();
        }
        //将 平台质量标准项信息列表 封装到 PlatformStandardItemBo
        List<PlatformStandardItemBo> platformStandardItemBos = BeanMapperUtils.copyProperties(platformStandardItems, PlatformStandardItemBo.class);
        //获取 平台质量标准项 ID列表
        List<Long> standardItemIds = platformStandardItems.stream().map(SleuthPlatformStandardItem::getPlatformStandardItemId).collect(Collectors.toList());
        //获取 平台质量标准项配置 列表
        List<SleuthPlatformStandardItemSetting> standardItemSettings = standardItemSettingService.selectPlatformItemSettings(standardItemIds);

        //以 平台标准项配置主键ID 为key的 平台标准项配置Map
        Map<Long, SleuthPlatformStandardItemSetting> settingMap = standardItemSettings.stream().collect(Collectors.toMap(SleuthPlatformStandardItemSetting::getPlatformStandardItemId, Function.identity()));
        //设置标准信息
        for (PlatformStandardItemBo item : platformStandardItemBos) {
            SleuthPlatformStandardItemSetting setting = settingMap.get(item.getPlatformStandardItemId());
            if (!ObjectUtils.isEmpty(setting)) {
                PlatformStandardSettingBo standardSettingBo = new PlatformStandardSettingBo();
                standardSettingBo.setCategoryNamePath(categoryBaseBo.getCategoryNamePath());
                standardSettingBo.setCategoryUniqueCode(categoryBaseBo.getCategoryUniqueCode());
                standardSettingBo.setPlatformStandardItemSettingId(setting.getPlatformStandardItemSettingId());
                standardSettingBo.setPlatformStandardItemId(setting.getPlatformStandardItemId());
                standardSettingBo.setStandardType(setting.getStandardType());
                standardSettingBo.setComputeType(setting.getComputeType());
                //标准项为定量时
                if (standardSettingBo.getStandardType().equals(StandardTypeEnum.RATION.getType())) {
                    //值域类型为'通用标准'时
                    if (standardSettingBo.getComputeType().equals(ComputeTypeEnum.STANDARD.getCode())) {
                        StandardRationSetting standardRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), StandardRationSetting.class);
                        standardSettingBo.setStandardRationSetting(standardRationSetting);
                    }
                    //值域类型为'属性'时
                    if (standardSettingBo.getComputeType().equals(ComputeTypeEnum.ATTR.getCode())) {
                        //设置类目路径名称
                        AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), AttrSetRationSetting.class);
                        standardSettingBo.setAttrSetRationSetting(attrSetRationSetting);
                    }
                }
                //标准值为定性时
                if (standardSettingBo.getStandardType().equals(StandardTypeEnum.PROPERTY.getType())) {
                    QualitativeSetting qualitativeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), QualitativeSetting.class);
                    standardSettingBo.setQualitativeSetting(qualitativeSetting);
                }
                //标准值为枚举时
                if (standardSettingBo.getStandardType().equals(StandardTypeEnum.ENUMS.getType())) {
                    EnumsSetting enumsSetting = JsonUtil.toBean(setting.getStandardItemDetail(), EnumsSetting.class);
                    standardSettingBo.setEnumsSetting(enumsSetting);
                }
                //标准值为判断时
                if (standardSettingBo.getStandardType().equals(StandardTypeEnum.YES_NO.getType())) {
                    JudgeSetting judgeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), JudgeSetting.class);
                    standardSettingBo.setJudgeSetting(judgeSetting);
                }
                item.setStandardSetting(standardSettingBo);
            }
        }
        PagedResultVo<PlatformStandardItemBo> pagedResultVo = new PagedResultVo<>(platformStandardItems, platformStandardItemBos);
        return pagedResultVo;
    }

    @Override
    public StandardItemDetailBo standardItemDetailQuery(Long itemId) {
        //查询标准项相关信息
        SleuthPlatformStandardItem sleuthPlatformStandardItem = platformStandardItemService.selectById(itemId);
        StandardItemDetailBo standardItemDetailBo = BeanMapperUtils.copyProperties(sleuthPlatformStandardItem, StandardItemDetailBo.class);

        //查询标准项配置相关信息
        SleuthPlatformStandardItemSetting itemSetting = new SleuthPlatformStandardItemSetting();
        itemSetting.setPlatformStandardItemId(itemId);
        itemSetting.setDeleteFlag(YesOrNo._0.getCode());
        SleuthPlatformStandardItemSetting setting = standardItemSettingService.selectOne(itemSetting);
        standardItemDetailBo.setPlatformStandardItemSettingId(setting.getPlatformStandardItemSettingId());
        standardItemDetailBo.setStandardType(setting.getStandardType());
        standardItemDetailBo.setStandardTypeName(StandardTypeEnum.getByType(setting.getStandardType()));
        standardItemDetailBo.setComputeType(setting.getComputeType());

        //查询标准获取相关类目信息
        SleuthPlatformStandard sleuthPlatformStandard = sleuthPlatformStandardService.selectById(sleuthPlatformStandardItem.getPlatformStandardId());
        standardItemDetailBo.setCategoryUniqueCode(sleuthPlatformStandard.getCategoryUniqueCode());
        CategoryBaseBo categoryBaseBo = goodsDataHandler.selectCategoryByUniqueCode(sleuthPlatformStandard.getCategoryUniqueCode());
        if (Objects.nonNull(categoryBaseBo)) {
            standardItemDetailBo.setCategoryNamePath(categoryBaseBo.getCategoryNamePath());
        }

        if (setting.getStandardType() == StandardTypeEnum.RATION.getType()) {
            if (setting.getComputeType() == ComputeTypeEnum.STANDARD.getCode()) {
                StandardRationSetting standardRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), StandardRationSetting.class);
                standardItemDetailBo.setStandardRationSetting(standardRationSetting);
            }
            if (setting.getComputeType() == ComputeTypeEnum.ATTR.getCode()) {
                AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), AttrSetRationSetting.class);
                standardItemDetailBo.setAttrSetRationSetting(attrSetRationSetting);
            }
        }
        if (setting.getStandardType() == StandardTypeEnum.PROPERTY.getType()) {
            QualitativeSetting qualitativeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), QualitativeSetting.class);
            standardItemDetailBo.setQualitativeSetting(qualitativeSetting);
        }
        if (setting.getStandardType() == StandardTypeEnum.YES_NO.getType()) {
            JudgeSetting judgeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), JudgeSetting.class);
            standardItemDetailBo.setJudgeSetting(judgeSetting);
        }
        if (setting.getStandardType() == StandardTypeEnum.ENUMS.getType()) {
            EnumsSetting enumsSetting = JsonUtil.toBean(setting.getStandardItemDetail(), EnumsSetting.class);
            standardItemDetailBo.setEnumsSetting(enumsSetting);
        }

        return standardItemDetailBo;
    }

    @Override
    @Transactional
    public Boolean StandardFileAdd(StandardFileCmd standardFileCmd) {
        logger.info("StandardFileAdd", JSON.toJSONString(standardFileCmd));
        SleuthPlatformStandard sleuthPlatformStandard = sleuthPlatformStandardService.selectById(standardFileCmd.getPlatformStandardId());
        if (sleuthPlatformStandard.getState() != StandardStateEnum.DRAFT.getCode()) {
            throw new ServiceException("该标准非草稿状态，不能添加文件");
        }
        if (StringUtils.isEmpty(sleuthPlatformStandard.getCheckFileIds())) {
            sleuthPlatformStandard.setCheckFileIds(standardFileCmd.getCheckFileIds().stream().map(String::valueOf).collect(Collectors.joining(",")));
            return sleuthPlatformStandardService.update(sleuthPlatformStandard) > 0;
        }
        List<Long> checkFileIds = standardFileCmd.getCheckFileIds();
        List<Long> fileIdList = Arrays.stream(StringUtil.stringArray2LongArray(sleuthPlatformStandard.getCheckFileIds().split(","))).collect(Collectors.toList());
        checkFileIds.forEach(newId -> {
            if (!fileIdList.contains(newId)) {
                fileIdList.add(newId);
            }
        });
        sleuthPlatformStandard.setCheckFileIds(fileIdList.stream().map(String::valueOf).collect(Collectors.joining(",")));
        return sleuthPlatformStandardService.update(sleuthPlatformStandard) > 0;
    }

    @Override
    public List<CategoryFileSearchBo> standardFileQuery(Long platformStandardId) {
        List<CategoryFileSearchBo> categoryFileSearchBos = new ArrayList<>();
        SleuthPlatformStandard sleuthPlatformStandard = sleuthPlatformStandardService.selectById(platformStandardId);
        if (StringUtils.isEmpty(sleuthPlatformStandard.getCheckFileIds())) {
            return categoryFileSearchBos;
        }
        List<QasleuthCheckFile> qasleuthCheckFilesList = new ArrayList<>();
        List<Long> fileIdList = Arrays.stream(StringUtil.stringArray2LongArray(sleuthPlatformStandard.getCheckFileIds().split(","))).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(fileIdList)) {
            return categoryFileSearchBos;
        }
        qasleuthCheckFilesList = checkFileService.selectValidList(fileIdList);
        if (CollectionUtils.isEmpty(qasleuthCheckFilesList)) {
            return categoryFileSearchBos;
        }
        //已过期
        List<QasleuthCheckFile> qasleuthCheckFiles = checkFileService.selectStaleDatedList(fileIdList);
        if (!CollectionUtils.isEmpty(qasleuthCheckFiles)) {
            qasleuthCheckFilesList.addAll(qasleuthCheckFiles);
        }
        categoryFileSearchBos = BeanMapperUtils.copyProperties(qasleuthCheckFilesList, CategoryFileSearchBo.class);
        categoryFileSearchBos.stream().forEach(x -> {
            String format = DateUtil.format(new Date(), DateUtils.FMT_DEFAULT_DATA);
            if (x.getInvalidDate() != null && x.getInvalidDate().getTime() < DateUtil.parseToDate(format).getTime()) {
                x.setStatus(YesOrNo._0.getCode());
            } else {
                x.setStatus(YesOrNo._1.getCode());
            }
        });

        return categoryFileSearchBos;
    }

    @Override
    public List<String> fileItemGroupQuery(Long platformStandardId) {
        List<String> strings = sleuthPlatformStandardService.fileItemGroupQuery(Lists.newArrayList(platformStandardId));
        return strings;
    }


    @Override
    public PlatformStandardSettingBo queryStandardItemInfo(ItemInfoCmd itemInfoCmd) {
        //兼容实例查看标准值
        if (itemInfoCmd.getProjectId() != null && itemInfoCmd.getProjectNodeSettingId() != null) {
            SleuthCheckProject sleuthCheckProject = sleuthProjectService.selectById(itemInfoCmd.getProjectId());
            if (sleuthCheckProject.getState() != ProjectStateEnum.PRE_VALID.getCode()) {
                return getProjectItemInfo(itemInfoCmd);
            }
        }
        //查询标准项获取标准ID
        SleuthPlatformStandardItem param = new SleuthPlatformStandardItem();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setLatestFlag(YesOrNo._1.getCode());
        param.setItemUniqueCode(itemInfoCmd.getItemUniqueCode());
        SleuthPlatformStandardItem sleuthPlatformStandardItem = platformStandardItemService.selectOne(param);
        if (Objects.isNull(sleuthPlatformStandardItem)) {
            return null;
        }
        //查询标准值配置信息
        SleuthPlatformStandardItemSetting sleuthPlatformStandardItemSetting = new SleuthPlatformStandardItemSetting();
        sleuthPlatformStandardItemSetting.setPlatformStandardItemId(sleuthPlatformStandardItem.getPlatformStandardItemId());
        sleuthPlatformStandardItemSetting.setDeleteFlag(YesOrNo._0.getCode());
        SleuthPlatformStandardItemSetting itemSetting = standardItemSettingService.selectOne(sleuthPlatformStandardItemSetting);

        //返回参数赋值
        PlatformStandardSettingBo standardSettingBo = BeanMapperUtils.copyProperties(itemSetting, PlatformStandardSettingBo.class);
        standardSettingBo.setPlatformStandardItemId(sleuthPlatformStandardItem.getPlatformStandardItemId());
        //设置标准信息
        if (standardSettingBo.getStandardType().equals(StandardTypeEnum.RATION.getType())) {
            //值域类型为'通用标准'时
            if (standardSettingBo.getComputeType().equals(ComputeTypeEnum.STANDARD.getCode())) {
                StandardRationSetting standardRationSetting = JsonUtil.toBean(itemSetting.getStandardItemDetail(), StandardRationSetting.class);
                standardSettingBo.setStandardRationSetting(standardRationSetting);
            }
            //值域类型为'属性'时
            if (standardSettingBo.getComputeType().equals(ComputeTypeEnum.ATTR.getCode())) {
                //设置类目路径名称
                AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(itemSetting.getStandardItemDetail(), AttrSetRationSetting.class);
                standardSettingBo.setAttrSetRationSetting(attrSetRationSetting);
            }
        }
        //标准值为定性时
        if (standardSettingBo.getStandardType().equals(StandardTypeEnum.PROPERTY.getType())) {
            QualitativeSetting qualitativeSetting = JsonUtil.toBean(itemSetting.getStandardItemDetail(), QualitativeSetting.class);
            standardSettingBo.setQualitativeSetting(qualitativeSetting);
        }
        //标准值为枚举时
        if (standardSettingBo.getStandardType().equals(StandardTypeEnum.ENUMS.getType())) {
            EnumsSetting enumsSetting = JsonUtil.toBean(itemSetting.getStandardItemDetail(), EnumsSetting.class);
            standardSettingBo.setEnumsSetting(enumsSetting);
        }
        //标准值为判断时
        if (standardSettingBo.getStandardType().equals(StandardTypeEnum.YES_NO.getType())) {
            JudgeSetting judgeSetting = JsonUtil.toBean(itemSetting.getStandardItemDetail(), JudgeSetting.class);
            standardSettingBo.setJudgeSetting(judgeSetting);
        }

        return standardSettingBo;
    }

    private PlatformStandardSettingBo getProjectItemInfo(ItemInfoCmd itemInfoCmd) {
        SleuthCheckProjectItemRule param = new SleuthCheckProjectItemRule();
        //param.setDeleteFlag(YesOrNo._0.getCode());
        param.setProjectId(itemInfoCmd.getProjectId());
        param.setProjectNodeSettingId(itemInfoCmd.getProjectNodeSettingId());
        List<SleuthCheckProjectItemRule> sleuthCheckProjectItemRules = itemRuleService.selectList(param);
        if (CollectionUtils.isEmpty(sleuthCheckProjectItemRules)) {
            return null;
        }
        //获取rule配置的所有数据
        List<ProjectItemRuleConfig> standardItemSettings = new ArrayList<>();
        sleuthCheckProjectItemRules.stream().forEach(x -> {
            ProjectItemRuleConfig projectItemRuleConfig = JsonUtil.toBean(x.getRuleConfig(), ProjectItemRuleConfig.class);
            standardItemSettings.add(projectItemRuleConfig);
        });
        PlatformStandardSettingBo standardSettingBo = new PlatformStandardSettingBo();
        standardItemSettings.stream().forEach(item -> {
            if (!item.getRuleConditionCode().equals(PlanNodeItemRuleConditionEnum.SCvsJH.name()) && item.getStandardItemUniqueCode().equals(itemInfoCmd.getItemUniqueCode())) {
                //设置标准信息
                standardSettingBo.setPlatformStandardItemId(item.getStandardItemId());
                standardSettingBo.setStandardType(item.getStandardItemSetting().getStandardType());
                standardSettingBo.setComputeType(item.getStandardItemSetting().getComputeType());
                if (item.getStandardItemSetting().getStandardType().equals(StandardTypeEnum.RATION.getType())) {
                    //值域类型为'通用标准'时
                    if (item.getStandardItemSetting().getComputeType().equals(ComputeTypeEnum.STANDARD.getCode())) {
                        StandardRationSetting standardRationSetting = JsonUtil.toBean(item.getStandardItemSetting().getStandardItemDetail(), StandardRationSetting.class);
                        standardSettingBo.setStandardRationSetting(standardRationSetting);
                    }
                    //值域类型为'属性'时
                    if (item.getStandardItemSetting().getComputeType().equals(ComputeTypeEnum.ATTR.getCode())) {
                        //设置类目路径名称
                        AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(item.getStandardItemSetting().getStandardItemDetail(), AttrSetRationSetting.class);
                        standardSettingBo.setAttrSetRationSetting(attrSetRationSetting);
                    }
                }
                //标准值为定性时
                if (item.getStandardItemSetting().getStandardType().equals(StandardTypeEnum.PROPERTY.getType())) {
                    QualitativeSetting qualitativeSetting = JsonUtil.toBean(item.getStandardItemSetting().getStandardItemDetail(), QualitativeSetting.class);
                    standardSettingBo.setQualitativeSetting(qualitativeSetting);
                }
                //标准值为枚举时
                if (item.getStandardItemSetting().getStandardType().equals(StandardTypeEnum.ENUMS.getType())) {
                    EnumsSetting enumsSetting = JsonUtil.toBean(item.getStandardItemSetting().getStandardItemDetail(), EnumsSetting.class);
                    standardSettingBo.setEnumsSetting(enumsSetting);
                }
                //标准值为判断时
                if (item.getStandardItemSetting().getStandardType().equals(StandardTypeEnum.YES_NO.getType())) {
                    JudgeSetting judgeSetting = JsonUtil.toBean(item.getStandardItemSetting().getStandardItemDetail(), JudgeSetting.class);
                    standardSettingBo.setJudgeSetting(judgeSetting);
                }
            }
        });

        return standardSettingBo;
    }

}
