package cn.ygyg.quality.sleuth.interfaces.model.vo;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * CheckWarningConfigBo
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/30 16:20
 * @menu CheckWarningConfigBo
 */
public class CheckWarningConfigVo implements Serializable {
    /**
     * 警告配置
     */
    @ApiModelProperty(value = "告警配置主键ID")
    private Long warningConfigId;
    /**
     * 唯一类目编码
     */
    @ApiModelProperty(value = "唯一类目编码")
    private String categoryUniqueCode;
    /**
     * 方案唯一Code
     */
    @ApiModelProperty(value = "方案唯一CODE")
    private String planUniqueCode;
    /**
     * 预警等级
     */
    @ApiModelProperty(value = "预警等级 1一级 2二级 3三级 4四级")
    private Integer warningLevel;
    /**
     * 预警项名称
     */
    @ApiModelProperty(value = "预警项名称")
    private String warningItemNames;
    /**
     * 预警方式: 0短信 1邮件 多个逗号隔开
     */
    @ApiModelProperty(value = "预警方式: 0短信 1邮件 多个逗号隔开")
    private String warningWays;
    /**
     * 预警对象 多个逗号隔开
     */
    @ApiModelProperty(value = "预警对象 多个逗号隔开")
    private String warningObjects;
    /**
     * 是否生成预警记录 0不生成 1生成
     */
    @ApiModelProperty(value = "是否生成预警记录 0不生成 1生成")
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
