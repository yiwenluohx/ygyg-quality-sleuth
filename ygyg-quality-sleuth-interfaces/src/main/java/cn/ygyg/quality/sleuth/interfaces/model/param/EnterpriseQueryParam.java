package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.quality.framework.core.pager.PagerModel;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/11 14:06
 * @menu
 */
public class EnterpriseQueryParam extends PagerModel {

    /**
     * 企业名称
     */
    private String enterpriseName;

    /**
     * 企业编码
     */
    private String enterpriseCode;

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
}
