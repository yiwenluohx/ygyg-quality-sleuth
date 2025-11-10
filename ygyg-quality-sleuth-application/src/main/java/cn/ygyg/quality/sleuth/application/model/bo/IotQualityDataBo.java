package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;
import java.util.Date;

/**
 * 报文列表消息展示
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/2/17 10:43
 * @menu 报文列表消息展示
 */
public class IotQualityDataBo implements Serializable {
    private String uuid;
    private String companyCode;
    private Long enterpriseId;
    private String companyName;
    private String categoryCode;
    private String categoryName;
    private String scenario;
    private String dataSource;
    private String qualityControlCode;
    private String qualityControlScenario;
    /**
     * sn编码
     */
    private String sn;
    /**
     * 集团追溯码
     */
    private String ennCode;
    /**
     * 原材料批次号
     */
    private String rawMaterialBatchNo;
    /**
     * 原材料批次号
     */
    private String scheduleBatchNumber;

    private Date createTime;

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getCompanyCode() {
        return companyCode;
    }

    public void setCompanyCode(String companyCode) {
        this.companyCode = companyCode;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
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

    public String getScenario() {
        return scenario;
    }

    public void setScenario(String scenario) {
        this.scenario = scenario;
    }

    public String getDataSource() {
        return dataSource;
    }

    public void setDataSource(String dataSource) {
        this.dataSource = dataSource;
    }

    public String getQualityControlCode() {
        return qualityControlCode;
    }

    public void setQualityControlCode(String qualityControlCode) {
        this.qualityControlCode = qualityControlCode;
    }

    public String getQualityControlScenario() {
        return qualityControlScenario;
    }

    public void setQualityControlScenario(String qualityControlScenario) {
        this.qualityControlScenario = qualityControlScenario;
    }

    public String getSn() {
        return sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
    }

    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }

    public String getRawMaterialBatchNo() {
        return rawMaterialBatchNo;
    }

    public void setRawMaterialBatchNo(String rawMaterialBatchNo) {
        this.rawMaterialBatchNo = rawMaterialBatchNo;
    }

    public String getScheduleBatchNumber() {
        return scheduleBatchNumber;
    }

    public void setScheduleBatchNumber(String scheduleBatchNumber) {
        this.scheduleBatchNumber = scheduleBatchNumber;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}
