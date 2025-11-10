package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;

/**
 * 质控偏差分析监督 商品数据明细
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/7/25 15:09
 * @menu 质控偏差分析监督 商品数据明细
 */
public class GoodsDeviateDataDetailVo implements Serializable {
    private String goodsCode;
    private String goodsName;
    private String enterpriseName;
    /**
     * 质控数据
     */
    private Info bhProdInfo;
    /**
     * 仓质检数据
     */
    private Info bhCheckInfo;
    /**
     * 质控平均数据
     */
    private Info bhAvgInfo;
    /**
     * 平均值偏差率
     */
    private double bhAvgDeviateRate;
    /**
     * 壁厚平均值偏差率(带%)
     */
    private String bhAvgRate;
    /**
     * 外径质控数据
     */
    private Info wjProdInfo;
    /**
     * 外径仓质检数据
     */
    private Info wjCheckInfo;
    /**
     * 外径质控平均数据
     */
    private Info wjAvgInfo;
    /**
     * 外径平均值偏差率
     */
    private double wjAvgDeviateRate;
    /**
     * 外径平均值偏差率(带%)
     */
    private String wjAvgRate;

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

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    public Info getBhProdInfo() {
        return bhProdInfo;
    }

    public void setBhProdInfo(Info bhProdInfo) {
        this.bhProdInfo = bhProdInfo;
    }

    public Info getBhCheckInfo() {
        return bhCheckInfo;
    }

    public void setBhCheckInfo(Info bhCheckInfo) {
        this.bhCheckInfo = bhCheckInfo;
    }

    public Info getBhAvgInfo() {
        return bhAvgInfo;
    }

    public void setBhAvgInfo(Info bhAvgInfo) {
        this.bhAvgInfo = bhAvgInfo;
    }

    public double getBhAvgDeviateRate() {
        return bhAvgDeviateRate;
    }

    public void setBhAvgDeviateRate(double bhAvgDeviateRate) {
        this.bhAvgDeviateRate = bhAvgDeviateRate;
        this.bhAvgRate = String.format("%.2f%%",bhAvgDeviateRate*100);
    }

    public Info getWjProdInfo() {
        return wjProdInfo;
    }

    public void setWjProdInfo(Info wjProdInfo) {
        this.wjProdInfo = wjProdInfo;
    }

    public Info getWjCheckInfo() {
        return wjCheckInfo;
    }

    public void setWjCheckInfo(Info wjCheckInfo) {
        this.wjCheckInfo = wjCheckInfo;
    }

    public Info getWjAvgInfo() {
        return wjAvgInfo;
    }

    public void setWjAvgInfo(Info wjAvgInfo) {
        this.wjAvgInfo = wjAvgInfo;
    }

    public double getWjAvgDeviateRate() {
        return wjAvgDeviateRate;
    }

    public void setWjAvgDeviateRate(double wjAvgDeviateRate) {
        this.wjAvgDeviateRate = wjAvgDeviateRate;
        this.wjAvgRate = String.format("%.2f%%",wjAvgDeviateRate*100);
    }

    public String getBhAvgRate() {
        return bhAvgRate;
    }

    public void setBhAvgRate(String bhAvgRate) {
        this.bhAvgRate = bhAvgRate;
    }

    public String getWjAvgRate() {
        return wjAvgRate;
    }

    public void setWjAvgRate(String wjAvgRate) {
        this.wjAvgRate = wjAvgRate;
    }

    /**
     * 值
     */
    public static class Info implements Serializable{
        /**
         * 平均值
         */
        private double avg;
        /**
         * 标准差
         */
        private double deviate;

        public double getAvg() {
            return avg;
        }

        public void setAvg(double avg) {
            this.avg = avg;
        }

        public double getDeviate() {
            return deviate;
        }

        public void setDeviate(double deviate) {
            this.deviate = deviate;
        }
    }
}
