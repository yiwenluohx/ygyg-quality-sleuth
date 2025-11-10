package cn.ygyg.quality.sleuth.core.domain.model.bo;

import com.alibaba.fastjson.JSON;

import java.io.Serializable;
import java.util.Date;

/**质量文件列表出参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
public class CheckFileSearchResultBo implements Serializable {
    private static final long serialVersionUID = -1393786765133155515L;
    /**
     * 质量依据文件主键
     */
    private Long checkFileId;
    /**
     * 文件编号
     */
    private String fileNo;
    /**
     * 文件名称
     */
    private String fileName;
    /**
     * 类目名称
     */
    private String categoryName;
    /**
     * 状态  无效  有效
     */
    private String state;
    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 类目唯一编码
     */
    private String categoryUniqueCode;

    /**
     * 文件关联的类目个数
     */
    private Long fileCategoryCount;

    private Date invalidDate;

    public Date getInvalidDate() {
        return invalidDate;
    }

    public void setInvalidDate(Date invalidDate) {
        this.invalidDate = invalidDate;
    }

    /**
     * Gets the value of fileCategoryCount. *
     *
     * @return the value of fileCategoryCount
     */
    public Long getFileCategoryCount() {
        return fileCategoryCount;
    }

    /**
     * Sets the fileCategoryCount.
     *
     * <p>You can use getFileCategoryCount() to get the value of fileCategoryCount</p>
     *
     * @param fileCategoryCount fileCategoryCount
     */
    public void setFileCategoryCount(Long fileCategoryCount) {
        this.fileCategoryCount = fileCategoryCount;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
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
    public String getState() {
        return state;
    }

    /**
     * set
     *
     * @param
     */
    public void setState(String state) {
        this.state = state;
    }

    /**
     * get
     *
     * @return
     */
    public Date getCreateTime() {
        return createTime;
    }

    /**
     * set
     *
     * @param
     */
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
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
