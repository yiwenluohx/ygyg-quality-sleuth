package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.quality.framework.core.pager.PagerModel;

import javax.validation.constraints.NotEmpty;
import java.io.Serializable;
import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2023/6/7 17:29
 * @menu 商品应用信息请求参数
 */
public class GoodsApplyInfoParam extends PagerModel implements Serializable {

    /**
     * 类目唯一编码集合
     */
    @NotEmpty(message = "类目唯一编码集合")
    private List<String> categoryUniqueCodeList;

    /**
     * 追溯码集合
     */
    private List<String> ennCodeList;

    /**
     * 批号集合
     */
    private List<String> batchNoList;

    /**
     * 企业id
     */
    private Long eid;

    /**
     * Gets the value of categoryUniqueCodeList
     *
     * @return the value of categoryUniqueCodeList
     */
    public List<String> getCategoryUniqueCodeList() {
        return categoryUniqueCodeList;
    }

    /**
     * Sets the categoryUniqueCodeList
     * <p>You can use getCategoryUniqueCodeList() to get the value of categoryUniqueCodeList</p>
     *
     * @param categoryUniqueCodeList categoryUniqueCodeList
     */
    public void setCategoryUniqueCodeList(List<String> categoryUniqueCodeList) {
        this.categoryUniqueCodeList = categoryUniqueCodeList;
    }

    /**
     * Gets the value of ennCodeList
     *
     * @return the value of ennCodeList
     */
    public List<String> getEnnCodeList() {
        return ennCodeList;
    }

    /**
     * Sets the ennCodeList
     * <p>You can use getEnnCodeList() to get the value of ennCodeList</p>
     *
     * @param ennCodeList ennCodeList
     */
    public void setEnnCodeList(List<String> ennCodeList) {
        this.ennCodeList = ennCodeList;
    }

    /**
     * Gets the value of batchNoList
     *
     * @return the value of batchNoList
     */
    public List<String> getBatchNoList() {
        return batchNoList;
    }

    /**
     * Sets the batchNoList
     * <p>You can use getBatchNoList() to get the value of batchNoList</p>
     *
     * @param batchNoList batchNoList
     */
    public void setBatchNoList(List<String> batchNoList) {
        this.batchNoList = batchNoList;
    }

    /**
     * Gets the value of eid
     *
     * @return the value of eid
     */
    public Long getEid() {
        return eid;
    }

    /**
     * Sets the eid
     * <p>You can use getEid() to get the value of eid</p>
     *
     * @param eid eid
     */
    public void setEid(Long eid) {
        this.eid = eid;
    }


}
