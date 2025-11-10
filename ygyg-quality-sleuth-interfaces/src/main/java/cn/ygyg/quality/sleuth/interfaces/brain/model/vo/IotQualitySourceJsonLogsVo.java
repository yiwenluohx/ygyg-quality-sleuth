package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;
import java.util.Date;

/**
 * 大数据平台预处理列表展示
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/7/19 17:08
 * @menu 大数据平台预处理列表展示
 */
public class IotQualitySourceJsonLogsVo implements Serializable {
    /**
     * 主键
     */
    private Long id;
    /**
     *  报文序号
     */
    private String uuid;

    /**
     * 企业Id
     */
    private Long enterpriseId;

    /**
     * 企业编码
     */
    private String companyCode;
    /**
     * 企业名称
     */
    private String companyName;
    /**
     * 类目编码
     */
    private String categoryCode;
    /**
     * 类目名称
     */
    private String categoryName;
    /**
     * 质量控制子场景（质控项）
     */
    private String qualityControlScenario;
    /**
     * 质量控制子场景CODE
     */
    private String qualityControlCode;
    /**
     * 异常类型
     */
    private String errorType;
    /**
     * 创建日期
     */
    private Date createTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getCompanyCode() {
        return companyCode;
    }

    public void setCompanyCode(String companyCode) {
        this.companyCode = companyCode;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getQualityControlScenario() {
        return qualityControlScenario;
    }

    public void setQualityControlScenario(String qualityControlScenario) {
        this.qualityControlScenario = qualityControlScenario;
    }

    public String getQualityControlCode() {
        return qualityControlCode;
    }

    public void setQualityControlCode(String qualityControlCode) {
        this.qualityControlCode = qualityControlCode;
    }

    public String getErrorType() {
        return errorType;
    }

    public void setErrorType(String errorType) {
        this.errorType = errorType;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}
