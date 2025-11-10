package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_check_warning_config - SleuthCheckWarningConfig
 *
 * @author admin
 * @version 1.0.0
 * @date 2022/12/01 10:02
 */
@Table(name = "sleuth_check_warning_config")
public class SleuthCheckWarningConfig extends BasePo {

    public static final String TABLE_ALIAS = "SleuthCheckWarningConfig";

    /**
     * 预警配置id
     * Code generator automatic generation
     */
    @Id
    @Column(name = "warning_config_id")
    private Long warningConfigId;
    /**
     * 方案ID
     * Code generator automatic generation
     */
    @Column(name = "plan_id")
    private Long planId;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    @Column(name = "category_unique_code")
    private String categoryUniqueCode;
    /**
     * 方案唯一Code
     * Code generator automatic generation
     */
    @Column(name = "plan_unique_code")
    private String planUniqueCode;
    /**
     * 预警等级
     * Code generator automatic generation
     */
    @Column(name = "warning_level")
    private Integer warningLevel;
    /**
     * 预警项名称
     * Code generator automatic generation
     */
    @Column(name = "warning_item_names")
    private String warningItemNames;
    /**
     * 预警方式: 0短信 1邮件 多个逗号隔开
     * Code generator automatic generation
     */
    @Column(name = "warning_ways")
    private String warningWays;
    /**
     * 预警对象 多个逗号隔开
     * Code generator automatic generation
     */
    @Column(name = "warning_objects")
    private String warningObjects;
    /**
     * 是否生成预警记录 0不生成 1生成
     * Code generator automatic generation
     */
    @Column(name = "warning_log_falg")
    private Integer warningLogFalg;
    /**
     * 删除标志：0：未删除，1：已删除
     * Code generator automatic generation
     */
    @Column(name = "delete_flag")
    private Integer deleteFlag;
    /**
     * 创建时间
     * Code generator automatic generation
     */
    @Column(name = "create_time")
    private Date createTime;
    /**
     * 更新时间
     * Code generator automatic generation
     */
    @Column(name = "update_time")
    private Date updateTime;
    /**
     * 创建人用户ID
     * Code generator automatic generation
     */
    @Column(name = "create_by_user_id")
    private Long createByUserId;
    /**
     * 创建人企业ID
     * Code generator automatic generation
     */
    @Column(name = "create_by_enterprise_id")
    private Long createByEnterpriseId;
    /**
     * 更新人用户ID
     * Code generator automatic generation
     */
    @Column(name = "update_by_user_id")
    private Long updateByUserId;
    /**
     * 更新人企业ID
     * Code generator automatic generation
     */
    @Column(name = "update_by_enterprise_id")
    private Long updateByEnterpriseId;

    /**
     * Gets the value of warningConfigId.
     *
     * @return the value of warningConfigId.
     */
    public Long getWarningConfigId() {
        return warningConfigId;
    }

    /**
     * Sets the value of warningConfigId.
     *
     * @param warningConfigId warningConfigId
     */
    public void setWarningConfigId(Long warningConfigId) {
        this.warningConfigId = warningConfigId;
    }

    /**
     * Gets the value of planId.
     *
     * @return the value of planId.
     */
    public Long getPlanId() {
        return planId;
    }

    /**
     * Sets the value of planId.
     *
     * @param planId planId
     */
    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    /**
     * Gets the value of categoryUniqueCode.
     *
     * @return the value of categoryUniqueCode.
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the value of categoryUniqueCode.
     *
     * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * Gets the value of planUniqueCode.
     *
     * @return the value of planUniqueCode.
     */
    public String getPlanUniqueCode() {
        return planUniqueCode;
    }

    /**
     * Sets the value of planUniqueCode.
     *
     * @param planUniqueCode planUniqueCode
     */
    public void setPlanUniqueCode(String planUniqueCode) {
        this.planUniqueCode = planUniqueCode;
    }

    /**
     * Gets the value of warningLevel.
     *
     * @return the value of warningLevel.
     */
    public Integer getWarningLevel() {
        return warningLevel;
    }

    /**
     * Sets the value of warningLevel.
     *
     * @param warningLevel warningLevel
     */
    public void setWarningLevel(Integer warningLevel) {
        this.warningLevel = warningLevel;
    }

    /**
     * Gets the value of warningItemNames.
     *
     * @return the value of warningItemNames.
     */
    public String getWarningItemNames() {
        return warningItemNames;
    }

    /**
     * Sets the value of warningItemNames.
     *
     * @param warningItemNames warningItemNames
     */
    public void setWarningItemNames(String warningItemNames) {
        this.warningItemNames = warningItemNames;
    }

    /**
     * Gets the value of warningWays.
     *
     * @return the value of warningWays.
     */
    public String getWarningWays() {
        return warningWays;
    }

    /**
     * Sets the value of warningWays.
     *
     * @param warningWays warningWays
     */
    public void setWarningWays(String warningWays) {
        this.warningWays = warningWays;
    }

    /**
     * Gets the value of warningObjects.
     *
     * @return the value of warningObjects.
     */
    public String getWarningObjects() {
        return warningObjects;
    }

    /**
     * Sets the value of warningObjects.
     *
     * @param warningObjects warningObjects
     */
    public void setWarningObjects(String warningObjects) {
        this.warningObjects = warningObjects;
    }

    /**
     * Gets the value of warningLogFalg.
     *
     * @return the value of warningLogFalg.
     */
    public Integer getWarningLogFalg() {
        return warningLogFalg;
    }

    /**
     * Sets the value of warningLogFalg.
     *
     * @param warningLogFalg warningLogFalg
     */
    public void setWarningLogFalg(Integer warningLogFalg) {
        this.warningLogFalg = warningLogFalg;
    }

    /**
     * Gets the value of deleteFlag.
     *
     * @return the value of deleteFlag.
     */
    public Integer getDeleteFlag() {
        return deleteFlag;
    }

    /**
     * Sets the value of deleteFlag.
     *
     * @param deleteFlag deleteFlag
     */
    public void setDeleteFlag(Integer deleteFlag) {
        this.deleteFlag = deleteFlag;
    }

    /**
     * Gets the value of createTime.
     *
     * @return the value of createTime.
     */
    public Date getCreateTime() {
        return createTime;
    }

    /**
     * Sets the value of createTime.
     *
     * @param createTime createTime
     */
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    /**
     * Gets the value of updateTime.
     *
     * @return the value of updateTime.
     */
    public Date getUpdateTime() {
        return updateTime;
    }

    /**
     * Sets the value of updateTime.
     *
     * @param updateTime updateTime
     */
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    /**
     * Gets the value of createByUserId.
     *
     * @return the value of createByUserId.
     */
    public Long getCreateByUserId() {
        return createByUserId;
    }

    /**
     * Sets the value of createByUserId.
     *
     * @param createByUserId createByUserId
     */
    public void setCreateByUserId(Long createByUserId) {
        this.createByUserId = createByUserId;
    }

    /**
     * Gets the value of createByEnterpriseId.
     *
     * @return the value of createByEnterpriseId.
     */
    public Long getCreateByEnterpriseId() {
        return createByEnterpriseId;
    }

    /**
     * Sets the value of createByEnterpriseId.
     *
     * @param createByEnterpriseId createByEnterpriseId
     */
    public void setCreateByEnterpriseId(Long createByEnterpriseId) {
        this.createByEnterpriseId = createByEnterpriseId;
    }

    /**
     * Gets the value of updateByUserId.
     *
     * @return the value of updateByUserId.
     */
    public Long getUpdateByUserId() {
        return updateByUserId;
    }

    /**
     * Sets the value of updateByUserId.
     *
     * @param updateByUserId updateByUserId
     */
    public void setUpdateByUserId(Long updateByUserId) {
        this.updateByUserId = updateByUserId;
    }

    /**
     * Gets the value of updateByEnterpriseId.
     *
     * @return the value of updateByEnterpriseId.
     */
    public Long getUpdateByEnterpriseId() {
        return updateByEnterpriseId;
    }

    /**
     * Sets the value of updateByEnterpriseId.
     *
     * @param updateByEnterpriseId updateByEnterpriseId
     */
    public void setUpdateByEnterpriseId(Long updateByEnterpriseId) {
        this.updateByEnterpriseId = updateByEnterpriseId;
    }


    /**
     * Code generator automatic generation
     */
	@Override
    public String toString()
    {
        return JSON.toJSONString(this);
    }

    /**
     * Code generator automatic generation
     */
    @Override
    public String toLog() {
        return JSON.toJSONString(this);
    }
}
