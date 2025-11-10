package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.quality.framework.core.pager.PagerModel;
import org.bouncycastle.crypto.agreement.jpake.JPAKEPrimeOrderGroup;

import java.io.Serializable;

/**
 * 标准文件指控标准项 入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/11 15:02
 * @menu 标准文件指控标准项 入参
 */
public class CheckFileIdCmd extends PagerModel implements Serializable {
    /**
     * 依据文件主键ID
     */
    private Long checkFileId;

    /**
     * 质检项名称
     */
    private String itemName;

    /**
     * 标准分类
     */
    private Integer standardClassify;

    /**
     * 指控项组
     */
    private String itemGroup;

    /**
     * 指标对象
     */
    private Integer targetObjectType;

    public Long getCheckFileId() {
        return checkFileId;
    }

    public void setCheckFileId(Long checkFileId) {
        this.checkFileId = checkFileId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Integer getStandardClassify() {
        return standardClassify;
    }

    public void setStandardClassify(Integer standardClassify) {
        this.standardClassify = standardClassify;
    }

    public Integer getTargetObjectType() {
        return targetObjectType;
    }

    public void setTargetObjectType(Integer targetObjectType) {
        this.targetObjectType = targetObjectType;
    }

    public String getItemGroup() {
        return itemGroup;
    }

    public void setItemGroup(String itemGroup) {
        this.itemGroup = itemGroup;
    }
}
