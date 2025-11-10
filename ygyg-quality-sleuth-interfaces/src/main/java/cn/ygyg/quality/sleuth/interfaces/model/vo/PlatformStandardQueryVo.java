package cn.ygyg.quality.sleuth.interfaces.model.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Date;

/**
 * 平台质量标准查询出参Vo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/11 下午3:42
 * @menu 平台质量标准查询出参Vo
 */
@ApiModel(value = "平台质量标准查询出参Vo")
public class PlatformStandardQueryVo extends StandardQueryVo implements Serializable {

    /**
     * 发布时间
     */
    @ApiModelProperty(value = "发布时间")
    private String publishDate;

    /**
     * 是否包含发布，2-包含，0-不包含
     */
    @ApiModelProperty(value = "是否包含发布，2-包含，0-不包含")
    private Integer containPublish;
    /**
     * 影响范围  0全平台 1企业 2企业组
     */
    private Integer scope;

    public Integer getScope() {
        return scope;
    }

    public void setScope(Integer scope) {
        this.scope = scope;
    }

    /**
     * Gets the value of publishDate. *
     *
     * @return the value of publishDate
     */
    public String getPublishDate() {
        return publishDate;
    }

    /**
     * Sets the publishDate.
     *
     * <p>You can use getPublishDate() to get the value of publishDate</p>
     *
     * @param publishDate publishDate
     */
    public void setPublishDate(String publishDate) {
        this.publishDate = publishDate;
    }

    /**
     * Gets the value of containPublish. *
     *
     * @return the value of containPublish
     */
    public Integer getContainPublish() {
        return containPublish;
    }

    /**
     * Sets the containPublish.
     *
     * <p>You can use getContainPublish() to get the value of containPublish</p>
     *
     * @param containPublish containPublish
     */
    public void setContainPublish(Integer containPublish) {
        this.containPublish = containPublish;
    }
}
