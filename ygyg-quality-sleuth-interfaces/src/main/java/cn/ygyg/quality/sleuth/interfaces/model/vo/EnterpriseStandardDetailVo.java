package cn.ygyg.quality.sleuth.interfaces.model.vo;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.List;

/**企业标准详情
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/16 11:34
 * @menu
 */
public class EnterpriseStandardDetailVo implements Serializable {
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
    @ApiModelProperty(value = "标准名称")
    private String standardName;
    /**
     * 平台标准唯一code
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "平台标准唯一code")
    private String platformStandardUniqueCode;
    /**
     *类目名称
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
     * 标准状态  0 待发布 1待生效 2已生效
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "准状态  0 待发布 1待生效 2已生效")
    private Integer state;
    /**
     * 创建时间
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "创建时间")
    private String createTime;
    /**
     * 使用标准企业数量
     */
    @ApiModelProperty(value = "使用标准企业数量（采购方详情使用字段）")
    private Integer usedEnterpriseNum;
    /**
     * 标准文件集合
     */
    @ApiModelProperty(value = "标准文件集合")
    private List<CheckFileVo> fileVoList;
    @ApiModelProperty(value = "是否显示添加至我的标准的按钮  0 不显示 1显示（平台标准池详情）")
    private Integer status;

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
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

    public String getCategoryNamePath() {
        return categoryNamePath;
    }

    public void setCategoryNamePath(String categoryNamePath) {
        this.categoryNamePath = categoryNamePath;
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

    public Integer getUsedEnterpriseNum() {
        return usedEnterpriseNum;
    }

    public void setUsedEnterpriseNum(Integer usedEnterpriseNum) {
        this.usedEnterpriseNum = usedEnterpriseNum;
    }

    public List<CheckFileVo> getFileVoList() {
        return fileVoList;
    }

    public void setFileVoList(List<CheckFileVo> fileVoList) {
        this.fileVoList = fileVoList;
    }
}
