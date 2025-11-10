package cn.ygyg.quality.sleuth.integration.hs.err;

import java.io.Serializable;

/**
 * 恒生区块链500错误内容
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/18 16:15
 * @menu 恒生区块链500错误内容
 */
public class HsBlockchainErr500 implements Serializable {


    private String timestamp;

    private Integer status;

    private String error;

    private String message;

    private String path;

    private Integer code;

    /**
     * Gets the value of timestamp. *
     *
     * @return the value of timestamp
     */
    public String getTimestamp() {
        return timestamp;
    }

    /**
     * Sets the timestamp.
     *
     * <p>You can use getTimestamp() to get the value of timestamp</p>
     *
     * @param timestamp timestamp
     */
    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    /**
     * Gets the value of status. *
     *
     * @return the value of status
     */
    public Integer getStatus() {
        return status;
    }

    /**
     * Sets the status.
     *
     * <p>You can use getStatus() to get the value of status</p>
     *
     * @param status status
     */
    public void setStatus(Integer status) {
        this.status = status;
    }

    /**
     * Gets the value of error. *
     *
     * @return the value of error
     */
    public String getError() {
        return error;
    }

    /**
     * Sets the error.
     *
     * <p>You can use getError() to get the value of error</p>
     *
     * @param error error
     */
    public void setError(String error) {
        this.error = error;
    }

    /**
     * Gets the value of message. *
     *
     * @return the value of message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Sets the message.
     *
     * <p>You can use getMessage() to get the value of message</p>
     *
     * @param message message
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Gets the value of path. *
     *
     * @return the value of path
     */
    public String getPath() {
        return path;
    }

    /**
     * Sets the path.
     *
     * <p>You can use getPath() to get the value of path</p>
     *
     * @param path path
     */
    public void setPath(String path) {
        this.path = path;
    }

    /**
     * Gets the value of code. *
     *
     * @return the value of code
     */
    public Integer getCode() {
        return code;
    }

    /**
     * Sets the code.
     *
     * <p>You can use getCode() to get the value of code</p>
     *
     * @param code code
     */
    public void setCode(Integer code) {
        this.code = code;
    }
}
