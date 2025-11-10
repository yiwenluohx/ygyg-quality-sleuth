package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 获取企业类目下的实例列表入参
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/15 22:03
 * @menu 获取企业类目下的实例列表入参
 */
public class ProjectQueryParam implements Serializable {

    /** 企业ID */
    @NotNull(message = "企业ID为空")
    private Long enterpriseId;

    /** 类目唯一编码 */
    @NotBlank(message = "类目编码为空")
    private String categoryCode;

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
     * <p>You can use getEnterpriseId() to get the value of enterpriseId</p>
     *
     * @param enterpriseId enterpriseId
     */
    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    /**
     * Gets the value of categoryCode. *
     *
     * @return the value of categoryCode
     */
    public String getCategoryCode() {
        return categoryCode;
    }

    /**
     * Sets the categoryCode.
     *
     * <p>You can use getCategoryCode() to get the value of categoryCode</p>
     *
     * @param categoryCode categoryCode
     */
    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }
}
