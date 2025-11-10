package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 扩展信息参数
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/3/27 14:59
 * @menu 扩展信息参数
 */
public class DetailExtInfoParam implements Serializable {
    @ApiModelProperty(value = "阶段CODE")
    @NotNull(message = "阶段CODE不能为空")
    private Integer stageCode;
    @ApiModelProperty(value = "详情ID")
    @NotNull(message = "详情ID不能为空")
    private Long taskId;

    public Integer getStageCode() {
        return stageCode;
    }

    public void setStageCode(Integer stageCode) {
        this.stageCode = stageCode;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }
}
