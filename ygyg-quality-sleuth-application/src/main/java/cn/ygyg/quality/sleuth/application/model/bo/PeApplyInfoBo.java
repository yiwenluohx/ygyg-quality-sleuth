package cn.ygyg.quality.sleuth.application.model.bo;


import java.io.Serializable;
import java.util.List;

/**
 * Pe管应用信息
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2023/6/7 14:07
 * @menu Pe管应用信息
 */
public class PeApplyInfoBo implements Serializable {

    /** 项目名称 */
    private String projectName;

    /** 项目代码 */
    private String projectCode;

    /** 地址 */
    private String address;

    /** 使用min日期 */
    private String putToUseMinDate;

    /** 使用max日期 */
    private String putToUseMaxDate;

    /**
     * 总量
     */
    private Integer allCount;

    /** 商品列表 */
    private List<Goods> goodsList;

    /**
     * Goods
     *
     * @author L·Z
     * @version 1.0.0
     * @date: 2023/06/07
     */
    public static class Goods {
        /** 商品名称 */
        private String goodsName;
        /** 生产批号 */
        private String batchNo;
        /** 数 */
        private Integer count;

        public Goods(String goodsName, String batchNo, Integer count) {
            this.goodsName = goodsName;
            this.batchNo = batchNo;
            this.count = count;
        }

        public Goods() {
        }

        /**
         * Gets the value of goodsName. *
         *
         * @return the value of goodsName
         */
        public String getGoodsName() {
            return goodsName;
        }

        /**
         * Sets the goodsName.
         *
         * <p>You can use getGoodsName() to get the value of goodsName</p>
         *
         * @param goodsName goodsName
         */
        public void setGoodsName(String goodsName) {
            this.goodsName = goodsName;
        }

        /**
         * Gets the value of batchNo. *
         *
         * @return the value of batchNo
         */
        public String getBatchNo() {
            return batchNo;
        }

        /**
         * Sets the batchNo.
         *
         * <p>You can use getBatchNo() to get the value of batchNo</p>
         *
         * @param batchNo batchNo
         */
        public void setBatchNo(String batchNo) {
            this.batchNo = batchNo;
        }

        /**
         * Gets the value of count. *
         *
         * @return the value of count
         */
        public Integer getCount() {
            return count;
        }

        /**
         * Sets the count.
         *
         * <p>You can use getCount() to get the value of count</p>
         *
         * @param count count
         */
        public void setCount(Integer count) {
            this.count = count;
        }
    }

    /**
     * Gets the value of projectName. *
     *
     * @return the value of projectName
     */
    public String getProjectName() {
        return projectName;
    }

    /**
     * Sets the projectName.
     *
     * <p>You can use getProjectName() to get the value of projectName</p>
     *
     * @param projectName projectName
     */
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    /**
     * Gets the value of projectCode. *
     *
     * @return the value of projectCode
     */
    public String getProjectCode() {
        return projectCode;
    }

    /**
     * Sets the projectCode.
     *
     * <p>You can use getProjectCode() to get the value of projectCode</p>
     *
     * @param projectCode projectCode
     */
    public void setProjectCode(String projectCode) {
        this.projectCode = projectCode;
    }

    /**
     * Gets the value of address. *
     *
     * @return the value of address
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address.
     *
     * <p>You can use getAddress() to get the value of address</p>
     *
     * @param address address
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the value of putToUseMinDate. *
     *
     * @return the value of putToUseMinDate
     */
    public String getPutToUseMinDate() {
        return putToUseMinDate;
    }

    /**
     * Sets the putToUseMinDate.
     *
     * <p>You can use getPutToUseMinDate() to get the value of putToUseMinDate</p>
     *
     * @param putToUseMinDate putToUseMinDate
     */
    public void setPutToUseMinDate(String putToUseMinDate) {
        this.putToUseMinDate = putToUseMinDate;
    }

    /**
     * Gets the value of putToUseMaxDate. *
     *
     * @return the value of putToUseMaxDate
     */
    public String getPutToUseMaxDate() {
        return putToUseMaxDate;
    }

    /**
     * Sets the putToUseMaxDate.
     *
     * <p>You can use getPutToUseMaxDate() to get the value of putToUseMaxDate</p>
     *
     * @param putToUseMaxDate putToUseMaxDate
     */
    public void setPutToUseMaxDate(String putToUseMaxDate) {
        this.putToUseMaxDate = putToUseMaxDate;
    }

    /**
     * Gets the value of allCount. *
     *
     * @return the value of allCount
     */
    public Integer getAllCount() {
        return allCount;
    }

    /**
     * Sets the allCount.
     *
     * <p>You can use getAllCount() to get the value of allCount</p>
     *
     * @param allCount allCount
     */
    public void setAllCount(Integer allCount) {
        this.allCount = allCount;
    }

    /**
     * Gets the value of goodsList. *
     *
     * @return the value of goodsList
     */
    public List<Goods> getGoodsList() {
        return goodsList;
    }

    /**
     * Sets the goodsList.
     *
     * <p>You can use getGoodsList() to get the value of goodsList</p>
     *
     * @param goodsList goodsList
     */
    public void setGoodsList(List<Goods> goodsList) {
        this.goodsList = goodsList;
    }
}
