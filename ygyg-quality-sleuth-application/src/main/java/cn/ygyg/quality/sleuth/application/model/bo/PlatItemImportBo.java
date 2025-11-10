package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * 平台指标项导入结果
 */
public class PlatItemImportBo implements Serializable {
    /**
     * 导入的总数
     */
    private Long total;
    /**
     * 成功的数量
     */
    private Long successCount;
    /**
     * 失败数量
     */
    private Long failedCount;
    /**
     * key 不是url 是一个缓存的key
     */
    private String downloadUrl;

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public Long getSuccessCount() {
        return successCount;
    }

    public void setSuccessCount(Long successCount) {
        this.successCount = successCount;
    }

    public Long getFailedCount() {
        return failedCount;
    }

    public void setFailedCount(Long failedCount) {
        this.failedCount = failedCount;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }
}
