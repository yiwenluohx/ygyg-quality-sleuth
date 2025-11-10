package cn.ygyg.quality.sleuth.interfaces.model.vo;

import com.alibaba.fastjson.JSON;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**质检标准文件列表
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
public class CheckFileStandardQueryVo implements Serializable {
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
     * 文件级别  国家级  企业级
     *
     * @ApiModelProperty
     */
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
