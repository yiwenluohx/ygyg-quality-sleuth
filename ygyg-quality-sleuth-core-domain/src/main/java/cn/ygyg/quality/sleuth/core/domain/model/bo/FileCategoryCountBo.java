package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**文件关联类目统计
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
public class FileCategoryCountBo implements Serializable {
    /**
     * 文件id
     */
    private Long fileId;
    /**
     * 关联类目个数
     */
    private Long fileCategoryCount;


    /**
     * Gets the value of fileId. *
     *
     * @return the value of fileId
     */
    public Long getFileId() {
        return fileId;
    }

    /**
     * Sets the fileId.
     *
     * <p>You can use getFileId() to get the value of fileId</p>
     *
     * @param fileId fileId
     */
    public void setFileId(Long fileId) {
        this.fileId = fileId;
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
}
