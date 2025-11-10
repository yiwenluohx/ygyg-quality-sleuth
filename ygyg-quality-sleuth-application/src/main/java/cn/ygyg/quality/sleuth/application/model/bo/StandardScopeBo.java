package cn.ygyg.quality.sleuth.application.model.bo;

import cn.ygyg.quality.sleuth.application.model.EnterpriseInfoModel;

import java.io.Serializable;
import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/11 17:22
 * @menu 设置适用范围页面
 */
public class StandardScopeBo implements Serializable {

    /**
     * 平台标准code
     */
    private String platformStandardUniqueCode;

    /**
     * 适用范围  -1未设置 0全平台 1企业 2企业组
     */
    private Integer scope;

    /**
     * 适用范围下的企业id集合
     */
    private List<Long> eidList;

    /**
     * 适用范围下的企业信息集合
     */
    private List<EnterpriseInfoModel> enterpriseInfoModelList;

    /**
     * Gets the value of enterpriseInfoModelList
     *
     * @return the value of enterpriseInfoModelList
     */
    public List<EnterpriseInfoModel> getEnterpriseInfoModelList() {
        return enterpriseInfoModelList;
    }

    /**
     * Sets the enterpriseInfoModelList
     * <p>You can use getEnterpriseInfoModelList() to get the value of enterpriseInfoModelList</p>
     *
     * @param enterpriseInfoModelList enterpriseInfoModelList
     */
    public void setEnterpriseInfoModelList(List<EnterpriseInfoModel> enterpriseInfoModelList) {
        this.enterpriseInfoModelList = enterpriseInfoModelList;
    }

    /**
     * Gets the value of platformStandardUniqueCode
     *
     * @return the value of platformStandardUniqueCode
     */
    public String getPlatformStandardUniqueCode() {
        return platformStandardUniqueCode;
    }

    /**
     * Sets the platformStandardUniqueCode
     * <p>You can use getPlatformStandardUniqueCode() to get the value of platformStandardUniqueCode</p>
     *
     * @param platformStandardUniqueCode platformStandardUniqueCode
     */
    public void setPlatformStandardUniqueCode(String platformStandardUniqueCode) {
        this.platformStandardUniqueCode = platformStandardUniqueCode;
    }

    /**
     * Gets the value of scope
     *
     * @return the value of scope
     */
    public Integer getScope() {
        return scope;
    }

    /**
     * Sets the scope
     * <p>You can use getScope() to get the value of scope</p>
     *
     * @param scope scope
     */
    public void setScope(Integer scope) {
        this.scope = scope;
    }

    /**
     * Gets the value of eidList
     *
     * @return the value of eidList
     */
    public List<Long> getEidList() {
        return eidList;
    }

    /**
     * Sets the eidList
     * <p>You can use getEidList() to get the value of eidList</p>
     *
     * @param eidList eidList
     */
    public void setEidList(List<Long> eidList) {
        this.eidList = eidList;
    }
}
