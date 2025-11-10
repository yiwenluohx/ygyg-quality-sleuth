package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * enterprise_standard_apply_opt - EnterpriseStandardApplyOpt
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/11 10:03
 */
@Table(name = "enterprise_standard_apply_opt")
public class EnterpriseStandardApplyOpt extends BasePo {

    public static final String TABLE_ALIAS = "EnterpriseStandardApplyOpt";

    /**
     * 日志ID
     * Code generator automatic generation
     */
    @Id
    @Column(name = "opt_id")
    private Long optId;
    /**
     * 操作类型
     * Code generator automatic generation
     */
    @Column(name = "opt_type")
    private Integer optType;
    /**
     * 操作内容
     * Code generator automatic generation
     */
    @Column(name = "opt_content")
    private String optContent;
    /**
     * 企业标准申请Id
     * Code generator automatic generation
     */
    @Column(name = "enterprise_standard_apply_id")
    private Long enterpriseStandardApplyId;
    /**
     * 删除标志：0：未删除，1：已删除
     * Code generator automatic generation
     */
    @Column(name = "delete_flag")
    private Integer deleteFlag;
    /**
     * 创建人ID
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
     * Gets the value of optId.
     *
     * @return the value of optId.
     */
    public Long getOptId() {
        return optId;
    }

    /**
     * Sets the value of optId.
     *
     * @param optId optId
     */
    public void setOptId(Long optId) {
        this.optId = optId;
    }

    /**
     * Gets the value of optType.
     *
     * @return the value of optType.
     */
    public Integer getOptType() {
        return optType;
    }

    /**
     * Sets the value of optType.
     *
     * @param optType optType
     */
    public void setOptType(Integer optType) {
        this.optType = optType;
    }

    /**
     * Gets the value of optContent.
     *
     * @return the value of optContent.
     */
    public String getOptContent() {
        return optContent;
    }

    /**
     * Sets the value of optContent.
     *
     * @param optContent optContent
     */
    public void setOptContent(String optContent) {
        this.optContent = optContent;
    }

    /**
     * Gets the value of enterpriseStandardApplyId.
     *
     * @return the value of enterpriseStandardApplyId.
     */
    public Long getEnterpriseStandardApplyId() {
        return enterpriseStandardApplyId;
    }

    /**
     * Sets the value of enterpriseStandardApplyId.
     *
     * @param enterpriseStandardApplyId enterpriseStandardApplyId
     */
    public void setEnterpriseStandardApplyId(Long enterpriseStandardApplyId) {
        this.enterpriseStandardApplyId = enterpriseStandardApplyId;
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