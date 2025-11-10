package cn.ygyg.quality.sleuth.interfaces.model.vo;

import com.alibaba.fastjson.JSON;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**类目方式查看质检文件出参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
@ApiModel(value = "类目方式查看质检文件")
public class CheckFileCatetorySearchVo implements Serializable {
    private static final long serialVersionUID = -4363276821377863539L;
    /**
     * 类目名称
     */
    @ApiModelProperty(value = "类目名称")
    private String categoryName;

    @ApiModelProperty(value = "类目唯一code")
    private String categoryUniqueCode;

    /**
     * 类目编号
     */
    @ApiModelProperty(value = "类目编号")
    private String categoryCode;
    /**
     * 质检文件数目
     */
    @ApiModelProperty(value = "质检文件数目")
    private Integer checkFileAmount;

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * get
     *
     * @return
     */
    public String getCategoryName() {
        return categoryName;
    }

    /**
     * set
     *
     * @param
     */
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    /**
     * get
     *
     * @return
     */
    public String getCategoryCode() {
        return categoryCode;
    }

    /**
     * set
     *
     * @param
     */
    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

    /**
     * get
     *
     * @return
     */
    public Integer getCheckFileAmount() {
        return checkFileAmount;
    }

    /**
     * set
     *
     * @param
     */
    public void setCheckFileAmount(Integer checkFileAmount) {
        this.checkFileAmount = checkFileAmount;
    }

    /**
     * toString
     *
     * @return
     */
    @Override
    public String toString() {
        return JSON.toJSONString(this);
    }
}
