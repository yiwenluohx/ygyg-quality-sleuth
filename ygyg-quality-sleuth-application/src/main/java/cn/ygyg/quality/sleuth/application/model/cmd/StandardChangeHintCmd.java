package cn.ygyg.quality.sleuth.application.model.cmd;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/13 10:58
 * @menu
 */
public class StandardChangeHintCmd {
    /**
     * 标准code
     */
    private String standardUniqueCode;
    /**
     * 方案id
     */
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
