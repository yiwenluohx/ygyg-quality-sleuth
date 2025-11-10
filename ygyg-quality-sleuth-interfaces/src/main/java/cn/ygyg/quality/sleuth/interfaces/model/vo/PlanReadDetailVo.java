package cn.ygyg.quality.sleuth.interfaces.model.vo;

import cn.ygyg.quality.sleuth.application.model.PlanNodeModel;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 方案详情
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/29 14:53
 */
public class PlanReadDetailVo implements Serializable {
    /**
     * 方案名称
     */
    private String planName;
    /**
     * 标准名称
     */
    private String standardName;
    /**
     * 类目名称
     */
    private String categoryName;
    /**
     * 名称路径
     */
    private String categoryNamePath;

    /**
     * 状态：0--待生效，1--已生效，2--已失效
     */
    private Integer state;
    /**
     * 标签名称
     */
    private String bizTagName;
    /**
     * 场景标签
     */
    private String sceneTag;
    /**
     * 发布时间
     */
    @DateTimeFormat(style = DateUtil.FMT_DEFAULT_DATATIME)
    private Date publishTime;
    /**
     * 发布人
     */
    private String userName;
    /**
     * 方案节点树
     */
    private List<PlanNodeModel> nodes;

    public String getStandardName() {
        return standardName;
    }

    public void setStandardName(String standardName) {
        this.standardName = standardName;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }

    public String getCategoryNamePath() {
        return categoryNamePath;
    }

    public void setCategoryNamePath(String categoryNamePath) {
        this.categoryNamePath = categoryNamePath;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public String getBizTagName() {
        return bizTagName;
    }

    public void setBizTagName(String bizTagName) {
        this.bizTagName = bizTagName;
    }

    public String getSceneTag() {
        return sceneTag;
    }

    public void setSceneTag(String sceneTag) {
        this.sceneTag = sceneTag;
    }

    public Date getPublishTime() {
        return publishTime;
    }

    public void setPublishTime(Date publishTime) {
        this.publishTime = publishTime;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public List<PlanNodeModel> getNodes() {
        return nodes;
    }

    public void setNodes(List<PlanNodeModel> nodes) {
        this.nodes = nodes;
    }

    public static class PlanVersionInfo implements Serializable{
        /**
         * 方案id
         */
        private Long planId;
        /**
         * 版本
         */
        private String version;

        /**
         * 方案状态
         */
        private Integer state;

        /**
         * 是否最新
         */
        private Integer latestFlag;

        public Long getPlanId() {
            return planId;
        }

        public void setPlanId(Long planId) {
            this.planId = planId;
        }

        public String getVersion() {
            return version;
        }

        public void setVersion(String version) {
            this.version = version;
        }

        public Integer getState() {
            return state;
        }

        public void setState(Integer state) {
            this.state = state;
        }

        public Integer getLatestFlag() {
            return latestFlag;
        }

        public void setLatestFlag(Integer latestFlag) {
            this.latestFlag = latestFlag;
        }
    }
}
