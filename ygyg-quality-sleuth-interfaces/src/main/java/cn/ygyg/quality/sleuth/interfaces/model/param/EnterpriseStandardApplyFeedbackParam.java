package cn.ygyg.quality.sleuth.interfaces.model.param;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 企业标准申请反馈param
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/12 17:09
 * @menu 企业标准申请反馈param
 */
public class EnterpriseStandardApplyFeedbackParam implements Serializable {
    /**
     * 申请ID
     */
    @NotNull(message = "申请单ID为空")
    private Long applyId;
    /**
     * 反馈类型 1-以满足需求 2-无法满足需求
     */
    @NotNull(message = "反馈类型为空")
    private Integer feedbackType;
    /**
     * 反馈意见
     */
    @NotBlank(message = "反馈意见为空")
    private String feedbackMsg;
    /**
     * 反馈标准ID
     */
    private Long standardId;

    /**
     * Gets the value of applyId. *
     *
     * @return the value of applyId
     */
    public Long getApplyId() {
        return applyId;
    }

    /**
     * Sets the applyId.
     *
     * <p>You can use getApplyId() to get the value of applyId</p>
     *
     * @param applyId applyId
     */
    public void setApplyId(Long applyId) {
        this.applyId = applyId;
    }

    /**
     * Gets the value of feedbackType. *
     *
     * @return the value of feedbackType
     */
    public Integer getFeedbackType() {
        return feedbackType;
    }

    /**
     * Sets the feedbackType.
     *
     * <p>You can use getFeedbackType() to get the value of feedbackType</p>
     *
     * @param feedbackType feedbackType
     */
    public void setFeedbackType(Integer feedbackType) {
        this.feedbackType = feedbackType;
    }

    /**
     * Gets the value of feedbackMsg. *
     *
     * @return the value of feedbackMsg
     */
    public String getFeedbackMsg() {
        return feedbackMsg;
    }

    /**
     * Sets the feedbackMsg.
     *
     * <p>You can use getFeedbackMsg() to get the value of feedbackMsg</p>
     *
     * @param feedbackMsg feedbackMsg
     */
    public void setFeedbackMsg(String feedbackMsg) {
        this.feedbackMsg = feedbackMsg;
    }

    /**
     * Gets the value of standardId. *
     *
     * @return the value of standardId
     */
    public Long getStandardId() {
        return standardId;
    }

    /**
     * Sets the standardId.
     *
     * <p>You can use getStandardId() to get the value of standardId</p>
     *
     * @param standardId standardId
     */
    public void setStandardId(Long standardId) {
        this.standardId = standardId;
    }
}
