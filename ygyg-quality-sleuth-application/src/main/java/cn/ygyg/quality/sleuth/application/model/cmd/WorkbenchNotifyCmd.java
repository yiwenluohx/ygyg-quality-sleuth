package cn.ygyg.quality.sleuth.application.model.cmd;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * 发送工作台通知参数对象
 *
 * @author G.X
 * @version 1.0.0
 * @date: 2022/8/2 13:56
 * @menu 发送工作台通知参数对象
 */
public class WorkbenchNotifyCmd implements Serializable {

    /**
     * 通知名称（必填，暂定最大8字符）
     */
    @NotBlank(message = "通知名称不能为空")
    private String notifyName;

    /**
     * 通知内容（暂定最大500字符）
     */
    private String notifyContent;

    /**
     * PC待办URL（不包含域名的相对地址，暂定最大300字符，各个业务跳转详情的PC端URL）
     */
    private String pcTodoUrl;

    /**
     * APP待办URL（不包含域名的相对地址，暂定最大300字符，各个业务跳转详情的APP端URL）
     */
    private String appTodoUrl;

    /**
     * 企业名称（必填，单据所属企业，暂定最大200字符）
     */
    @NotBlank(message = "企业名称不能为空")
    private String enterpriseName;

    /**
     * 业务编码（组件编码或系统功能编码）（必填，暂定最大50字符）
     */
    @NotBlank(message = "业务编码不能为空")
    private String bizCode;

    /**
     * 业务数据ID（必填）
     */
    @NotNull(message = "业务数据ID不能为空")
    private Long bizDataId;

    /**
     * 角色类型ID（必填，通知接收人角色类型
     * 0：默认角色；1：场景owner；2：单据主理人；3：单据协同主理人；4：单据协同组成员；5：单据决策组成员；
     * 6：单据最终决策人；7：场景集授权确认人；8：企业管理员；9：专家；10：监督人；11：单据创建人；）
     */
    @NotNull(message = "角色类型ID不能为空")
    private Integer roleTypeId;

    /**
     * 业务数据ID的标签(bizCode、bizDataId、roleTypeId、bizDataIdTag四字段唯一，用来区分一条通知)
     */
    private String bizDataIdTag;

    /**
     * 业务类型（1-组件 2-系统功能）（必填）
     */
    @NotNull(message = "业务类型不能为空")
    private Integer bizType;

    /**
     * 操作企业ID（必填，单据所属企业，业务数据ID所属企业）
     */
    @NotNull(message = "操作企业ID不能为空")
    private Long operationEnterpriseId;

    /**
     * 操作人用户ID（必填，无操作人，传递0）
     */
    @NotNull(message = "操作人用户ID不能为空")
    private Long operationUserId;

    /**
     * 通知用户信息集合（必填）
     */
    @NotEmpty(message = "通知用户ID集合为空")
    private List<Long> userIdList;

    /**
     * Gets the value of notifyName. *
     *
     * @return the value of notifyName
     */
    public String getNotifyName() {
        return notifyName;
    }

    /**
     * Sets the notifyName.
     *
     * <p>You can use getNotifyName() to get the value of notifyName</p >
     *
     * @param notifyName notifyName
     */
    public void setNotifyName(String notifyName) {
        this.notifyName = notifyName;
    }

    /**
     * Gets the value of notifyContent. *
     *
     * @return the value of notifyContent
     */
    public String getNotifyContent() {
        return notifyContent;
    }

    /**
     * Sets the notifyContent.
     *
     * <p>You can use getNotifyContent() to get the value of notifyContent</p >
     *
     * @param notifyContent notifyContent
     */
    public void setNotifyContent(String notifyContent) {
        this.notifyContent = notifyContent;
    }

    /**
     * Gets the value of pcTodoUrl. *
     *
     * @return the value of pcTodoUrl
     */
    public String getPcTodoUrl() {
        return pcTodoUrl;
    }

    /**
     * Sets the pcTodoUrl.
     *
     * <p>You can use getPcTodoUrl() to get the value of pcTodoUrl</p >
     *
     * @param pcTodoUrl pcTodoUrl
     */
    public void setPcTodoUrl(String pcTodoUrl) {
        this.pcTodoUrl = pcTodoUrl;
    }

    /**
     * Gets the value of appTodoUrl. *
     *
     * @return the value of appTodoUrl
     */
    public String getAppTodoUrl() {
        return appTodoUrl;
    }

    /**
     * Sets the appTodoUrl.
     *
     * <p>You can use getAppTodoUrl() to get the value of appTodoUrl</p >
     *
     * @param appTodoUrl appTodoUrl
     */
    public void setAppTodoUrl(String appTodoUrl) {
        this.appTodoUrl = appTodoUrl;
    }

    /**
     * Gets the value of enterpriseName. *
     *
     * @return the value of enterpriseName
     */
    public String getEnterpriseName() {
        return enterpriseName;
    }

    /**
     * Sets the enterpriseName.
     *
     * <p>You can use getEnterpriseName() to get the value of enterpriseName</p >
     *
     * @param enterpriseName enterpriseName
     */
    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    /**
     * Gets the value of bizCode. *
     *
     * @return the value of bizCode
     */
    public String getBizCode() {
        return bizCode;
    }

    /**
     * Sets the bizCode.
     *
     * <p>You can use getBizCode() to get the value of bizCode</p >
     *
     * @param bizCode bizCode
     */
    public void setBizCode(String bizCode) {
        this.bizCode = bizCode;
    }

    /**
     * Gets the value of bizDataId. *
     *
     * @return the value of bizDataId
     */
    public Long getBizDataId() {
        return bizDataId;
    }

    /**
     * Sets the bizDataId.
     *
     * <p>You can use getBizDataId() to get the value of bizDataId</p >
     *
     * @param bizDataId bizDataId
     */
    public void setBizDataId(Long bizDataId) {
        this.bizDataId = bizDataId;
    }

    /**
     * Gets the value of roleTypeId. *
     *
     * @return the value of roleTypeId
     */
    public Integer getRoleTypeId() {
        return roleTypeId;
    }

    /**
     * Sets the roleTypeId.
     *
     * <p>You can use getRoleTypeId() to get the value of roleTypeId</p >
     *
     * @param roleTypeId roleTypeId
     */
    public void setRoleTypeId(Integer roleTypeId) {
        this.roleTypeId = roleTypeId;
    }

    /**
     * Gets the value of bizDataIdTag. *
     *
     * @return the value of bizDataIdTag
     */
    public String getBizDataIdTag() {
        return bizDataIdTag;
    }

    /**
     * Sets the bizDataIdTag.
     *
     * <p>You can use getBizDataIdTag() to get the value of bizDataIdTag</p >
     *
     * @param bizDataIdTag bizDataIdTag
     */
    public void setBizDataIdTag(String bizDataIdTag) {
        this.bizDataIdTag = bizDataIdTag;
    }

    /**
     * Gets the value of bizType. *
     *
     * @return the value of bizType
     */
    public Integer getBizType() {
        return bizType;
    }

    /**
     * Sets the bizType.
     *
     * <p>You can use getBizType() to get the value of bizType</p >
     *
     * @param bizType bizType
     */
    public void setBizType(Integer bizType) {
        this.bizType = bizType;
    }

    /**
     * Gets the value of operationEnterpriseId. *
     *
     * @return the value of operationEnterpriseId
     */
    public Long getOperationEnterpriseId() {
        return operationEnterpriseId;
    }

    /**
     * Sets the operationEnterpriseId.
     *
     * <p>You can use getOperationEnterpriseId() to get the value of operationEnterpriseId</p >
     *
     * @param operationEnterpriseId operationEnterpriseId
     */
    public void setOperationEnterpriseId(Long operationEnterpriseId) {
        this.operationEnterpriseId = operationEnterpriseId;
    }

    /**
     * Gets the value of operationUserId. *
     *
     * @return the value of operationUserId
     */
    public Long getOperationUserId() {
        return operationUserId;
    }

    /**
     * Sets the operationUserId.
     *
     * <p>You can use getOperationUserId() to get the value of operationUserId</p >
     *
     * @param operationUserId operationUserId
     */
    public void setOperationUserId(Long operationUserId) {
        this.operationUserId = operationUserId;
    }

    /**
     * Gets the value of userIdList. *
     *
     * @return the value of userIdList
     */
    public List<Long> getUserIdList() {
        return userIdList;
    }

    /**
     * Sets the userIdList.
     *
     * <p>You can use getUserIdList() to get the value of userIdList</p >
     *
     * @param userIdList userIdList
     */
    public void setUserIdList(List<Long> userIdList) {
        this.userIdList = userIdList;
    }
}
