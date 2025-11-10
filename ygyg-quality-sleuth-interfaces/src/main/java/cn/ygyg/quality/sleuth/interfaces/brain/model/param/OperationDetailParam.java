package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import io.swagger.annotations.ApiOperation;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 运营阶段 详情列表入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/3/29 14:38
 * @menu 运营阶段 详情列表入参
 */
@ApiOperation(value = "运营阶段 详情列表入参")
public class OperationDetailParam implements Serializable {
    /**
     * 企业id
     * Code generator automatic generation
     */
    @NotNull(message = "企业ID不能为空")
    private Long enterpriseId;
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
    private String categoryUniqueCode;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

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
