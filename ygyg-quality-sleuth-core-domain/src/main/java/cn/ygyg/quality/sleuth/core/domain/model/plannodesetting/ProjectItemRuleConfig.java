package cn.ygyg.quality.sleuth.core.domain.model.plannodesetting;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 下午2:01
 * @menu
 */
public class ProjectItemRuleConfig extends ItemRuleConfig {

    private StandardItemSetting standardItemSetting;


    private String detectSourceType;

    private String iotScene;

    private String iotSceneName;


    private String qlExpress;

    /**
     * 是否必选 0必选 1不必选
     */
    private int required;

    /**
     *
     * @return 0已选择 1未选择
     */
    private int selected;


    public StandardItemSetting getStandardItemSetting() {
        return standardItemSetting;
    }

    public void setStandardItemSetting(StandardItemSetting standardItemSetting) {
        this.standardItemSetting = standardItemSetting;
    }

    public String getQlExpress() {
        return qlExpress;
    }

    public void setQlExpress(String qlExpress) {
        this.qlExpress = qlExpress;
    }

    public int getRequired() {
        return required;
    }

    public void setRequired(int required) {
        this.required = required;
    }

    public int getSelected() {
        return selected;
    }

    public void setSelected(int selected) {
        this.selected = selected;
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
