package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_check_dispose_info_log - SleuthCheckDisposeInfoLog
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/06/08 10:11
 */
@Table(name = "sleuth_check_dispose_info_log")
public class SleuthCheckDisposeInfoLog extends BasePo {

    public static final String TABLE_ALIAS = "SleuthCheckDisposeInfoLog";

    /**
     * 处理明细表日志ID
     * Code generator automatic generation
     */
    @Id
    @Column(name = "dispose_info_log_id")
    private Long disposeInfoLogId;
    /**
     * 理明细表主键
     * Code generator automatic generation
     */
    @Column(name = "dispose_info_id")
    private Long disposeInfoId;
    /**
     * 项名称
     * Code generator automatic generation
     */
    @Column(name = "item_name")
    private String itemName;
    /**
     * 企业ID
     * Code generator automatic generation
     */
    @Column(name = "enterprise_id")
    private Long enterpriseId;
    /**
     * 场景类型 -1未知 0成品 1半成品 2运营 3入库检测样品
     * Code generator automatic generation
     */
    @Column(name = "scene_type")
    private Integer sceneType;
    /**
     * 处理类别 0 处理结论 1讨论意见
     * Code generator automatic generation
     */
    @Column(name = "dispose_type")
    private Integer disposeType;
    /**
     * 0质量问题 1非质量问题
     * Code generator automatic generation
     */
    @Column(name = "dispose_result")
    private Integer disposeResult;
    /**
     * 处理结果枚举
     * Code generator automatic generation
     */
    @Column(name = "dispose_result_type")
    private Integer disposeResultType;
    /**
     * 处理原因
     * Code generator automatic generation
     */
    @Column(name = "dispose_reason")
    private String disposeReason;
    /**
     * 供应商优化
     * Code generator automatic generation
     */
    @Column(name = "supplier_plan")
    private String supplierPlan;
    /**
     * 枚举
     * Code generator automatic generation
     */
    @Column(name = "platform_plan_type")
    private String platformPlanType;
    /**
     * 平台优化方案
     * Code generator automatic generation
     */
    @Column(name = "platform_plan")
    private String platformPlan;
    /**
     * 扩展信息
     * Code generator automatic generation
     */
    @Column(name = "info_ext")
    private String infoExt;
    /**
     * 附件
     * Code generator automatic generation
     */
    @Column(name = "attachment")
    private String attachment;
    /**
     * 删除标志：0：未删除，1：已删除
     * Code generator automatic generation
     */
    @Column(name = "delete_flag")
    private Integer deleteFlag;
    /**
     * 当时更新时间
     * Code generator automatic generation
     */
    @Column(name = "current_update_time")
    private Date currentUpdateTime;
    /**
     * 当时创建时间
     * Code generator automatic generation
     */
    @Column(name = "current_create_time")
    private Date currentCreateTime;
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
     * Gets the value of disposeInfoLogId.
     *
     * @return the value of disposeInfoLogId.
     */
    public Long getDisposeInfoLogId() {
        return disposeInfoLogId;
    }

    /**
     * Sets the value of disposeInfoLogId.
     *
     * @param disposeInfoLogId disposeInfoLogId
     */
    public void setDisposeInfoLogId(Long disposeInfoLogId) {
        this.disposeInfoLogId = disposeInfoLogId;
    }

    /**
     * Gets the value of disposeInfoId.
     *
     * @return the value of disposeInfoId.
     */
    public Long getDisposeInfoId() {
        return disposeInfoId;
    }

    /**
     * Sets the value of disposeInfoId.
     *
     * @param disposeInfoId disposeInfoId
     */
    public void setDisposeInfoId(Long disposeInfoId) {
        this.disposeInfoId = disposeInfoId;
    }

    /**
     * Gets the value of itemName.
     *
     * @return the value of itemName.
     */
    public String getItemName() {
        return itemName;
    }

    /**
     * Sets the value of itemName.
     *
     * @param itemName itemName
     */
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    /**
     * Gets the value of enterpriseId.
     *
     * @return the value of enterpriseId.
     */
    public Long getEnterpriseId() {
        return enterpriseId;
    }

    /**
     * Sets the value of enterpriseId.
     *
     * @param enterpriseId enterpriseId
     */
    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    /**
     * Gets the value of sceneType.
     *
     * @return the value of sceneType.
     */
    public Integer getSceneType() {
        return sceneType;
    }

    /**
     * Sets the value of sceneType.
     *
     * @param sceneType sceneType
     */
    public void setSceneType(Integer sceneType) {
        this.sceneType = sceneType;
    }

    /**
     * Gets the value of disposeType.
     *
     * @return the value of disposeType.
     */
    public Integer getDisposeType() {
        return disposeType;
    }

    /**
     * Sets the value of disposeType.
     *
     * @param disposeType disposeType
     */
    public void setDisposeType(Integer disposeType) {
        this.disposeType = disposeType;
    }

    /**
     * Gets the value of disposeResult.
     *
     * @return the value of disposeResult.
     */
    public Integer getDisposeResult() {
        return disposeResult;
    }

    /**
     * Sets the value of disposeResult.
     *
     * @param disposeResult disposeResult
     */
    public void setDisposeResult(Integer disposeResult) {
        this.disposeResult = disposeResult;
    }

    /**
     * Gets the value of disposeResultType.
     *
     * @return the value of disposeResultType.
     */
    public Integer getDisposeResultType() {
        return disposeResultType;
    }

    /**
     * Sets the value of disposeResultType.
     *
     * @param disposeResultType disposeResultType
     */
    public void setDisposeResultType(Integer disposeResultType) {
        this.disposeResultType = disposeResultType;
    }

    /**
     * Gets the value of disposeReason.
     *
     * @return the value of disposeReason.
     */
    public String getDisposeReason() {
        return disposeReason;
    }

    /**
     * Sets the value of disposeReason.
     *
     * @param disposeReason disposeReason
     */
    public void setDisposeReason(String disposeReason) {
        this.disposeReason = disposeReason;
    }

    /**
     * Gets the value of supplierPlan.
     *
     * @return the value of supplierPlan.
     */
    public String getSupplierPlan() {
        return supplierPlan;
    }

    /**
     * Sets the value of supplierPlan.
     *
     * @param supplierPlan supplierPlan
     */
    public void setSupplierPlan(String supplierPlan) {
        this.supplierPlan = supplierPlan;
    }

    /**
     * Gets the value of platformPlanType.
     *
     * @return the value of platformPlanType.
     */
    public String getPlatformPlanType() {
        return platformPlanType;
    }

    /**
     * Sets the value of platformPlanType.
     *
     * @param platformPlanType platformPlanType
     */
    public void setPlatformPlanType(String platformPlanType) {
        this.platformPlanType = platformPlanType;
    }

    /**
     * Gets the value of platformPlan.
     *
     * @return the value of platformPlan.
     */
    public String getPlatformPlan() {
        return platformPlan;
    }

    /**
     * Sets the value of platformPlan.
     *
     * @param platformPlan platformPlan
     */
    public void setPlatformPlan(String platformPlan) {
        this.platformPlan = platformPlan;
    }

    /**
     * Gets the value of infoExt.
     *
     * @return the value of infoExt.
     */
    public String getInfoExt() {
        return infoExt;
    }

    /**
     * Sets the value of infoExt.
     *
     * @param infoExt infoExt
     */
    public void setInfoExt(String infoExt) {
        this.infoExt = infoExt;
    }

    /**
     * Gets the value of attachment.
     *
     * @return the value of attachment.
     */
    public String getAttachment() {
        return attachment;
    }

    /**
     * Sets the value of attachment.
     *
     * @param attachment attachment
     */
    public void setAttachment(String attachment) {
        this.attachment = attachment;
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
     * Gets the value of currentUpdateTime.
     *
     * @return the value of currentUpdateTime.
     */
    public Date getCurrentUpdateTime() {
        return currentUpdateTime;
    }

    /**
     * Sets the value of currentUpdateTime.
     *
     * @param currentUpdateTime currentUpdateTime
     */
    public void setCurrentUpdateTime(Date currentUpdateTime) {
        this.currentUpdateTime = currentUpdateTime;
    }

    /**
     * Gets the value of currentCreateTime.
     *
     * @return the value of currentCreateTime.
     */
    public Date getCurrentCreateTime() {
        return currentCreateTime;
    }

    /**
     * Sets the value of currentCreateTime.
     *
     * @param currentCreateTime currentCreateTime
     */
    public void setCurrentCreateTime(Date currentCreateTime) {
        this.currentCreateTime = currentCreateTime;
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