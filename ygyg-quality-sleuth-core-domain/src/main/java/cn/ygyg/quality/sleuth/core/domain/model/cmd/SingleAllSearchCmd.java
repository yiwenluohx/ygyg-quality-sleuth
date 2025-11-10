package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.quality.framework.core.pager.PagerModel;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/11 13:56
 * @menu
 */
public class SingleAllSearchCmd extends PagerModel {
    /**
     * 企业id
     */
    private Long eid;
    /**
     * 排产计划主键ID
     * Code generator automatic generation
     */
    private Long productionBatchId;
    /**
     * 生产商1 平台运营商0
     */
    private Integer type;
    /**
     * ennCode
     * Code generator automatic generation
     */
    private String  ennCode;
    /**
     * 商品编码
     */
    private String goodsCode;

    /**
     * 检测状态：0：未完成，1：已完成
     * Code generator automatic generation
     */
    private Integer checkStatus;
    /**
     * 检测结果：1:合格，2：不合格
     * Code generator automatic generation
     */
    private Integer resultStatus;

    public Integer getCheckStatus() {
        return checkStatus;
    }

    public void setCheckStatus(Integer checkStatus) {
        this.checkStatus = checkStatus;
    }

    public Integer getResultStatus() {
        return resultStatus;
    }

    public void setResultStatus(Integer resultStatus) {
        this.resultStatus = resultStatus;
    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Long getProductionBatchId() {
        return productionBatchId;
    }

    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }

    public Long getEid() {
        return eid;
    }

    public void setEid(Long eid) {
        this.eid = eid;
    }
}
