package cn.ygyg.quality.sleuth.application.model.bo;

import io.swagger.annotations.ApiModelProperty;

import javax.persistence.Column;
import java.util.Date;


/**类目下文件列表出参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/12 11:06
 * @menu
 */
public class CategoryFileSearchBo {
    /**
     * 质量依据文件主键
     * Code generator automatic generation
     */
    private Long checkFileId;
    /**
     * 文件编号
     * Code generator automatic generation
     */
    private String fileNo;
    /**
     * 文件名称
     * Code generator automatic generation
     */
    private String fileName;
    /**
     * 文件级别
     * Code generator automatic generation
     */
    private String fileLevelUnit;
    /**
     * 文件级别
     * Code generator automatic generation
     */
    private String fileLevelName;
    /**
     * 作废日期
     * Code generator automatic generation
     */
    private Date invalidDate;
    /**
     * 0无效，1有效
     */
    private Integer status;

    public Date getInvalidDate() {
        return invalidDate;
    }

    public void setInvalidDate(Date invalidDate) {
        this.invalidDate = invalidDate;
    }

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
