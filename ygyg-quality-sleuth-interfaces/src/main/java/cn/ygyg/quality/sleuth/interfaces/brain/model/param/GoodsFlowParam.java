package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 平台品类质量检测 - 商品流向查询入参param
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2023/5/17 下午2:45
 * @menu 平台品类质量检测 - 商品流向查询入参param
 */
public class GoodsFlowParam implements Serializable {
    /**
     * 追溯码
     */
    private String traceCode;

    /**
     * 生产批次
     */
    private String batchNo;

    /**
     * 商品code
     */
    private String goodsCode;

    /**
     * 企业id
     */
    @NotNull(message = "企业ID不能为空")
    private Long eid;

    public String getTraceCode() {
        return traceCode;
    }

    public void setTraceCode(String traceCode) {
        this.traceCode = traceCode;
    }

    /**
     * Gets the value of eid.
     *
     * @return the value of eid
     */
    public Long getEid() {
        return eid;
    }

    /**
     * Sets the eid. *
     * <p>You can use getEid() to get the value of eid</p>
     * * @param eid eid
     */
    public void setEid(Long eid) {
        this.eid = eid;
    }

    /**
     * Gets the value of batchNo.
     *
     * @return the value of batchNo
     */
    public String getBatchNo() {
        return batchNo;
    }

    /**
     * Sets the batchNo. *
     * <p>You can use getBatchNo() to get the value of batchNo</p>
     * * @param batchNo batchNo
     */
    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    /**
     * Gets the value of goodsCode.
     *
     * @return the value of goodsCode
     */
    public String getGoodsCode() {
        return goodsCode;
    }

    /**
     * Sets the goodsCode. *
     * <p>You can use getGoodsCode() to get the value of goodsCode</p>
     * * @param goodsCode goodsCode
     */
    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }
}
