package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_check_project_authorization - SleuthCheckProjectAuthorization
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2023/04/04 17:16
 */
@Table(name = "sleuth_check_project_authorization")
public class SleuthCheckProjectAuthorization extends BasePo {

    public static final String TABLE_ALIAS = "SleuthCheckProjectAuthorization";

    /**
     * 实例授权主键
     * Code generator automatic generation
     */
    @Id
    @Column(name = "project_authorization_id")
    private Long projectAuthorizationId;
    /**
     * 企业ID
     * Code generator automatic generation
     */
    @Column(name = "enterprise_id")
    private Long enterpriseId;
    /**
     * 授权状态 0申请中 1已授权
     * Code generator automatic generation
     */
    @Column(name = "auth_status")
    private Integer authStatus;
    /**
     * 合同ID
     * Code generator automatic generation
     */
    @Column(name = "contract_id")
    private Long contractId;
    /**
     * 合同编号
     * Code generator automatic generation
     */
    @Column(name = "contract_code")
    private String contractCode;
    /**
     * 合同名称
     * Code generator automatic generation
     */
    @Column(name = "contract_name")
    private String contractName;
    /**
     * 合同分类
     * Code generator automatic generation
     */
    @Column(name = "contract_category")
    private Long contractCategory;
    /**
     * 合同签署完成时间
     * Code generator automatic generation
     */
    @Column(name = "sign_finish_time")
    private Date signFinishTime;
    /**
     * 删除标志：0：未删除，1：已删除
     * Code generator automatic generation
     */
    @Column(name = "delete_flag")
    private Integer deleteFlag;
    /**
     * 全局锁
     * Code generator automatic generation
     */
    @Column(name = "global_lock")
    private Integer globalLock;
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
     * 创建时间
     * Code generator automatic generation
     */
    @Column(name = "create_time")
    private Date createTime;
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
     * 更新时间
     * Code generator automatic generation
     */
    @Column(name = "update_time")
    private Date updateTime;

    /**
     * Gets the value of projectAuthorizationId.
     *
     * @return the value of projectAuthorizationId.
     */
    public Long getProjectAuthorizationId() {
        return projectAuthorizationId;
    }

    /**
     * Sets the value of projectAuthorizationId.
     *
     * @param projectAuthorizationId projectAuthorizationId
     */
    public void setProjectAuthorizationId(Long projectAuthorizationId) {
        this.projectAuthorizationId = projectAuthorizationId;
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
     * Gets the value of authStatus.
     *
     * @return the value of authStatus.
     */
    public Integer getAuthStatus() {
        return authStatus;
    }

    /**
     * Sets the value of authStatus.
     *
     * @param authStatus authStatus
     */
    public void setAuthStatus(Integer authStatus) {
        this.authStatus = authStatus;
    }

    /**
     * Gets the value of contractId.
     *
     * @return the value of contractId.
     */
    public Long getContractId() {
        return contractId;
    }

    /**
     * Sets the value of contractId.
     *
     * @param contractId contractId
     */
    public void setContractId(Long contractId) {
        this.contractId = contractId;
    }

    /**
     * Gets the value of contractCode.
     *
     * @return the value of contractCode.
     */
    public String getContractCode() {
        return contractCode;
    }

    /**
     * Sets the value of contractCode.
     *
     * @param contractCode contractCode
     */
    public void setContractCode(String contractCode) {
        this.contractCode = contractCode;
    }

    /**
     * Gets the value of contractName.
     *
     * @return the value of contractName.
     */
    public String getContractName() {
        return contractName;
    }

    /**
     * Sets the value of contractName.
     *
     * @param contractName contractName
     */
    public void setContractName(String contractName) {
        this.contractName = contractName;
    }

    /**
     * Gets the value of contractCategory.
     *
     * @return the value of contractCategory.
     */
    public Long getContractCategory() {
        return contractCategory;
    }

    /**
     * Sets the value of contractCategory.
     *
     * @param contractCategory contractCategory
     */
    public void setContractCategory(Long contractCategory) {
        this.contractCategory = contractCategory;
    }

    /**
     * Gets the value of signFinishTime.
     *
     * @return the value of signFinishTime.
     */
    public Date getSignFinishTime() {
        return signFinishTime;
    }

    /**
     * Sets the value of signFinishTime.
     *
     * @param signFinishTime signFinishTime
     */
    public void setSignFinishTime(Date signFinishTime) {
        this.signFinishTime = signFinishTime;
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
     * Gets the value of globalLock.
     *
     * @return the value of globalLock.
     */
    public Integer getGlobalLock() {
        return globalLock;
    }

    /**
     * Sets the value of globalLock.
     *
     * @param globalLock globalLock
     */
    public void setGlobalLock(Integer globalLock) {
        this.globalLock = globalLock;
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