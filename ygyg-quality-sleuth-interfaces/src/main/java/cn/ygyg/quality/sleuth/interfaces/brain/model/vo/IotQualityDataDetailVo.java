package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.util.Date;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/2/17 10:49
 * @menu
 */
public class IotQualityDataDetailVo {
    /**
     * 主键
     * Code generator automatic generation
     */
    private String id;
    /**
     * 场景唯一标识
     * Code generator automatic generation
     */
    private String uuid;
    /**
     * XYX企业ID
     * Code generator automatic generation
     */
    private String companyCode;
    /**
     * 智采企业ID
     * Code generator automatic generation
     */
    private Long enterpriseId;
    /**
     * 企业名称
     * Code generator automatic generation
     */
    private String companyName;
    /**
     * 类目编码
     * Code generator automatic generation
     */
    private String categoryCode;
    /**
     * 类目名称
     * Code generator automatic generation
     */
    private String categoryName;
    /**
     * 产品编码
     * Code generator automatic generation
     */
    private String productCode;
    /**
     * 产品名称
     * Code generator automatic generation
     */
    private String productName;
    /**
     * sn编码
     * Code generator automatic generation
     */
    private String sn;
    /**
     * 新奥追溯码
     * Code generator automatic generation
     */
    private String ennCode;
    /**
     * 原材料生产批次
     * Code generator automatic generation
     */
    private String rawMaterialBatchNo;
    /**
     * 生产批次
     * Code generator automatic generation
     */
    private String scheduleBatchNumber;
    /**
     * 质控场景
     * Code generator automatic generation
     */
    private String scenario;
    /**
     * 公司类型:供应商-GYS,采购商-CGS
     * Code generator automatic generation
     */
    private String companyType;
    /**
     * 数据源:IOT,MES
     * Code generator automatic generation
     */
    private String dataSource;
    /**
     * Code generator automatic generation
     */
    private String scenarioCode;
    /**
     * 质控子场景编码
     * Code generator automatic generation
     */
    private String qualityControlCode;
    /**
     * 质控子场景
     * Code generator automatic generation
     */
    private String qualityControlScenario;
    /**
     * 设备IP
     * Code generator automatic generation
     */
    private String testDeviceIp;
    /**
     * 设备MAC
     * Code generator automatic generation
     */
    private String testDeviceMac;
    /**
     * 检测项名称
     * Code generator automatic generation
     */
    private String checkItem;
    /**
     * 检测项编码
     * Code generator automatic generation
     */
    private String checkCode;
    /**
     * 检测项结果
     * Code generator automatic generation
     */
    private String checkResult;
    /**
     * 检测值
     * Code generator automatic generation
     */
    private String checkResultValue;
    /**
     * 检测值单位
     * Code generator automatic generation
     */
    private String checkResultValueUnit;
    /**
     * 检测时间
     * Code generator automatic generation
     */
    private String checkTime;
    /**
     * 是否已下发质控 0：默认已接收，1：已发送质控检测，2：质控检测已确认
     * Code generator automatic generation
     */
    private String state;
    /**
     * 创建时间
     * Code generator automatic generation
     */
    private Date createTime;
    /**
     * 修改时间
     * Code generator automatic generation
     */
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

    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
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

    public String getScenarioCode() {
        return scenarioCode;
    }

    public void setScenarioCode(String scenarioCode) {
        this.scenarioCode = scenarioCode;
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
}
