package cn.ygyg.quality.sleuth.interfaces.model.param;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/11 下午1:50
 * @menu
 */
public class StandardPublishParam {

    /**
     * 标准ID
     */
    @ApiModelProperty(value = "标准ID")
    private Long platformStandardId ;


    /**
     * 生效日期
     */
    @ApiModelProperty(value = "生效日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date effectiveDate;


    public Long getPlatformStandardId() {
        return platformStandardId;
    }

    public void setPlatformStandardId(Long platformStandardId) {
        this.platformStandardId = platformStandardId;
    }

    public Date getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(Date effectiveDate) {
        this.effectiveDate = effectiveDate;
    }
}
