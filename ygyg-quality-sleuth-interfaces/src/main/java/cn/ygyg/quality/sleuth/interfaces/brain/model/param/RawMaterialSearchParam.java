package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.quality.framework.core.pager.PagerModel;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/14 14:12
 * @menu
 */
public class RawMaterialSearchParam extends PagerModel {
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    private String categoryUniqueCode;
    /**
     * 原料批次号（批次二级）
     * Code generator automatic generation
     */
    private String rawMaterialBatchNo;
    /**
     * 单件编号（单件二级）
     */
    private String snCode;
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
     * 显示不合格无效批次
     * Code generator automatic generation
     */
    private Integer type;
    /**
     * 实例项ID(批次三级传参)
     * Code generator automatic generation
     */
    private Long projectNodeSettingId;
    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 实例项name(批次三级传参)
     * Code generator automatic generation
     */
    private String itemName;

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getSnCode() {
        return snCode;
    }

    public void setSnCode(String snCode) {
        this.snCode = snCode;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Long getProjectNodeSettingId() {
        return projectNodeSettingId;
    }

    public void setProjectNodeSettingId(Long projectNodeSettingId) {
        this.projectNodeSettingId = projectNodeSettingId;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getRawMaterialBatchNo() {
        return rawMaterialBatchNo;
    }

    public void setRawMaterialBatchNo(String rawMaterialBatchNo) {
        this.rawMaterialBatchNo = rawMaterialBatchNo;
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

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }
}
