package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 生产方-维护质控实例param
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/12/12 下午3:22
 * @menu 生产方-维护质控实例param
 */
@ApiModel(value = "生产方-维护质控实例param")
public class SafeguardProjectRelParam implements Serializable {

    /**
     * 生产批次id
     */
    @ApiModelProperty(value = "生产批次id")
    @NotNull(message = "生产批次id不能为空")
    private Long batchId;

    /**
     * 生产批次号
     */
    @ApiModelProperty(value = "生产批次号")
    @NotBlank(message = "生产批次号不能为空")
    private String batchNo;

    /**
     * 类目唯一code
     */
    @ApiModelProperty(value = "类目唯一code")
    @NotBlank(message = "类目唯一code不能为空")
    private String categoryUniqueCode;

    /**
     * 关联实例id集合
     */
    @ApiModelProperty(value = "关联实例id集合")
    @NotEmpty(message = "请至少选择一个实例")
    private List<Long> projectIds;

    /**
     * 商品code
     */
    @ApiModelProperty(value = "商品code")
    @NotBlank(message = "商品code不能为空")
    private String goodsCode;

    /**
     * 商品名称
     */
    @ApiModelProperty(value = "商品名称")
    @NotBlank(message = "商品名称不能为空")
    private String goodsName;

    /**
     * 计划生产数量
     */
    @ApiModelProperty(value = "计划生产数量")
    @NotNull(message = "计划生产数量不能为空")
    private Integer productionNum;

    /**
     * 生产日期
     */
    @ApiModelProperty(value = "生产日期")
    @NotNull(message = "生产日期不能为空")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date productionDate;

    /**
     * Gets the value of batchId.
     *
     * @return the value of batchId
     */
    public Long getBatchId() {
        return batchId;
    }

    /**
     * Sets the batchId. *
     * <p>You can use getBatchId() to get the value of batchId</p>
     * * @param batchId batchId
     */
    public void setBatchId(Long batchId) {
        this.batchId = batchId;
    }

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
     * Gets the value of projectIds.
     *
     * @return the value of projectIds
     */
    public List<Long> getProjectIds() {
        return projectIds;
    }

    /**
     * Sets the projectIds. *
     * <p>You can use getProjectIds() to get the value of projectIds</p>
     * * @param projectIds projectIds
     */
    public void setProjectIds(List<Long> projectIds) {
        this.projectIds = projectIds;
    }

    /**
     * Gets the value of goodsCode.
     *
     * @return the value of goodsCode
     */
    public String getGoodsCode() {
        return goodsCode;
    }

    /**
     * Sets the goodsCode. *
     * <p>You can use getGoodsCode() to get the value of goodsCode</p>
     * * @param goodsCode goodsCode
     */
    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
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
     * Gets the value of productionNum.
     *
     * @return the value of productionNum
     */
    public Integer getProductionNum() {
        return productionNum;
    }

    /**
     * Sets the productionNum. *
     * <p>You can use getProductionNum() to get the value of productionNum</p>
     * * @param productionNum productionNum
     */
    public void setProductionNum(Integer productionNum) {
        this.productionNum = productionNum;
    }

    /**
     * Gets the value of productionDate.
     *
     * @return the value of productionDate
     */
    public Date getProductionDate() {
        return productionDate;
    }

    /**
     * Sets the productionDate. *
     * <p>You can use getProductionDate() to get the value of productionDate</p>
     * * @param productionDate productionDate
     */
    public void setProductionDate(Date productionDate) {
        this.productionDate = productionDate;
    }
}
