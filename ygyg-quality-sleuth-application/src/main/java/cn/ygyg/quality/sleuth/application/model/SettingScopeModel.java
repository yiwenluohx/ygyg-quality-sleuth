package cn.ygyg.quality.sleuth.application.model;

import java.io.Serializable;

/**
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/30 18:22
 * @menu
 */
public class SettingScopeModel implements Serializable {


    private int scope;

    private Long settingId;

    private Integer checkNodeType;

    private Integer achieveParty;


    public Integer getAchieveParty() {
        return achieveParty;
    }

    public void setAchieveParty(Integer achieveParty) {
        this.achieveParty = achieveParty;
    }

    public SettingScopeModel(int scope, Long settingId) {
        this.scope = scope;
        this.settingId = settingId;
    }

    public SettingScopeModel(int scope, Long settingId, Integer checkNodeType,Integer achieveParty) {
        this.scope = scope;
        this.settingId = settingId;
        this.checkNodeType = checkNodeType;
        this.achieveParty = achieveParty;
    }

    public SettingScopeModel() {
    }

    /**
     * Gets the value of scope. *
     *
     * @return the value of scope
     */
    public int getScope() {
        return scope;
    }

    /**
     * Sets the scope.
     *
     * <p>You can use getScope() to get the value of scope</p>
     *
     * @param scope scope
     */
    public void setScope(int scope) {
        this.scope = scope;
    }

    /**
     * Gets the value of settingId. *
     *
     * @return the value of settingId
     */
    public Long getSettingId() {
        return settingId;
    }

    /**
     * Sets the settingId.
     *
     * <p>You can use getSettingId() to get the value of settingId</p>
     *
     * @param settingId settingId
     */
    public void setSettingId(Long settingId) {
        this.settingId = settingId;
    }

    public Integer getCheckNodeType() {
        return checkNodeType;
    }

    public void setCheckNodeType(Integer checkNodeType) {
        this.checkNodeType = checkNodeType;
    }
}
