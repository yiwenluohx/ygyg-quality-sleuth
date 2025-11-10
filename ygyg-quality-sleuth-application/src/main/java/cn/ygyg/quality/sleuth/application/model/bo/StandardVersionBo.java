package cn.ygyg.quality.sleuth.application.model.bo;

/**
 * 标准版本集合
 *
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/11 18:55
 * @menu
 */
public class StandardVersionBo {
    /**
     * 平台质量控制标准主键
     */
    private Long platformStandardId;
    /**
     * 平台质量控制标准code
     */
    private String platformStandardUniqueCode;
    /**
     * 版本号
     */
    private Integer dataVersion;
    /**
     * 标准状态  0 待发布/草稿  2已生效
     */
    private Integer state;

    /**
     * Gets the value of platformStandardUniqueCode
     *
     * @return the value of platformStandardUniqueCode
     */
    public String getPlatformStandardUniqueCode() {
        return platformStandardUniqueCode;
    }

    /**
     * Sets the platformStandardUniqueCode
     * <p>You can use getPlatformStandardUniqueCode() to get the value of platformStandardUniqueCode</p>
     *
     * @param platformStandardUniqueCode platformStandardUniqueCode
     */
    public void setPlatformStandardUniqueCode(String platformStandardUniqueCode) {
        this.platformStandardUniqueCode = platformStandardUniqueCode;
    }

    public Long getPlatformStandardId() {
        return platformStandardId;
    }

    public void setPlatformStandardId(Long platformStandardId) {
        this.platformStandardId = platformStandardId;
    }

    public Integer getDataVersion() {
        return dataVersion;
    }

    public void setDataVersion(Integer dataVersion) {
        this.dataVersion = dataVersion;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }
}
