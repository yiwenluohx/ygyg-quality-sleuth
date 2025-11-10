package cn.ygyg.quality.sleuth.application.model.cmd;


import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.StaticStandardSetting;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;


/**
 *
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2022/11/11 10:52
 */

public class StandardItemCmd implements Serializable {

    /**
     * 标准项主键
     */
    private Long fileStandardItemId;

    /**
     * 文件id
     */
    @NotNull(message = "文件idnull")
    private Long checkFileId;

    /**
     * 项名称
     */
    @NotNull(message = "项名称null")
    private String itemName;

    /**
     * 标准分类：0：技术质量标准，1：环境检测标准
     */
    @NotNull(message = "指标类型")
    private Integer standardClassify;
    /**
     * 质检项分类
     * YJ("原材", 0),
     * CP("成品", 1),
     * GY("工艺", 2),
     * BZ("包装", 3),
     * QT("其他", 4),
     */
    @NotNull(message = "指标对象null")
    private Integer targetObjectType;

    /**
     * 检测内容
     *    WG (0, "外观检测"),
     *    CC(1, "尺寸检测"),
     *    XN(2, "性能检测"),
     */
    @NotNull(message = "检测内容null")
    private Integer checkContentType;

    /**
     * 标准类型
     * RATION(0, "定量/区间"),
     * PROPERTY(1, "定性"),
     * ENUMS(2,"枚举"),
     * YES_NO(3,"判断")
     */
    @NotNull(message = "标准数据类型null")
    private Integer standardType;
    /**
     * 生效日期
     */

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @NotNull(message = "生效日期不能null")
    private Date effectiveDate;

    /**
     * 静态标准信息
     */
    private StaticStandardSetting staticStandardSetting;

    /**
     * 分组
     */
    private String itemGroup;

    public String getItemGroup() {
        return itemGroup;
    }

    public void setItemGroup(String itemGroup) {
        this.itemGroup = itemGroup;
    }

    /**
     * Gets the value of staticStandardSetting. *
     *
     * @return the value of staticStandardSetting
     */
    public StaticStandardSetting getStaticStandardSetting() {
        return staticStandardSetting;
    }

    /**
     * Sets the staticStandardSetting.
     *
     * <p>You can use getStaticStandardSetting() to get the value of staticStandardSetting</p>
     *
     * @param staticStandardSetting staticStandardSetting
     */
    public void setStaticStandardSetting(StaticStandardSetting staticStandardSetting) {
        this.staticStandardSetting = staticStandardSetting;
    }

    /**
     * Gets the value of itemName.
     *
     * @return the value of itemName.
     */
    public String getItemName() {
        return itemName;
    }

    /**
     * Sets the value of itemName.
     *
     * @param itemName itemName
     */
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    /**
     * Gets the value of standardClassify.
     *
     * @return the value of standardClassify.
     */
    public Integer getStandardClassify() {
        return standardClassify;
    }

    /**
     * Sets the value of standardClassify.
     *
     * @param standardClassify standardClassify
     */
    public void setStandardClassify(Integer standardClassify) {
        this.standardClassify = standardClassify;
    }
    /**
     * Gets the value of effectiveDate.
     *
     * @return the value of effectiveDate.
     */
    public Date getEffectiveDate() {
        return effectiveDate;
    }

    /**
     * Sets the value of effectiveDate.
     *
     * @param effectiveDate effectiveDate
     */
    public void setEffectiveDate(Date effectiveDate) {
        this.effectiveDate = effectiveDate;
    }


    public Long getFileStandardItemId() {
        return fileStandardItemId;
    }

    public void setFileStandardItemId(Long fileStandardItemId) {
        this.fileStandardItemId = fileStandardItemId;
    }

    public Long getCheckFileId() {
        return checkFileId;
    }

    public void setCheckFileId(Long checkFileId) {
        this.checkFileId = checkFileId;
    }

    public Integer getTargetObjectType() {
        return targetObjectType;
    }

    public void setTargetObjectType(Integer targetObjectType) {
        this.targetObjectType = targetObjectType;
    }

    public Integer getCheckContentType() {
        return checkContentType;
    }

    public void setCheckContentType(Integer checkContentType) {
        this.checkContentType = checkContentType;
    }

    public Integer getStandardType() {
        return standardType;
    }

    public void setStandardType(Integer standardType) {
        this.standardType = standardType;
    }
}
