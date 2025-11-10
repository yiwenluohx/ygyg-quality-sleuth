package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;
import java.util.List;

/**
 * 用户角色变更消息对象
 *
 * @author G·X
 * @version 1.0.0
 * @date: 2022/05/23 21:20
 */
public class UserRoleChangeMsgBo implements Serializable {

    /**
     * 被授权的用户id集合
     */
    private List<Long> userIdList;
    /**
     * 单据id
     */
    private Long dataId;
    /**
     * 功能编码
     */
    private String functionCode;
    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 单据上的角色类型: 2：单据主理人，3：单据协同主理人，4：工作组成员，5：决策组成员，6：最终决策人
     */
    private Integer roleTypeId;
    /**
     * 操作人的用户id
     */
    private Long operationUserId;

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

    /**
     * Gets the value of dataId. *
     *
     * @return the value of dataId
     */
    public Long getDataId() {
        return dataId;
    }

    /**
     * Sets the dataId.
     *
     * <p>You can use getDataId() to get the value of dataId</p >
     *
     * @param dataId dataId
     */
    public void setDataId(Long dataId) {
        this.dataId = dataId;
    }

    /**
     * Gets the value of functionCode. *
     *
     * @return the value of functionCode
     */
    public String getFunctionCode() {
        return functionCode;
    }

    /**
     * Sets the functionCode.
     *
     * <p>You can use getFunctionCode() to get the value of functionCode</p >
     *
     * @param functionCode functionCode
     */
    public void setFunctionCode(String functionCode) {
        this.functionCode = functionCode;
    }

    /**
     * Gets the value of enterpriseId. *
     *
     * @return the value of enterpriseId
     */
    public Long getEnterpriseId() {
        return enterpriseId;
    }

    /**
     * Sets the enterpriseId.
     *
     * <p>You can use getEnterpriseId() to get the value of enterpriseId</p >
     *
     * @param enterpriseId enterpriseId
     */
    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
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
}
