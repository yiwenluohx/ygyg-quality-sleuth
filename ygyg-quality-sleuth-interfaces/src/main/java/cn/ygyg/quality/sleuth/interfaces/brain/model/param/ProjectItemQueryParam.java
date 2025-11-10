package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/28 17:59
 * @menu
 */
public class ProjectItemQueryParam extends SupplierProjectItemQueryParam{
    /**
     * 企业id
     * Code generator automatic generation
     */
    @NotNull(message = "企业ID为空")
    private Long enterpriseId;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }
}
