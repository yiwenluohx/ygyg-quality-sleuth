package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.quality.framework.core.pager.PagerModel;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**创建实例方案列表入参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/3 17:32
 * @menu
 */
public class PlatformProjectPlanSearchParam extends PagerModel {

    /**
     * 类目code
     */
    @NotBlank(message = "类目唯一编码不能为空")
    private String categoryUniqueCode;
    /**
     * 企业ID
     */
    @NotNull(message = "企业ID为空")
    private Long eid;

    /**
     * 实施方 0供应商 1采购商
     * @return
     */
    @NotNull(message = "实施方为空")
    private Integer achieveParty;

    public Integer getAchieveParty() {
        return achieveParty;
    }

    public void setAchieveParty(Integer achieveParty) {
        this.achieveParty = achieveParty;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * Gets the value of eid. *
     *
     * @return the value of eid
     */
    public Long getEid() {
        return eid;
    }

    /**
     * Sets the eid.
     *
     * <p>You can use getEid() to get the value of eid</p>
     *
     * @param eid eid
     */
    public void setEid(Long eid) {
        this.eid = eid;
    }
}
