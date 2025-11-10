package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

/**
 * 数据处理模型入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/12/16 13:29
 * @menu 数据处理模型入参
 */
public class DataModelParam implements Serializable {
    @NotBlank(message = "类目编码不能为空")
    private String categoryCode;
    private String checkCode;

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

    public String getCheckCode() {
        return checkCode;
    }

    public void setCheckCode(String checkCode) {
        this.checkCode = checkCode;
    }
}
