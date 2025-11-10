package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.quality.framework.core.pager.PagerModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.List;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/7/19 17:34
 */
public class IotMonitorCmd extends PagerModel implements Serializable {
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
    private List<Integer> errorTypes ;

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

    public List<Integer> getErrorTypes() {
        return errorTypes;
    }

    public void setErrorTypes(List<Integer> errorTypes) {
        this.errorTypes = errorTypes;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }
}
