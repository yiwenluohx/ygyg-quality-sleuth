package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.ygyg.quality.sleuth.common.enums.ClassTypeEnum;
import cn.ygyg.quality.sleuth.common.util.StringUtil;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * parseSpEl获取eid异常 折线图入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/6/7 13:51
 * @menu 指标分布 折线图入参
 */
public class ItemIndexDistributionCmd implements Serializable {
    /**
     * 项名称
     */
    private String itemName;

    /**
     * 品类 0工业报警器 1家用报警器 2pe管
     */
    private Integer classType;

    /**
     * 企业ID
     */
    private Long enterpriseId;

    /**
     * 场景类型 -1未知 0成品 1半成品 2运营 3入库检测样品
     */
    private Integer sceneType;

    /**
     * 影响范围
     */
    private Integer scopeType;

    /**
     * 指标项名称
     */
    private String checkItemName;

    /**
     * 处理明细表主键
     */
    private Long disposeInfoId;

    /**
     * 类目列表
     */
    private List<String> categoryUniqueCodes;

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
        //设置品类下类目code
        this.setCategoryUniqueCodes(StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(classType)));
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

    public List<String> getCategoryUniqueCodes() {
        return categoryUniqueCodes;
    }

    public void setCategoryUniqueCodes(List<String> categoryUniqueCodes) {
        this.categoryUniqueCodes = categoryUniqueCodes;
    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }
}
