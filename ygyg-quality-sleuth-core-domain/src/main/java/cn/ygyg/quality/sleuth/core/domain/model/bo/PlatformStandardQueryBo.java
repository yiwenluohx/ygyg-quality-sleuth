package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**
 * 平台质量标准查询出参Bo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/11 下午4:04
 * @menu 平台质量标准查询出参Bo
 */
public class PlatformStandardQueryBo extends StandardQueryBo implements Serializable {

    /**
     * 发布时间
     */
    private String publishDate;
    /**
     * 是否包含发布
     */
    private Integer containPublish;
    /**
     * 影响范围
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
