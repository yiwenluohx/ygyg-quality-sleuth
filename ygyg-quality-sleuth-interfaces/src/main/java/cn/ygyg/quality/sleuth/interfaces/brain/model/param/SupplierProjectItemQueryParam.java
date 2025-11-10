package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import javax.validation.constraints.NotBlank;

/**
 * 供应商 运营阶段入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/4/4 9:51
 * @menu 供应商 运营阶段入参
 */
public class SupplierProjectItemQueryParam {
    /**
     * 新奥追溯码
     * Code generator automatic generation
     */
    @NotBlank(message = "ennCode不能为空")
    private String ennCode;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    @NotBlank(message = "唯一类目编码不能为空")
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
