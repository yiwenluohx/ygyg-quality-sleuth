package cn.ygyg.quality.sleuth.interfaces.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Date;

/**
 * 标准查询返回值公共Vo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/12 上午10:35
 * @menu 标准查询返回值公共Vo
 */
@ApiModel(value = "标准查询返回值公共Vo")
public class StandardQueryVo implements Serializable {

    /**
     * 标准ID
     */
    @ApiModelProperty(value = "标准ID")
    private Long platformStandardId;

    /**
     * 标准名称
     */
    @ApiModelProperty(value = "标准名称")
    private String standardName;

    /**
     * 类目唯一code
     */
    @ApiModelProperty(value = "类目唯一code")
    private String categoryUniqueCode;

    /**
     * 类目名称路径，平台类目时有
     */
    @ApiModelProperty(value = "类目名称")
    private String categoryNamePath;

    /**
     * 平台标准唯一code
     */
    @ApiModelProperty(value = "平台标准唯一code")
    private String platformStandardUniqueCode;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date createTime;

    /**
     * Gets the value of platformStandardId.
     *
     * @return the value of platformStandardId
     */
    public Long getPlatformStandardId() {
        return platformStandardId;
    }

    /**
     * Sets the platformStandardId. *
     * <p>You can use getPlatformStandardId() to get the value of platformStandardId</p>
     * * @param platformStandardId platformStandardId
     */
    public void setPlatformStandardId(Long platformStandardId) {
        this.platformStandardId = platformStandardId;
    }

    /**
     * Gets the value of standardName.
     *
     * @return the value of standardName
     */
    public String getStandardName() {
        return standardName;
    }

    /**
     * Sets the standardName. *
     * <p>You can use getStandardName() to get the value of standardName</p>
     * * @param standardName standardName
     */
    public void setStandardName(String standardName) {
        this.standardName = standardName;
    }

    /**
     * Gets the value of categoryUniqueCode.
     *
     * @return the value of categoryUniqueCode
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the categoryUniqueCode. *
     * <p>You can use getCategoryUniqueCode() to get the value of categoryUniqueCode</p>
     * * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * Gets the value of categoryNamePath.
     *
     * @return the value of categoryNamePath
     */
    public String getCategoryNamePath() {
        return categoryNamePath;
    }

    /**
     * Sets the categoryNamePath. *
     * <p>You can use getCategoryNamePath() to get the value of categoryNamePath</p>
     * * @param categoryNamePath categoryNamePath
     */
    public void setCategoryNamePath(String categoryNamePath) {
        this.categoryNamePath = categoryNamePath;
    }

    /**
     * Gets the value of platformStandardUniqueCode.
     *
     * @return the value of platformStandardUniqueCode
     */
    public String getPlatformStandardUniqueCode() {
        return platformStandardUniqueCode;
    }

    /**
     * Sets the platformStandardUniqueCode. *
     * <p>You can use getPlatformStandardUniqueCode() to get the value of platformStandardUniqueCode</p>
     * * @param platformStandardUniqueCode platformStandardUniqueCode
     */
    public void setPlatformStandardUniqueCode(String platformStandardUniqueCode) {
        this.platformStandardUniqueCode = platformStandardUniqueCode;
    }

    /**
     * Gets the value of createTime.
     *
     * @return the value of createTime
     */
    public Date getCreateTime() {
        return createTime;
    }

    /**
     * Sets the createTime. *
     * <p>You can use getCreateTime() to get the value of createTime</p>
     * * @param createTime createTime
     */
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}
