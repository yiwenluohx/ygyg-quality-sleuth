package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.quality.framework.core.pager.PagerModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * 告警列表传参（分页）
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/30 19:29
 * @menu 告警列表传参（分页）
 */
public class WarningListParam extends PagerModel {
    @ApiModelProperty(value = "方案CODE")
    @NotEmpty(message = "方案CODE不能为空")
    private String planUniqueCode;

    public String getPlanUniqueCode() {
        return planUniqueCode;
    }

    public void setPlanUniqueCode(String planUniqueCode) {
        this.planUniqueCode = planUniqueCode;
    }
}
