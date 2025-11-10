package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * 企业质量事件列表返回对象
 *
 * @author G.X
 * @version 1.0.0
 * @date 2023/05/18
 */
public class EntEventItemBo implements Serializable {
    /**
     * 事件级别
     */
    private String eventLevel;
    /**
     * 生产批号
     */
    private String batchNo;
    /**
     * 商品数
     */
    private Integer goodsCount;
    /**
     * 问题描述
     */
    private String errordesc;

    /**
     * 创建时间
     */
    private String createTime;

    public String getEventLevel() {
        return eventLevel;
    }

    public void setEventLevel(String eventLevel) {
        this.eventLevel = eventLevel;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public Integer getGoodsCount() {
        return goodsCount;
    }

    public void setGoodsCount(Integer goodsCount) {
        this.goodsCount = goodsCount;
    }

    public String getErrordesc() {
        return errordesc;
    }

    public void setErrordesc(String errordesc) {
        this.errordesc = errordesc;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}
