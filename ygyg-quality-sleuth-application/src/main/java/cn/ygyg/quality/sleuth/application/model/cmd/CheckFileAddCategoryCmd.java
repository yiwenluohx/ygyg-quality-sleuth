package cn.ygyg.quality.sleuth.application.model.cmd;

import java.io.Serializable;
import java.util.List;


/**质检文件类目添加
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
public class CheckFileAddCategoryCmd implements Serializable {


    /**
     * 质量依据文件主键
     */
    private Long checkFileId;
    /**
     * 类目IDs
     */

    private List<String> categoryUniqueCodes;

    public List<String> getCategoryUniqueCodes() {
        return categoryUniqueCodes;
    }

    public void setCategoryUniqueCodes(List<String> categoryUniqueCodes) {
        this.categoryUniqueCodes = categoryUniqueCodes;
    }

    public Long getCheckFileId() {
        return checkFileId;
    }

    public void setCheckFileId(Long checkFileId) {
        this.checkFileId = checkFileId;
    }
}
