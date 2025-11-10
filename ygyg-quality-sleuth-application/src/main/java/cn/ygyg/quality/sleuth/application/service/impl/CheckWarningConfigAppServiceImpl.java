package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.application.model.UserInfoModel;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.CheckWarningConfigBo;
import cn.ygyg.quality.sleuth.application.model.bo.PlanCheckItemModel;
import cn.ygyg.quality.sleuth.application.model.bo.WarningConfigDetailBo;
import cn.ygyg.quality.sleuth.application.model.cmd.WarningConfigCmd;
import cn.ygyg.quality.sleuth.application.service.api.CheckWarningConfigAppService;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeLevelEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlan;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlanNodeSetting;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckWarningConfig;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.WarningListCmd;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckPlanNodeSettingService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckPlanService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckWarningConfigService;
import com.alibaba.fastjson.JSON;
import com.github.pagehelper.Page;
import com.google.common.collect.Lists;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/30 10:12
 * @menu
 */
@Service
public class CheckWarningConfigAppServiceImpl implements CheckWarningConfigAppService {

    @Autowired
    SleuthCheckPlanNodeSettingService checkPlanNodeSettingService;

    @Autowired
    SleuthCheckPlanService checkPlanService;

    @Autowired
    SleuthCheckWarningConfigService checkWarningConfigService;

    @Autowired
    SnowflakeHandler snowflakeHandler;

    @Override
    public List<PlanCheckItemModel> getNotSettingCheckItem(String planUniqueCode) {
        List<PlanCheckItemModel> planCheckItemModels = Lists.newArrayList();
        //根据code查询最新的方案
        SleuthCheckPlan sleuthCheckPlan = checkPlanService.queryByPlanUniqueCode(planUniqueCode);
        if (sleuthCheckPlan == null) {
            throw new ServiceException("没有查询到对应方案信息", Level.INFO);
        }
        //查询方案下的指控项
        List<SleuthCheckPlanNodeSetting> planNodeSettings = checkPlanNodeSettingService.queryPlanNodeByLevel(sleuthCheckPlan.getPlanId(), PlanNodeLevelEnum.LEVEL_2);
        List<PlanCheckItemModel.CheckItemInfo> itemInfoList = BeanMapperUtils.copyProperties(planNodeSettings, PlanCheckItemModel.CheckItemInfo.class);
        //查询设置过的并设置标识
        List<String> itemNameList = querySettingItem(planUniqueCode, null);
        itemInfoList.forEach(x -> {
            x.setPlanUniqueCode(planUniqueCode);
            if (itemNameList.contains(x.getPlanNodeName())) {
                x.setDisable(false);
            }
        });
        //封装返回
        Map<Integer, List<PlanCheckItemModel.CheckItemInfo>> map = itemInfoList.stream().collect(Collectors.groupingBy(x -> x.getNodeScope()));
        for (Integer key : map.keySet()) {
            PlanCheckItemModel planCheckItemModel = new PlanCheckItemModel();
            planCheckItemModel.setNodeScope(key);
            planCheckItemModel.setCheckItemInfoList(map.get(key));
            planCheckItemModels.add(planCheckItemModel);
        }
        return planCheckItemModels;
    }

    /**
     * 查询设置过告警规则的质控项
     *
     * @param planUniqueCode
     * @return
     */
    private List<String> querySettingItem(String planUniqueCode, Long warningConfigId) {
        List<SleuthCheckWarningConfig> checkWarningConfigList = checkWarningConfigService.queryByPlanUniqueCodeOrId(planUniqueCode, null);
        //如果是编辑 刨除自己本身这条校验
        if (warningConfigId != null) {
            checkWarningConfigList = checkWarningConfigList.stream().filter(x -> !warningConfigId.equals(x.getWarningConfigId())).collect(Collectors.toList());
        }
        String itemNames = checkWarningConfigList.stream().map(x -> x.getWarningItemNames()).collect(Collectors.joining(","));
        List<String> itemNameList = Arrays.asList(itemNames.split(","));
        return itemNameList;
    }

    @Override
    public WarningConfigDetailBo getWarnInfo(Long warningConfigId) {
        SleuthCheckWarningConfig warningConfig = checkWarningConfigService.selectById(warningConfigId);
        if (warningConfig == null) {
            throw new ServiceException("没有查询到对应告警规则信息", Level.INFO);
        }
        WarningConfigDetailBo configDetailBo = BeanMapperUtils.copyProperties(warningConfig, WarningConfigDetailBo.class);
        configDetailBo.setUserInfoModel(JsonUtil.toList(warningConfig.getWarningObjects(), UserInfoModel.class));
        return configDetailBo;
    }

    @Override
    public Long saveWarnInfo(WarningConfigCmd cmd) {
        //查询方案
        SleuthCheckPlan checkPlan = checkPlanService.queryByPlanUniqueCode(cmd.getPlanUniqueCode());
        if (checkPlan == null) {
            throw new ServiceException("没有查询到对应生效方案信息", Level.INFO);
        }
        //比较保存的质控项是否被试用
        List<String> saveItem = Arrays.asList(cmd.getWarningItemNames().split(","));
        Long eid = LocalContext.getEid();
        Long userId = LocalContext.getUserId();
        SleuthCheckWarningConfig warningConfig = BeanMapperUtils.copyProperties(cmd, SleuthCheckWarningConfig.class);
        warningConfig.setWarningObjects(JSON.toJSONString(cmd.getUserInfoModel()));
        if (warningConfig.getWarningConfigId() == null) {
            List<String> itemNameList = querySettingItem(cmd.getPlanUniqueCode(), null);
            if (saveItem.stream().filter(x -> itemNameList.contains(x)).count() > 0) {
                String itemName = saveItem.stream().filter(x -> itemNameList.contains(x)).findFirst().get();
                throw new ServiceException("该质控项" + itemName + "已设置过告警规则", Level.INFO);
            }
            warningConfig.setWarningConfigId(snowflakeHandler.nextId());
            warningConfig.setPlanId(checkPlan.getPlanId());
            warningConfig.setCategoryUniqueCode(checkPlan.getCategoryUniqueCode());
            warningConfig.setDeleteFlag(YesOrNo._0.getCode());
            warningConfig.setCreateByUserId(userId);
            warningConfig.setUpdateByUserId(userId);
            warningConfig.setCreateByEnterpriseId(eid);
            warningConfig.setUpdateByEnterpriseId(eid);
            return checkWarningConfigService.insert(warningConfig);
        } else {
            List<String> itemNameList = querySettingItem(cmd.getPlanUniqueCode(), warningConfig.getWarningConfigId());
            if (saveItem.stream().filter(x -> itemNameList.contains(x)).count() > 0) {
                String itemName = saveItem.stream().filter(x -> itemNameList.contains(x)).findFirst().get();
                throw new ServiceException("该质控项" + itemName + "已设置过告警规则", Level.INFO);
            }
            warningConfig.setUpdateByUserId(userId);
            warningConfig.setUpdateByEnterpriseId(eid);
            return Long.valueOf(checkWarningConfigService.update(warningConfig));
        }
    }

    @Override
    public PagedResultVo<CheckWarningConfigBo> selectWarningList(WarningListCmd warningListCmd) {
        Page<SleuthCheckWarningConfig> checkWarningConfigs = checkWarningConfigService.selectWarningConfigList(warningListCmd);
        List<CheckWarningConfigBo> boList = BeanMapperUtils.copyProperties(checkWarningConfigs.getResult(), CheckWarningConfigBo.class);
        PagedResultVo pagedResultVo = new PagedResultVo(checkWarningConfigs, boList);
        return pagedResultVo;
    }

    @Override
    public Boolean deleteWarning(Long warningConfigId) {
        if (!(checkWarningConfigService.deleteLogicById(warningConfigId) > 0)) {
            throw new ServiceException("删除失败");
        }
        return true;
    }
}
