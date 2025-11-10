package cn.ygyg.quality.sleuth.application.model;

import java.io.Serializable;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/30 16:43
 * @menu
 */
public class UserInfoModel implements Serializable {

    /**
     * 企业id
     */
    private Long userId;

    /**
     * 用户真实姓名
     */
    private String realUserName;

    /**
     * 企业编码
     */
    private String phoneNumber;

    /**
     * 用户邮箱
     */
    private String userEmail;

    /**
     * Gets the value of userId
     *
     * @return the value of userId
     */
    public Long getUserId() {
        return userId;
    }

    /**
     * Sets the userId
     * <p>You can use getUserId() to get the value of userId</p>
     *
     * @param userId userId
     */
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    /**
     * Gets the value of realUserName
     *
     * @return the value of realUserName
     */
    public String getRealUserName() {
        return realUserName;
    }

    /**
     * Sets the realUserName
     * <p>You can use getRealUserName() to get the value of realUserName</p>
     *
     * @param realUserName realUserName
     */
    public void setRealUserName(String realUserName) {
        this.realUserName = realUserName;
    }

    /**
     * Gets the value of phoneNumber
     *
     * @return the value of phoneNumber
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Sets the phoneNumber
     * <p>You can use getPhoneNumber() to get the value of phoneNumber</p>
     *
     * @param phoneNumber phoneNumber
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Gets the value of userEmail
     *
     * @return the value of userEmail
     */
    public String getUserEmail() {
        return userEmail;
    }

    /**
     * Sets the userEmail
     * <p>You can use getUserEmail() to get the value of userEmail</p>
     *
     * @param userEmail userEmail
     */
    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }
}
