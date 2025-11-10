package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * block_chain - BlockChain
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2022/12/19 13:21
 */
@Table(name = "block_chain")
public class BlockChain extends BasePo {

    public static final String TABLE_ALIAS = "BlockChain";

    /**
     * 项区块链主键
     * Code generator automatic generation
     */
    @Id
    @Column(name = "block_chain_id")
    private Long blockChainId;
    /**
     * 业务关联主键
     * Code generator automatic generation
     */
    @Column(name = "biz_id")
    private Long bizId;
    /**
     * 唯一标识
     * Code generator automatic generation
     */
    @Column(name = "biz_uuid")
    private String bizUuid;
    /**
     * 唯一标识类型：1-质控项（追溯码） 2-质控项（批次号） 3-追溯码信息上链
     * Code generator automatic generation
     */
    @Column(name = "biz_type")
    private Integer bizType;
    /**
     * 上链内容json串
     * Code generator automatic generation
     */
    @Column(name = "block_chain_content")
    private String blockChainContent;
    /**
     * 上链内容hash值
     * Code generator automatic generation
     */
    @Column(name = "block_chain_hash")
    private String blockChainHash;
    /**
     * 扩展详情json串
     * Code generator automatic generation
     */
    @Column(name = "ext_detail_content")
    private String extDetailContent;
    /**
     * 扩展详情hash值
     * Code generator automatic generation
     */
    @Column(name = "ext_detail_hash")
    private String extDetailHash;
    /**
     * 上链状态 : 0-未上链 1-交易中 2-已上链
     * Code generator automatic generation
     */
    @Column(name = "block_chain_status")
    private Integer blockChainStatus;
    /**
     * txid（交易编号）
     * Code generator automatic generation
     */
    @Column(name = "tx_id")
    private String txId;
    /**
     * 备注信息
     * Code generator automatic generation
     */
    @Column(name = "remark")
    private String remark;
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
     * Gets the value of blockChainId.
     *
     * @return the value of blockChainId.
     */
    public Long getBlockChainId() {
        return blockChainId;
    }

    /**
     * Sets the value of blockChainId.
     *
     * @param blockChainId blockChainId
     */
    public void setBlockChainId(Long blockChainId) {
        this.blockChainId = blockChainId;
    }

    /**
     * Gets the value of bizId.
     *
     * @return the value of bizId.
     */
    public Long getBizId() {
        return bizId;
    }

    /**
     * Sets the value of bizId.
     *
     * @param bizId bizId
     */
    public void setBizId(Long bizId) {
        this.bizId = bizId;
    }

    /**
     * Gets the value of bizUuid.
     *
     * @return the value of bizUuid.
     */
    public String getBizUuid() {
        return bizUuid;
    }

    /**
     * Sets the value of bizUuid.
     *
     * @param bizUuid bizUuid
     */
    public void setBizUuid(String bizUuid) {
        this.bizUuid = bizUuid;
    }

    /**
     * Gets the value of bizType.
     *
     * @return the value of bizType.
     */
    public Integer getBizType() {
        return bizType;
    }

    /**
     * Sets the value of bizType.
     *
     * @param bizType bizType
     */
    public void setBizType(Integer bizType) {
        this.bizType = bizType;
    }

    /**
     * Gets the value of blockChainContent.
     *
     * @return the value of blockChainContent.
     */
    public String getBlockChainContent() {
        return blockChainContent;
    }

    /**
     * Sets the value of blockChainContent.
     *
     * @param blockChainContent blockChainContent
     */
    public void setBlockChainContent(String blockChainContent) {
        this.blockChainContent = blockChainContent;
    }

    /**
     * Gets the value of blockChainHash.
     *
     * @return the value of blockChainHash.
     */
    public String getBlockChainHash() {
        return blockChainHash;
    }

    /**
     * Sets the value of blockChainHash.
     *
     * @param blockChainHash blockChainHash
     */
    public void setBlockChainHash(String blockChainHash) {
        this.blockChainHash = blockChainHash;
    }

    /**
     * Gets the value of extDetailContent.
     *
     * @return the value of extDetailContent.
     */
    public String getExtDetailContent() {
        return extDetailContent;
    }

    /**
     * Sets the value of extDetailContent.
     *
     * @param extDetailContent extDetailContent
     */
    public void setExtDetailContent(String extDetailContent) {
        this.extDetailContent = extDetailContent;
    }

    /**
     * Gets the value of extDetailHash.
     *
     * @return the value of extDetailHash.
     */
    public String getExtDetailHash() {
        return extDetailHash;
    }

    /**
     * Sets the value of extDetailHash.
     *
     * @param extDetailHash extDetailHash
     */
    public void setExtDetailHash(String extDetailHash) {
        this.extDetailHash = extDetailHash;
    }

    /**
     * Gets the value of blockChainStatus.
     *
     * @return the value of blockChainStatus.
     */
    public Integer getBlockChainStatus() {
        return blockChainStatus;
    }

    /**
     * Sets the value of blockChainStatus.
     *
     * @param blockChainStatus blockChainStatus
     */
    public void setBlockChainStatus(Integer blockChainStatus) {
        this.blockChainStatus = blockChainStatus;
    }

    /**
     * Gets the value of txId.
     *
     * @return the value of txId.
     */
    public String getTxId() {
        return txId;
    }

    /**
     * Sets the value of txId.
     *
     * @param txId txId
     */
    public void setTxId(String txId) {
        this.txId = txId;
    }

    /**
     * Gets the value of remark.
     *
     * @return the value of remark.
     */
    public String getRemark() {
        return remark;
    }

    /**
     * Sets the value of remark.
     *
     * @param remark remark
     */
    public void setRemark(String remark) {
        this.remark = remark;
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