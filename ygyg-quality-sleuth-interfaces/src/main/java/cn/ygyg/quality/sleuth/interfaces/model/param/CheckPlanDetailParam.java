package cn.ygyg.quality.sleuth.interfaces.model.param;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/2 13:49
 * @menu
 */
public class CheckPlanDetailParam {
    /**
     * 方案code 列表跳转详情时请求接口，默认展示有效状态方案
     */
    private String planUniqueCode;
    /**
     * 方案id 非列表跳转指定方案时入参
     */
    private Long checkPlanId;

    public String getPlanUniqueCode() {
        return planUniqueCode;
    }

    public void setPlanUniqueCode(String planUniqueCode) {
        this.planUniqueCode = planUniqueCode;
    }

    public Long getCheckPlanId() {
        return checkPlanId;
    }

    public void setCheckPlanId(Long checkPlanId) {
        this.checkPlanId = checkPlanId;
    }
}
