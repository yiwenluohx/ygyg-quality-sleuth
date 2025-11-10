package cn.ygyg.quality.sleuth.application.model.bo;

import java.util.Date;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/2/17 10:49
 * @menu
 */
public class IotQualityDataDetailBo {
    private String id;
    private String uuid;
    private String companyCode;
    private Long enterpriseId;
    private String companyName;
    private String categoryCode;
    private String categoryName;
    private String productCode;
    private String productName;
    private String scenario;
    private String companyType;
    private String dataSource;
    private String sn;
    private String ennCode;
    private String rawMaterialBatchNo;
    private String scheduleBatchNumber;
    private String qualityControlCode;
    private String qualityControlScenario;
    private String checkTime;
    private String testDeviceIp;
    private String testDeviceMac;
    private String checkItem;
    private String checkCode;
    private String checkResult;
    private String checkResultValue;
    private String checkResultValueUnit;
    private String state;
    private Date createTime;
    private Date updateTime;

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    public String getSn() {
        return sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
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

    public String getScenario() {
        return scenario;
    }

    public void setScenario(String scenario) {
        this.scenario = scenario;
    }

    public String getTestDeviceIp() {
        return testDeviceIp;
    }

    public void setTestDeviceIp(String testDeviceIp) {
        this.testDeviceIp = testDeviceIp;
    }

    public String getTestDeviceMac() {
        return testDeviceMac;
    }

    public void setTestDeviceMac(String testDeviceMac) {
        this.testDeviceMac = testDeviceMac;
    }

    public String getCheckItem() {
        return checkItem;
    }

    public void setCheckItem(String checkItem) {
        this.checkItem = checkItem;
    }

    public String getCheckCode() {
        return checkCode;
    }

    public void setCheckCode(String checkCode) {
        this.checkCode = checkCode;
    }

    public String getCheckResult() {
        return checkResult;
    }

    public void setCheckResult(String checkResult) {
        this.checkResult = checkResult;
    }

    public String getCheckResultValue() {
        return checkResultValue;
    }

    public void setCheckResultValue(String checkResultValue) {
        this.checkResultValue = checkResultValue;
    }

    public String getCheckResultValueUnit() {
        return checkResultValueUnit;
    }

    public void setCheckResultValueUnit(String checkResultValueUnit) {
        this.checkResultValueUnit = checkResultValueUnit;
    }

    public String getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(String checkTime) {
        this.checkTime = checkTime;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCompanyType() {
        return companyType;
    }

    public void setCompanyType(String companyType) {
        this.companyType = companyType;
    }

    public String getDataSource() {
        return dataSource;
    }

    public void setDataSource(String dataSource) {
        this.dataSource = dataSource;
    }

    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }
}
