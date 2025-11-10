package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.quality.framework.core.pager.PagerModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 告警列表传参（分页）
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/30 19:29
 * @menu 告警列表传参（分页）
 */
public class WarningListCmd extends PagerModel implements Serializable {
    /**
     * 方案Code
     */
    private String planUniqueCode;

    public String getPlanUniqueCode() {
        return planUniqueCode;
    }

    public void setPlanUniqueCode(String planUniqueCode) {
        this.planUniqueCode = planUniqueCode;
    }
}
