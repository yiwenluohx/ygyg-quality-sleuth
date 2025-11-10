package cn.ygyg.quality.sleuth.core.domain.model;


import cn.ygyg.quality.sleuth.common.util.StringUtil;

/**
 * sleuth_check_item_detail_statistics - SleuthCheckItemDetailStatistics
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/06/07 14:01
 */
public class ItemDetailStatisticsValues {


    /**
     * 项名称
     * Code generator automatic generation
     */
    private String itemName;
    /**
     * 项名称
     * Code generator automatic generation
     */
    private String itemDetailName;
    /**
     * 类目Code
     * Code generator automatic generation
     */
    private String categoryUniqueCode;

    private Integer classType;

    private Integer computeType;


    private Long enterpriseId;

    private String goodsCode;

    private String goodsName;


    private String settingDetail;

    private String actualValue;


    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getActualValue() {
        return actualValue;
    }

    public void setActualValue(String actualValue) {
        this.actualValue = actualValue;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemDetailName() {
        return itemDetailName;
    }

    public void setItemDetailName(String itemDetailName) {
        this.itemDetailName = itemDetailName;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getSettingDetail() {
        return settingDetail;
    }

    public void setSettingDetail(String settingDetail) {
        this.settingDetail = settingDetail;
    }

    public Integer getClassType() {
        if (this.categoryUniqueCode == null) {
            return null;
        }
        return StringUtil.getClassTypeEnumCodeByCategoryUniqueCode(this.categoryUniqueCode).getType();
    }

    public Integer getComputeType() {
        return computeType;
    }

    public void setComputeType(Integer computeType) {
        this.computeType = computeType;
    }

    public void setClassType(Integer classType) {
        this.classType = classType;
    }


    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }
}