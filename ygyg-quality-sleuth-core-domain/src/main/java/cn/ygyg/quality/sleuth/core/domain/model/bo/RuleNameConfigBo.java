package cn.ygyg.quality.sleuth.core.domain.model.bo;

import javax.persistence.Column;
import java.io.Serializable;

/**
 * 检测项为指标类型监测项专用
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/6/14 15:03
 * @menu 检测项为指标类型监测项专用
 */
public class RuleNameConfigBo implements Serializable {
    /**
     * 项规则条件名称
     */
    private String itemRuleName;

//    /**
//     * 规则配置
//     */
//    private String ruleConfig;

    /**
     * 商品编码
     */
    private String goodsCode;

    /**
     * 商品名称
     */
    private String goodsName;

    public String getItemRuleName() {
        return itemRuleName;
    }

    public void setItemRuleName(String itemRuleName) {
        this.itemRuleName = itemRuleName;
    }

//    public String getRuleConfig() {
//        return ruleConfig;
//    }
//
//    public void setRuleConfig(String ruleConfig) {
//        this.ruleConfig = ruleConfig;
//    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }
}
