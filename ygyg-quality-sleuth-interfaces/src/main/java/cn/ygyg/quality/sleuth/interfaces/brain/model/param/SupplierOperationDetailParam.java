package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 运营阶段详情入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/4/4 14:18
 * @menu 运营阶段详情入参
 */
public class SupplierOperationDetailParam implements Serializable {
    /**
     * 新奥追溯码
     * Code generator automatic generation
     */
    @NotNull(message = "ennCode不能为空")
    private String ennCode;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    @NotNull(message = "类目Code不能为空")
    private String categoryUniqueCode;


    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }
}
