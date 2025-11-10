package cn.ygyg.quality.sleuth.interfaces.model.param;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;
import java.util.List;

/**
 * 获取产品批次入参
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2023/5/18 15:06
 * @menu 获取产品批次入参
 */
public class BaseSupportProductBatchParam implements Serializable {
    /**
     * 批次号
     */
    @NotBlank(message = "批次号不能为空")
    private String batchNo;
    /**
     * 类目编码集合
     */
    private List<String> categoryCodeList;
    /**
     * 企业ID
     */
    private Long enterpriseId;

    /**
     * Gets the value of batchNo. *
     *
     * @return the value of batchNo
     */
    public String getBatchNo() {
        return batchNo;
    }

    /**
     * Sets the batchNo.
     *
     * <p>You can use getBatchNo() to get the value of batchNo</p>
     *
     * @param batchNo batchNo
     */
    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    /**
     * Gets the value of categoryCodeList. *
     *
     * @return the value of categoryCodeList
     */
    public List<String> getCategoryCodeList() {
        return categoryCodeList;
    }

    /**
     * Sets the categoryCodeList.
     *
     * <p>You can use getCategoryCodeList() to get the value of categoryCodeList</p>
     *
     * @param categoryCodeList categoryCodeList
     */
    public void setCategoryCodeList(List<String> categoryCodeList) {
        this.categoryCodeList = categoryCodeList;
    }

    /**
     * Gets the value of enterpriseId. *
     *
     * @return the value of enterpriseId
     */
    public Long getEnterpriseId() {
        return enterpriseId;
    }

    /**
     * Sets the enterpriseId.
     *
     * <p>You can use getEnterpriseId() to get the value of enterpriseId</p>
     *
     * @param enterpriseId enterpriseId
     */
    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }
}
