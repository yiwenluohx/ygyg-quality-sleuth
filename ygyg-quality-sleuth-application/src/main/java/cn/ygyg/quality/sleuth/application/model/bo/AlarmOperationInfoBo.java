package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;
import java.util.List;

/**
 * 工商业报警器运营信息
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2023/6/7 11:02
 * @menu 工商业报警器运营信息
 */
public class AlarmOperationInfoBo implements Serializable {

    /** 追溯码 */
    private String traceCode;

    /** 管理主体 */
    private String managementSubject;

    /** 项目名称 */
    private String projectName;

    /** 客户名称 */
    private String customerName;

    /** 安装位置 */
    private String installPosition;

    /** 安装日期 */
    private String installDate;

    /** 联系人 */
    private List<Contact> contacts;

    public static class Contact {
        /** 联系人姓名 */
        private String name;

        /** 联系电话 */
        private String phone;

        public Contact() {
        }

        public Contact(String name, String phone) {
            this.name = name;
            this.phone = phone;
        }

        /**
         * Gets the value of name. *
         *
         * @return the value of name
         */
        public String getName() {
            return name;
        }

        /**
         * Sets the name.
         *
         * <p>You can use getName() to get the value of name</p>
         *
         * @param name name
         */
        public void setName(String name) {
            this.name = name;
        }

        /**
         * Gets the value of phone. *
         *
         * @return the value of phone
         */
        public String getPhone() {
            return phone;
        }

        /**
         * Sets the phone.
         *
         * <p>You can use getPhone() to get the value of phone</p>
         *
         * @param phone phone
         */
        public void setPhone(String phone) {
            this.phone = phone;
        }
    }

    /**
     * Gets the value of traceCode. *
     *
     * @return the value of traceCode
     */
    public String getTraceCode() {
        return traceCode;
    }

    /**
     * Sets the traceCode.
     *
     * <p>You can use getTraceCode() to get the value of traceCode</p>
     *
     * @param traceCode traceCode
     */
    public void setTraceCode(String traceCode) {
        this.traceCode = traceCode;
    }

    /**
     * Gets the value of managementSubject. *
     *
     * @return the value of managementSubject
     */
    public String getManagementSubject() {
        return managementSubject;
    }

    /**
     * Sets the managementSubject.
     *
     * <p>You can use getManagementSubject() to get the value of managementSubject</p>
     *
     * @param managementSubject managementSubject
     */
    public void setManagementSubject(String managementSubject) {
        this.managementSubject = managementSubject;
    }

    /**
     * Gets the value of projectName. *
     *
     * @return the value of projectName
     */
    public String getProjectName() {
        return projectName;
    }

    /**
     * Sets the projectName.
     *
     * <p>You can use getProjectName() to get the value of projectName</p>
     *
     * @param projectName projectName
     */
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    /**
     * Gets the value of customerName. *
     *
     * @return the value of customerName
     */
    public String getCustomerName() {
        return customerName;
    }

    /**
     * Sets the customerName.
     *
     * <p>You can use getCustomerName() to get the value of customerName</p>
     *
     * @param customerName customerName
     */
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    /**
     * Gets the value of installPosition. *
     *
     * @return the value of installPosition
     */
    public String getInstallPosition() {
        return installPosition;
    }

    /**
     * Sets the installPosition.
     *
     * <p>You can use getInstallPosition() to get the value of installPosition</p>
     *
     * @param installPosition installPosition
     */
    public void setInstallPosition(String installPosition) {
        this.installPosition = installPosition;
    }

    /**
     * Gets the value of installDate. *
     *
     * @return the value of installDate
     */
    public String getInstallDate() {
        return installDate;
    }

    /**
     * Sets the installDate.
     *
     * <p>You can use getInstallDate() to get the value of installDate</p>
     *
     * @param installDate installDate
     */
    public void setInstallDate(String installDate) {
        this.installDate = installDate;
    }

    /**
     * Gets the value of contacts. *
     *
     * @return the value of contacts
     */
    public List<Contact> getContacts() {
        return contacts;
    }

    /**
     * Sets the contacts.
     *
     * <p>You can use getContacts() to get the value of contacts</p>
     *
     * @param contacts contacts
     */
    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }
}
