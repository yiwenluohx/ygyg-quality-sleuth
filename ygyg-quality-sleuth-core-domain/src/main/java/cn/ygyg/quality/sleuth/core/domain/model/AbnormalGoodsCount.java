package cn.ygyg.quality.sleuth.core.domain.model;

import java.io.Serializable;

/**
 * 异常概述
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/26 10:53
 * @menu 异常概述
 */
public class AbnormalGoodsCount implements Serializable {
    private String itemRuleName;
    private Integer count;

    public String getItemRuleName() {
        return itemRuleName;
    }

    public void setItemRuleName(String itemRuleName) {
        this.itemRuleName = itemRuleName;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }
}
