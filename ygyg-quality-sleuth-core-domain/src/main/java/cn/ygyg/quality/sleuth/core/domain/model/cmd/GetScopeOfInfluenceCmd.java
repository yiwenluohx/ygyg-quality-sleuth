package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import java.io.Serializable;

/**
 * 查询影响范围
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/25 20:22
 * @menu 查询影响范围
 */
public class GetScopeOfInfluenceCmd implements Serializable {
    private String goodsCode;
    private String batchNo;
    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }
}
