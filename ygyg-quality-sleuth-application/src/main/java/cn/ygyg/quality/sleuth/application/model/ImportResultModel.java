package cn.ygyg.quality.sleuth.application.model;

import java.io.Serializable;
import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/16 19:05
 * @menu 导入结果
 */
public class ImportResultModel<T> implements Serializable {

    /**
     * 导入总数
     */
    private Integer total;

    /**
     * 失败条数
     */
    private Integer failedCount;

    /**
     * 成功条数
     */
    private Integer successCount;

    /**
     * 导入成功数据
     */
    private List<T> successData;

    /**
     * Gets the value of successData
     *
     * @return the value of successData
     */
    public List<T> getSuccessData() {
        return successData;
    }

    /**
     * Sets the successData
     * <p>You can use getSuccessData() to get the value of successData</p>
     *
     * @param successData successData
     */
    public void setSuccessData(List<T> successData) {
        this.successData = successData;
    }

    /**
     * Gets the value of total
     *
     * @return the value of total
     */
    public Integer getTotal() {
        return total;
    }

    /**
     * Sets the total
     * <p>You can use getTotal() to get the value of total</p>
     *
     * @param total total
     */
    public void setTotal(Integer total) {
        this.total = total;
    }

    /**
     * Gets the value of failedCount
     *
     * @return the value of failedCount
     */
    public Integer getFailedCount() {
        return failedCount;
    }

    /**
     * Sets the failedCount
     * <p>You can use getFailedCount() to get the value of failedCount</p>
     *
     * @param failedCount failedCount
     */
    public void setFailedCount(Integer failedCount) {
        this.failedCount = failedCount;
    }

    /**
     * Gets the value of successCount
     *
     * @return the value of successCount
     */
    public Integer getSuccessCount() {
        return successCount;
    }

    /**
     * Sets the successCount
     * <p>You can use getSuccessCount() to get the value of successCount</p>
     *
     * @param successCount successCount
     */
    public void setSuccessCount(Integer successCount) {
        this.successCount = successCount;
    }
}
