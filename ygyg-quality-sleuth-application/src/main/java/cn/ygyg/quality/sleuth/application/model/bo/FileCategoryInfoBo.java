package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**设置类目列表出参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/20 10:53
 * @menu
 */
public class FileCategoryInfoBo implements Serializable {


    /**
     * 文件id
     */
    private Long checkFileId;

    /**
     * 类目编码
     */
    private String categoryCode;

    /**
     * 类目唯一编码
     */
    private String categoryUniqueCode;

    /**
     * 类目名称
     */
    private String categoryName;

    /**
     * 类目名称全路径
     */
    private String categoryNamePath;


    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }


    public String getCategoryNamePath() {
        return categoryNamePath;
    }

    public void setCategoryNamePath(String categoryNamePath) {
        this.categoryNamePath = categoryNamePath;
    }

    public Long getCheckFileId() {
        return checkFileId;
    }

    public void setCheckFileId(Long checkFileId) {
        this.checkFileId = checkFileId;
    }
}
