package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.quality.framework.core.pager.PagerModel;
import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.Past;
import java.io.Serializable;
import java.util.Date;

/**质量文件列表入参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
@ApiModel(value = "搜索质检文件")
public class CheckFileSearchParam extends PagerModel implements Serializable {
    private static final long serialVersionUID = 5616102448077430983L;

    @ApiModelProperty(value = "类目唯一code")
    private String categoryUniqueCode;

    /**
     * 文件名称
     */
    @ApiModelProperty(value = "文件名称")
    private String fileName;
    /**
     * 创建开始时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ApiModelProperty(value = "创建开始时间")
    private Date beginCtime;

    /**
     * 创建结束时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Past(message = "结束时间必须早于当前时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ApiModelProperty(value = "创建结束时间")
    private Date endCtime;

    /**
     * 状态 0 无效 1 有效
     */
    @ApiModelProperty(value = "状态")
    private Integer state;


    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * serialVersionUID
     *
     * @return
     */
    public static long getSerialVersionUID() {
        return serialVersionUID;
    }


    /**
     * get
     *
     * @return
     */
    public String getFileName() {
        return fileName;
    }

    /**
     * set
     *
     * @param
     */
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    /**
     * get
     *
     * @return
     */
    public Date getBeginCtime() {
        return beginCtime;
    }

    /**
     * set
     *
     * @param
     */
    public void setBeginCtime(Date beginCtime) {
        this.beginCtime = beginCtime;
    }

    /**
     * get
     *
     * @return
     */
    public Date getEndCtime() {
        return endCtime;
    }

    /**
     * set
     *
     * @param
     */
    public void setEndCtime(Date endCtime) {
        this.endCtime = endCtime;
    }

    /**
     * get
     *
     * @return
     */
    public Integer getState() {
        return state;
    }

    /**
     * set
     *
     * @param
     */
    public void setState(Integer state) {
        this.state = state;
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
