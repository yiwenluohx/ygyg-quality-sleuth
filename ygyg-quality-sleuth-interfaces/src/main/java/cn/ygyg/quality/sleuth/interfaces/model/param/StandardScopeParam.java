package cn.ygyg.quality.sleuth.interfaces.model.param;

import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/11 16:08
 * @menu 设置适用范围入参
 */
public class StandardScopeParam {

    /**
     * 标准code
     */
    @ApiModelProperty(value = "标准code")
    @NotEmpty(message = "标准code不能为空")
    private String platformStandardUniqueCode;


    /**
     * 适用范围 0全平台 1企业 2企业组
     */
    @ApiModelProperty(value = "适用范围 0全平台 1企业 2企业组")
    @NotNull(message = "适用范围不能为空")
    private Integer scope;

    /**
     * 企业id集合
     */
    @ApiModelProperty(value = "企业id集合")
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
