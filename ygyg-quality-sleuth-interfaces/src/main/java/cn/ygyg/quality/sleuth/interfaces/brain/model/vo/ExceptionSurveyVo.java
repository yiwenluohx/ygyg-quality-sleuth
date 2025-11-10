package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;

/**
 * 异常概述
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/17 13:58
 * @menu 异常概述
 */
public class ExceptionSurveyVo implements Serializable {
    /**
     * 质检项名称
     */
    private String checkItemName;
    /**
     * 商品个数
     */
    private Integer goodsCount;

    public String getCheckItemName() {
        return checkItemName;
    }

    public void setCheckItemName(String checkItemName) {
        this.checkItemName = checkItemName;
    }

    public Integer getGoodsCount() {
        return goodsCount;
    }

    public void setGoodsCount(Integer goodsCount) {
        this.goodsCount = goodsCount;
    }
}
