package cn.ygyg.quality.sleuth.application.model.bo;

import javax.persistence.Column;
import java.io.Serializable;
import java.util.Date;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/7/19 17:54
 */
public class BrainCheckMsgBo implements Serializable {

    /**
     * 唯一类目编码
     *
     */
    private String categoryUniqueCode;
    /**
     * 类目名称
     */
    private String categoryName;
    /**
     * 报文序号
     */
    private String uuid;
    /**
     * 公司名称
     */
    private String companyName;
    /**
     * key值
     */
    private String checkKeyValue;
    /**
     * key值
     */
    private String checkKeyType;
    /**
     * 异常类型
     */
    private String errorType;
    /**
     * 错误信息
     */
    private String errorMsg;
    /**
     * 创建时间
     */
    private String createTime;

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCheckKeyValue() {
        return checkKeyValue;
    }

    public void setCheckKeyValue(String checkKeyValue) {
        this.checkKeyValue = checkKeyValue;
    }

    public String getCheckKeyType() {
        return checkKeyType;
    }

    public void setCheckKeyType(String checkKeyType) {
        this.checkKeyType = checkKeyType;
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

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}
