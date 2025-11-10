package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/11 14:55
 * @menu
 */
public class CheckFileItemSettingBo implements Serializable {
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
     * 文件质检项相关信息
     */
    private CheckFileItemBo checkFileItemVos;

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

    public CheckFileItemBo getCheckFileItemVos() {
        return checkFileItemVos;
    }

    public void setCheckFileItemVos(CheckFileItemBo checkFileItemVos) {
        this.checkFileItemVos = checkFileItemVos;
    }
}
