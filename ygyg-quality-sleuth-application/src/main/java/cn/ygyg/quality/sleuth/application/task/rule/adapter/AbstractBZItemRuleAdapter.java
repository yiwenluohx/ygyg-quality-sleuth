package cn.ygyg.quality.sleuth.application.task.rule.adapter;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.common.enums.config.ComputeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeEnum;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItemSetting;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlatformStandardItemBo;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ProjectItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.StandardItemSetting;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardItemService;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 下午8:11
 * @menu
 */
public abstract class AbstractBZItemRuleAdapter extends AbstractItemRuleAdapter {

    @Autowired
    private SleuthPlatformStandardItemService standardItemService;

    /**
     * 执行条件
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    abstract boolean condition(String code);

    /**
     * 具体构建方法
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    @Override
    public ProjectItemRuleConfig build(ItemRuleConfig itemRuleConfig, boolean isStandItemId) {

        PlatformStandardItemBo itemBo = null;
        /**
         * 标准信息
         */
        if (isStandItemId) {
            itemBo = standardItemService.queryStandardInfo(itemRuleConfig.getStandardItemId());
        } else {
            itemBo = standardItemService.queryStandardInfo(itemRuleConfig.getStandardItemUniqueCode());
        }
        SleuthPlatformStandardItemSetting setting = itemBo.getStandardItemSetting();
        if (setting == null) {
            throw new ServiceException(itemRuleConfig.getStandardItemUniqueCode() + "此标准值查询不到相关信息");
        }
        /**
         * 构建返回值
         */
        ProjectItemRuleConfig projectItemRuleConfig = BeanMapperUtils.copyProperties(itemRuleConfig, ProjectItemRuleConfig.class);
        StandardItemSetting standardItemSetting = new StandardItemSetting();
        standardItemSetting.setComputeType(setting.getComputeType());
        standardItemSetting.setPlatformStandardId(setting.getPlatformStandardId());
        standardItemSetting.setPlatformStandardItemId(setting.getPlatformStandardItemId());
        standardItemSetting.setItemUniqueCode(itemBo.getStandardItem().getItemUniqueCode());
        standardItemSetting.setPlatformStandardItemSettingId(setting.getPlatformStandardItemSettingId());
        standardItemSetting.setStandardItemName(itemBo.getStandardItem().getItemName());
        standardItemSetting.setStandardType(setting.getStandardType());
        projectItemRuleConfig.setStandardItemUniqueCode(itemBo.getStandardItem().getItemUniqueCode());
        projectItemRuleConfig.setStandardItemSetting(standardItemSetting);

        if (setting.getStandardType() == StandardTypeEnum.RATION.getType()) {
            if (setting.getComputeType() == ComputeTypeEnum.STANDARD.getCode()) {
                StandardRationSetting standardRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), StandardRationSetting.class);
                standardItemSetting.setStandardItemDetail(JsonUtil.toJson(standardRationSetting));
                projectItemRuleConfig.setQlExpress(standardRationSetting.getSetting().qlExpress(standardRationSetting.getCheckNumRule()));
            }
            if (setting.getComputeType() == ComputeTypeEnum.ATTR.getCode()) {
                AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), AttrSetRationSetting.class);
                standardItemSetting.setStandardItemDetail(JsonUtil.toJson(attrSetRationSetting));
                projectItemRuleConfig.setQlExpress(attrSetRationSetting.express(attrSetRationSetting.getCheckNumRule()));
            }
        }
        if (setting.getStandardType() == StandardTypeEnum.PROPERTY.getType()) {
            QualitativeSetting qualitativeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), QualitativeSetting.class);
            standardItemSetting.setStandardItemDetail(JsonUtil.toJson(qualitativeSetting));
            projectItemRuleConfig.setQlExpress(qualitativeSetting.qlExpress());
        }
        if (setting.getStandardType() == StandardTypeEnum.YES_NO.getType()) {
            JudgeSetting judgeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), JudgeSetting.class);
            standardItemSetting.setStandardItemDetail(JsonUtil.toJson(judgeSetting));
            projectItemRuleConfig.setQlExpress(judgeSetting.qlExpress());
        }
        if (setting.getStandardType() == StandardTypeEnum.ENUMS.getType()) {
            EnumsSetting enumsSetting = JsonUtil.toBean(setting.getStandardItemDetail(), EnumsSetting.class);
            standardItemSetting.setStandardItemDetail(JsonUtil.toJson(enumsSetting));
            projectItemRuleConfig.setQlExpress(enumsSetting.qlExpress());
        }

        return projectItemRuleConfig;
    }


}
