package cn.ygyg.quality.sleuth.application.model.bo;

import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/11 18:28
 * @menu
 */
public class StandardDetailBo {
    /**
     * 平台质量控制标准主键
     * Code generator automatic generation
     */
    private Long platformStandardId;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    private String categoryUniqueCode;
    /**
     * 类目名称
     * Code generator automatic generation
     */
    private String categoryNamePath;
    /**
     * 项名称
     * Code generator automatic generation
     */
    private String standardName;
    /**
     * 平台标准唯一code
     * Code generator automatic generation
     */
    private String platformStandardUniqueCode;
    /**
     * 生效日期
     * Code generator automatic generation
     */
    private String effectiveDate;
    /**
     * 发布日期
     * Code generator automatic generation
     */
    private String publishDate;
    /**
     * 版本号
     * Code generator automatic generation
     */
    private Integer dataVersion;
    /**
     * 标准状态  0 待发布 1待生效 2已生效
     * Code generator automatic generation
     */
    private Integer state;
    /**
     * 创建时间
     * Code generator automatic generation
     */
    private String createTime;
    /**
     * 使用标准企业数量
     */
    private Integer usedEnterpriseNum;
    /**
     * 是否显示添加至我的标准的按钮  0 不显示 1显示（平台标准池详情）
     */
    private Integer status;
    /**
     * 影响范围 0全平台 1企业 2企业组
     */
    private Integer scope;
    /**
     * 版本集合
     */
    private List<StandardVersionBo> versionVoList;
    /**
     * 标准文件集合
     */
    private List<CheckFileBo> fileVoList;
    /**
     * 变更记录
     */
    private List<ChangeRecord> changeRecordList;

    /**
     * Gets the value of changeRecordList
     *
     * @return the value of changeRecordList
     */
    public List<ChangeRecord> getChangeRecordList() {
        return changeRecordList;
    }

    /**
     * Sets the changeRecordList
     * <p>You can use getChangeRecordList() to get the value of changeRecordList</p>
     *
     * @param changeRecordList changeRecordList
     */
    public void setChangeRecordList(List<ChangeRecord> changeRecordList) {
        this.changeRecordList = changeRecordList;
    }

    public static class ChangeRecord {

        /**
         * 时间
         */
        private Date createTime;

        /**
         * 创建人id
         */
        private Long createByUserId;

        /**
         * 创建人名称
         */
        private String createByUserName;

        /**
         * Gets the value of createTime
         *
         * @return the value of createTime
         */
        public Date getCreateTime() {
            return createTime;
        }

        /**
         * Sets the createTime
         * <p>You can use getCreateTime() to get the value of createTime</p>
         *
         * @param createTime createTime
         */
        public void setCreateTime(Date createTime) {
            this.createTime = createTime;
        }

        /**
         * Gets the value of createByUserId
         *
         * @return the value of createByUserId
         */
        public Long getCreateByUserId() {
            return createByUserId;
        }

        /**
         * Sets the createByUserId
         * <p>You can use getCreateByUserId() to get the value of createByUserId</p>
         *
         * @param createByUserId createByUserId
         */
        public void setCreateByUserId(Long createByUserId) {
            this.createByUserId = createByUserId;
        }

        /**
         * Gets the value of createByUserName
         *
         * @return the value of createByUserName
         */
        public String getCreateByUserName() {
            return createByUserName;
        }

        /**
         * Sets the createByUserName
         * <p>You can use getCreateByUserName() to get the value of createByUserName</p>
         *
         * @param createByUserName createByUserName
         */
        public void setCreateByUserName(String createByUserName) {
            this.createByUserName = createByUserName;
        }
    }

    public Integer getScope() {
        return scope;
    }

    public void setScope(Integer scope) {
        this.scope = scope;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getUsedEnterpriseNum() {
        return usedEnterpriseNum;
    }

    public void setUsedEnterpriseNum(Integer usedEnterpriseNum) {
        this.usedEnterpriseNum = usedEnterpriseNum;
    }

    public List<CheckFileBo> getFileVoList() {
        return fileVoList;
    }

    public void setFileVoList(List<CheckFileBo> fileVoList) {
        this.fileVoList = fileVoList;
    }

    public String getCategoryNamePath() {
        return categoryNamePath;
    }

    public void setCategoryNamePath(String categoryNamePath) {
        this.categoryNamePath = categoryNamePath;
    }

    public Long getPlatformStandardId() {
        return platformStandardId;
    }

    public void setPlatformStandardId(Long platformStandardId) {
        this.platformStandardId = platformStandardId;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getStandardName() {
        return standardName;
    }

    public void setStandardName(String standardName) {
        this.standardName = standardName;
    }

    public String getPlatformStandardUniqueCode() {
        return platformStandardUniqueCode;
    }

    public void setPlatformStandardUniqueCode(String platformStandardUniqueCode) {
        this.platformStandardUniqueCode = platformStandardUniqueCode;
    }

    public String getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(String effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public String getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(String publishDate) {
        this.publishDate = publishDate;
    }

    public Integer getDataVersion() {
        return dataVersion;
    }

    public void setDataVersion(Integer dataVersion) {
        this.dataVersion = dataVersion;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public List<StandardVersionBo> getVersionVoList() {
        return versionVoList;
    }

    public void setVersionVoList(List<StandardVersionBo> versionVoList) {
        this.versionVoList = versionVoList;
    }
}
