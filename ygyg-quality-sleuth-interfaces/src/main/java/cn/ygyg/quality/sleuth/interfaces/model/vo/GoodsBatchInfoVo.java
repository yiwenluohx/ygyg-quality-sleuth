package cn.ygyg.quality.sleuth.interfaces.model.vo;

import cn.ygyg.quality.sleuth.common.util.DateUtil;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/11 13:38
 */
public class GoodsBatchInfoVo implements Serializable {
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 商品code
     */
    private String goodsCode;
    /**
     * 商品名称
     */
    private String goodsName;
    /**
     * 类目唯一编码
     */
    private String categoryUniqueCode;
    /**
     * 类目名称
     */
    private String categoryName;
    /**
     * 类目路径
     */
    private String categoryNamePath;
    /**
     * 生产日期
     */
    private String productionDate;
    /**
     * 商品数量
     */
    private Long productionNum;

    /**
     * 已生产数量
     */
    private Long producedNum;

    /**
     * 未预警数量
     */
    private Integer notHandledWarningCount;

    /**
     * 不合格数量
     */
    private Integer unQualifiedCount;

    /**
     * 无效数量
     */
    private Integer invalidCount;
    /**
     * 批次id
     */
    private Long productionBatchId;
    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 企业名称
     */
    private String enterpriseName;

    private String uniqueStringCode;

    /**
     * 不达标数量
     */
    private Integer notComplianceNum;

    /**
     * 批次完检数
     */
    private Integer batchOverCheckedNum;

    public Integer getBatchOverCheckedNum() {
        return batchOverCheckedNum;
    }

    public void setBatchOverCheckedNum(Integer batchOverCheckedNum) {
        this.batchOverCheckedNum = batchOverCheckedNum;
    }

    public Integer getNotComplianceNum() {
        return notComplianceNum;
    }

    public void setNotComplianceNum(Integer notComplianceNum) {
        this.notComplianceNum = notComplianceNum;
    }

    public Integer getUnQualifiedCount() {
        return unQualifiedCount;
    }

    public void setUnQualifiedCount(Integer unQualifiedCount) {
        this.unQualifiedCount = unQualifiedCount;
    }

    public Integer getInvalidCount() {
        return invalidCount;
    }

    public void setInvalidCount(Integer invalidCount) {
        this.invalidCount = invalidCount;
    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public String getUniqueStringCode() {
        return uniqueStringCode;
    }

    public void setUniqueStringCode(String uniqueStringCode) {
        this.uniqueStringCode = uniqueStringCode;
    }

    public Long getProducedNum() {
        return producedNum;
    }

    public void setProducedNum(Long producedNum) {
        this.producedNum = producedNum;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryNamePath() {
        return categoryNamePath;
    }

    public void setCategoryNamePath(String categoryNamePath) {
        this.categoryNamePath = categoryNamePath;
    }

    public String getProductionDate() {
        return productionDate;
    }

    public void setProductionDate(String productionDate) {
        this.productionDate = productionDate;
    }

    public Long getProductionNum() {
        return productionNum;
    }

    public void setProductionNum(Long productionNum) {
        this.productionNum = productionNum;
    }

    public Integer getNotHandledWarningCount() {
        return notHandledWarningCount;
    }

    public void setNotHandledWarningCount(Integer notHandledWarningCount) {
        this.notHandledWarningCount = notHandledWarningCount;
    }

    public Long getProductionBatchId() {
        return productionBatchId;
    }

    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }
}
