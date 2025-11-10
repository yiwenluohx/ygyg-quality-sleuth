package cn.ygyg.quality.sleuth.interfaces.model.param;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/12 15:52
 * @menu
 */
public class FileRemoveParam {
    /**
     * 标准文件ids
     */
    @NotNull(message = "文件id为空")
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
