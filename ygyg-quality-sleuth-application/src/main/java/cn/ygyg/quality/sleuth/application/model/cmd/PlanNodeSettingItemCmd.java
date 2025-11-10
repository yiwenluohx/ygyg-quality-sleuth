package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemExtInfo;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.PlanNode2Setting;

import javax.persistence.Column;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午3:41
 * @menu
 */
public class PlanNodeSettingItemCmd extends PlanNodeSettingCmd {



    /**
     * 配置
     */
    private List<ItemRuleConfig> ruleConfigs;

    /**
     * 检测数据来源
     */
    private String detectSourceType;
    /**
     * 场景
     */
    private String iotScene;
    /**
     * 场景名称
     */
    private String iotSceneName;

    private int required;

    /**
     * 附加信息
     */
    private List<ItemExtInfo> itemExtInfos;

    /**
     * 实施方
     */
    private Integer achieveParty;

    public Integer getAchieveParty() {
        return achieveParty;
    }

    public void setAchieveParty(Integer achieveParty) {
        this.achieveParty = achieveParty;
    }

    public List<ItemExtInfo> getItemExtInfos() {
        return itemExtInfos;
    }

    public void setItemExtInfos(List<ItemExtInfo> itemExtInfos) {
        this.itemExtInfos = itemExtInfos;
    }

    /**
     * Sets the ruleConfigs
     * <p>You can use getRuleConfigs() to get the value of ruleConfigs</p>
     *
     * @param ruleConfigs ruleConfigs
     */
    public void setRuleConfigs(List<ItemRuleConfig> ruleConfigs) {
        this.ruleConfigs = ruleConfigs;
    }

    /**
     * Gets the value of ruleConfigs
     *
     * @return the value of ruleConfigs
     */
    public List<ItemRuleConfig> getRuleConfigs() {
        return ruleConfigs;
    }

    public int getRequired() {
        return required;
    }

    public void setRequired(int required) {
        this.required = required;
    }

    public String getDetectSourceType() {
        return detectSourceType;
    }

    public void setDetectSourceType(String detectSourceType) {
        this.detectSourceType = detectSourceType;
    }

    public String getIotScene() {
        return iotScene;
    }

    public void setIotScene(String iotScene) {
        this.iotScene = iotScene;
    }

    public String getIotSceneName() {
        return iotSceneName;
    }

    public void setIotSceneName(String iotSceneName) {
        this.iotSceneName = iotSceneName;
    }
}
