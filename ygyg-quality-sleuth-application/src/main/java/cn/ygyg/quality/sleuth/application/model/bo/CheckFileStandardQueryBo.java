package cn.ygyg.quality.sleuth.application.model.bo;

import com.alibaba.fastjson.JSON;

import java.io.Serializable;

/**质检标准文件列表
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
public class CheckFileStandardQueryBo implements Serializable {
    private static final long serialVersionUID = -1073770072653012821L;
    /**
     * 质量依据文件主键
     *
     * @ApiModelProperty
     */
    private Long checkFileId;
    /**
     * 文件编号
     *
     * @ApiModelProperty
     */
    private String fileNo;
    /**
     * 文件名称
     *
     * @ApiModelProperty
     */
    private String fileName;
    /**
     * 文件级别  国家级  企业级
     *
     * @ApiModelProperty
     */
    private String fileLevelUnit;
    private String fileLevelName;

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
     * toString
     *
     * @return
     */
    @Override
    public String toString() {
        return JSON.toJSONString(this);
    }
}
