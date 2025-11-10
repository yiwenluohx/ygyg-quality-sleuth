package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.quality.framework.core.pager.PagerModel;

/**实例列表入参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/3 17:32
 * @menu
 */
public class CheckProjectSearchCmd extends PagerModel {

    /**
     * 实例名称
     */
    private String projectName;
    /**
     * 类目code
     */
    private String categoryUniqueCode;
    /**
     * 实例状态 0-待生效, 1-已通过, 2-已失效
     */
    private Integer state;
    /**
     * 开始时间
     */
    private String startTime;
    /**
     * 结束时间
     */
    private String endTime;
    /**
     * 区分平台运营和供应商 0平台，1供应商
     */
    private Integer type;
    /**
     * 授权状态 0未授权 1已授权
     */
    private Integer authStatus;

    /**
     * 企业id
     */
    private Long eid;

    public Long getEid() {
        return eid;
    }

    public void setEid(Long eid) {
        this.eid = eid;
    }

    public Integer getAuthStatus() {
        return authStatus;
    }

    public void setAuthStatus(Integer authStatus) {
        this.authStatus = authStatus;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }
}
