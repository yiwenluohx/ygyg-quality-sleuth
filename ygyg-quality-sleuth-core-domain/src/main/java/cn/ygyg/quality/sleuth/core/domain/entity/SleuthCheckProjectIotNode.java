package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_check_project_iot_node - SleuthCheckProjectIotNode
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/06 17:01
 */
@Table(name = "sleuth_check_project_iot_node")
public class SleuthCheckProjectIotNode extends BasePo {

    public static final String TABLE_ALIAS = "SleuthCheckProjectIotNode";

    /**
     * 实例物联网节点ID
     * Code generator automatic generation
     */
    @Id
    @Column(name = "iot_node_id")
    private Long iotNodeId;
    /**
     * 实例主键
     * Code generator automatic generation
     */
    @Column(name = "project_id")
    private Long projectId;
    /**
     * 排序编号
     * Code generator automatic generation
     */
    @Column(name = "sort_no")
    private Integer sortNo;
    /**
     * 场景ID
     * Code generator automatic generation
     */
    @Column(name = "plan_node_id")
    private Long planNodeId;
    /**
     * 节点等级 0场景 1设备 2质检项
     * Code generator automatic generation
     */
    @Column(name = "iot_node_level")
    private Integer iotNodeLevel;
    /**
     * 节点名称
     * Code generator automatic generation
     */
    @Column(name = "iot_node_name")
    private String iotNodeName;
    /**
     * 业务主键ID,level1是设备ID,level2实测值Code
     * Code generator automatic generation
     */
    @Column(name = "biz_code")
    private String bizCode;
    /**
     * 业务描述,level1是设备,level2实测值
     * Code generator automatic generation
     */
    @Column(name = "biz_name")
    private String bizName;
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
     * Gets the value of iotNodeId.
     *
     * @return the value of iotNodeId.
     */
    public Long getIotNodeId() {
        return iotNodeId;
    }

    /**
     * Sets the value of iotNodeId.
     *
     * @param iotNodeId iotNodeId
     */
    public void setIotNodeId(Long iotNodeId) {
        this.iotNodeId = iotNodeId;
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
     * Gets the value of iotNodeLevel.
     *
     * @return the value of iotNodeLevel.
     */
    public Integer getIotNodeLevel() {
        return iotNodeLevel;
    }

    /**
     * Sets the value of iotNodeLevel.
     *
     * @param iotNodeLevel iotNodeLevel
     */
    public void setIotNodeLevel(Integer iotNodeLevel) {
        this.iotNodeLevel = iotNodeLevel;
    }

    /**
     * Gets the value of iotNodeName.
     *
     * @return the value of iotNodeName.
     */
    public String getIotNodeName() {
        return iotNodeName;
    }

    /**
     * Sets the value of iotNodeName.
     *
     * @param iotNodeName iotNodeName
     */
    public void setIotNodeName(String iotNodeName) {
        this.iotNodeName = iotNodeName;
    }

    /**
     * Gets the value of bizCode.
     *
     * @return the value of bizCode.
     */
    public String getBizCode() {
        return bizCode;
    }

    /**
     * Sets the value of bizCode.
     *
     * @param bizCode bizCode
     */
    public void setBizCode(String bizCode) {
        this.bizCode = bizCode;
    }

    /**
     * Gets the value of bizName.
     *
     * @return the value of bizName.
     */
    public String getBizName() {
        return bizName;
    }

    /**
     * Sets the value of bizName.
     *
     * @param bizName bizName
     */
    public void setBizName(String bizName) {
        this.bizName = bizName;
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