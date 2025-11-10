package cn.ygyg.quality.sleuth.core.domain.model;

import com.google.common.collect.Lists;

import java.util.ArrayList;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/24 下午12:08
 * @menu
 */
public class GoodsBatch {
    private String batchNo;
    private String goodsCode;

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }


    public static GoodsBatch of(String batchNo, String goodsCode) {
        GoodsBatch goodsBatch = new GoodsBatch();
        goodsBatch.setBatchNo(batchNo);
        goodsBatch.setGoodsCode(goodsCode);
        return goodsBatch;
    }
}
