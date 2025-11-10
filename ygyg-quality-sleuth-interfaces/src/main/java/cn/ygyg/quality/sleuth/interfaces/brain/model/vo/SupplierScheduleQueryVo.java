package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 生产方排产计划列表查询出参vo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/12/11 下午4:58
 * @menu 生产方排产计划列表查询出参vo
 */
@ApiModel(value = "生产方排产计划列表查询出参vo")
public class SupplierScheduleQueryVo implements Serializable {

    /**
     * 生产批次id
     */
    @ApiModelProperty(value = "生产批次id")
    private Long batchId;

    /**
     * 生产批次号
     */
    @ApiModelProperty(value = "生产批次号")
    private String batchNo;

    /**
     * 商品code
     */
    @ApiModelProperty(value = "商品code")
    private String goodsCode;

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
     * 类目名称
     */
    @ApiModelProperty(value = "类目名称")
    private String categoryName;

    /**
     * 生产日期
     */
    @ApiModelProperty(value = "生产日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date productionDate;

    /**
     * 计划生产数量
     */
    @ApiModelProperty(value = "计划生产数量")
    private Integer productionNum;

    /**
     * 是否已关联质控实例
     */
    @ApiModelProperty(value = "是否已关联质控实例 0:未关联 1: 已关联")
    private Integer projectFlag;

    /**
     * 原材料信息
     */
    @ApiModelProperty(value = "原材料信息")
    private List<RawMaterial> rawMaterials;

    /**
     * 引用实例信息
     */
    @ApiModelProperty(value = "引用实例信息")
    private List<QuoteProject> quoteProjects;

    public static class RawMaterial implements Serializable {
        /**
         * 原料名称
         */
        @ApiModelProperty(value = "原料名称")
        private String materialName;

        /**
         * 原料品牌
         */
        @ApiModelProperty(value = "原料品牌")
        private String materialBrand;

        /**
         * 原料型号
         */
        @ApiModelProperty(value = "原料型号")
        private String materialModel;

        /**
         * Gets the value of materialName.
         *
         * @return the value of materialName
         */
        public String getMaterialName() {
            return materialName;
        }

        /**
         * Sets the materialName. *
         * <p>You can use getMaterialName() to get the value of materialName</p>
         * * @param materialName materialName
         */
        public void setMaterialName(String materialName) {
            this.materialName = materialName;
        }

        /**
         * Gets the value of materialBrand.
         *
         * @return the value of materialBrand
         */
        public String getMaterialBrand() {
            return materialBrand;
        }

        /**
         * Sets the materialBrand. *
         * <p>You can use getMaterialBrand() to get the value of materialBrand</p>
         * * @param materialBrand materialBrand
         */
        public void setMaterialBrand(String materialBrand) {
            this.materialBrand = materialBrand;
        }

        /**
         * Gets the value of materialModel.
         *
         * @return the value of materialModel
         */
        public String getMaterialModel() {
            return materialModel;
        }

        /**
         * Sets the materialModel. *
         * <p>You can use getMaterialModel() to get the value of materialModel</p>
         * * @param materialModel materialModel
         */
        public void setMaterialModel(String materialModel) {
            this.materialModel = materialModel;
        }
    }

    public static class QuoteProject implements Serializable {

        /**
         * 实例id
         */
        @ApiModelProperty(value = "实例id")
        public Long projectId;

        /**
         * 实例名称
         */
        @ApiModelProperty(value = "实例名称")
        private String projectName;

        /**
         * Gets the value of projectId.
         *
         * @return the value of projectId
         */
        public Long getProjectId() {
            return projectId;
        }

        /**
         * Sets the projectId. *
         * <p>You can use getProjectId() to get the value of projectId</p>
         * * @param projectId projectId
         */
        public void setProjectId(Long projectId) {
            this.projectId = projectId;
        }

        /**
         * Gets the value of projectName.
         *
         * @return the value of projectName
         */
        public String getProjectName() {
            return projectName;
        }

        /**
         * Sets the projectName. *
         * <p>You can use getProjectName() to get the value of projectName</p>
         * * @param projectName projectName
         */
        public void setProjectName(String projectName) {
            this.projectName = projectName;
        }
    }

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
     * Gets the value of categoryName.
     *
     * @return the value of categoryName
     */
    public String getCategoryName() {
        return categoryName;
    }

    /**
     * Sets the categoryName. *
     * <p>You can use getCategoryName() to get the value of categoryName</p>
     * * @param categoryName categoryName
     */
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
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
     * Gets the value of projectFlag.
     *
     * @return the value of projectFlag
     */
    public Integer getProjectFlag() {
        return projectFlag;
    }

    /**
     * Sets the projectFlag. *
     * <p>You can use getProjectFlag() to get the value of projectFlag</p>
     * * @param projectFlag projectFlag
     */
    public void setProjectFlag(Integer projectFlag) {
        this.projectFlag = projectFlag;
    }

    /**
     * Gets the value of rawMaterials.
     *
     * @return the value of rawMaterials
     */
    public List<RawMaterial> getRawMaterials() {
        return rawMaterials;
    }

    /**
     * Sets the rawMaterials. *
     * <p>You can use getRawMaterials() to get the value of rawMaterials</p>
     * * @param rawMaterials rawMaterials
     */
    public void setRawMaterials(List<RawMaterial> rawMaterials) {
        this.rawMaterials = rawMaterials;
    }

    /**
     * Gets the value of quoteProjects.
     *
     * @return the value of quoteProjects
     */
    public List<QuoteProject> getQuoteProjects() {
        return quoteProjects;
    }

    /**
     * Sets the quoteProjects. *
     * <p>You can use getQuoteProjects() to get the value of quoteProjects</p>
     * * @param quoteProjects quoteProjects
     */
    public void setQuoteProjects(List<QuoteProject> quoteProjects) {
        this.quoteProjects = quoteProjects;
    }
}
