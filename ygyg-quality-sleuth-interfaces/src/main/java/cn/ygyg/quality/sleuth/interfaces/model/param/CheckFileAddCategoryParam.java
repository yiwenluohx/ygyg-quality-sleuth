package cn.ygyg.quality.sleuth.interfaces.model.param;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.List;


/**质检文件类目添加
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
@ApiModel(value = "质检文件类目添加")
public class CheckFileAddCategoryParam extends CheckFileGetParam implements Serializable {


    /**
     * 类目IDs
     */

    @ApiModelProperty(value = "类目唯一编码")
    private List<String> categoryUniqueCodes;

    public List<String> getCategoryUniqueCodes() {
        return categoryUniqueCodes;
    }

    public void setCategoryUniqueCodes(List<String> categoryUniqueCodes) {
        this.categoryUniqueCodes = categoryUniqueCodes;
    }

}
