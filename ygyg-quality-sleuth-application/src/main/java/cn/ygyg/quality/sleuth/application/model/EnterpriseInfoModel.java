package cn.ygyg.quality.sleuth.application.model;

import java.io.Serializable;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/11 13:41
 * @menu
 */
public class EnterpriseInfoModel implements Serializable {

    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 企业名称
     */
    private String enterpriseName;
    /**
     * 企业编码
     */
    private String enterpriseCode;

    public EnterpriseInfoModel() {
    }

    public EnterpriseInfoModel(Long enterpriseId, String enterpriseName, String enterpriseCode) {
        this.enterpriseId = enterpriseId;
        this.enterpriseName = enterpriseName;
        this.enterpriseCode = enterpriseCode;
    }

    /**
     * Gets the value of enterpriseId
     *
     * @return the value of enterpriseId
     */
    public Long getEnterpriseId() {
        return enterpriseId;
    }

    /**
     * Sets the enterpriseId
     * <p>You can use getEnterpriseId() to get the value of enterpriseId</p>
     *
     * @param enterpriseId enterpriseId
     */
    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    /**
     * Gets the value of enterpriseName
     *
     * @return the value of enterpriseName
     */
    public String getEnterpriseName() {
        return enterpriseName;
    }

    /**
     * Sets the enterpriseName
     * <p>You can use getEnterpriseName() to get the value of enterpriseName</p>
     *
     * @param enterpriseName enterpriseName
     */
    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    /**
     * Gets the value of enterpriseCode
     *
     * @return the value of enterpriseCode
     */
    public String getEnterpriseCode() {
        return enterpriseCode;
    }

    /**
     * Sets the enterpriseCode
     * <p>You can use getEnterpriseCode() to get the value of enterpriseCode</p>
     *
     * @param enterpriseCode enterpriseCode
     */
    public void setEnterpriseCode(String enterpriseCode) {
        this.enterpriseCode = enterpriseCode;
    }
}
