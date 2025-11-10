package cn.ygyg.quality.sleuth.interfaces.model.param;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**质检文件类目删除
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
@ApiModel(value = "质检文件类目删除")
public class CheckFileDeleteCategoryParam extends CheckFileGetParam implements Serializable {

    @ApiModelProperty(value = "类目唯一编码")
    @NotNull(message = "请输入类目唯一编码")
    private String categoryUniqueCode;

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }
}
