package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * brain_project_production_batch_rel - BrainProjectProductionBatchRel
 *
 * @author admin
 * @version 1.0.0
 * @date 2022/12/12 16:23
 */
@Table(name = "brain_project_production_batch_rel")
public class BrainProjectProductionBatchRel extends BasePo {

    public static final String TABLE_ALIAS = "BrainProjectProductionBatchRel";

    /**
     * 排产计划与实例关联主键ID
     * Code generator automatic generation
     */
    @Id
    @Column(name = "project_batch_plan_rel_id")
    private Long projectBatchPlanRelId;
    /**
     * 实例主键ID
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
     * 企业ID
     * Code generator automatic generation
     */
    @Column(name = "enterprise_id")
    private Long enterpriseId;
    /**
     * 类目Code
     * Code generator automatic generation
     */
    @Column(name = "category_unique_code")
    private String categoryUniqueCode;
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
     * 批次号
     * Code generator automatic generation
     */
    @Column(name = "batch_no")
    private String batchNo;
    /**
     * 生产数量
     * Code generator automatic generation
     */
    @Column(name = "production_num")
    private String productionNum;
    /**
     * 生产日期
     * Code generator automatic generation
     */
    @Column(name = "production_date")
    private Date productionDate;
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
     * Gets the value of projectBatchPlanRelId.
     *
     * @return the value of projectBatchPlanRelId.
     */
    public Long getProjectBatchPlanRelId() {
        return projectBatchPlanRelId;
    }

    /**
     * Sets the value of projectBatchPlanRelId.
     *
     * @param projectBatchPlanRelId projectBatchPlanRelId
     */
    public void setProjectBatchPlanRelId(Long projectBatchPlanRelId) {
        this.projectBatchPlanRelId = projectBatchPlanRelId;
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
     * Gets the value of productionNum.
     *
     * @return the value of productionNum.
     */
    public String getProductionNum() {
        return productionNum;
    }

    /**
     * Sets the value of productionNum.
     *
     * @param productionNum productionNum
     */
    public void setProductionNum(String productionNum) {
        this.productionNum = productionNum;
    }

    /**
     * Gets the value of productionDate.
     *
     * @return the value of productionDate.
     */
    public Date getProductionDate() {
        return productionDate;
    }

    /**
     * Sets the value of productionDate.
     *
     * @param productionDate productionDate
     */
    public void setProductionDate(Date productionDate) {
        this.productionDate = productionDate;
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
