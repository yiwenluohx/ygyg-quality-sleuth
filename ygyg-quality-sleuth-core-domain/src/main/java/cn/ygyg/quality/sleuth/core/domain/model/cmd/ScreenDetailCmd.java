package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import java.io.Serializable;
import java.util.List;

/**
 * 大屏展示检测详情入参
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/6/11 15:35
 */
public class ScreenDetailCmd implements Serializable {

    /**
     * 企业ID
     */
    private Long enterpriseId;
    /**
     * 批次
     */
    private String batchNo;
    /**
     * 品类
     */
    private Integer classType;

    /**
     * 质控项
     */
    private List<String> itemNames;

    public List<String> getItemNames() {
        return itemNames;
    }

    public void setItemNames(List<String> itemNames) {
        this.itemNames = itemNames;
    }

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
