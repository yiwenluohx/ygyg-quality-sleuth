package cn.ygyg.quality.sleuth.interfaces.model.param;

import javax.validation.constraints.NotEmpty;
import java.io.Serializable;
import java.util.List;

/**
 * 加载文件参数
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/11 20:32
 */
public class StandardFileParam implements Serializable {

    /**
     * 标准文件ids
     */
    @NotEmpty(message = "请选择需要添加的文件")
    private List<Long> checkFileIds;

    /**
     * 平台标准Id
     */
    private Long platformStandardId;

    public List<Long> getCheckFileIds() {
        return checkFileIds;
    }

    public void setCheckFileIds(List<Long> checkFileIds) {
        this.checkFileIds = checkFileIds;
    }

    public Long getPlatformStandardId() {
        return platformStandardId;
    }

    public void setPlatformStandardId(Long platformStandardId) {
        this.platformStandardId = platformStandardId;
    }
}
