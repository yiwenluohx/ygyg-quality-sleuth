package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.quality.framework.core.pager.PagerModel;
import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;

/**某类目下搜索质检标准文件
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
@ApiModel(value = "某类目下搜索质检标准文件")
public class CheckFileStandardSearchParam extends PagerModel implements Serializable {
    private static final long serialVersionUID = -3133403189546529917L;
    @ApiModelProperty(value = "类目唯一code")
    @NotNull(message = "类目类目唯一编码不能为空")
    private String categoryUniqueCode;
    /**
     * 文件名称、编号
     */
    @ApiModelProperty(value = "文件名称、编号")
    private String fileNameNo;
    /**
     * 发布开始时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ApiModelProperty(value = "发布开始时间")
    private Date beginCtime;

    /**
     * 发布结束时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ApiModelProperty(value = "发布结束时间")
    private Date endCtime;

    @ApiModelProperty(value = "文件级别")
    private String fileLevelUnit;

    /**
     * 状态：0：无效，1：有效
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
     * get
     *
     * @return
     */
    public String getFileNameNo() {
        return fileNameNo;
    }

    /**
     * set
     *
     * @param
     */
    public void setFileNameNo(String fileNameNo) {
        this.fileNameNo = fileNameNo;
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

    public String getFileLevelUnit() {
        return fileLevelUnit;
    }

    public void setFileLevelUnit(String fileLevelUnit) {
        this.fileLevelUnit = fileLevelUnit;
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
