package cn.ygyg.quality.sleuth.core.domain.model;

/**
 * 企业标准申请操作内容
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/11 18:49
 * @menu 企业标准申请操作内容
 */
public class ApplyOptContent {
    /**
     * 标题
     */
    private String title;
    /**
     * 操作人名称
     */
    private String userName;
    /**
     * 操作人手机号
     */
    private String userPhone;
    /**
     * 操作主体 公司，平台运营
     */
    private String optSubject;
    /**
     * 反馈类型 1-以满足需求 2-无法满足需求
     */
    private Integer feedbackType;
    /**
     * 反馈意见
     */
    private String feedbackMsg;
    /**
     * 反馈标准ID
     */
    private Long standardId;
    /**
     * 反馈标准code
     */
    private String standardCode;
    /**
     * 反馈标准名称
     */
    private String standardName;
    /** 操作时间 */
    private String optTime;

    /**
     * Gets the value of title. *
     *
     * @return the value of title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title.
     *
     * <p>You can use getTitle() to get the value of title</p>
     *
     * @param title title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the value of userName. *
     *
     * @return the value of userName
     */
    public String getUserName() {
        return userName;
    }

    /**
     * Sets the userName.
     *
     * <p>You can use getUserName() to get the value of userName</p>
     *
     * @param userName userName
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     * Gets the value of userPhone. *
     *
     * @return the value of userPhone
     */
    public String getUserPhone() {
        return userPhone;
    }

    /**
     * Sets the userPhone.
     *
     * <p>You can use getUserPhone() to get the value of userPhone</p>
     *
     * @param userPhone userPhone
     */
    public void setUserPhone(String userPhone) {
        this.userPhone = userPhone;
    }

    /**
     * Gets the value of optSubject. *
     *
     * @return the value of optSubject
     */
    public String getOptSubject() {
        return optSubject;
    }

    /**
     * Sets the optSubject.
     *
     * <p>You can use getOptSubject() to get the value of optSubject</p>
     *
     * @param optSubject optSubject
     */
    public void setOptSubject(String optSubject) {
        this.optSubject = optSubject;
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

    /**
     * Gets the value of standardCode. *
     *
     * @return the value of standardCode
     */
    public String getStandardCode() {
        return standardCode;
    }

    /**
     * Sets the standardCode.
     *
     * <p>You can use getStandardCode() to get the value of standardCode</p>
     *
     * @param standardCode standardCode
     */
    public void setStandardCode(String standardCode) {
        this.standardCode = standardCode;
    }

    /**
     * Gets the value of standardName. *
     *
     * @return the value of standardName
     */
    public String getStandardName() {
        return standardName;
    }

    /**
     * Sets the standardName.
     *
     * <p>You can use getStandardName() to get the value of standardName</p>
     *
     * @param standardName standardName
     */
    public void setStandardName(String standardName) {
        this.standardName = standardName;
    }

    /**
     * Gets the value of optTime. *
     *
     * @return the value of optTime
     */
    public String getOptTime() {
        return optTime;
    }

    /**
     * Sets the optTime.
     *
     * <p>You can use getOptTime() to get the value of optTime</p>
     *
     * @param optTime optTime
     */
    public void setOptTime(String optTime) {
        this.optTime = optTime;
    }
}
