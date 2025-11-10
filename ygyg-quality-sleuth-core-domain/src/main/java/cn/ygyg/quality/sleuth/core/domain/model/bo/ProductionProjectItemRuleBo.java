package cn.ygyg.quality.sleuth.core.domain.model.bo;

import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectItemRule;
import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_check_project_item_rule - SleuthCheckProjectItemRule
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/10 16:15
 */

public class ProductionProjectItemRuleBo extends SleuthCheckProjectItemRule {

    private Long productionBatchId;

    private String batchNo;

    private String goodsCode;

    private String goodsName;

    public Long getProductionBatchId() {
        return productionBatchId;
    }

    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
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
}