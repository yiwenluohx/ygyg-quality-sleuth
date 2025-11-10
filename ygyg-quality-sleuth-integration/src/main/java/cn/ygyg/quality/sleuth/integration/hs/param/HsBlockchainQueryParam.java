package cn.ygyg.quality.sleuth.integration.hs.param;

import java.io.Serializable;

/**
 * 恒生区块链上链内容信息查询
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/18 15:25
 * @menu 恒生区块链上链内容信息查询
 */
public class HsBlockchainQueryParam implements Serializable {

    /**
     * 追溯码
     */
    private String traceCode;
    /**
     * 业务编码
     * 1-质控项（追溯码） 2-质控项（批次号） 3-追溯码信息上链
     */
    private String bizType;
    /**
     * 交易ID
     * 如果交易ID不为空，则业务编码必须有值
     */
    private String txId;
    /**
     * 是否按照上链时间排序
     * 0 倒序，1 正序
     */
    private String sort;

    public HsBlockchainQueryParam(String traceCode, String bizType, String txId, String sort) {
        this.traceCode = traceCode;
        this.bizType = bizType;
        this.txId = txId;
        this.sort = sort;
    }

    public HsBlockchainQueryParam() {
    }

    /**
     * Gets the value of traceCode. *
     *
     * @return the value of traceCode
     */
    public String getTraceCode() {
        return traceCode;
    }

    /**
     * Sets the traceCode.
     *
     * <p>You can use getTraceCode() to get the value of traceCode</p>
     *
     * @param traceCode traceCode
     */
    public void setTraceCode(String traceCode) {
        this.traceCode = traceCode;
    }

    /**
     * Gets the value of bizType. *
     *
     * @return the value of bizType
     */
    public String getBizType() {
        return bizType;
    }

    /**
     * Sets the bizType.
     *
     * <p>You can use getBizType() to get the value of bizType</p>
     *
     * @param bizType bizType
     */
    public void setBizType(String bizType) {
        this.bizType = bizType;
    }

    /**
     * Gets the value of txId. *
     *
     * @return the value of txId
     */
    public String getTxId() {
        return txId;
    }

    /**
     * Sets the txId.
     *
     * <p>You can use getTxId() to get the value of txId</p>
     *
     * @param txId txId
     */
    public void setTxId(String txId) {
        this.txId = txId;
    }

    /**
     * Gets the value of sort. *
     *
     * @return the value of sort
     */
    public String getSort() {
        return sort;
    }

    /**
     * Sets the sort.
     *
     * <p>You can use getSort() to get the value of sort</p>
     *
     * @param sort sort
     */
    public void setSort(String sort) {
        this.sort = sort;
    }
}
