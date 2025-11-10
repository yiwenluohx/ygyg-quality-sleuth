package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.quality.framework.core.pager.PagerModel;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/28 10:25
 * @menu
 */
public class OperationSearchCmd extends PagerModel {

    /**
     * 企业id
     * Code generator automatic generation
     */
    private Long enterpriseId;
    /**
     * 新奥追溯码
     * Code generator automatic generation
     */
    private String ennCode;
    /**
     * 批次号
     * Code generator automatic generation
     */
    private String batchNo;
    /**
     * 最后检测时间开始时间
     * Code generator automatic generation
     */
    private String beginCheckTime;
    /**
     * 最后检测时间结束时间
     * Code generator automatic generation
     */
    private String endCheckTime;
    /**
     * 类目code
     */
    private String categoryUniqueCode;

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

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

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getBeginCheckTime() {
        return beginCheckTime;
    }

    public void setBeginCheckTime(String beginCheckTime) {
        this.beginCheckTime = beginCheckTime;
    }

    public String getEndCheckTime() {
        return endCheckTime;
    }

    public void setEndCheckTime(String endCheckTime) {
        this.endCheckTime = endCheckTime;
    }
}
