package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.quality.framework.core.pager.PagerModel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Date;

/**
 * 生产方排产计划列表查询入参param
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/12/11 下午4:57
 * @menu 生产方排产计划列表查询入参param
 */
@ApiModel(value = "生产方排产计划列表查询入参param")
public class SupplierScheduleQueryParam extends PagerModel implements Serializable {

    /**
     * 生产批次号
     */
    @ApiModelProperty(value = "生产批次号")
    private String batchNo;

    /**
     * 商品名称
     */
    @ApiModelProperty(value = "商品名称")
    private String goodsName;

    /**
     * 类目唯一code
     */
    @ApiModelProperty(value = "类目唯一code")
    private String categoryUniqueCode;

    /**
     * 创建开始时间
     */
    @ApiModelProperty(value = "创建开始时间")
    private Date productionStartDate;

    /**
     * 创建结束时间
     */
    @ApiModelProperty(value = "创建结束时间")
    private Date productionEndDate;

    /**
     * Gets the value of batchNo.
     *
     * @return the value of batchNo
     */
    public String getBatchNo() {
        return batchNo;
    }

    /**
     * Sets the batchNo. *
     * <p>You can use getBatchNo() to get the value of batchNo</p>
     * * @param batchNo batchNo
     */
    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    /**
     * Gets the value of goodsName.
     *
     * @return the value of goodsName
     */
    public String getGoodsName() {
        return goodsName;
    }

    /**
     * Sets the goodsName. *
     * <p>You can use getGoodsName() to get the value of goodsName</p>
     * * @param goodsName goodsName
     */
    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    /**
     * Gets the value of categoryUniqueCode.
     *
     * @return the value of categoryUniqueCode
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the categoryUniqueCode. *
     * <p>You can use getCategoryUniqueCode() to get the value of categoryUniqueCode</p>
     * * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * Gets the value of productionStartDate.
     *
     * @return the value of productionStartDate
     */
    public Date getProductionStartDate() {
        return productionStartDate;
    }

    /**
     * Sets the productionStartDate. *
     * <p>You can use getProductionStartDate() to get the value of productionStartDate</p>
     * * @param productionStartDate productionStartDate
     */
    public void setProductionStartDate(Date productionStartDate) {
        this.productionStartDate = productionStartDate;
    }

    /**
     * Gets the value of productionEndDate.
     *
     * @return the value of productionEndDate
     */
    public Date getProductionEndDate() {
        return productionEndDate;
    }

    /**
     * Sets the productionEndDate. *
     * <p>You can use getProductionEndDate() to get the value of productionEndDate</p>
     * * @param productionEndDate productionEndDate
     */
    public void setProductionEndDate(Date productionEndDate) {
        this.productionEndDate = productionEndDate;
    }
}
