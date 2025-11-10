package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import cn.quality.framework.core.utils.DateUtils;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/6/12 10:33 AM
 * @menu
 */
public class ScreenWarnInfoVo implements Serializable {

    /**
     * 上报时间
     */
    @DateTimeFormat(pattern = DateUtils.FMT_Y_M_D_HM_POINT)
    @JsonFormat(pattern = DateUtils.FMT_Y_M_D_HM_POINT)
    private Date reportTime;

    /**
     * 管理员
     */
    private String adminUserName;

    /**
     * 管理员电话
     */
    private String adminUserPhone;

    public Date getReportTime() {
        return reportTime;
    }

    public void setReportTime(Date reportTime) {
        this.reportTime = reportTime;
    }

    public String getAdminUserName() {
        return adminUserName;
    }

    public void setAdminUserName(String adminUserName) {
        this.adminUserName = adminUserName;
    }

    public String getAdminUserPhone() {
        return adminUserPhone;
    }

    public void setAdminUserPhone(String adminUserPhone) {
        this.adminUserPhone = adminUserPhone;
    }
}
