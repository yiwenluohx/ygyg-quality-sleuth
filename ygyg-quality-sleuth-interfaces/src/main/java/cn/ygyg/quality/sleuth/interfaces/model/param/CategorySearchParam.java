package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.quality.framework.core.pager.PagerModel;

import java.io.Serializable;

/**
 * ClassName: AuthCategorySearchParam
 * Description:
 * Author: wuxuenan
 * Date: 2021/12/20 14:58
 * History:
 * <author>          <time>          <version>          <desc>
 * 作者姓名           修改时间           版本号              描述
 */
public class CategorySearchParam extends PagerModel implements Serializable {

    /**
     * 类目名称或编码
     */
    private String categoryCodeOrName;

    public String getCategoryCodeOrName() {
        return categoryCodeOrName;
    }

    public void setCategoryCodeOrName(String categoryCodeOrName) {
        this.categoryCodeOrName = categoryCodeOrName;
    }
}
