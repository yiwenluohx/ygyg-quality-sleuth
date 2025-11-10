package cn.ygyg.quality.sleuth.application.model.bo;

import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.persistence.Column;
import java.io.Serializable;
import java.util.Date;

/**
 * ClassName: CheckFileStandardSearchVO
 * Description:搜索质检标准文件
 * Author: houpengxiang
 * Date: 2021/12/12 10:53
 * History:
 * <author>          <time>          <version>          <desc>
 * 作者姓名           修改时间           版本号              描述
 */
@ApiModel(value = "搜索质检标准文件")
public class CheckFileStandardSearchBo implements Serializable {
    private static final long serialVersionUID = -1073770072653012821L;
    /**
     * 质量依据文件主键
     *
     * @ApiModelProperty
     */
    @ApiModelProperty(value = "质量依据文件主键")
    private Long checkFileId;
    /**
     * 文件编号
     *
     * @ApiModelProperty
     */
    @ApiModelProperty(value = "文件编号")
    private String fileNo;
    /**
     * 文件名称
     *
     * @ApiModelProperty
     */
    @ApiModelProperty(value = "文件名称")
    private String fileName;
    /**
     * 文件级别
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "文件级别")
    private String fileLevelUnit;
    /**
     * 文件级别
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "文件级别")
    private String fileLevelName;

    /**
     * 发布单位
     *
     * @ApiModelProperty
     */
    @ApiModelProperty(value = "发布单位")
    private String publishUnit;
    /**
     * 发布日期
     *
     * @ApiModelProperty
     */
    @ApiModelProperty(value = "发布日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date publishDate;

    /**
     * 文件状态： 无效， 有效
     *
     * @ApiModelProperty
     */
    @ApiModelProperty(value = "文件状态")
    private String state;
    private Date invalidDate;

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

    public Date getInvalidDate() {
        return invalidDate;
    }

    public void setInvalidDate(Date invalidDate) {
        this.invalidDate = invalidDate;
    }

    /**
     * get
     *
     * @return
     */
    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Long getCheckFileId() {
        return checkFileId;
    }

    public void setCheckFileId(Long checkFileId) {
        this.checkFileId = checkFileId;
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
    public String getState() {
        return state;
    }

    /**
     * set
     *
     * @param
     */
    public void setState(String state) {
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
