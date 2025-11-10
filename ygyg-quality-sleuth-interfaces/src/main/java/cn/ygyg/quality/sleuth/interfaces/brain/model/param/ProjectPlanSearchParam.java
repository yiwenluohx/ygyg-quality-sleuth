package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.quality.framework.core.pager.PagerModel;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;

/**创建实例方案列表入参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/3 17:32
 * @menu
 */
public class ProjectPlanSearchParam extends PagerModel {

    /**
     * 类目code
     */
    @NotBlank(message = "类目唯一编码不能为空")
    private String categoryUniqueCode;
    /**
     * 实施方 0供应商 1采购商
     * @return
     */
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

}
