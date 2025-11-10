package cn.ygyg.quality.sleuth.application.model.cmd;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/27 13:55
 * @menu
 */
public class ProjectDetailCmd {
    /**
     * 实例id
     */
    private Long projectId;
    /**
     * 登录身份 0平台运营，1 供应商
     */
    private Integer userType;

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Integer getUserType() {
        return userType;
    }

    public void setUserType(Integer userType) {
        this.userType = userType;
    }
}
