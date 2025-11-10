package cn.ygyg.quality.sleuth.application.task.rule;

import cn.ygyg.quality.sleuth.application.model.IotCheckResult;
import cn.ygyg.quality.sleuth.application.task.dto.msg.DataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.msg.IotCheckDataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.ItemExecuteRuleDetail;
import cn.ygyg.quality.sleuth.common.enums.CheckNodeTypeEnum;
import cn.ygyg.quality.sleuth.core.domain.model.GoodsAttr;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProductionProjectItemRuleBo;

import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/5 下午8:19
 * @menu
 */
public class DoRuleContext {


    /**
     * 报文信息
     */
    DataMsg iotCheckDataMsg;

    /**
     * 检测项数据
     */
    ProductionProjectItemRuleBo itemRule;
    /**
     * 实测值
     */
    Map<String, List<IotCheckResult>> checkCodeValueDic;

    /**
     * 生产计划
     */
    BiFunction<Long, String, List<String>> planFunction;

    /**
     * 商品属性值
     */
    Function<String, GoodsAttr> goodsAttr;

    /**
     * 单个过程数据
     */
    ItemExecuteRuleDetail traceInfo;

    /**
     *执行类型
     */
    CheckNodeTypeEnum checkNodeTypeEnum;

    public ProductionProjectItemRuleBo getItemRule() {
        return itemRule;
    }

    public void setItemRule(ProductionProjectItemRuleBo itemRule) {
        this.itemRule = itemRule;
    }

    public Map<String, List<IotCheckResult>> getCheckCodeValueDic() {
        return checkCodeValueDic;
    }

    public void setCheckCodeValueDic(Map<String, List<IotCheckResult>> checkCodeValueDic) {
        this.checkCodeValueDic = checkCodeValueDic;
    }


    public BiFunction<Long, String, List<String>> getPlanFunction() {
        return planFunction;
    }

    public void setPlanFunction(BiFunction<Long, String, List<String>> planFunction) {
        this.planFunction = planFunction;
    }

    public Function<String, GoodsAttr> getGoodsAttr() {
        return goodsAttr;
    }

    public void setGoodsAttr(Function<String, GoodsAttr> goodsAttr) {
        this.goodsAttr = goodsAttr;
    }

    public DataMsg getIotCheckDataMsg() {
        return iotCheckDataMsg;
    }

    public void setIotCheckDataMsg(DataMsg iotCheckDataMsg) {
        this.iotCheckDataMsg = iotCheckDataMsg;
    }

    /**
     * 构建上下文
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    public static DoRuleContext build(CheckNodeTypeEnum checkNodeTypeEnum, DataMsg iotCheckDataMsg, Map<String, List<IotCheckResult>> checkCodeValueDic, Function<String, GoodsAttr> goodsAttr, BiFunction<Long, String, List<String>> planFunction) {
        DoRuleContext context = new DoRuleContext();
        context.setCheckNodeTypeEnum(checkNodeTypeEnum);
        context.setCheckCodeValueDic(checkCodeValueDic);
        context.setIotCheckDataMsg(iotCheckDataMsg);
        context.setGoodsAttr(goodsAttr);
        context.setPlanFunction(planFunction);
        return context;
    }

    public ItemExecuteRuleDetail getTraceInfo() {
        return traceInfo;
    }

    public void setTraceInfo(ItemExecuteRuleDetail traceInfo) {
        this.traceInfo = traceInfo;
    }

    public CheckNodeTypeEnum getCheckNodeTypeEnum() {
        return checkNodeTypeEnum;
    }

    public void setCheckNodeTypeEnum(CheckNodeTypeEnum checkNodeTypeEnum) {
        this.checkNodeTypeEnum = checkNodeTypeEnum;
    }
}

