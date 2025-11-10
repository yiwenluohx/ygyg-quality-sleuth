package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_check_template - SleuthCheckTemplate
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/23 09:56
 */
@Table(name = "sleuth_check_template")
public class SleuthCheckTemplate extends BasePo {

    public static final String TABLE_ALIAS = "SleuthCheckTemplate";

    /**
     * 模版ID
     * Code generator automatic generation
     */
    @Id
    @Column(name = "template_id")
    private Long templateId;
    /**
     * 模版名称
     * Code generator automatic generation
     */
    @Column(name = "template_name")
    private String templateName;
    /**
     * 行业标签code
     * Code generator automatic generation
     */
    @Column(name = "biz_tag_code")
    private String bizTagCode;
    /**
     * 行业标签名称
     * Code generator automatic generation
     */
    @Column(name = "biz_tag_name")
    private String bizTagName;
    /**
     * 品类标签code
     * Code generator automatic generation
     */
    @Column(name = "class_tag_code")
    private String classTagCode;
    /**
     * 品类标签名称
     * Code generator automatic generation
     */
    @Column(name = "class_tag_name")
    private String classTagName;
    /**
     * 状态: 0待生效 1已生效
     * Code generator automatic generation
     */
    @Column(name = "state")
    private Integer state;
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
     * Gets the value of templateId.
     *
     * @return the value of templateId.
     */
    public Long getTemplateId() {
        return templateId;
    }

    /**
     * Sets the value of templateId.
     *
     * @param templateId templateId
     */
    public void setTemplateId(Long templateId) {
        this.templateId = templateId;
    }

    /**
     * Gets the value of templateName.
     *
     * @return the value of templateName.
     */
    public String getTemplateName() {
        return templateName;
    }

    /**
     * Sets the value of templateName.
     *
     * @param templateName templateName
     */
    public void setTemplateName(String templateName) {
        this.templateName = templateName;
    }

    /**
     * Gets the value of bizTagCode.
     *
     * @return the value of bizTagCode.
     */
    public String getBizTagCode() {
        return bizTagCode;
    }

    /**
     * Sets the value of bizTagCode.
     *
     * @param bizTagCode bizTagCode
     */
    public void setBizTagCode(String bizTagCode) {
        this.bizTagCode = bizTagCode;
    }

    /**
     * Gets the value of bizTagName.
     *
     * @return the value of bizTagName.
     */
    public String getBizTagName() {
        return bizTagName;
    }

    /**
     * Sets the value of bizTagName.
     *
     * @param bizTagName bizTagName
     */
    public void setBizTagName(String bizTagName) {
        this.bizTagName = bizTagName;
    }

    /**
     * Gets the value of classTagCode.
     *
     * @return the value of classTagCode.
     */
    public String getClassTagCode() {
        return classTagCode;
    }

    /**
     * Sets the value of classTagCode.
     *
     * @param classTagCode classTagCode
     */
    public void setClassTagCode(String classTagCode) {
        this.classTagCode = classTagCode;
    }

    /**
     * Gets the value of classTagName.
     *
     * @return the value of classTagName.
     */
    public String getClassTagName() {
        return classTagName;
    }

    /**
     * Sets the value of classTagName.
     *
     * @param classTagName classTagName
     */
    public void setClassTagName(String classTagName) {
        this.classTagName = classTagName;
    }

    /**
     * Gets the value of state.
     *
     * @return the value of state.
     */
    public Integer getState() {
        return state;
    }

    /**
     * Sets the value of state.
     *
     * @param state state
     */
    public void setState(Integer state) {
        this.state = state;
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