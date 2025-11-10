package cn.ygyg.quality.sleuth.core.domain.model.bo;


/**类目下文件列表出参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/12 11:06
 * @menu
 */
public class CategoryFileBo {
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
