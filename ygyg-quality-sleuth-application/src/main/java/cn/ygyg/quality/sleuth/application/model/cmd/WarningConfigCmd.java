package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.ygyg.quality.sleuth.application.model.UserInfoModel;

import java.io.Serializable;
import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/30 15:55
 * @menu
 */
public class WarningConfigCmd implements Serializable {

    /**
     * 预警配置id
     */
    private Long warningConfigId;

    /**
     * 方案唯一编码
     */
    private String planUniqueCode;

    /**
     * 预警等级
     */
    private Integer warningLevel;

    /**
     * 预警方式: 0短信 1邮件 多个逗号隔开
     */
    private String warningWays;

    /**
     * 预警项名称
     */
    private String warningItemNames;

    /**
     * 预警对象
     */
    private List<UserInfoModel> userInfoModel;

    /**
     * 预警对象 多个逗号隔开
     */
    private String warningObjects;

    /**
     * 是否生成预警记录 0不生成 1生成
     */
    private Integer warningLogFalg;

    /**
     * Gets the value of warningWays
     *
     * @return the value of warningWays
     */
    public String getWarningWays() {
        return warningWays;
    }

    /**
     * Sets the warningWays
     * <p>You can use getWarningWays() to get the value of warningWays</p>
     *
     * @param warningWays warningWays
     */
    public void setWarningWays(String warningWays) {
        this.warningWays = warningWays;
    }

    /**
     * Gets the value of userInfoModel
     *
     * @return the value of userInfoModel
     */
    public List<UserInfoModel> getUserInfoModel() {
        return userInfoModel;
    }

    /**
     * Sets the userInfoModel
     * <p>You can use getUserInfoModel() to get the value of userInfoModel</p>
     *
     * @param userInfoModel userInfoModel
     */
    public void setUserInfoModel(List<UserInfoModel> userInfoModel) {
        this.userInfoModel = userInfoModel;
    }

    /**
     * Gets the value of warningConfigId
     *
     * @return the value of warningConfigId
     */
    public Long getWarningConfigId() {
        return warningConfigId;
    }

    /**
     * Sets the warningConfigId
     * <p>You can use getWarningConfigId() to get the value of warningConfigId</p>
     *
     * @param warningConfigId warningConfigId
     */
    public void setWarningConfigId(Long warningConfigId) {
        this.warningConfigId = warningConfigId;
    }

    /**
     * Gets the value of planUniqueCode
     *
     * @return the value of planUniqueCode
     */
    public String getPlanUniqueCode() {
        return planUniqueCode;
    }

    /**
     * Sets the planUniqueCode
     * <p>You can use getPlanUniqueCode() to get the value of planUniqueCode</p>
     *
     * @param planUniqueCode planUniqueCode
     */
    public void setPlanUniqueCode(String planUniqueCode) {
        this.planUniqueCode = planUniqueCode;
    }

    /**
     * Gets the value of warningLevel
     *
     * @return the value of warningLevel
     */
    public Integer getWarningLevel() {
        return warningLevel;
    }

    /**
     * Sets the warningLevel
     * <p>You can use getWarningLevel() to get the value of warningLevel</p>
     *
     * @param warningLevel warningLevel
     */
    public void setWarningLevel(Integer warningLevel) {
        this.warningLevel = warningLevel;
    }

    /**
     * Gets the value of warningItemNames
     *
     * @return the value of warningItemNames
     */
    public String getWarningItemNames() {
        return warningItemNames;
    }

    /**
     * Sets the warningItemNames
     * <p>You can use getWarningItemNames() to get the value of warningItemNames</p>
     *
     * @param warningItemNames warningItemNames
     */
    public void setWarningItemNames(String warningItemNames) {
        this.warningItemNames = warningItemNames;
    }

    /**
     * Gets the value of warningObjects
     *
     * @return the value of warningObjects
     */
    public String getWarningObjects() {
        return warningObjects;
    }

    /**
     * Sets the warningObjects
     * <p>You can use getWarningObjects() to get the value of warningObjects</p>
     *
     * @param warningObjects warningObjects
     */
    public void setWarningObjects(String warningObjects) {
        this.warningObjects = warningObjects;
    }

    /**
     * Gets the value of warningLogFalg
     *
     * @return the value of warningLogFalg
     */
    public Integer getWarningLogFalg() {
        return warningLogFalg;
    }

    /**
     * Sets the warningLogFalg
     * <p>You can use getWarningLogFalg() to get the value of warningLogFalg</p>
     *
     * @param warningLogFalg warningLogFalg
     */
    public void setWarningLogFalg(Integer warningLogFalg) {
        this.warningLogFalg = warningLogFalg;
    }
}
