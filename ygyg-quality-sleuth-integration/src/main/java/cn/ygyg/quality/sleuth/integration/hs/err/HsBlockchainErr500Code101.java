package cn.ygyg.quality.sleuth.integration.hs.err;

import java.io.Serializable;

/**
 * 恒生区块链500错误内容 - code 101
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/18 16:15
 * @menu 恒生区块链500错误内容 - code 101
 */
public class HsBlockchainErr500Code101 implements Serializable {

    /**
     * 错误信息
     */
    private String msg;

    /**
     * 交易ID
     */
    private String txId;

    /**
     * Gets the value of msg. *
     *
     * @return the value of msg
     */
    public String getMsg() {
        return msg;
    }

    /**
     * Sets the msg.
     *
     * <p>You can use getMsg() to get the value of msg</p>
     *
     * @param msg msg
     */
    public void setMsg(String msg) {
        this.msg = msg;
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
}
