package cn.ygyg.quality.sleuth.interfaces.model.param;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 企业（采购商）标准/标准池分页列表查询入参Param
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/12 上午10:07
 * @menu 企业（采购商）标准/标准池分页列表查询入参Param
 */
@ApiModel(value = "企业（采购商）标准/标准池分页列表查询入参Param")
public class EnterpriseStandardQueryParam extends StandardQueryParam implements Serializable {

    /**
     * 企业id
     */
    @ApiModelProperty(value = "企业id")
    @NotNull(message = "企业ID为空")
    private Long eid;

    /**
     * 来源 0:全部  1：平台分享  2: 标准池添加
     */
    @ApiModelProperty(value = "来源")
    private Integer source;

    /**
     * Gets the value of eid.
     *
     * @return the value of eid
     */
    public Long getEid() {
        return eid;
    }

    /**
     * Sets the eid. *
     * <p>You can use getEid() to get the value of eid</p>
     * * @param eid eid
     */
    public void setEid(Long eid) {
        this.eid = eid;
    }

    /**
     * Gets the value of source.
     *
     * @return the value of source
     */
    public Integer getSource() {
        return source;
    }

    /**
     * Sets the source. *
     * <p>You can use getSource() to get the value of source</p>
     * * @param source source
     */
    public void setSource(Integer source) {
        this.source = source;
    }
}
