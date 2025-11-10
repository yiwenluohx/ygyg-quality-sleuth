package cn.ygyg.quality.sleuth.application.model.bo;

import cn.ygyg.quality.sleuth.application.model.AttachmentModel;
import com.alibaba.fastjson.JSON;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
/**质量文件详情出参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */

public class CheckFileGetBo implements Serializable {
    private static final long serialVersionUID = -5351263111880460921L;
    /**
     * 质量依据文件主键
     */
    private Long checkFileId;
    /**
     * 类目名称
     */
    private String categoryName;
    /**
     * 文件编号
     */
    private String fileNo;
    /**
     * 文件名称
     */
    private String fileName;

    /**
     * 文件级别
     */
    private String fileLevelUnit;
    /**
     * 文件级别 国家级 企业级
     */
    private String fileLevelName;
    /**
     * 发布单位
     */
    private String publishUnit;
    /**
     * 发布日期
     */
    private Date publishDate;
    /**
     * 实施日期
     */
    private Date executeDate;
    /**
     * 作废日期
     */
    private Date invalidDate;
    /**
     * 文件附件
     */
    private List<AttachmentModel> fileInfo;

    /**
     * 文件状态 1-有效 0-无效
     */
    private Integer state;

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
    public String getCategoryName() {
        return categoryName;
    }

    /**
     * set
     *
     * @param
     */
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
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
     * get
     *
     * @return
     */
    public Integer getState() {
        return state;
    }

    /**
     * set
     *
     * @param
     */
    public void setState(Integer state) {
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
