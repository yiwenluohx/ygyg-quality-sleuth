package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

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
public class IotQualityDataVo implements Serializable {
    @ApiModelProperty(value = "报文序号")
    private String uuid;
    @ApiModelProperty(value = "公司编码")
    private String companyCode;
    @ApiModelProperty(value = "企业ID")
    private Long enterpriseId;
    @ApiModelProperty(value = "公司名称")
    private String companyName;
    @ApiModelProperty(value = "类目编码")
    private String categoryCode;
    @ApiModelProperty(value = "类目名称")
    private String categoryName;
//    @ApiModelProperty(value = "物联场景")
//    private String scenario;
//    @ApiModelProperty(value = "数据源")
//    private String dataSource;
    @ApiModelProperty(value = "质量控制子场景编码")
    private String qualityControlCode;
    @ApiModelProperty(value = "质量控制子场景")
    private String qualityControlScenario;
    @ApiModelProperty(value = "（sn编码）产品序号")
    private String sn;
    @ApiModelProperty(value = "ennCode")
    private String ennCode;
    @ApiModelProperty(value = "原材料批次号")
    private String rawMaterialBatchNo;
    @ApiModelProperty(value = "生产批次号")
    private String scheduleBatchNumber;
    @ApiModelProperty(value = "创建时间")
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

//    public String getScenario() {
//        return scenario;
//    }
//
//    public void setScenario(String scenario) {
//        this.scenario = scenario;
//    }
//
//    public String getDataSource() {
//        return dataSource;
//    }
//
//    public void setDataSource(String dataSource) {
//        this.dataSource = dataSource;
//    }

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
