package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;
import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2023/3/15 10:06
 * @menu
 */
public class QuoteStandardItem implements Serializable {

    /**
     * 标准项编码
     */
    private List<String> itemUniqueCodeList;

    /**
     * 标准项编码
     */
    private String itemUniqueCodes;

    /**
     * 方案id
     */
    private Long planId;

    /**
     * Gets the value of itemUniqueCodeList
     *
     * @return the value of itemUniqueCodeList
     */
    public List<String> getItemUniqueCodeList() {
        return itemUniqueCodeList;
    }

    /**
     * Sets the itemUniqueCodeList
     * <p>You can use getItemUniqueCodeList() to get the value of itemUniqueCodeList</p>
     *
     * @param itemUniqueCodeList itemUniqueCodeList
     */
    public void setItemUniqueCodeList(List<String> itemUniqueCodeList) {
        this.itemUniqueCodeList = itemUniqueCodeList;
    }

    /**
     * Gets the value of itemUniqueCodes
     *
     * @return the value of itemUniqueCodes
     */
    public String getItemUniqueCodes() {
        return itemUniqueCodes;
    }

    /**
     * Sets the itemUniqueCodes
     * <p>You can use getItemUniqueCodes() to get the value of itemUniqueCodes</p>
     *
     * @param itemUniqueCodes itemUniqueCodes
     */
    public void setItemUniqueCodes(String itemUniqueCodes) {
        this.itemUniqueCodes = itemUniqueCodes;
    }

    /**
     * Gets the value of planId
     *
     * @return the value of planId
     */
    public Long getPlanId() {
        return planId;
    }

    /**
     * Sets the planId
     * <p>You can use getPlanId() to get the value of planId</p>
     *
     * @param planId planId
     */
    public void setPlanId(Long planId) {
        this.planId = planId;
    }
}
