package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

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
public class AnomalyDetailsVo implements Serializable {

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
     * 异常数据
     */
    private String data;


    /**
     * 实测值
     */
    private String actualValue;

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

    public String getData() {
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
        this.itemRuleCondition = itemRuleCondition;
    }
}
