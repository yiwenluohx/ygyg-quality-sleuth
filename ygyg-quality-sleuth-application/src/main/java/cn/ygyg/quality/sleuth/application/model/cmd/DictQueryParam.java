package cn.ygyg.quality.sleuth.application.model.cmd;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/11 10:47
 * @menu 数据字典
 */
@ApiModel(value = "数据字典查询参数")
public class DictQueryParam implements Serializable {

    /**
     * 字典code,固定传quality_sleuth
     */
    @NotBlank(message = "dictcode不能为空")
    @ApiModelProperty(value = "字典code,固定传quality_sleuth")
    private String dictCode;

    /**
     * 子字典code（如果为空，就查询所有的） 查文件级别传:file_level 查行业标签传:industry_label 查品类标签传:category_label 查设备分类传:equipment_class
     */
    @ApiModelProperty(value = "子字典code（如果为空，就查询所有的） 查文件级别传:file_level 查行业标签传:industry_label 查品类标签传:category_label 查设备分类传:equipment_class")
    private String childrenDictCode;

    /**
     * Gets the value of dictCode. *
     *
     * @return the value of dictCode
     */
    public String getDictCode() {
        return dictCode;
    }

    /**
     * Sets the dictCode.
     *
     * <p>You can use getDictCode() to get the value of dictCode</p >
     *
     * @param dictCode dictCode
     */
    public void setDictCode(String dictCode) {
        this.dictCode = dictCode;
    }

    /**
     * Gets the value of childrenDictCode. *
     *
     * @return the value of childrenDictCode
     */
    public String getChildrenDictCode() {
        return childrenDictCode;
    }

    /**
     * Sets the childrenDictCode.
     *
     * <p>You can use getChildrenDictCode() to get the value of childrenDictCode</p >
     *
     * @param childrenDictCode childrenDictCode
     */
    public void setChildrenDictCode(String childrenDictCode) {
        this.childrenDictCode = childrenDictCode;
    }
}
