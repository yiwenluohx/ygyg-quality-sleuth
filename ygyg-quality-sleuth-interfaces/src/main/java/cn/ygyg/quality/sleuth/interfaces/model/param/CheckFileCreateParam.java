package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.ygyg.quality.sleuth.application.model.AttachmentModel;
import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * ClassName: CheckFileCreateParam
 * Description:新增质检文件
 * Author: houpengxiang
 * Date: 2021/12/12 10:53
 * History:
 * <author>          <time>          <version>          <desc>
 * 作者姓名           修改时间           版本号              描述
 */
@ApiModel(value = "新增质检文件")
public class CheckFileCreateParam implements Serializable {
    private static final long serialVersionUID = 777552880471771047L;

   /* @ApiModelProperty(value = "类目唯一code")
    @NotNull(message = "类目类目唯一编码不能为空")
    private String categoryUniqueCode;*/
    /**
     * 文件编号
     */
    @ApiModelProperty(value = "文件编号")
    @NotEmpty(message = "请输入文件编号")
    @Size(max = 30, message = "质量文件编号最长30个字")
    private String fileNo;
    /**
     * 文件名称
     */
    @ApiModelProperty(value = "文件名称")
    @NotEmpty(message = "请输入文件名称")
    @Size(max = 50, message = "文件名称最长50个字")
    private String fileName;
    /**
     * 文件级别 1-国家级 2-企业级
     */
    @ApiModelProperty(value = "文件级别")
    @NotEmpty(message = "请输入文件级别")
    private String fileLevelUnit;
    @ApiModelProperty(value = "文件级别")
    @NotEmpty(message = "请输入文件级别")
    private String fileLevelName;
    /**
     * 发布单位
     */
    @ApiModelProperty(value = "发布单位")
    @NotEmpty(message = "请输入发布单位")
    @Size(max = 50, message = "发布单位最长50个字")
    private String publishUnit;
    /**
     * 发布日期
     */
    @ApiModelProperty(value = "发布日期")
    @NotNull(message = "发布日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date publishDate;
    /**
     * 实施日期
     */
    @ApiModelProperty(value = "实施日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date executeDate;
    /**
     * 作废日期
     */
    @ApiModelProperty(value = "作废日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date invalidDate;
    /**
     * 文件附件
     */
    @ApiModelProperty(value = "文件附件")
    private List<AttachmentModel> fileInfo;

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
    public String getFileNo() {
        return fileNo;
    }

    /**
     * set
     *
     * @param
     */
    public void setFileNo(String fileNo) {
        this.fileNo = fileNo;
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

    public String getFileLevelUnit() {
        return fileLevelUnit;
    }

    public void setFileLevelUnit(String fileLevelUnit) {
        this.fileLevelUnit = fileLevelUnit;
    }

    public String getFileLevelName() {
        return fileLevelName;
    }

    public void setFileLevelName(String fileLevelName) {
        this.fileLevelName = fileLevelName;
    }

    /**
     * get
     *
     * @return
     */
    public String getPublishUnit() {
        return publishUnit;
    }

    /**
     * set
     *
     * @param
     */
    public void setPublishUnit(String publishUnit) {
        this.publishUnit = publishUnit;
    }

    /**
     * get
     *
     * @return
     */
    public Date getPublishDate() {
        return publishDate;
    }

    /**
     * set
     *
     * @param
     */
    public void setPublishDate(Date publishDate) {
        this.publishDate = publishDate;
    }

    /**
     * get
     *
     * @return
     */
    public Date getExecuteDate() {
        return executeDate;
    }

    /**
     * set
     *
     * @param
     */
    public void setExecuteDate(Date executeDate) {
        this.executeDate = executeDate;
    }

    /**
     * get
     *
     * @return
     */
    public Date getInvalidDate() {
        return invalidDate;
    }

    /**
     * set
     *
     * @param
     */
    public void setInvalidDate(Date invalidDate) {
        this.invalidDate = invalidDate;
    }

    public List<AttachmentModel> getFileInfo() {
        return fileInfo;
    }

    public void setFileInfo(List<AttachmentModel> fileInfo) {
        this.fileInfo = fileInfo;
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
