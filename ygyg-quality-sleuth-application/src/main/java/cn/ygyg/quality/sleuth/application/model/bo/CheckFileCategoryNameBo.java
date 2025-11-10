package cn.ygyg.quality.sleuth.application.model.bo;

import com.alibaba.fastjson.JSON;

import java.io.Serializable;

/**质检文件类目名称
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
public class CheckFileCategoryNameBo implements Serializable {
    private static final long serialVersionUID = -3560867918749451019L;

    /**
     * 类目唯一code
     */
    private String categoryUniqueCode;
    /**
     * 完整类目名称
     */
    private String categoryName;


    /**
     * 空构造器
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }
    /**
     * get
     *
     * @return
     */
    public CheckFileCategoryNameBo() {
    }

    /**
     * get
     *
     * @return
     */
    public CheckFileCategoryNameBo(String categoryUniqueCode, String categoryName) {
       this.categoryUniqueCode=categoryUniqueCode;
        this.categoryName = categoryName;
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
     * toString
     *
     * @return
     */
    @Override
    public String toString() {
        return JSON.toJSONString(this);
    }
}
