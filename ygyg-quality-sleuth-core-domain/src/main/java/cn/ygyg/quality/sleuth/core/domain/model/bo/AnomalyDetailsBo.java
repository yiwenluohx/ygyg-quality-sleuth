package cn.ygyg.quality.sleuth.core.domain.model.bo;

import cn.ygyg.quality.sleuth.common.enums.config.JudgeTypeEnum;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.StaticStandardSetting;
import com.alibaba.fastjson.JSONPath;
import org.apache.commons.lang3.StringUtils;

import javax.persistence.Column;
import java.io.Serializable;
import java.util.Date;

/**
 * 异常数据明细
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/18 10:26
 * @menu 异常数据明细
 */
public class AnomalyDetailsBo implements Serializable {

    /**
     * 质检要项事件主键
     * Code generator automatic generation
     */
    private Long itemTaskDetailId;

    private Long enterpriseId;

    /**
     * 项规则条件名称
     * Code generator automatic generation
     */
    private String itemRuleName;

    /**
     * 执行表达式
     * Code generator automatic generation
     */
    private String executeExpress;

    /**
     * 物联检测时间
     * Code generator automatic generation
     */
    private Date iotCheckTime;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 新奥追溯码
     * Code generator automatic generation
     */
    private String ennCode;

    /**
     * 批次号
     * Code generator automatic generation
     */
    private String batchNo;

    /**
     * 规则配置
     * Code generator automatic generation
     */
    private String ruleConfig;

    /**
     * 异常数据
     */
    private String data;

    /**
     * 实测值
     */
    private String actualValue;

    /**
     * 计划值
     */
    private String planValue;

    /**
     * 商品code
     */
    private String goodsCode;

    /**
     * 商品名称
     */
    private String goodsName;

    /**
     *规则条件
     */
    private String itemRuleCondition;

    public Long getItemTaskDetailId() {
        return itemTaskDetailId;
    }

    public void setItemTaskDetailId(Long itemTaskDetailId) {
        this.itemTaskDetailId = itemTaskDetailId;
    }

    public String getItemRuleName() {
        return itemRuleName;
    }

    public void setItemRuleName(String itemRuleName) {
        this.itemRuleName = itemRuleName;
    }

    public String getExecuteExpress() {
        return executeExpress;
    }

    public void setExecuteExpress(String executeExpress) {
        this.executeExpress = executeExpress;
    }

    public Date getIotCheckTime() {
        return iotCheckTime;
    }

    public void setIotCheckTime(Date iotCheckTime) {
        this.iotCheckTime = iotCheckTime;
    }

    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getRuleConfig() {
        return ruleConfig;
    }

    public void setRuleConfig(String ruleConfig) {
        this.ruleConfig = ruleConfig;
    }

    public String getData() {
        if(!StringUtils.isEmpty(ruleConfig)){
            //实测项
            String name = JSONPath.read(ruleConfig, "$.szValueName", String.class);
            if(StringUtils.isEmpty(name)){
                 name = JSONPath.read(ruleConfig, "$.jhValueName", String.class);
            }
            //预警信息
            String warningInfo = JSONPath.read(ruleConfig, "$.warning", String.class);
            String warning = StringUtils.isEmpty(warningInfo) ? "不合格" : warningInfo;
            if(!StringUtils.isEmpty(this.actualValue)){
                if(this.executeExpress.equals("context.value==1")|| this.executeExpress.equals("context.value==0")){
                    //判断 JudgeType 0为是  1为否
                    if (this.actualValue.equals("0")) {
                        return name + "：" + JudgeTypeEnum.parseCode(0) + "，" + warning;
                    }
                    if (this.actualValue.equals("1")) {
                        return name + "：" + JudgeTypeEnum.parseCode(1) + "，" + warning;
                    }
                }
                return name + "：" + this.actualValue +"，"+ warning;
            }
            //标准值实测值都为空的话
            if(StringUtils.isEmpty(this.planValue)){
                return name+"：--";
            }
            return name + "：" + this.planValue +"，"+ warning;
        }
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getActualValue() {
        return actualValue;
    }

    public void setActualValue(String actualValue) {
        this.actualValue = actualValue;
    }

    public String getPlanValue() {
        return planValue;
    }

    public void setPlanValue(String planValue) {
        this.planValue = planValue;
    }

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

    public String getItemRuleCondition() {
        return itemRuleCondition;
    }

    public void setItemRuleCondition(String itemRuleCondition) {
        if(StringUtils.isEmpty(itemRuleCondition)){
            this.itemRuleCondition = JSONPath.read(ruleConfig, "$.ruleConditionCode", String.class);
        }else{
            this.itemRuleCondition = itemRuleCondition;
        }
    }
}
