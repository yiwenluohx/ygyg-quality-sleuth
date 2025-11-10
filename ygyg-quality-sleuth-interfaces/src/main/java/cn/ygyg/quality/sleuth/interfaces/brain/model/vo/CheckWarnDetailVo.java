package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/12/11 13:39
 * @menu
 */
public class CheckWarnDetailVo implements Serializable {
    /**
     * 质检要项事件主键
     */
    private Long itemTaskId;
    /**
     * 唯一类目编码
     */
    private String categoryUniqueCode;
    /**
     * 类目名称
     */
    private String categoryName;
    /**
     * 生产批号
     */
    private String batchNo;
    /**
     * 商品编码
     */
    private String goodsCode;
    /**
     * 商品名称
     */
    private String goodsName;
    /**
     * 实例名称
     */
    private String projectName;
    /**
     * 生产日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date productionDate;
    /**
     * 质控项名称
     */
    private String itemName;
    /**
     * 检测对象/追溯码 单品时取此字段
     */
    private String ennCode;
    /**
     * 0影响范围  1批次 0单品
     */
    private Integer scopeType;
    /**
     * 检测时间
     */
    private Date iotCheckTime;

    /**
     * Gets the value of itemTaskId
     *
     * @return the value of itemTaskId
     */
    public Long getItemTaskId() {
        return itemTaskId;
    }

    /**
     * Sets the itemTaskId
     * <p>You can use getItemTaskId() to get the value of itemTaskId</p>
     *
     * @param itemTaskId itemTaskId
     */
    public void setItemTaskId(Long itemTaskId) {
        this.itemTaskId = itemTaskId;
    }

    /**
     * Gets the value of categoryUniqueCode
     *
     * @return the value of categoryUniqueCode
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the categoryUniqueCode
     * <p>You can use getCategoryUniqueCode() to get the value of categoryUniqueCode</p>
     *
     * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * Gets the value of categoryName
     *
     * @return the value of categoryName
     */
    public String getCategoryName() {
        return categoryName;
    }

    /**
     * Sets the categoryName
     * <p>You can use getCategoryName() to get the value of categoryName</p>
     *
     * @param categoryName categoryName
     */
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    /**
     * Gets the value of batchNo
     *
     * @return the value of batchNo
     */
    public String getBatchNo() {
        return batchNo;
    }

    /**
     * Sets the batchNo
     * <p>You can use getBatchNo() to get the value of batchNo</p>
     *
     * @param batchNo batchNo
     */
    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    /**
     * Gets the value of goodsCode
     *
     * @return the value of goodsCode
     */
    public String getGoodsCode() {
        return goodsCode;
    }

    /**
     * Sets the goodsCode
     * <p>You can use getGoodsCode() to get the value of goodsCode</p>
     *
     * @param goodsCode goodsCode
     */
    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    /**
     * Gets the value of goodsName
     *
     * @return the value of goodsName
     */
    public String getGoodsName() {
        return goodsName;
    }

    /**
     * Sets the goodsName
     * <p>You can use getGoodsName() to get the value of goodsName</p>
     *
     * @param goodsName goodsName
     */
    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    /**
     * Gets the value of projectName
     *
     * @return the value of projectName
     */
    public String getProjectName() {
        return projectName;
    }

    /**
     * Sets the projectName
     * <p>You can use getProjectName() to get the value of projectName</p>
     *
     * @param projectName projectName
     */
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    /**
     * Gets the value of productionDate
     *
     * @return the value of productionDate
     */
    public Date getProductionDate() {
        return productionDate;
    }

    /**
     * Sets the productionDate
     * <p>You can use getProductionDate() to get the value of productionDate</p>
     *
     * @param productionDate productionDate
     */
    public void setProductionDate(Date productionDate) {
        this.productionDate = productionDate;
    }

    /**
     * Gets the value of itemName
     *
     * @return the value of itemName
     */
    public String getItemName() {
        return itemName;
    }

    /**
     * Sets the itemName
     * <p>You can use getItemName() to get the value of itemName</p>
     *
     * @param itemName itemName
     */
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    /**
     * Gets the value of ennCode
     *
     * @return the value of ennCode
     */
    public String getEnnCode() {
        return ennCode;
    }

    /**
     * Sets the ennCode
     * <p>You can use getEnnCode() to get the value of ennCode</p>
     *
     * @param ennCode ennCode
     */
    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }

    /**
     * Gets the value of scopeType
     *
     * @return the value of scopeType
     */
    public Integer getScopeType() {
        return scopeType;
    }

    /**
     * Sets the scopeType
     * <p>You can use getScopeType() to get the value of scopeType</p>
     *
     * @param scopeType scopeType
     */
    public void setScopeType(Integer scopeType) {
        this.scopeType = scopeType;
    }

    /**
     * Gets the value of iotCheckTime
     *
     * @return the value of iotCheckTime
     */
    public Date getIotCheckTime() {
        return iotCheckTime;
    }

    /**
     * Sets the iotCheckTime
     * <p>You can use getIotCheckTime() to get the value of iotCheckTime</p>
     *
     * @param iotCheckTime iotCheckTime
     */
    public void setIotCheckTime(Date iotCheckTime) {
        this.iotCheckTime = iotCheckTime;
    }
}
