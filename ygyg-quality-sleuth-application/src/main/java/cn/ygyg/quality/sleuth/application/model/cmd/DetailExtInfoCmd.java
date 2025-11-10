package cn.ygyg.quality.sleuth.application.model.cmd;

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
public class DetailExtInfoCmd implements Serializable {
    /**
     * 阶段CODE
     */
    private Integer stageCode;
    /**
     * 详情ID
     */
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
