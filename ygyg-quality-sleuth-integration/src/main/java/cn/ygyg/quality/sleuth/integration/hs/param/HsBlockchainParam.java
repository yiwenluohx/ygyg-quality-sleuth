package cn.ygyg.quality.sleuth.integration.hs.param;

import cn.ygyg.quality.sleuth.integration.hs.constant.BlockchainConstant;

import java.io.Serializable;
import java.util.List;

/**
 * 恒生区块链方法请求参数
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/18 15:25
 * @menu 恒生区块链方法请求参数
 */
public class HsBlockchainParam implements Serializable {

    /** 链码名称 */
    private String chaincodeName = BlockchainConstant.CHAIN_CODE_NAME;

    /** 通道名称，默认default */
    private String channelName = BlockchainConstant.CHANNEL_NAME;

    /** 方法 */
    private String method;

    /** 请求参数 */
    private List<String> args;

    public HsBlockchainParam() {
    }

    public HsBlockchainParam(String method, List<String> args) {
        this.method = method;
        this.args = args;
    }

    /**
     * Gets the value of chaincodeName. *
     *
     * @return the value of chaincodeName
     */
    public String getChaincodeName() {
        return chaincodeName;
    }

    /**
     * Sets the chaincodeName.
     *
     * <p>You can use getChaincodeName() to get the value of chaincodeName</p>
     *
     * @param chaincodeName chaincodeName
     */
    public void setChaincodeName(String chaincodeName) {
        this.chaincodeName = chaincodeName;
    }

    /**
     * Gets the value of channelName. *
     *
     * @return the value of channelName
     */
    public String getChannelName() {
        return channelName;
    }

    /**
     * Sets the channelName.
     *
     * <p>You can use getChannelName() to get the value of channelName</p>
     *
     * @param channelName channelName
     */
    public void setChannelName(String channelName) {
        this.channelName = channelName;
    }

    /**
     * Gets the value of method. *
     *
     * @return the value of method
     */
    public String getMethod() {
        return method;
    }

    /**
     * Sets the method.
     *
     * <p>You can use getMethod() to get the value of method</p>
     *
     * @param method method
     */
    public void setMethod(String method) {
        this.method = method;
    }

    /**
     * Gets the value of args. *
     *
     * @return the value of args
     */
    public List<String> getArgs() {
        return args;
    }

    /**
     * Sets the args.
     *
     * <p>You can use getArgs() to get the value of args</p>
     *
     * @param args args
     */
    public void setArgs(List<String> args) {
        this.args = args;
    }
}
