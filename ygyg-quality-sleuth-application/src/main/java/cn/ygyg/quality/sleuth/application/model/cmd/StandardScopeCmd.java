package cn.ygyg.quality.sleuth.application.model.cmd;

import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/11 16:08
 * @menu 设置适用范围入参
 */
public class StandardScopeCmd {

    /**
     * 标准ID
     */
    private String platformStandardUniqueCode;


    /**
     * 适用范围 0全平台 1企业 2企业组
     */
    private Integer scope;

    /**
     * 企业id集合
     */
    private List<Long> eidList;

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
