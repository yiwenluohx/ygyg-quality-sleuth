package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.ygyg.quality.sleuth.application.model.AttachmentModel;
import com.alibaba.fastjson.JSON;

import javax.persistence.Column;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * ClassName: CheckFileCreateParam
 * Description:新增质检文件
 * Author: houpengxiang
 * Date: 2021/12/12 10:53
 * History:
 * <author>          <time>          <version>          <desc>
 * 作者姓名           修改时间           版本号              描述
 */
public class CheckFileCreateCmd  implements Serializable {
    private static final long serialVersionUID = 777552880471771047L;

   /* @ApiModelProperty(value = "类目唯一code")
    @NotNull(message = "类目类目唯一编码不能为空")
    private String categoryUniqueCode;*/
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
     * Code generator automatic generation
     */
    private String fileLevelUnit;
    /**
     * 文件级别
     * Code generator automatic generation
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
     * serialVersionUID
     *
     * @return
     */

    public static long getSerialVersionUID() {
        return serialVersionUID;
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
     * toString
     *
     * @return
     */
    @Override
    public String toString() {
        return JSON.toJSONString(this);
    }
}
