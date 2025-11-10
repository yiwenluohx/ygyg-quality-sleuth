package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.quality.framework.core.pager.PagerModel;

import java.util.List;

/**
 * 质控异常明细入参
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/16 19:29
 */
public class ItemErrorPageCmd extends PagerModel {

    /**
     * 开始时间
     */
    protected String startDate;
    /**
     * 结束时间
     */
    protected String endDate;
    /**
     * 质控项名称集合
     */
    protected String itemName;
    /**
     * 类目唯一编码集合
     */
    protected List<String> categoryUniqueCodes;

    /**
     * 企业id
     */
    protected Long enterpriseId;

    /**
     * 类型
     */
    private Integer sceneType;

    /**
     * 问题原因类型
     */
    private Integer disposeResultType;

    public Integer getDisposeResultType() {
        return disposeResultType;
    }

    public void setDisposeResultType(Integer disposeResultType) {
        this.disposeResultType = disposeResultType;
    }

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
}
