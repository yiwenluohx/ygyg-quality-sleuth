package cn.ygyg.quality.sleuth.application.model.cmd;

import javax.validation.constraints.NotEmpty;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/12 15:52
 * @menu
 */
public class FileRemoveCmd {
    /**
     * 标准文件ids
     */
    private Long checkFileId;

    /**
     * 平台标准Id
     */
    private Long platformStandardId;

    public Long getCheckFileId() {
        return checkFileId;
    }

    public void setCheckFileId(Long checkFileId) {
        this.checkFileId = checkFileId;
    }

    public Long getPlatformStandardId() {
        return platformStandardId;
    }

    public void setPlatformStandardId(Long platformStandardId) {
        this.platformStandardId = platformStandardId;
    }
}
