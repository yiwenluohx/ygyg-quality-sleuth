package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_check_plan_node - SleuthCheckPlanNode
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/29 14:43
 */
@Table(name = "sleuth_check_plan_node")
public class SleuthCheckPlanNode extends BasePo {

    public static final String TABLE_ALIAS = "SleuthCheckPlanNode";

    /**
     * 方案节点主键ID
     * Code generator automatic generation
     */
    @Id
    @Column(name = "plan_node_id")
    private Long planNodeId;
    /**
     * 模版ID
     * Code generator automatic generation
     */
    @Column(name = "plan_id")
    private Long planId;
    /**
     * 节点名称
     * Code generator automatic generation
     */
    @Column(name = "plan_node_name")
    private String planNodeName;
    /**
     * 排序编号
     * Code generator automatic generation
     */
    @Column(name = "sort_no")
    private Integer sortNo;
    /**
     * 节点等级 0场景 1模块
     * Code generator automatic generation
     */
    @Column(name = "node_level")
    private Integer nodeLevel;
    /**
     * 节点类型 0实时监控 1实验监控
     * Code generator automatic generation
     */
    @Column(name = "node_type")
    private Integer nodeType;
    /**
     * 父级节点id
     * Code generator automatic generation
     */
    @Column(name = "parent_node_id")
    private Long parentNodeId;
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
     * Gets the value of planNodeId.
     *
     * @return the value of planNodeId.
     */
    public Long getPlanNodeId() {
        return planNodeId;
    }

    /**
     * Sets the value of planNodeId.
     *
     * @param planNodeId planNodeId
     */
    public void setPlanNodeId(Long planNodeId) {
        this.planNodeId = planNodeId;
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
     * Gets the value of planNodeName.
     *
     * @return the value of planNodeName.
     */
    public String getPlanNodeName() {
        return planNodeName;
    }

    /**
     * Sets the value of planNodeName.
     *
     * @param planNodeName planNodeName
     */
    public void setPlanNodeName(String planNodeName) {
        this.planNodeName = planNodeName;
    }

    /**
     * Gets the value of sortNo.
     *
     * @return the value of sortNo.
     */
    public Integer getSortNo() {
        return sortNo;
    }

    /**
     * Sets the value of sortNo.
     *
     * @param sortNo sortNo
     */
    public void setSortNo(Integer sortNo) {
        this.sortNo = sortNo;
    }

    /**
     * Gets the value of nodeLevel.
     *
     * @return the value of nodeLevel.
     */
    public Integer getNodeLevel() {
        return nodeLevel;
    }

    /**
     * Sets the value of nodeLevel.
     *
     * @param nodeLevel nodeLevel
     */
    public void setNodeLevel(Integer nodeLevel) {
        this.nodeLevel = nodeLevel;
    }

    /**
     * Gets the value of nodeType.
     *
     * @return the value of nodeType.
     */
    public Integer getNodeType() {
        return nodeType;
    }

    /**
     * Sets the value of nodeType.
     *
     * @param nodeType nodeType
     */
    public void setNodeType(Integer nodeType) {
        this.nodeType = nodeType;
    }

    /**
     * Gets the value of parentNodeId.
     *
     * @return the value of parentNodeId.
     */
    public Long getParentNodeId() {
        return parentNodeId;
    }

    /**
     * Sets the value of parentNodeId.
     *
     * @param parentNodeId parentNodeId
     */
    public void setParentNodeId(Long parentNodeId) {
        this.parentNodeId = parentNodeId;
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