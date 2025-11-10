package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import cn.ygyg.quality.sleuth.application.model.ComprehensiveDeviateInfoModel;

import java.io.Serializable;
import java.util.List;

/**
 * 商品数据对比列表
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/7/24 20:16
 * @menu 商品数据对比列表
 */
public class GoodsDeviateContrastVo implements Serializable {
    /**
     * 主键
     */
    private Long goodsItemDeviateStatisticsId;
    /**
     * 企业ID
     * Code generator automatic generation
     */
    private Long enterpriseId;
    /**
     * 企业名称
     */
    private String enterpriseName;
    /**
     * 类目
     */
    private String categoryUniqueCode;
    /**
     * 商品code
     */
    private String goodsCode;
    /**
     * 商品名称
     */
    private String goodsName;
    /**
     * 壁厚信息
     */
    private List<InfoValue> bhInfoValue;
    /**
     * 外径信息
     */
    private List<InfoValue> wjInfoValue;
    /**
     * 偏差问题
     */
    private ComprehensiveDeviateInfoModel deviateInfo;
    /**
     * 分析建议
     */
    private String suggest;

    public Long getGoodsItemDeviateStatisticsId() {
        return goodsItemDeviateStatisticsId;
    }

    public void setGoodsItemDeviateStatisticsId(Long goodsItemDeviateStatisticsId) {
        this.goodsItemDeviateStatisticsId = goodsItemDeviateStatisticsId;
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

    public List<InfoValue> getBhInfoValue() {
        return bhInfoValue;
    }

    public void setBhInfoValue(List<InfoValue> bhInfoValue) {
        this.bhInfoValue = bhInfoValue;
    }

    public List<InfoValue> getWjInfoValue() {
        return wjInfoValue;
    }

    public void setWjInfoValue(List<InfoValue> wjInfoValue) {
        this.wjInfoValue = wjInfoValue;
    }

    public ComprehensiveDeviateInfoModel getDeviateInfo() {
        return deviateInfo;
    }

    public void setDeviateInfo(ComprehensiveDeviateInfoModel deviateInfo) {
        this.deviateInfo = deviateInfo;
    }

    public String getSuggest() {
        return suggest;
    }

    public void setSuggest(String suggest) {
        this.suggest = suggest;
    }

    /**
     * 数值信息
     */
    public static class InfoValue implements Serializable{
        /**
         * 数据来源 (1、生产端数据，2、中心仓数据，3、各供应商生产段平均值)
         */
        private Integer dataSource;
        /**
         * 平均值
         */
        private double avg;
        /**
         * 最大值
         */
        private double max;
        /**
         * 最小值
         */
        private double min;
        /**
         * 标准差
         */
        private double deviate;
        /**
         * 数据量
         */
        private double total;
        /**
         * 合格率
         */
        private double good;

        public Integer getDataSource() {
            return dataSource;
        }

        public void setDataSource(Integer dataSource) {
            this.dataSource = dataSource;
        }

        public double getAvg() {
            return avg;
        }

        public void setAvg(double avg) {
            this.avg = avg;
        }

        public double getMax() {
            return max;
        }

        public void setMax(double max) {
            this.max = max;
        }

        public double getMin() {
            return min;
        }

        public void setMin(double min) {
            this.min = min;
        }

        public double getDeviate() {
            return deviate;
        }

        public void setDeviate(double deviate) {
            this.deviate = deviate;
        }

        public double getTotal() {
            return total;
        }

        public void setTotal(double total) {
            this.total = total;
        }

        public double getGood() {
            return good;
        }

        public void setGood(double good) {
            this.good = good;
        }
    }
}
