package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.List;

/**
 * 运营信息
 *
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2023/6/7 14:54
 * @menu 运营信息
 */
public class OperationInfoVo implements Serializable {

    /**
     * 运营主体/使用方
     */
    @ApiModelProperty(value = "运营主体/使用方")
    private String operationMainBody;
    /**
     * 客户名称
     */
    @ApiModelProperty(value = "客户名称")
    private String customerName;
    /**
     * 安装日期/应用时间
     */
    @ApiModelProperty(value = "安装日期/应用时间")
    private String installDate;
    /**
     * 追溯码
     */
    @ApiModelProperty(value = "追溯码")
    private String traceCode;
    /**
     * 生产批号
     */
    @ApiModelProperty(value = "生产批号")
    private String batchNo;
    /**
     * 项目名称/商品应用信息
     */
    @ApiModelProperty(value = "项目名称/商品应用信息")
    private String projectName;
    /**
     * 安装位置
     */
    @ApiModelProperty(value = "安装位置")
    private String installLocation;
    /**
     * 联系人信息
     */
    @ApiModelProperty(value = "联系人信息")
    private List<ContactUserInfo> contactInformation;

    /**
     * Gets the value of batchNo
     *
     * @return the value of batchNo
     */
    public String getBatchNo() {
        return batchNo;
    }

    /**
     * Sets the batchNo
     * <p>You can use getBatchNo() to get the value of batchNo</p>
     *
     * @param batchNo batchNo
     */
    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public static class ContactUserInfo {
        /**
         * 姓名
         */
        @ApiModelProperty(value = "姓名")
        private String userName;
        /**
         * 手机号
         */
        @ApiModelProperty(value = "手机号")
        private String mobile;

        /**
         * Gets the value of userName
         *
         * @return the value of userName
         */
        public String getUserName() {
            return userName;
        }

        /**
         * Sets the userName
         * <p>You can use getUserName() to get the value of userName</p>
         *
         * @param userName userName
         */
        public void setUserName(String userName) {
            this.userName = userName;
        }

        /**
         * Gets the value of mobile
         *
         * @return the value of mobile
         */
        public String getMobile() {
            return mobile;
        }

        /**
         * Sets the mobile
         * <p>You can use getMobile() to get the value of mobile</p>
         *
         * @param mobile mobile
         */
        public void setMobile(String mobile) {
            this.mobile = mobile;
        }
    }

    /**
     * Gets the value of operationMainBody
     *
     * @return the value of operationMainBody
     */
    public String getOperationMainBody() {
        return operationMainBody;
    }

    /**
     * Sets the operationMainBody
     * <p>You can use getOperationMainBody() to get the value of operationMainBody</p>
     *
     * @param operationMainBody operationMainBody
     */
    public void setOperationMainBody(String operationMainBody) {
        this.operationMainBody = operationMainBody;
    }

    /**
     * Gets the value of customerName
     *
     * @return the value of customerName
     */
    public String getCustomerName() {
        return customerName;
    }

    /**
     * Sets the customerName
     * <p>You can use getCustomerName() to get the value of customerName</p>
     *
     * @param customerName customerName
     */
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    /**
     * Gets the value of installDate
     *
     * @return the value of installDate
     */
    public String getInstallDate() {
        return installDate;
    }

    /**
     * Sets the installDate
     * <p>You can use getInstallDate() to get the value of installDate</p>
     *
     * @param installDate installDate
     */
    public void setInstallDate(String installDate) {
        this.installDate = installDate;
    }

    /**
     * Gets the value of traceCode
     *
     * @return the value of traceCode
     */
    public String getTraceCode() {
        return traceCode;
    }

    /**
     * Sets the traceCode
     * <p>You can use getTraceCode() to get the value of traceCode</p>
     *
     * @param traceCode traceCode
     */
    public void setTraceCode(String traceCode) {
        this.traceCode = traceCode;
    }

    /**
     * Gets the value of projectName
     *
     * @return the value of projectName
     */
    public String getProjectName() {
        return projectName;
    }

    /**
     * Sets the projectName
     * <p>You can use getProjectName() to get the value of projectName</p>
     *
     * @param projectName projectName
     */
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    /**
     * Gets the value of installLocation
     *
     * @return the value of installLocation
     */
    public String getInstallLocation() {
        return installLocation;
    }

    /**
     * Sets the installLocation
     * <p>You can use getInstallLocation() to get the value of installLocation</p>
     *
     * @param installLocation installLocation
     */
    public void setInstallLocation(String installLocation) {
        this.installLocation = installLocation;
    }

    /**
     * Gets the value of contactInformation
     *
     * @return the value of contactInformation
     */
    public List<ContactUserInfo> getContactInformation() {
        return contactInformation;
    }

    /**
     * Sets the contactInformation
     * <p>You can use getContactInformation() to get the value of contactInformation</p>
     *
     * @param contactInformation contactInformation
     */
    public void setContactInformation(List<ContactUserInfo> contactInformation) {
        this.contactInformation = contactInformation;
    }
}
