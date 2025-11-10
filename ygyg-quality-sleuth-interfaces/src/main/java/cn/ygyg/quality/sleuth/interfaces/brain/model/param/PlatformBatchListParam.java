package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import io.swagger.annotations.ApiModelProperty;


import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 平台查询批次列表入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/12/16 16:06
 * @menu 平台查询批次列表入参
 */
public class PlatformBatchListParam extends BatchInfoListParam implements Serializable {
    @ApiModelProperty(value = "企业ID")
    @NotNull(message = "企业ID不能为空")
    private Long eid;

    public Long getEid() {
        return eid;
    }

    public void setEid(Long eid) {
        this.eid = eid;
    }
}
