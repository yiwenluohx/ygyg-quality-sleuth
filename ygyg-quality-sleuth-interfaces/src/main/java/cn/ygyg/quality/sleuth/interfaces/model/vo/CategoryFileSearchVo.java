package cn.ygyg.quality.sleuth.interfaces.model.vo;

import io.swagger.annotations.ApiModelProperty;


/**类目下文件列表出参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/12 11:06
 * @menu
 */
public class CategoryFileSearchVo {
    /**
     * 质量依据文件主键
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "质量依据文件主键")
    private Long checkFileId;
    /**
     * 文件编号
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "文件编号")
    private String fileNo;
    /**
     * 文件名称
     * Code generator automatic generation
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

    @ApiModelProperty(value = "0无效，1有效")
    private Integer status;

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Long getCheckFileId() {
        return checkFileId;
    }

    public void setCheckFileId(Long checkFileId) {
        this.checkFileId = checkFileId;
    }

    public String getFileNo() {
        return fileNo;
    }

    public void setFileNo(String fileNo) {
        this.fileNo = fileNo;
    }

    public String getFileName() {
        return fileName;
    }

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
}
