package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 生产批次信息详情
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/12/13 15:47
 * @menu 生产批次信息详情
 */
public class BatchInfoVo implements Serializable {
    /**
     * 企业ID
     */
    private Long enterpriseId;
    /**
     *  企业名称
     */
    private String enterpriseName;
    /**
     * 类目Code
     */
    private String categoryUniqueCode;
    /**
     * 商品Code
     */
    private String goodsCode;
    /**
     * 商品名称
     */
    private String goodsName;
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 生产日期
     */
    private String proDate;
    /**
     * 原材料
     */
    private List<RawInfoVo> rawInfoList;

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

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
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

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getProDate() {
        return proDate;
    }

    public void setProDate(String proDate) {
        this.proDate = proDate;
    }

    public List<RawInfoVo> getRawInfoList() {
        return rawInfoList;
    }

    public void setRawInfoList(List<RawInfoVo> rawInfoList) {
        this.rawInfoList = rawInfoList;
    }

    public static class RawInfoVo implements Serializable {

        /**
         * 原材料名称
         */
        private String materialName;
        /**
         * 原材料品牌
         */
        private String materialBrand;
        /**
         * 原材料型号
         */
        private String materialModel;


        public String getMaterialName() {
            return materialName;
        }

        public void setMaterialName(String materialName) {
            this.materialName = materialName;
        }

        public String getMaterialBrand() {
            return materialBrand;
        }

        public void setMaterialBrand(String materialBrand) {
            this.materialBrand = materialBrand;
        }

        public String getMaterialModel() {
            return materialModel;
        }

        public void setMaterialModel(String materialModel) {
            this.materialModel = materialModel;
        }
    }
}
