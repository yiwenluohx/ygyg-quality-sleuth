package cn.ygyg.quality.sleuth.interfaces.model.param;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/13 10:58
 * @menu
 */
public class StandardChangeHintParam {
    /**
     * 标准code
     */
    @NotBlank(message = "标准code不能为空")
    private String standardUniqueCode;
    /**
     * 方案id
     */
    @NotNull(message = "方案版本ID不能为空")
    private Long planId;

    public String getStandardUniqueCode() {
        return standardUniqueCode;
    }

    public void setStandardUniqueCode(String standardUniqueCode) {
        this.standardUniqueCode = standardUniqueCode;
    }

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }
}
