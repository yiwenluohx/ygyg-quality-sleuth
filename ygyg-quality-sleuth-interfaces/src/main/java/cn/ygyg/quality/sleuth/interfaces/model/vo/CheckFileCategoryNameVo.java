package cn.ygyg.quality.sleuth.interfaces.model.vo;

import com.alibaba.fastjson.JSON;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**质检文件类目名称
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
@ApiModel(value = "质检文件类目名称")
public class CheckFileCategoryNameVo implements Serializable {
    private static final long serialVersionUID = -3560867918749451019L;

    @ApiModelProperty(value = "类目唯一code")
    private String categoryUniqueCode;
    /**
     * 完整类目名称
     */
    @ApiModelProperty(value = "完整类目名称")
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
    public CheckFileCategoryNameVo() {
    }

    /**
     * get
     *
     * @return
     */
    public CheckFileCategoryNameVo(String categoryUniqueCode, String categoryName) {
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
