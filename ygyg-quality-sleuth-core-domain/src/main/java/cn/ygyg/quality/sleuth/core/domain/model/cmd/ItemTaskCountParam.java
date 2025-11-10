package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import org.apache.ibatis.annotations.Param;

import java.io.Serializable;
import java.util.List;

/**
 * 不合格质检项统计
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/2/23 15:05
 */
public class ItemTaskCountParam implements Serializable {
    /**
     * 企业id
     */
    List<Long> enterpriseIds;
    /**
     * 生产计划id
     */
    List<Long> productionBatchIds;
    /**
     * 检测结果
     */
    List<Integer> resultCodes;
    /**
     * 默认最后一次复检
     */
    Integer latestRecheckFlag = 1;


    public List<Long> getEnterpriseIds() {
        return enterpriseIds;
    }

    public void setEnterpriseIds(List<Long> enterpriseIds) {
        this.enterpriseIds = enterpriseIds;
    }

    public List<Long> getProductionBatchIds() {
        return productionBatchIds;
    }

    public void setProductionBatchIds(List<Long> productionBatchIds) {
        this.productionBatchIds = productionBatchIds;
    }

    public List<Integer> getResultCodes() {
        return resultCodes;
    }

    public void setResultCodes(List<Integer> resultCodes) {
        this.resultCodes = resultCodes;
    }

    public Integer getLatestRecheckFlag() {
        return latestRecheckFlag;
    }

    public void setLatestRecheckFlag(Integer latestRecheckFlag) {
        this.latestRecheckFlag = latestRecheckFlag;
    }
}
