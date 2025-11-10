package cn.ygyg.quality.sleuth.application.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 质检项详情统计
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/6/9 10:00
 */
public class ItemDetailCheckedStatistics implements Serializable {
    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 项名称
     */
    private String itemName;
    /**
     * 单位
     */
    private String dataUnit;
    /**
     * 单位名称
     */
    private String dataUnitName;
    /**
     * 最小值
     */
    private String minStandardValue;
    /**
     * 最大值
     */
    private String maxStandardValue;
    /**
     * 测量次数
     */
    private Integer computeNum;
    /**
     * 测量值
     */
    private List<BigDecimal> checkResultList;
    /**
     * 检测时间
     */
    private String checkTime;
    /**
     * 类目
     */
    private String categoryUniqueCode;
    /**
     * 品类
     */
    private Integer classType;
    /**
     * 商品code
     */
    private String goodsCode;
    /**
     * 商品名称
     */
    private String goodsName;

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getDataUnit() {
        return dataUnit;
    }

    public void setDataUnit(String dataUnit) {
        this.dataUnit = dataUnit;
    }

    public String getDataUnitName() {
        return dataUnitName;
    }

    public void setDataUnitName(String dataUnitName) {
        this.dataUnitName = dataUnitName;
    }

    public String getMinStandardValue() {
        return minStandardValue;
    }

    public void setMinStandardValue(String minStandardValue) {
        this.minStandardValue = minStandardValue;
    }

    public String getMaxStandardValue() {
        return maxStandardValue;
    }

    public void setMaxStandardValue(String maxStandardValue) {
        this.maxStandardValue = maxStandardValue;
    }

    public Integer getComputeNum() {
        return computeNum;
    }

    public void setComputeNum(Integer computeNum) {
        this.computeNum = computeNum;
    }

    public List<BigDecimal> getCheckResultList() {
        return checkResultList;
    }

    public void setCheckResultList(List<BigDecimal> checkResultList) {
        this.checkResultList = checkResultList;
    }

    public String getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(String checkTime) {
        this.checkTime = checkTime;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public Integer getClassType() {
        return classType;
    }

    public void setClassType(Integer classType) {
        this.classType = classType;
    }
}
