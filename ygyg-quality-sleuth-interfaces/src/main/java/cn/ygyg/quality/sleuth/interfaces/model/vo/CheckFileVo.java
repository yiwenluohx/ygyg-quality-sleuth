package cn.ygyg.quality.sleuth.interfaces.model.vo;

import io.swagger.annotations.ApiModelProperty;

import javax.persistence.Column;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/14 10:31
 * @menu
 */
public class CheckFileVo {
    @ApiModelProperty(value = "质量依据文件主键")
    private Long checkFileId;
    /**
     * 文件名称
     */
    @ApiModelProperty(value = "文件名称")
    private String fileName;

    /**
     * 文件编号
     */
    @ApiModelProperty(value = "文件编号")
    private String fileNo;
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
    @ApiModelProperty(value = "状态 0未引用，1已引用")
    private String status;

    public String getFileNo() {
        return fileNo;
    }

    public void setFileNo(String fileNo) {
        this.fileNo = fileNo;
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

    public Long getCheckFileId() {
        return checkFileId;
    }

    public void setCheckFileId(Long checkFileId) {
        this.checkFileId = checkFileId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
