package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import com.alibaba.csp.sentinel.annotation.SentinelResource;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 屏幕检测详情
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/6/11 15:19
 */
public class ScreenDetailParam implements Serializable {
    /**
     * 企业ID
     */
    @NotNull(message = "企业ID必传")
    private Long enterpriseId;
    /**
     * 批次
     */
    @NotNull(message = "批次必传")
    private String batchNo;
    /**
     * 品类
     */
    @NotNull(message = "品类必传")
    private Integer classType;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public Integer getClassType() {
        return classType;
    }

    public void setClassType(Integer classType) {
        this.classType = classType;
    }
}
