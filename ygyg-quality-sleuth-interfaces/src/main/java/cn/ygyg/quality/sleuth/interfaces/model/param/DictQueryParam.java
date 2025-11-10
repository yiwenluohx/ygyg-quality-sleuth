package cn.ygyg.quality.sleuth.interfaces.model.param;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

/**
 * ClassName: DictQueryParam
 * Description:
 *
 * @author : guoxin
 * Date: 2021/12/12 17:12
 * History:
 * <author>          <time>          <version>          <desc>
 * guoxin       2021/12/12 17:12         v1          create  DictQueryParam
 */
@ApiModel(value = "数据字典查询参数", description = "数据字典查询参数")
public class DictQueryParam implements Serializable {
    /**
     * 字典分类code
     * <p>
     * Manual addition
     */
    @NotBlank(message = "字典分类code不能为空")
    @ApiModelProperty(value = "字典分类code")
    private String dictCode;

    /**
     * 子节点字典code（如果为空，就查询所有的）
     * <p>
     * Manual addition
     */
    @ApiModelProperty(value = "子节点字典code（如果为空，就查询所有的）")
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
