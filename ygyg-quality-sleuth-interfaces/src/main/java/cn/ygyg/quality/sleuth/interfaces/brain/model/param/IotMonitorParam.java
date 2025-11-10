package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.quality.framework.core.pager.PagerModel;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 生产阶段报文查询参数
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2023/7/19 17:11
 * @menu 物联数据监控列表
 */
public class IotMonitorParam extends PagerModel implements Serializable {

    @ApiModelProperty(value = "公司名称")
    private String companyName;

    @ApiModelProperty(value = "类目唯一编码")
    private String categoryUniqueCode;

    @ApiModelProperty(value = "开始日期")
    private String startTime;

    @ApiModelProperty(value = "结束日期")
    private String endTime;

    @ApiModelProperty(value = "报文序号")
    private String uuId;

    @ApiModelProperty(value = "报文检测类型")
    private String checkKeyType;

    @ApiModelProperty(value = "报文检测值")
    private String checkKeyValue;

    @ApiModelProperty(value = "异常类型")
    private String errorType ;

    @ApiModelProperty(value = "异常说明")
    private String errorMsg;


    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getUuId() {
        return uuId;
    }

    public void setUuId(String uuId) {
        this.uuId = uuId;
    }

    public String getCheckKeyType() {
        return checkKeyType;
    }

    public void setCheckKeyType(String checkKeyType) {
        this.checkKeyType = checkKeyType;
    }

    public String getCheckKeyValue() {
        return checkKeyValue;
    }

    public void setCheckKeyValue(String checkKeyValue) {
        this.checkKeyValue = checkKeyValue;
    }

    public String getErrorType() {
        return errorType;
    }

    public void setErrorType(String errorType) {
        this.errorType = errorType;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }
}
