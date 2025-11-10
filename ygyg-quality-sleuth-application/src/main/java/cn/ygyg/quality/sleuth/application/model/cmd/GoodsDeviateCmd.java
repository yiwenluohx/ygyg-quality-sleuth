package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.ygyg.framework.core.bo.PageQueryBo;

import java.io.Serializable;

/**
 * 商品维度查询对比信息
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/7/24 19:55
 * @menu 商品维度查询对比信息
 */
public class GoodsDeviateCmd extends PageQueryBo implements Serializable {
    /**
     * 类目CODE
     */
    private String categoryUniqueCode;
    /**
     * 公司ID
     */
    private Long enterpriseId;
    /**
     * 商品名称
     */
    private String goodsName;

    /**
     * 排序规则
     */
    private Integer orderType;

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public Integer getOrderType() {
        return orderType;
    }

    public void setOrderType(Integer orderType) {
        this.orderType = orderType;
    }
}
