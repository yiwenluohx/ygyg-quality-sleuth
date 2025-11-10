package cn.ygyg.quality.sleuth.application.task.rule.adapter;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.application.model.IotCheckResult;
import cn.ygyg.quality.sleuth.application.task.rule.DoRuleContext;
import cn.ygyg.quality.sleuth.application.task.rule.ItemRuleClient;
import cn.ygyg.quality.sleuth.common.enums.CheckNodeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.ItemResultCodeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeCodeEnum;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectItemRule;
import cn.ygyg.quality.sleuth.core.domain.model.CategoryAttr;
import cn.ygyg.quality.sleuth.core.domain.model.GoodsAttr;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrRuleQlExpress;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ParamValueCode;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ProjectItemRuleConfig;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 下午8:11
 * @menu
 */

public abstract class AbstractItemRuleAdapter implements ItemRuleAdapter {


    /**
     * 条件
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    abstract boolean condition(java.lang.String code);

    /**
     * 具体构建
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    abstract ProjectItemRuleConfig build(ItemRuleConfig itemRuleConfig, boolean isStandItemId);

    /**
     * 执行规则
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    abstract ItemResultCodeEnum doCheckRule(DoRuleContext doRuleContext);


    /**
     * 获取计划值
     *
     * @param doRuleContext
     * @return
     */
    protected final java.lang.String getPlanValues(DoRuleContext doRuleContext) {
        ParamValueCode paramValueCode = JsonUtil.toBean(doRuleContext.getItemRule().getRuleConfig(), ParamValueCode.class);
        List<java.lang.String> str = doRuleContext.getPlanFunction().apply(doRuleContext.getItemRule().getProductionBatchId(), paramValueCode.getJhValueCode());
        java.lang.String strs = StringUtils.join(str, ",");
        String result = strs == null ? "" : strs;
        doRuleContext.getTraceInfo().setPlanValue(result);
        return result;
    }

    /**
     * 获取实测值
     *
     * @param doRuleContext
     * @return
     */
    protected final Object getScValue(DoRuleContext doRuleContext) {
        ParamValueCode paramValueCode = JsonUtil.toBean(doRuleContext.getItemRule().getRuleConfig(), ParamValueCode.class);
        List<IotCheckResult> iotCheckResults = doRuleContext.getCheckCodeValueDic().get(paramValueCode.getSzValueCode());
        if (CollectionUtils.isEmpty(iotCheckResults)) {
            logger.warn("规则Id={},qcode={},没有实测值", doRuleContext.getItemRule().getProjectItemRuleId(), paramValueCode.getSzValueCode());
            throw new ServiceException(String.format("规则Id=%s,qcode=%s,没有实测值=%s,", doRuleContext.getItemRule().getProjectItemRuleId(), paramValueCode.getSzValueCode(), paramValueCode.getSzValueName()));
        }
        String strs = iotCheckResults.get(0).getValue();
        doRuleContext.getTraceInfo().setActualValue(strs == null ? "" : strs);
        doRuleContext.getTraceInfo().setqCode(paramValueCode.getSzValueCode());
        doRuleContext.getTraceInfo().setDataUuid(iotCheckResults.get(0).getId() == null ? "" : iotCheckResults.get(0).getId());
        doRuleContext.getTraceInfo().setMessageUuId(iotCheckResults.get(0).getUuid() == null ? "" : iotCheckResults.get(0).getUuid());
        if (iotCheckResults.get(0).getCheckTime() != null) {
            if (doRuleContext.getCheckNodeTypeEnum() == CheckNodeTypeEnum.OPERATE) {
                doRuleContext.getTraceInfo().setIotCheckTime(new Date(iotCheckResults.get(0).getCheckTime()));
            } else {
                doRuleContext.getTraceInfo().setIotCheckTime(new Date(iotCheckResults.get(0).getCheckTime() * 1000));
            }
        }
        doRuleContext.getTraceInfo().setSnCode(iotCheckResults.get(0).getSn() == null ? "" : iotCheckResults.get(0).getSn());
        doRuleContext.getTraceInfo().setIpAddress(iotCheckResults.get(0).getTestDeviceIp() == null ? "" : iotCheckResults.get(0).getTestDeviceIp());
        doRuleContext.getTraceInfo().setMacCode(iotCheckResults.get(0).getTestDeviceMac() == null ? "" : iotCheckResults.get(0).getTestDeviceMac());
        doRuleContext.getTraceInfo().setRawMaterialBatchNo(iotCheckResults.get(0).getRawMaterialBatchNo() == null ? "" : iotCheckResults.get(0).getRawMaterialBatchNo());
        try {
            return new BigDecimal(strs);
        } catch (Exception e) {
            return strs;
        }
    }


    /**
     * 获取ql表达式
     *
     * @param doRuleContext
     * @return
     */
    protected final java.lang.String getQl(DoRuleContext doRuleContext) {
        SleuthCheckProjectItemRule itemRule = doRuleContext.getItemRule();
        // logger.info("list_ql_express1_{}",JsonUtil.toJson(itemRule));
        if (StandardTypeCodeEnum.RATION_ATTR.getCode().equals(itemRule.getStandardTypeCode())) {
            GoodsAttr goodsAttr = doRuleContext.getGoodsAttr().apply(doRuleContext.getItemRule().getGoodsCode());
            if (goodsAttr.getGoodsCode() == null) {
                logger.error("规则Id={},获取不到商品属性值", doRuleContext.getItemRule().getProjectItemRuleId());
                throw new ServiceException(String.format("规则Id={},获取不到商品属性值", doRuleContext.getItemRule().getProjectItemRuleId()));
            }
            String qlexpress = itemRule.getRuleQlexpress();
            // logger.info("list_ql_express2_{}",JsonUtil.toJson(itemRule));
            List<AttrRuleQlExpress> attrRuleQlExpresses = JsonUtil.toList(qlexpress, AttrRuleQlExpress.class);
            //logger.info("list_ql_express3_{}",JsonUtil.toJson(attrRuleQlExpresses));
            AttrRuleQlExpress attrRuleQlExpress = filterAttr(goodsAttr.getAttrs(), attrRuleQlExpresses);
            // logger.info("list_ql_{}",JsonUtil.toJson(attrRuleQlExpress));
            doRuleContext.getTraceInfo().setExecuteExpress(attrRuleQlExpress.getQlExpress());

            /**过滤出配置信息*/
            ProjectItemRuleConfig projectItemRuleConfig = JsonUtil.toBean(itemRule.getRuleConfig(), ProjectItemRuleConfig.class);
            String standardItemDetail = projectItemRuleConfig.getStandardItemSetting().getStandardItemDetail();
            AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(standardItemDetail, AttrSetRationSetting.class);
            attrSetRationSetting.filterAttr(goodsAttr.getAttrs());
            projectItemRuleConfig.getStandardItemSetting().setStandardItemDetail(JsonUtil.toJson(attrSetRationSetting));
            doRuleContext.getTraceInfo().setRuleConfig(JsonUtil.toJson(projectItemRuleConfig));
            doRuleContext.getTraceInfo().setRuleConditionCode(projectItemRuleConfig.getRuleConditionCode());
            doRuleContext.getTraceInfo().setDetectSourceType(projectItemRuleConfig.getDetectSourceType());
            //logger.info("ql_{}",attrRuleQlExpress.getQlExpress());
            return attrRuleQlExpress.getQlExpress();
        }
        ProjectItemRuleConfig projectItemRuleConfig = JsonUtil.toBean(itemRule.getRuleConfig(), ProjectItemRuleConfig.class);
        // ProjectItemRuleConfig projectItemRuleConfig = itemRuleClient.adapter(itemRuleConfig);
        //Todo 方便测试重新计算ql表达式
        //ProjectItemRuleConfig itemRuleConfig = JsonUtil.toBean(itemRule.getRuleConfig(), ProjectItemRuleConfig.class);
        //ProjectItemRuleConfig projectItemRuleConfig = itemRuleClient.adapter(itemRuleConfig);
        doRuleContext.getTraceInfo().setExecuteExpress(projectItemRuleConfig.getQlExpress());
        doRuleContext.getTraceInfo().setRuleConfig(itemRule.getRuleConfig());
        doRuleContext.getTraceInfo().setRuleConditionCode(projectItemRuleConfig.getRuleConditionCode());
        doRuleContext.getTraceInfo().setDetectSourceType(projectItemRuleConfig.getDetectSourceType());
        String qlExpress = projectItemRuleConfig.getQlExpress();
        return qlExpress;
    }

    @Override
    public ItemResultCodeEnum doRule(DoRuleContext doRuleContext) {
        if (condition(doRuleContext.getItemRule().getItemRuleCondition())) {
            SleuthCheckProjectItemRule itemRule = doRuleContext.getItemRule();
            doRuleContext.getTraceInfo().setProjectItemRuleId(itemRule.getProjectItemRuleId());
            doRuleContext.getTraceInfo().setItemRuleName(itemRule.getItemRuleName());
            return doCheckRule(doRuleContext);
        }
        return null;
    }
/*
    public static void main(String[] args) {
        String qlexpress = "[{\"attrSetUUID\":\"公称外径_dn32@材质_PE100@标准尺寸比_SDR11\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=0.277) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn40@材质_PE100@标准尺寸比_SDR11\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=0.433) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn50@材质_PE100@标准尺寸比_SDR11\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=0.664) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn63@材质_PE100@标准尺寸比_SDR11\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=1.059) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn90@材质_PE100@标准尺寸比_SDR11\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=2.127) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn110@材质_PE100@标准尺寸比_SDR11\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=3.168) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn160@材质_PE100@标准尺寸比_SDR11\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=6.695) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn200@材质_PE100@标准尺寸比_SDR11\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=10.437) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn250@材质_PE100@标准尺寸比_SDR11\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=16.247) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn315@材质_PE100@标准尺寸比_SDR11\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=25.782) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn355@材质_PE100@标准尺寸比_SDR11\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=32.813) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn400@材质_PE100@标准尺寸比_SDR11\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=41.649) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn90@材质_PE100@标准尺寸比_SDR17\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=1.468) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn110@材质_PE100@标准尺寸比_SDR17\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=2.168) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn160@材质_PE100@标准尺寸比_SDR17\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=4.552) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn200@材质_PE100@标准尺寸比_SDR17\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=7.099) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn250@材质_PE100@标准尺寸比_SDR17\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=10.994) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn315@材质_PE100@标准尺寸比_SDR17\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=17.49) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn355@材质_PE100@标准尺寸比_SDR17\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=22.306) return true} return false\"},{\"attrSetUUID\":\"公称外径_dn400@材质_PE100@标准尺寸比_SDR17\",\"qlExpress\":\"String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(ofBigDecimal(ii[i])>=28.186) return true} return false\"}]";
        List<AttrRuleQlExpress> attrRuleQlExpresses = JsonUtil.toList(qlexpress, AttrRuleQlExpress.class);
        logger.info("list_ql_express_{}",JsonUtil.toJson(attrRuleQlExpresses));
    }*/


    @Override
    public ProjectItemRuleConfig adapter(ItemRuleConfig itemRuleConfig) {
        if (condition(itemRuleConfig.getRuleConditionCode())) {
            return build(itemRuleConfig, false);
        }
        return null;
    }

    @Override
    public ProjectItemRuleConfig adapterByStandItemId(ItemRuleConfig itemRuleConfig) {
        if (condition(itemRuleConfig.getRuleConditionCode())) {
            return build(itemRuleConfig, true);
        }
        return null;
    }


    /**
     * 过滤属性值寻找表达式对象
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    private AttrRuleQlExpress filterAttr(List<CategoryAttr> categoryAttrs, List<AttrRuleQlExpress> attrRuleQlExpresses) {
        List<java.lang.String> goodsAttrUUIds = categoryAttrs.stream().map(it -> it.getAttrItem() + "_" + it.getAttrItemValue()).collect(Collectors.toList());
        AttrRuleQlExpress goodsAttrUUIdSetting = null;
        for (AttrRuleQlExpress attrRuleQlExpress : attrRuleQlExpresses) {
            //配置
            java.lang.String attrSetUUID = attrRuleQlExpress.getAttrSetUUID();
            java.lang.String[] split = org.apache.commons.lang3.StringUtils.split(attrSetUUID, "@");
            //商品属性 配置里面都有才算匹配上
            if (Stream.of(split).anyMatch(it -> !goodsAttrUUIds.contains(it))) {
                continue;
            }
            goodsAttrUUIdSetting = attrRuleQlExpress;
        }

        if (goodsAttrUUIdSetting == null) {
            //todo 取第一个为了测试
            //goodsAttrUUIdSetting = attrRuleQlExpresses.get(0);
            logger.warn("未匹配,商品属性值={},数据库属性值={}", goodsAttrUUIds, JsonUtil.toJson(attrRuleQlExpresses.stream().map(it -> it.getAttrSetUUID()).collect(Collectors.toList())));
            throw new ServiceException(String.format("未匹配,商品属性值=%s,数据库属性值=%s", goodsAttrUUIds, JsonUtil.toJson(attrRuleQlExpresses.stream().map(it -> it.getAttrSetUUID()).collect(Collectors.toList()))));
        }
        return goodsAttrUUIdSetting;

    }
}
