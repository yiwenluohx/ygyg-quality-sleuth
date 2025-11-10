package cn.ygyg.quality.sleuth.interfaces.model.param;

import java.io.Serializable;

/**
 * 企业标准申请单装填统计
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/14 18:52
 * @menu 企业标准申请单装填统计
 */
public class StandardApplyStateCountVo implements Serializable {

    /** 提交数量 */
    private Integer submitCount;

    /** 受理数量 */
    private Integer acceptCount;

    public StandardApplyStateCountVo() {
    }

    public StandardApplyStateCountVo(Integer submitCount, Integer acceptCount) {
        this.submitCount = submitCount;
        this.acceptCount = acceptCount;
    }

    /**
     * Gets the value of submitCount. *
     *
     * @return the value of submitCount
     */
    public Integer getSubmitCount() {
        return submitCount;
    }

    /**
     * Sets the submitCount.
     *
     * <p>You can use getSubmitCount() to get the value of submitCount</p>
     *
     * @param submitCount submitCount
     */
    public void setSubmitCount(Integer submitCount) {
        this.submitCount = submitCount;
    }

    /**
     * Gets the value of acceptCount. *
     *
     * @return the value of acceptCount
     */
    public Integer getAcceptCount() {
        return acceptCount;
    }

    /**
     * Sets the acceptCount.
     *
     * <p>You can use getAcceptCount() to get the value of acceptCount</p>
     *
     * @param acceptCount acceptCount
     */
    public void setAcceptCount(Integer acceptCount) {
        this.acceptCount = acceptCount;
    }
}
