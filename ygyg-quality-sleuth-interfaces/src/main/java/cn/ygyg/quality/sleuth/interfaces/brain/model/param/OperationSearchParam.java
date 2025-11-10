package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.quality.framework.core.pager.PagerModel;

import javax.validation.constraints.NotBlank;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/28 10:25
 * @menu
 */
public class OperationSearchParam  extends SupplierOperationSearchParam {

    /**
     * 企业id
     * Code generator automatic generation
     */
    private Long enterpriseId;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

}
