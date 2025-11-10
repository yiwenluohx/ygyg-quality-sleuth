package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_check_statistics - SleuthCheckStatistics
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/06/07 14:01
 */
@Table(name = "sleuth_check_statistics")
public class SleuthCheckStatistics extends BasePo {

    public static final String TABLE_ALIAS = "SleuthCheckStatistics";

    /**
     * 主键id
     * Code generator automatic generation
     */
    @Id
    @Column(name = "check_statistics_id")
    private Long checkStatisticsId;
    /**
     * 实例id
     * Code generator automatic generation
     */
    @Column(name = "project_id")
    private Long projectId;
    /**
     * 企业id
     * Code generator automatic generation
     */
    @Column(name = "enterprise_id")
    private Long enterpriseId;
    /**
     * 类目
     * Code generator automatic generation
     */
    @Column(name = "category_unique_code")
    private String categoryUniqueCode;
    /**
     * ennCode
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
     * 单品要检测项总数
     * Code generator automatic generation
     */
    @Column(name = "single_item_total_num")
    private Integer singleItemTotalNum;
    /**
     * 批次要检测项总数
     * Code generator automatic generation
     */
    @Column(name = "batch_item_total_num")
    private Integer batchItemTotalNum;
    /**
     * 单品已检项总数
     * Code generator automatic generation
     */
    @Column(name = "single_item_checked_num")
    private Integer singleItemCheckedNum;
    /**
     * 批次已检项总数
     * Code generator automatic generation
     */
    @Column(name = "batch_item_checked_num")
    private Integer batchItemCheckedNum;
    /**
     * 场景类型：成品：0，运营阶段：2
     * Code generator automatic generation
     */
    @Column(name = "scene_type")
    private Integer sceneType;
    /**
     * 单品：0，批次：1
     * Code generator automatic generation
     */
    @Column(name = "scope_type")
    private Integer scopeType;
    /**
     * 检测状态：0：未完成，1：已完成
     * Code generator automatic generation
     */
    @Column(name = "check_status")
    private Integer checkStatus;
    /**
     * 检测结果：1:合格，2：不合格
     * Code generator automatic generation
     */
    @Column(name = "result_status")
    private Integer resultStatus;
    /**
     * 检测时间
     * Code generator automatic generation
     */
    @Column(name = "check_time")
    private Date checkTime;
    /**
     * 扩展信息
     * Code generator automatic generation
     */
    @Column(name = "ext_info")
    private String extInfo;
    /**
     * 删除标识：0：未删除，1：删除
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
     * 更新人企业id
     * Code generator automatic generation
     */
    @Column(name = "update_by_enterprise_id")
    private Long updateByEnterpriseId;

    /**
     * Gets the value of checkStatisticsId.
     *
     * @return the value of checkStatisticsId.
     */
    public Long getCheckStatisticsId() {
        return checkStatisticsId;
    }

    /**
     * Sets the value of checkStatisticsId.
     *
     * @param checkStatisticsId checkStatisticsId
     */
    public void setCheckStatisticsId(Long checkStatisticsId) {
        this.checkStatisticsId = checkStatisticsId;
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
     * Gets the value of singleItemTotalNum.
     *
     * @return the value of singleItemTotalNum.
     */
    public Integer getSingleItemTotalNum() {
        return singleItemTotalNum;
    }

    /**
     * Sets the value of singleItemTotalNum.
     *
     * @param singleItemTotalNum singleItemTotalNum
     */
    public void setSingleItemTotalNum(Integer singleItemTotalNum) {
        this.singleItemTotalNum = singleItemTotalNum;
    }

    /**
     * Gets the value of batchItemTotalNum.
     *
     * @return the value of batchItemTotalNum.
     */
    public Integer getBatchItemTotalNum() {
        return batchItemTotalNum;
    }

    /**
     * Sets the value of batchItemTotalNum.
     *
     * @param batchItemTotalNum batchItemTotalNum
     */
    public void setBatchItemTotalNum(Integer batchItemTotalNum) {
        this.batchItemTotalNum = batchItemTotalNum;
    }

    /**
     * Gets the value of singleItemCheckedNum.
     *
     * @return the value of singleItemCheckedNum.
     */
    public Integer getSingleItemCheckedNum() {
        return singleItemCheckedNum;
    }

    /**
     * Sets the value of singleItemCheckedNum.
     *
     * @param singleItemCheckedNum singleItemCheckedNum
     */
    public void setSingleItemCheckedNum(Integer singleItemCheckedNum) {
        this.singleItemCheckedNum = singleItemCheckedNum;
    }

    /**
     * Gets the value of batchItemCheckedNum.
     *
     * @return the value of batchItemCheckedNum.
     */
    public Integer getBatchItemCheckedNum() {
        return batchItemCheckedNum;
    }

    /**
     * Sets the value of batchItemCheckedNum.
     *
     * @param batchItemCheckedNum batchItemCheckedNum
     */
    public void setBatchItemCheckedNum(Integer batchItemCheckedNum) {
        this.batchItemCheckedNum = batchItemCheckedNum;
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
     * Gets the value of checkStatus.
     *
     * @return the value of checkStatus.
     */
    public Integer getCheckStatus() {
        return checkStatus;
    }

    /**
     * Sets the value of checkStatus.
     *
     * @param checkStatus checkStatus
     */
    public void setCheckStatus(Integer checkStatus) {
        this.checkStatus = checkStatus;
    }

    /**
     * Gets the value of resultStatus.
     *
     * @return the value of resultStatus.
     */
    public Integer getResultStatus() {
        return resultStatus;
    }

    /**
     * Sets the value of resultStatus.
     *
     * @param resultStatus resultStatus
     */
    public void setResultStatus(Integer resultStatus) {
        this.resultStatus = resultStatus;
    }

    /**
     * Gets the value of checkTime.
     *
     * @return the value of checkTime.
     */
    public Date getCheckTime() {
        return checkTime;
    }

    /**
     * Sets the value of checkTime.
     *
     * @param checkTime checkTime
     */
    public void setCheckTime(Date checkTime) {
        this.checkTime = checkTime;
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