package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.quality.framework.core.utils.DateUtils;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * EntCheckEventParam
 *
 * @author G.X
 * @version 1.0.0
 * @date 2023/05/18
 */
public class EntCheckEventQueryParam implements Serializable {
    /**
     * 企业ID
     */
    @NotNull(message = "企业Id不能为空！")
    @ApiModelProperty(value = "企业ID")
    private Long enterpriseId;
    /**
     * 类目唯一编码集合
     */
    @NotEmpty(message = "类目唯一编码不能为空")
    @ApiModelProperty(value = "类目唯一编码集合")
    private List<String> categoryUniqueCodes;
    /**
     * 开始时间
     */
    @ApiModelProperty(value = "开始时间，yyyy-MM-dd")
    @DateTimeFormat(pattern = DateUtils.FMT_DEFAULT_DATA)
    @JsonFormat(pattern = DateUtils.FMT_DEFAULT_DATA)
    private Date startTime;
    /**
     * 结束时间
     */
    @ApiModelProperty(value = "结束时间，yyyy-MM-dd")
    @DateTimeFormat(pattern = DateUtils.FMT_DEFAULT_DATA)
    @JsonFormat(pattern = DateUtils.FMT_DEFAULT_DATA)
    private Date endTime;
    /**
     * 事件级别
     */
    @ApiModelProperty(value = "事件级别")
    private String eventLevel;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public List<String> getCategoryUniqueCodes() {
        return categoryUniqueCodes;
    }

    public void setCategoryUniqueCodes(List<String> categoryUniqueCodes) {
        this.categoryUniqueCodes = categoryUniqueCodes;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public String getEventLevel() {
        return eventLevel;
    }

    public void setEventLevel(String eventLevel) {
        this.eventLevel = eventLevel;
    }
}
