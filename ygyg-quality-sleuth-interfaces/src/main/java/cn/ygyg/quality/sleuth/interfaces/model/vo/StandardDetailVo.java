package cn.ygyg.quality.sleuth.interfaces.model.vo;

import cn.ygyg.quality.sleuth.application.model.bo.StandardDetailBo;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/11 18:28
 * @menu
 */
public class StandardDetailVo implements Serializable {
    /**
     * 平台质量控制标准主键
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "平台质量控制标准主键")
    private Long platformStandardId;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "唯一类目编码")
    private String categoryUniqueCode;
    /**
     * 项名称
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "项名称")
    private String standardName;
    /**
     * 平台标准唯一code
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "平台标准唯一code")
    private String platformStandardUniqueCode;
    /**
     * 类目名称
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "类目名称")
    private String categoryNamePath;
    /**
     * 生效日期
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "生效日期")
    private String effectiveDate;
    /**
     * 发布日期
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "发布日期")
    private String publishDate;
    /**
     * 版本号
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "版本号")
    private Integer dataVersion;
    /**
     * 标准状态  0 待发布/草稿  2已生效
     */
    @ApiModelProperty(value = "标准状态  0 待发布/草稿  2已生效")
    private Integer state;
    /**
     * 创建时间
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "创建时间")
    private String createTime;
    /**
     * 版本集合
     */
    @ApiModelProperty(value = "版本集合")
    private List<StandardVersionVo> versionVoList;
    /**
     * 标准文件集合
     */
    @ApiModelProperty(value = "标准文件集合")
    private List<CheckFileVo> fileVoList;
    /**
     * 影响范围 0全平台 1企业 2企业组
     */
    @ApiModelProperty(value = "影响范围 0全平台 1企业 2企业组")
    private Integer scope;
    /**
     * 变更记录
     */
    private List<StandardDetailBo.ChangeRecord> changeRecordList;

    /**
     * Gets the value of changeRecordList
     *
     * @return the value of changeRecordList
     */
    public List<StandardDetailBo.ChangeRecord> getChangeRecordList() {
        return changeRecordList;
    }

    /**
     * Sets the changeRecordList
     * <p>You can use getChangeRecordList() to get the value of changeRecordList</p>
     *
     * @param changeRecordList changeRecordList
     */
    public void setChangeRecordList(List<StandardDetailBo.ChangeRecord> changeRecordList) {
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

    public List<CheckFileVo> getFileVoList() {
        return fileVoList;
    }

    public void setFileVoList(List<CheckFileVo> fileVoList) {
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

    public List<StandardVersionVo> getVersionVoList() {
        return versionVoList;
    }

    public void setVersionVoList(List<StandardVersionVo> versionVoList) {
        this.versionVoList = versionVoList;
    }
}
