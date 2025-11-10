package cn.ygyg.quality.sleuth.application.model;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

/**
 * AttachmentModel
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/11
 */
public class AttachmentModel implements Serializable {

    /**
     * 附件名称
     */
    @NotBlank(message = "附件名称为空")
    private String name;
    /**
     * 附件存储地址
     */
    @NotBlank(message = "附件地址为空")
    private String url;
    /**
     * 附件类型 1 - 图片 2 - 文件 3 - 视频
     */
    @NotBlank(message = "附件类型为空")
    private String type;
    /**
     * 附件尾缀
     */
    @NotBlank(message = "附件尾缀为空")
    private String suffix;

    /**
     * Gets the value of name. *
     *
     * @return the value of name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name.
     *
     * <p>You can use getName() to get the value of name</p>
     *
     * @param name name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the value of url. *
     *
     * @return the value of url
     */
    public String getUrl() {
        return url;
    }

    /**
     * Sets the url.
     *
     * <p>You can use getUrl() to get the value of url</p>
     *
     * @param url url
     */
    public void setUrl(String url) {
        this.url = url;
    }

    /**
     * Gets the value of type. *
     *
     * @return the value of type
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type.
     *
     * <p>You can use getType() to get the value of type</p>
     *
     * @param type type
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Gets the value of suffix. *
     *
     * @return the value of suffix
     */
    public String getSuffix() {
        return suffix;
    }

    /**
     * Sets the suffix.
     *
     * <p>You can use getSuffix() to get the value of suffix</p>
     *
     * @param suffix suffix
     */
    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }
}
