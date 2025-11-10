package cn.ygyg.quality.sleuth.application.model.bo;

import javax.persistence.Column;
import java.io.Serializable;

/**
 * CheckWarningConfigBo
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/30 16:20
 * @menu CheckWarningConfigBo
 */
public class CheckWarningConfigBo implements Serializable {
    /**
     * 警告配置
     */
    private Long warningConfigId;
    /**
     * 唯一类目编码
     */
    private String categoryUniqueCode;
    /**
     * 方案唯一Code
     */
    private String planUniqueCode;
    /**
     * 预警等级
     */
    private Integer warningLevel;
    /**
     * 预警项名称
     */
    private String warningItemNames;
    /**
     * 预警方式: 0短信 1邮件 多个逗号隔开
     */
    private String warningWays;
    /**
     * 预警对象 多个逗号隔开
     */
    private String warningObjects;
    /**
     * 是否生成预警记录 0不生成 1生成
     */
    private Integer warningLogFalg;

    public Long getWarningConfigId() {
        return warningConfigId;
    }

    public void setWarningConfigId(Long warningConfigId) {
        this.warningConfigId = warningConfigId;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getPlanUniqueCode() {
        return planUniqueCode;
    }

    public void setPlanUniqueCode(String planUniqueCode) {
        this.planUniqueCode = planUniqueCode;
    }

    public Integer getWarningLevel() {
        return warningLevel;
    }

    public void setWarningLevel(Integer warningLevel) {
        this.warningLevel = warningLevel;
    }

    public String getWarningItemNames() {
        return warningItemNames;
    }

    public void setWarningItemNames(String warningItemNames) {
        this.warningItemNames = warningItemNames;
    }

    public String getWarningWays() {
        return warningWays;
    }

    public void setWarningWays(String warningWays) {
        this.warningWays = warningWays;
    }

    public String getWarningObjects() {
        return warningObjects;
    }

    public void setWarningObjects(String warningObjects) {
        this.warningObjects = warningObjects;
    }

    public Integer getWarningLogFalg() {
        return warningLogFalg;
    }

    public void setWarningLogFalg(Integer warningLogFalg) {
        this.warningLogFalg = warningLogFalg;
    }
}
