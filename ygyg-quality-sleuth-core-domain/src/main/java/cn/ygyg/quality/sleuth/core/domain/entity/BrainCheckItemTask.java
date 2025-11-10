package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * brain_check_item_task - BrainCheckItemTask
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/06/07 14:20
 */
@Table(name = "brain_check_item_task")
public class BrainCheckItemTask extends BasePo {

    public static final String TABLE_ALIAS = "BrainCheckItemTask";

    /**
     * 质检要项事件主键
     * Code generator automatic generation
     */
    @Id
    @Column(name = "item_task_id")
    private Long itemTaskId;
    /**
     * 实例主键
     * Code generator automatic generation
     */
    @Column(name = "project_id")
    private Long projectId;
    /**
     * 排产计划主键ID
     * Code generator automatic generation
     */
    @Column(name = "production_batch_id")
    private Long productionBatchId;
    /**
     * 实例项ID
     * Code generator automatic generation
     */
    @Column(name = "project_node_setting_id")
    private Long projectNodeSettingId;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    @Column(name = "category_unique_code")
    private String categoryUniqueCode;
    /**
     * 0影响范围  1批次 0单品
     * Code generator automatic generation
     */
    @Column(name = "scope_type")
    private Integer scopeType;
    /**
     * 商品Code
     * Code generator automatic generation
     */
    @Column(name = "goods_code")
    private String goodsCode;
    /**
     * 商品名称
     * Code generator automatic generation
     */
    @Column(name = "goods_name")
    private String goodsName;
    /**
     * 项名称
     * Code generator automatic generation
     */
    @Column(name = "item_name")
    private String itemName;
    /**
     * 父级节点名称
     * Code generator automatic generation
     */
    @Column(name = "parent_note_names")
    private String parentNoteNames;
    /**
     * 企业id
     * Code generator automatic generation
     */
    @Column(name = "enterprise_id")
    private Long enterpriseId;
    /**
     * 企业名称
     * Code generator automatic generation
     */
    @Column(name = "enterprise_name")
    private String enterpriseName;
    /**
     * 传感器等编码
     * Code generator automatic generation
     */
    @Column(name = "sn_code")
    private String snCode;
    /**
     * 消息报文Id
     * Code generator automatic generation
     */
    @Column(name = "message_uuid")
    private String messageUuid;
    /**
     * 新奥追溯码
     * Code generator automatic generation
     */
    @Column(name = "enn_code")
    private String ennCode;
    /**
     * 批次号
     * Code generator automatic generation
     */
    @Column(name = "batch_no")
    private String batchNo;
    /**
     * 原料批次号
     * Code generator automatic generation
     */
    @Column(name = "raw_material_batch_no")
    private String rawMaterialBatchNo;
    /**
     * 复检唯一code
     * Code generator automatic generation
     */
    @Column(name = "recheck_code")
    private String recheckCode;
    /**
     * 最后一次复检
     * Code generator automatic generation
     */
    @Column(name = "latest_recheck_flag")
    private Integer latestRecheckFlag;
    /**
     * 同样品第几次数
     * Code generator automatic generation
     */
    @Column(name = "recheck_count")
    private Integer recheckCount;
    /**
     * 物联检测时间
     * Code generator automatic generation
     */
    @Column(name = "iot_check_time")
    private Date iotCheckTime;
    /**
     * 1合格 2异常 0未检测
     * Code generator automatic generation
     */
    @Column(name = "result_code")
    private Integer resultCode;
    /**
     * 0无需处理 1已处理 2未处理
     * Code generator automatic generation
     */
    @Column(name = "dispose_code")
    private Integer disposeCode;
    /**
     * -1 未知 0质量问题 1非质量问题
     * Code generator automatic generation
     */
    @Column(name = "dispose_result")
    private Integer disposeResult;
    /**
     * 处理结果原因类型
     * Code generator automatic generation
     */
    @Column(name = "dispose_result_type")
    private Integer disposeResultType;
    /**
     * 处理ID主键
     * Code generator automatic generation
     */
    @Column(name = "dispose_info_id")
    private Long disposeInfoId;
    /**
     * 处理信息
     * Code generator automatic generation
     */
    @Column(name = "dispose_info")
    private String disposeInfo;
    /**
     * 附加信息
     * Code generator automatic generation
     */
    @Column(name = "ext_info")
    private String extInfo;
    /**
     * 读取标识: 0未阅读 1已阅读 2异常
     * Code generator automatic generation
     */
    @Column(name = "read_flag")
    private Integer readFlag;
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
     * Gets the value of itemTaskId.
     *
     * @return the value of itemTaskId.
     */
    public Long getItemTaskId() {
        return itemTaskId;
    }

    /**
     * Sets the value of itemTaskId.
     *
     * @param itemTaskId itemTaskId
     */
    public void setItemTaskId(Long itemTaskId) {
        this.itemTaskId = itemTaskId;
    }

    /**
     * Gets the value of projectId.
     *
     * @return the value of projectId.
     */
    public Long getProjectId() {
        return projectId;
    }

    /**
     * Sets the value of projectId.
     *
     * @param projectId projectId
     */
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    /**
     * Gets the value of productionBatchId.
     *
     * @return the value of productionBatchId.
     */
    public Long getProductionBatchId() {
        return productionBatchId;
    }

    /**
     * Sets the value of productionBatchId.
     *
     * @param productionBatchId productionBatchId
     */
    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }

    /**
     * Gets the value of projectNodeSettingId.
     *
     * @return the value of projectNodeSettingId.
     */
    public Long getProjectNodeSettingId() {
        return projectNodeSettingId;
    }

    /**
     * Sets the value of projectNodeSettingId.
     *
     * @param projectNodeSettingId projectNodeSettingId
     */
    public void setProjectNodeSettingId(Long projectNodeSettingId) {
        this.projectNodeSettingId = projectNodeSettingId;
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
     * Gets the value of scopeType.
     *
     * @return the value of scopeType.
     */
    public Integer getScopeType() {
        return scopeType;
    }

    /**
     * Sets the value of scopeType.
     *
     * @param scopeType scopeType
     */
    public void setScopeType(Integer scopeType) {
        this.scopeType = scopeType;
    }

    /**
     * Gets the value of goodsCode.
     *
     * @return the value of goodsCode.
     */
    public String getGoodsCode() {
        return goodsCode;
    }

    /**
     * Sets the value of goodsCode.
     *
     * @param goodsCode goodsCode
     */
    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    /**
     * Gets the value of goodsName.
     *
     * @return the value of goodsName.
     */
    public String getGoodsName() {
        return goodsName;
    }

    /**
     * Sets the value of goodsName.
     *
     * @param goodsName goodsName
     */
    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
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
     * Gets the value of parentNoteNames.
     *
     * @return the value of parentNoteNames.
     */
    public String getParentNoteNames() {
        return parentNoteNames;
    }

    /**
     * Sets the value of parentNoteNames.
     *
     * @param parentNoteNames parentNoteNames
     */
    public void setParentNoteNames(String parentNoteNames) {
        this.parentNoteNames = parentNoteNames;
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
     * Gets the value of enterpriseName.
     *
     * @return the value of enterpriseName.
     */
    public String getEnterpriseName() {
        return enterpriseName;
    }

    /**
     * Sets the value of enterpriseName.
     *
     * @param enterpriseName enterpriseName
     */
    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    /**
     * Gets the value of snCode.
     *
     * @return the value of snCode.
     */
    public String getSnCode() {
        return snCode;
    }

    /**
     * Sets the value of snCode.
     *
     * @param snCode snCode
     */
    public void setSnCode(String snCode) {
        this.snCode = snCode;
    }

    /**
     * Gets the value of messageUuid.
     *
     * @return the value of messageUuid.
     */
    public String getMessageUuid() {
        return messageUuid;
    }

    /**
     * Sets the value of messageUuid.
     *
     * @param messageUuid messageUuid
     */
    public void setMessageUuid(String messageUuid) {
        this.messageUuid = messageUuid;
    }

    /**
     * Gets the value of ennCode.
     *
     * @return the value of ennCode.
     */
    public String getEnnCode() {
        return ennCode;
    }

    /**
     * Sets the value of ennCode.
     *
     * @param ennCode ennCode
     */
    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }

    /**
     * Gets the value of batchNo.
     *
     * @return the value of batchNo.
     */
    public String getBatchNo() {
        return batchNo;
    }

    /**
     * Sets the value of batchNo.
     *
     * @param batchNo batchNo
     */
    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    /**
     * Gets the value of rawMaterialBatchNo.
     *
     * @return the value of rawMaterialBatchNo.
     */
    public String getRawMaterialBatchNo() {
        return rawMaterialBatchNo;
    }

    /**
     * Sets the value of rawMaterialBatchNo.
     *
     * @param rawMaterialBatchNo rawMaterialBatchNo
     */
    public void setRawMaterialBatchNo(String rawMaterialBatchNo) {
        this.rawMaterialBatchNo = rawMaterialBatchNo;
    }

    /**
     * Gets the value of recheckCode.
     *
     * @return the value of recheckCode.
     */
    public String getRecheckCode() {
        return recheckCode;
    }

    /**
     * Sets the value of recheckCode.
     *
     * @param recheckCode recheckCode
     */
    public void setRecheckCode(String recheckCode) {
        this.recheckCode = recheckCode;
    }

    /**
     * Gets the value of latestRecheckFlag.
     *
     * @return the value of latestRecheckFlag.
     */
    public Integer getLatestRecheckFlag() {
        return latestRecheckFlag;
    }

    /**
     * Sets the value of latestRecheckFlag.
     *
     * @param latestRecheckFlag latestRecheckFlag
     */
    public void setLatestRecheckFlag(Integer latestRecheckFlag) {
        this.latestRecheckFlag = latestRecheckFlag;
    }

    /**
     * Gets the value of recheckCount.
     *
     * @return the value of recheckCount.
     */
    public Integer getRecheckCount() {
        return recheckCount;
    }

    /**
     * Sets the value of recheckCount.
     *
     * @param recheckCount recheckCount
     */
    public void setRecheckCount(Integer recheckCount) {
        this.recheckCount = recheckCount;
    }

    /**
     * Gets the value of iotCheckTime.
     *
     * @return the value of iotCheckTime.
     */
    public Date getIotCheckTime() {
        return iotCheckTime;
    }

    /**
     * Sets the value of iotCheckTime.
     *
     * @param iotCheckTime iotCheckTime
     */
    public void setIotCheckTime(Date iotCheckTime) {
        this.iotCheckTime = iotCheckTime;
    }

    /**
     * Gets the value of resultCode.
     *
     * @return the value of resultCode.
     */
    public Integer getResultCode() {
        return resultCode;
    }

    /**
     * Sets the value of resultCode.
     *
     * @param resultCode resultCode
     */
    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }

    /**
     * Gets the value of disposeCode.
     *
     * @return the value of disposeCode.
     */
    public Integer getDisposeCode() {
        return disposeCode;
    }

    /**
     * Sets the value of disposeCode.
     *
     * @param disposeCode disposeCode
     */
    public void setDisposeCode(Integer disposeCode) {
        this.disposeCode = disposeCode;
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
     * Gets the value of disposeInfo.
     *
     * @return the value of disposeInfo.
     */
    public String getDisposeInfo() {
        return disposeInfo;
    }

    /**
     * Sets the value of disposeInfo.
     *
     * @param disposeInfo disposeInfo
     */
    public void setDisposeInfo(String disposeInfo) {
        this.disposeInfo = disposeInfo;
    }

    /**
     * Gets the value of extInfo.
     *
     * @return the value of extInfo.
     */
    public String getExtInfo() {
        return extInfo;
    }

    /**
     * Sets the value of extInfo.
     *
     * @param extInfo extInfo
     */
    public void setExtInfo(String extInfo) {
        this.extInfo = extInfo;
    }

    /**
     * Gets the value of readFlag.
     *
     * @return the value of readFlag.
     */
    public Integer getReadFlag() {
        return readFlag;
    }

    /**
     * Sets the value of readFlag.
     *
     * @param readFlag readFlag
     */
    public void setReadFlag(Integer readFlag) {
        this.readFlag = readFlag;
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