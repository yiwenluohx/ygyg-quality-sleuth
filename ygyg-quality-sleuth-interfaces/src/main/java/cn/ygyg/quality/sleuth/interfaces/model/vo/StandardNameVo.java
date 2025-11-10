package cn.ygyg.quality.sleuth.interfaces.model.vo;

import javax.persistence.Column;
import javax.persistence.Id;
import java.io.Serializable;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/11 17:55
 * @menu
 */
public class StandardNameVo implements Serializable {
    /**
     * 平台质量控制标准主键
     * Code generator automatic generation
     */
    private Long platformStandardId;
    /**
     * 项名称
     * Code generator automatic generation
     */
    private String standardName;

    public Long getPlatformStandardId() {
        return platformStandardId;
    }

    public void setPlatformStandardId(Long platformStandardId) {
        this.platformStandardId = platformStandardId;
    }

    public String getStandardName() {
        return standardName;
    }

    public void setStandardName(String standardName) {
        this.standardName = standardName;
    }
}
