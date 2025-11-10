package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.quality.framework.core.pager.PagerModel;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/29 11:49
 * @menu
 */
public class OperationItemParam extends SupplierOperationItemParam{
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
