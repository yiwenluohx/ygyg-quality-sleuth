package cn.ygyg.quality.sleuth.integration.hs.vo;

import java.io.Serializable;

/**
 * 上链内容查询Vo对象
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/18 13:47
 * @menu 上链内容查询Vo对象
 */
public class UpChainQueryResult implements Serializable {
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
     * 上链内容
     */
    private String content;
    /**
     * 上链内容hash
     */
    private String contentHash;
    /**
     * 备注
     */
    private String remark;
    /**
     * 交易ID
     */
    private String txId;
    /**
     * 上链时间 时间戳格式
     */
    private Long createTime;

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
     * Gets the value of content. *
     *
     * @return the value of content
     */
    public String getContent() {
        return content;
    }

    /**
     * Sets the content.
     *
     * <p>You can use getContent() to get the value of content</p>
     *
     * @param content content
     */
    public void setContent(String content) {
        this.content = content;
    }

    /**
     * Gets the value of contentHash. *
     *
     * @return the value of contentHash
     */
    public String getContentHash() {
        return contentHash;
    }

    /**
     * Sets the contentHash.
     *
     * <p>You can use getContentHash() to get the value of contentHash</p>
     *
     * @param contentHash contentHash
     */
    public void setContentHash(String contentHash) {
        this.contentHash = contentHash;
    }

    /**
     * Gets the value of remark. *
     *
     * @return the value of remark
     */
    public String getRemark() {
        return remark;
    }

    /**
     * Sets the remark.
     *
     * <p>You can use getRemark() to get the value of remark</p>
     *
     * @param remark remark
     */
    public void setRemark(String remark) {
        this.remark = remark;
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
     * Gets the value of createTime. *
     *
     * @return the value of createTime
     */
    public Long getCreateTime() {
        return createTime;
    }

    /**
     * Sets the createTime.
     *
     * <p>You can use getCreateTime() to get the value of createTime</p>
     *
     * @param createTime createTime
     */
    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }
}
