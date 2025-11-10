package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.quality.framework.core.pager.PagerModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**方案列表入参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/29 15:10
 * @menu
 */
public class CheckPlanSearchCmd extends PagerModel implements Serializable {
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
