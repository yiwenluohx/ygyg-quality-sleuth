package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;
import java.util.Date;

/**
 * 数据处理模型
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/12/15 19:24
 * @menu 数据处理模型
 */
public class IotDataModelVo implements Serializable {
    private Long id;
    /**
     * 类目code
     */
    private String categoryCode;
    /**
     * 质检项
     */
    private String checkItem;
    /**
     * 质检项编码
     */
    private String checkCode;


    private String conditionCode;
    /**
     * 生产模型CODE
     */
    private String processModelCode;
    /**
     * 生产模型
     */
    private String processModelName;
    /**
     * 图片地址
     */
    private String pictureUrl;
    /**
     * 输入变量
     */
    private String inputArgs;
    private Date createTime;
    private Date updateTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

    public String getCheckItem() {
        return checkItem;
    }

    public void setCheckItem(String checkItem) {
        this.checkItem = checkItem;
    }

    public String getCheckCode() {
        return checkCode;
    }

    public void setCheckCode(String checkCode) {
        this.checkCode = checkCode;
    }

    public String getProcessModelCode() {
        return processModelCode;
    }

    public void setProcessModelCode(String processModelCode) {
        this.processModelCode = processModelCode;
    }

    public String getProcessModelName() {
        return processModelName;
    }

    public void setProcessModelName(String processModelName) {
        this.processModelName = processModelName;
    }

    public String getInputArgs() {
        return inputArgs;
    }

    public void setInputArgs(String inputArgs) {
        this.inputArgs = inputArgs;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public String getConditionCode() {
        return checkCode;
    }

    public void setConditionCode(String conditionCode) {
        this.conditionCode = conditionCode;
    }

    public String getPictureUrl() {
        return pictureUrl;
    }

    public void setPictureUrl(String pictureUrl) {
        this.pictureUrl = pictureUrl;
    }
}
