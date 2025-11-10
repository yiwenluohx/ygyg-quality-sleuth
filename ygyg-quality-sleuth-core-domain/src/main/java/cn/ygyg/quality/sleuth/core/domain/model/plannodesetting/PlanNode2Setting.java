package cn.ygyg.quality.sleuth.core.domain.model.plannodesetting;

import com.alibaba.nacos.common.utils.JacksonUtils;
import com.google.common.collect.Lists;

import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午4:00
 * @menu
 */
public class PlanNode2Setting {

    private List<ItemRuleConfig> ruleConfigs;


    /**
     * 附加信息
     */
    private List<ItemExtInfo> itemExtInfos;

    /**
     * 是否必选 0必选 1不必选
     */
    private int required;

    public static void main(String[] args) {


        List<ItemExtInfo.ItemInfo> itemInfos = Lists.newArrayList(
                new ItemExtInfo.ItemInfo("deviceId","设备ID"),
                new ItemExtInfo.ItemInfo("dataNameShort","dataNameShort"),
                new ItemExtInfo.ItemInfo("deviceDepict","deviceDepict"),
                new ItemExtInfo.ItemInfo("devSupplier","devSupplier"),
                new ItemExtInfo.ItemInfo("crtDate","crtDate")
                );


        List<ItemExtInfo.ItemInfo> itemInfos2 = Lists.newArrayList(
                new ItemExtInfo.ItemInfo("addrLongitude","addrLongitude"),
                new ItemExtInfo.ItemInfo("addrLatitude","addrLatitude"),
                new ItemExtInfo.ItemInfo("cpmoCopTxt","cpmoCopTxt"),
                new ItemExtInfo.ItemInfo("deviceModel","deviceModel"),
                new ItemExtInfo.ItemInfo("accessWay","accessWay")
        );


        List<ItemExtInfo> itemExtInfos = Lists.newArrayList(
                new ItemExtInfo("设备1",itemInfos),
                new ItemExtInfo("设备2",itemInfos2)
                );

        System.out.println(JacksonUtils.toJson(itemExtInfos));
    }

    /*
     * @see cn.ygyg.quality.sleuth.common.enums.DetectSourceTypeEnum
     * @return
     */
    private String detectSourceType;

    private String iotScene;

    private String iotSceneName;

    public List<ItemRuleConfig> getRuleConfigs() {
        return ruleConfigs;
    }

    public void setRuleConfigs(List<ItemRuleConfig> ruleConfigs) {
        this.ruleConfigs = ruleConfigs;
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

    public List<ItemExtInfo> getItemExtInfos() {
        return itemExtInfos;
    }

    public void setItemExtInfos(List<ItemExtInfo> itemExtInfos) {
        this.itemExtInfos = itemExtInfos;
    }
}
