package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 指标分布 折线图入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/6/7 13:51
 * @menu 指标分布 折线图入参
 */
public class ItemIndexDistributionParam implements Serializable {
    /**
     * 项名称
     */
    @NotBlank(message = "项名称")
    private String itemName;

    /**
     * 品类 0工业报警器 1家用报警器 2pe管
     */
    @NotNull(message = "品类类型不能为空")
    private Integer classType;
    /**
     * 企业ID
     */
    @NotNull(message = "企业ID不能为空")
    private Long enterpriseId;
    /**
     * 场景类型 -1未知 0成品 1半成品 2运营 3入库检测样品
     */
    @NotNull(message = "场景类型不能为空")
    private Integer sceneType;

    @NotNull(message = "影响范围不能为空")
    private Integer scopeType;

    /**
     * 指标项名称
     */
    @NotBlank(message = "检测项名称不能为空")
    private String checkItemName;

    /**
     * 处理明细表主键
     */
    private Long disposeInfoId;


    /**
     * 商品Code
     */
    private String goodsCode;



    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Integer getClassType() {
        return classType;
    }

    public void setClassType(Integer classType) {
        this.classType = classType;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Integer getSceneType() {
        return sceneType;
    }

    public void setSceneType(Integer sceneType) {
        this.sceneType = sceneType;
    }

    public Integer getScopeType() {
        return scopeType;
    }

    public void setScopeType(Integer scopeType) {
        this.scopeType = scopeType;
    }

    public String getCheckItemName() {
        return checkItemName;
    }

    public void setCheckItemName(String checkItemName) {
        this.checkItemName = checkItemName;
    }

    public Long getDisposeInfoId() {
        return disposeInfoId;
    }

    public void setDisposeInfoId(Long disposeInfoId) {
        this.disposeInfoId = disposeInfoId;
    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }
}
