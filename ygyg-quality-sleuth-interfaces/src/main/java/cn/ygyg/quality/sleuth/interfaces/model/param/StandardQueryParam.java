package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.quality.framework.core.pager.PagerModel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Date;

/**
 * 标准查询公共入参param
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/12 上午10:14
 * @menu 标准查询公共入参param
 */
@ApiModel(value = "标准查询公共入参param")
public class StandardQueryParam extends PagerModel implements Serializable {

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
     * 创建开始时间
     */
    @ApiModelProperty(value = "创建开始时间")
    private Date createStartTime;

    /**
     * 创建结束时间
     */
    @ApiModelProperty(value = "创建结束时间")
    private Date createEndTime;

    /**
     * 排序 降序：desc  升序： asc
     */
    @ApiModelProperty(value = "排序 降序：desc  升序： asc")
    private String sort;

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
     * Gets the value of createStartTime.
     *
     * @return the value of createStartTime
     */
    public Date getCreateStartTime() {
        return createStartTime;
    }

    /**
     * Sets the createStartTime. *
     * <p>You can use getCreateStartTime() to get the value of createStartTime</p>
     * * @param createStartTime createStartTime
     */
    public void setCreateStartTime(Date createStartTime) {
        this.createStartTime = createStartTime;
    }

    /**
     * Gets the value of createEndTime.
     *
     * @return the value of createEndTime
     */
    public Date getCreateEndTime() {
        return createEndTime;
    }

    /**
     * Sets the createEndTime. *
     * <p>You can use getCreateEndTime() to get the value of createEndTime</p>
     * * @param createEndTime createEndTime
     */
    public void setCreateEndTime(Date createEndTime) {
        this.createEndTime = createEndTime;
    }

    /**
     * Gets the value of sort.
     *
     * @return the value of sort
     */
    public String getSort() {
        return sort;
    }

    /**
     * Sets the sort. *
     * <p>You can use getSort() to get the value of sort</p>
     * * @param sort sort
     */
    public void setSort(String sort) {
        this.sort = sort;
    }
}
