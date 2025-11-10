package cn.ygyg.quality.sleuth.application.model.cmd;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 平台标准项
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/12 15:47
 */
public class PlatformItemCmd extends StandardItemCmd implements Serializable {


    @NotNull(message = "平台标准idnull")
    private Long platformStandardId;
    /**
     * 类目唯一编码
     */
    @NotNull(message = "类目编码null")
    private String categoryUniqueCode;
    /**
     * 标准依据
     */
    @NotNull(message = "标准依据null")
    private Integer valueSourceType;

    /**
     * 平台标准项id
     */
    private Long platformStandardItemId;

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public Integer getValueSourceType() {
        return valueSourceType;
    }

    public void setValueSourceType(Integer valueSourceType) {
        this.valueSourceType = valueSourceType;
    }

    public Long getPlatformStandardId() {
        return platformStandardId;
    }

    public void setPlatformStandardId(Long platformStandardId) {
        this.platformStandardId = platformStandardId;
    }

    public Long getPlatformStandardItemId() {
        return platformStandardItemId;
    }

    public void setPlatformStandardItemId(Long platformStandardItemId) {
        this.platformStandardItemId = platformStandardItemId;
    }
}
