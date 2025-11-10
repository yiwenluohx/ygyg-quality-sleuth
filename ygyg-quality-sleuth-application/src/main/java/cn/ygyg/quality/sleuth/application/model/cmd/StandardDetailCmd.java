package cn.ygyg.quality.sleuth.application.model.cmd;

/**
 * 平台标准详情入参
 *
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/11 18:30
 * @menu
 */
public class StandardDetailCmd {

    /**
     * 平台质量控制标准主键
     */
    private Long platformStandardId;

    /**
     * 平台标准唯一code
     */
    private String platformStandardUniqueCode;

    /**
     * 标准状态  0 待发布/草稿  2已生效
     */
    private Integer state;

    /**
     * Gets the value of platformStandardId
     *
     * @return the value of platformStandardId
     */
    public Long getPlatformStandardId() {
        return platformStandardId;
    }

    /**
     * Sets the platformStandardId
     * <p>You can use getPlatformStandardId() to get the value of platformStandardId</p>
     *
     * @param platformStandardId platformStandardId
     */
    public void setPlatformStandardId(Long platformStandardId) {
        this.platformStandardId = platformStandardId;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }

    public String getPlatformStandardUniqueCode() {
        return platformStandardUniqueCode;
    }

    public void setPlatformStandardUniqueCode(String platformStandardUniqueCode) {
        this.platformStandardUniqueCode = platformStandardUniqueCode;
    }
}
