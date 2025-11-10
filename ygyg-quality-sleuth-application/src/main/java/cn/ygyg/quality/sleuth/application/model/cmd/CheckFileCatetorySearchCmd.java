package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.quality.framework.core.pager.PagerModel;
import com.alibaba.fastjson.JSON;

import java.io.Serializable;

/**类目方式查看质检文件入参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
public class CheckFileCatetorySearchCmd extends PagerModel implements Serializable {
    private static final long serialVersionUID = -5132358568090420644L;
    /**
     * 类目唯一code
     */
    private String categoryUniqueCode;

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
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
