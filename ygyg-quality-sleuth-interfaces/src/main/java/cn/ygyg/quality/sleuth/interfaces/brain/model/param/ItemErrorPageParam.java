package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.quality.framework.core.pager.PagerModel;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * 质控异常明细入参
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/16 19:30
 */
public class ItemErrorPageParam extends PagerModel implements Serializable {
    /**
     * 开始时间
     */
    @NotNull(message = "开始时间必填")
    private String startDate;
    /**
     * 结束时间
     */
    @NotNull(message = "结束时间必填")
    private String endDate;
    /**
     * 质控项名称集合
     */

    private String itemName;
    /**
     * 类目唯一编码集合
     */
    @NotNull(message = "类目必填")
    private List<String> categoryUniqueCodes;
    /**
     * 企业id
     */
    @NotNull(message = "企业必传")
    private Long enterpriseId;

    /**
     * 类型
     */
    private Integer sceneType;

    /**
     * 问题原因类型
     */
    private Integer disposeResultType;


    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public List<String> getCategoryUniqueCodes() {
        return categoryUniqueCodes;
    }

    public void setCategoryUniqueCodes(List<String> categoryUniqueCodes) {
        this.categoryUniqueCodes = categoryUniqueCodes;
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

    public Integer getDisposeResultType() {
        return disposeResultType;
    }

    public void setDisposeResultType(Integer disposeResultType) {
        this.disposeResultType = disposeResultType;
    }
}
