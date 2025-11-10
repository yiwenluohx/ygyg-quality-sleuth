package cn.ygyg.quality.sleuth.interfaces.model.vo;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/11 14:55
 * @menu
 */
public class CheckFileItemSettingVo implements Serializable {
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
     * 文件标准项相关信息
     */
    @ApiModelProperty(value = "文件标准项相关信息")
    private CheckFileItemVo checkFileItemVo;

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

    public CheckFileItemVo getCheckFileItemVo() {
        return checkFileItemVo;
    }

    public void setCheckFileItemVo(CheckFileItemVo checkFileItemVo) {
        this.checkFileItemVo = checkFileItemVo;
    }
}
