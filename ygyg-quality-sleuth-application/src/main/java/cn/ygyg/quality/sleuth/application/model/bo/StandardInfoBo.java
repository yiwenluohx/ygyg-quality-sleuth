package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/29 17:55
 * @menu
 */
public class StandardInfoBo implements Serializable {

    /**
     * 平台质量控制标准主键
     */
    private Long platformStandardId;

    /**
     * 标准名称
     */
    private String standardName;

    /**
     * 平台标准唯一code
     */
    private String platformStandardUniqueCode;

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

    public String getStandardName() {
        return standardName;
    }

    public void setStandardName(String standardName) {
        this.standardName = standardName;
    }
}
