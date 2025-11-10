package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.quality.framework.core.pager.PagerModel;

import java.io.Serializable;

/**方案列表入参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/29 15:10
 * @menu
 */
public class CheckPlanCmd extends PagerModel implements Serializable {
    /**
     * 唯一类目编码
     */
    private String categoryUniqueCode;
    /**
     * 方案名称
     */
    private String planName;
    /**
     * 方案状态 0-待生效, 1-已通过, 2-已失效
     * Code generator automatic generation
     */
    private Integer state;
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

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }
}
