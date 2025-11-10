package cn.ygyg.quality.sleuth.interfaces.model.param;

import com.alibaba.fastjson.JSON;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**质检文件类目名称
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
@ApiModel(value = "质检文件类目名称")
public class CheckFileCategoryNameParam implements Serializable {

    @ApiModelProperty(value = "类目唯一code")
    @NotNull(message = "类目唯一编码不能够为空")
    private String categoryUniqueCode;

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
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
