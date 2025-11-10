package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/18 16:56
 * @menu 更新异常处理明细
 */
public class UpdateStatisticsDisposeCmd implements Serializable {
    /**
     * 项名称
     * Code generator automatic generation
     */
    private String itemName;
    /**
     * 企业ID
     * Code generator automatic generation
     */
    private Long enterpriseId;
    /**
     * 场景类型 -1未知 0成品 1半成品 2运营 3入库检测样品
     * Code generator automatic generation
     */
    private Integer sceneType;
    /**
     * 批次号
     */
    private List<String> batchNoList;
    /**
     * 处理信息主键
     */
    private Long disposeInfoId;
    /**
     * 已处理结果类型
     */
    private Integer disposeResultType;
    /**
     * 截止时间
     */
    private Date date;
    /**
     * 类目集合
     */
    List<String> categoryUniqueCodes;

    /**
     * 品类标识
     */
    private Integer classType;

    /**
     * -1 未知 0质量问题 1非质量问题
     */
    private Integer disposeResult;

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Integer getSceneType() {
        return sceneType;
    }

    public void setSceneType(Integer sceneType) {
        this.sceneType = sceneType;
    }

    public List<String> getBatchNoList() {
        return batchNoList;
    }

    public void setBatchNoList(List<String> batchNoList) {
        this.batchNoList = batchNoList;
    }

    public Long getDisposeInfoId() {
        return disposeInfoId;
    }

    public void setDisposeInfoId(Long disposeInfoId) {
        this.disposeInfoId = disposeInfoId;
    }

    public Integer getDisposeResultType() {
        return disposeResultType;
    }

    public void setDisposeResultType(Integer disposeResultType) {
        this.disposeResultType = disposeResultType;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public List<String> getCategoryUniqueCodes() {
        return categoryUniqueCodes;
    }

    public void setCategoryUniqueCodes(List<String> categoryUniqueCodes) {
        this.categoryUniqueCodes = categoryUniqueCodes;
    }

    public Integer getClassType() {
        return classType;
    }

    public void setClassType(Integer classType) {
        this.classType = classType;
    }

    public Integer getDisposeResult() {
        return disposeResult;
    }

    public void setDisposeResult(Integer disposeResult) {
        this.disposeResult = disposeResult;
    }
}
