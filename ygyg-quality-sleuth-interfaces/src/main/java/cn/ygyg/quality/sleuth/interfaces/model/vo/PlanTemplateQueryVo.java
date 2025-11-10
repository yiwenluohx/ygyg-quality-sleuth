package cn.ygyg.quality.sleuth.interfaces.model.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * 质检方案创建时查询的模板列表出参vo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/29 下午4:27
 * @menu 质检方案创建时查询的模板列表出参vo
 */
@ApiModel(value = "质检方案创建时查询的模板列表出参vo")
public class PlanTemplateQueryVo implements Serializable {

    /**
     * 模版id
     */
    @ApiModelProperty(value = "模版id")
    private Long templateId;

    /**
     * 模版名称
     */
    @ApiModelProperty(value = "模版名称")
    private String templateName;

    /**
     * Gets the value of templateId.
     *
     * @return the value of templateId
     */
    public Long getTemplateId() {
        return templateId;
    }

    /**
     * Sets the templateId. *
     * <p>You can use getTemplateId() to get the value of templateId</p>
     * * @param templateId templateId
     */
    public void setTemplateId(Long templateId) {
        this.templateId = templateId;
    }

    /**
     * Gets the value of templateName.
     *
     * @return the value of templateName
     */
    public String getTemplateName() {
        return templateName;
    }

    /**
     * Sets the templateName. *
     * <p>You can use getTemplateName() to get the value of templateName</p>
     * * @param templateName templateName
     */
    public void setTemplateName(String templateName) {
        this.templateName = templateName;
    }
}
