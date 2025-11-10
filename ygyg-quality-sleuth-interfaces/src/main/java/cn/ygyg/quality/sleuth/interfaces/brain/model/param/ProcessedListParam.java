package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import javax.persistence.Column;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 已处理异常列表入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/16 16:27
 * @menu 已处理异常列表入参
 */

public class ProcessedListParam implements Serializable {
    /**
     * 项名称
     * Code generator automatic generation
     */
    @NotBlank(message = "项名称")
    private String itemName;

    /**
     * 品类 0工业报警器 1家用报警器 2pe管
     * Code generator automatic generation
     */
    private Integer classType;
    /**
     * 企业ID
     * Code generator automatic generation
     */
    @NotNull(message = "企业ID")
    private Long enterpriseId;
    /**
     * 场景类型 -1未知 0成品 1半成品 2运营 3入库检测样品
     * Code generator automatic generation
     */
    @NotNull(message = "场景类型")
    private Integer sceneType;

    @NotNull(message = "影响范围")
    private Integer scopeType;

    /**
     * 处理明细表主键
     * Code generator automatic generation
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
