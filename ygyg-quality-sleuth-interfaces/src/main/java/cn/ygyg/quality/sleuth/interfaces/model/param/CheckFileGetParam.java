package cn.ygyg.quality.sleuth.interfaces.model.param;

import com.alibaba.fastjson.JSON;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**质量文件详情入参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
@ApiModel(value = "质检文件详情")
public class CheckFileGetParam implements Serializable {
    /**
     * 质量依据文件主键
     */
    @ApiModelProperty(value = "质量依据文件主键")
    @NotNull(message = "质量依据文件主键不能为空")
    private Long checkFileId;

    public Long getCheckFileId() {
        return checkFileId;
    }

    public void setCheckFileId(Long checkFileId) {
        this.checkFileId = checkFileId;
    }

    /**
     * toString
     *
     * @return
     */
    @Override
    public String toString() {
        return JSON.toJSONString(this);
    }
}
