package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.quality.framework.core.pager.PagerModel;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Date;

/**
 * 物联信息列表查询
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/2/17 11:11
 * @menu 物联信息列表查询
 */
public class IotDataListParam extends PagerModel implements Serializable {

    @ApiModelProperty(value = "公司CODE")
    private String companyCode;

    @ApiModelProperty(value = "公司名称")
    private String companyName;

    @ApiModelProperty(value = "开始日期")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startTime;

    @ApiModelProperty(value = "结束日期")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endTime;

    @ApiModelProperty(value = "场景编码")
    private String qualityControlScenario;

    @ApiModelProperty(value = "（sn编码）产品序号")
    private String sn;

    @ApiModelProperty(value = "（追溯码）ennCode")
    private String ennCode;

    @ApiModelProperty(value = "原材料批次号")
    private String rawMaterialBatchNo;

    @ApiModelProperty(value = "生产批次号")
    private String scheduleBatchNumber;

    @ApiModelProperty(value = "类目code")
    private String categoryCode;

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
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

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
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
}
