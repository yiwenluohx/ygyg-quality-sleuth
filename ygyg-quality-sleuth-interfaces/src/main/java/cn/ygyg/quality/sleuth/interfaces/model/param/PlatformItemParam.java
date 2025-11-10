package cn.ygyg.quality.sleuth.interfaces.model.param;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 平台标准项
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/12 15:47
 */
public class PlatformItemParam extends StandardItemParam implements Serializable {

    /**
     * 平台标准id
     */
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

    public Long getPlatformStandardItemId() {
        return platformStandardItemId;
    }

    public void setPlatformStandardItemId(Long platformStandardItemId) {
        this.platformStandardItemId = platformStandardItemId;
    }

    public Long getPlatformStandardId() {
        return platformStandardId;
    }

    public void setPlatformStandardId(Long platformStandardId) {
        this.platformStandardId = platformStandardId;
    }
}
