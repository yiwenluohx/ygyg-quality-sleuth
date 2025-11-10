package cn.ygyg.quality.sleuth.interfaces.model.vo;

import cn.ygyg.quality.sleuth.application.model.PlanNodeModel;
import cn.ygyg.quality.sleuth.application.model.bo.PlanDetailBo;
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
public class PlanDetailVo implements Serializable {
    /**
     * 方案id
     */
    private Long planId;
    /**
     * 方案名称
     */
    private String planName;
    /**
     * 方案code
     */
    private String planUniqueCode;

    /**
     * 类目唯一编码
     */
    private String categoryUniqueCode;

    /**
     * 标准id
     */
    private Long standardId;
    /**
     * 标准code
     */
    private String standardUniqueCode;
    /**
     * 标准名称
     */
    private String standardName;
    /**
     * 模板id
     */
    private Long templateId;
    /**
     * 类目名称
     */
    private String categoryName;
    /**
     * 名称路径
     */
    private String categoryNamePath;

    /**
     * 标签code
     */
    private String bizTagCode;

    /**
     * 状态：0--待生效，1--已生效，2--已失效
     */
    private Integer state;

    /**
     * 四级类目集合
     */
    private List<String> categoryUniqueCodeList;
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

    /**
     * 方案版本信息
     */
    private List<PlanVersionInfo> versionInfos;
    /**
     * 方案变更记录
     */
    private List<ChangeRecordVo> changeRecordList;
    /**
     * 锁
     */
    private Integer globalLock;

    public String getStandardUniqueCode() {
        return standardUniqueCode;
    }

    public void setStandardUniqueCode(String standardUniqueCode) {
        this.standardUniqueCode = standardUniqueCode;
    }

    public List<ChangeRecordVo> getChangeRecordList() {
        return changeRecordList;
    }

    public void setChangeRecordList(List<ChangeRecordVo> changeRecordList) {
        this.changeRecordList = changeRecordList;
    }

    public String getStandardName() {
        return standardName;
    }

    public void setStandardName(String standardName) {
        this.standardName = standardName;
    }

    public Long getTemplateId() {
        return templateId;
    }

    public void setTemplateId(Long templateId) {
        this.templateId = templateId;
    }

    public Integer getGlobalLock() {
        return globalLock;
    }

    public void setGlobalLock(Integer globalLock) {
        this.globalLock = globalLock;
    }

    public Long getStandardId() {
        return standardId;
    }

    public void setStandardId(Long standardId) {
        this.standardId = standardId;
    }

    public String getBizTagCode() {
        return bizTagCode;
    }

    public void setBizTagCode(String bizTagCode) {
        this.bizTagCode = bizTagCode;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }

    public List<String> getCategoryUniqueCodeList() {
        return categoryUniqueCodeList;
    }

    public void setCategoryUniqueCodeList(List<String> categoryUniqueCodeList) {
        this.categoryUniqueCodeList = categoryUniqueCodeList;
    }

    public String getCategoryNamePath() {
        return categoryNamePath;
    }

    public void setCategoryNamePath(String categoryNamePath) {
        this.categoryNamePath = categoryNamePath;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public String getPlanUniqueCode() {
        return planUniqueCode;
    }

    public void setPlanUniqueCode(String planUniqueCode) {
        this.planUniqueCode = planUniqueCode;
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

    public List<PlanVersionInfo> getVersionInfos() {
        return versionInfos;
    }

    public void setVersionInfos(List<PlanVersionInfo> versionInfos) {
        this.versionInfos = versionInfos;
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
