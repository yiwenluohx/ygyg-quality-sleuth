package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import javax.persistence.Column;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/18 10:15
 * @menu 质控异常模块出参
 */
public class AbnormalModuleVo implements Serializable {
    /**
     * 场景类型 -1未知 0成品 1半成品 2运营 3入库检测样品
     * Code generator automatic generation
     */
    private Integer sceneType;
    /**
     * 质控项名称
     */
    private String itemName;

    /**
     * 待处理质控异常
     */
    private Long pendingNumber;
    /**
     * 已处理质控项异常
     */
    private Long processedNumber;
    /**
     * 节点范围 -1 未知 0单品 1批次
     */
    private Long nodeScope;
    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 品类 0工业报警器 1家用报警器 2pe管
     */
    private Integer classType;

    /**
     * 统计时间
     * @return
     */
    private String statisticsTime;
    /**
     * 最大创建时间
     * @return
     */
    private String maxCreateTime;
    private List<AbnormalModuleCategoryVo> moduleCategoryVoList;
    /**
     * 所有生产批次和商品集合
     */
    private List<AbnormalModuleCategoryVo> moduleAllBatchList;

    public List<AbnormalModuleCategoryVo> getModuleAllBatchList() {
        return moduleAllBatchList;
    }

    public void setModuleAllBatchList(List<AbnormalModuleCategoryVo> moduleAllBatchList) {
        this.moduleAllBatchList = moduleAllBatchList;
    }

    public String getMaxCreateTime() {
        return maxCreateTime;
    }

    public void setMaxCreateTime(String maxCreateTime) {
        this.maxCreateTime = maxCreateTime;
    }

    public String getStatisticsTime() {
        return statisticsTime;
    }

    public void setStatisticsTime(String statisticsTime) {
        this.statisticsTime = statisticsTime;
    }

    public Integer getSceneType() {
        return sceneType;
    }

    public void setSceneType(Integer sceneType) {
        this.sceneType = sceneType;
    }


    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Integer getClassType() {
        return classType;
    }

    public void setClassType(Integer classType) {
        this.classType = classType;
    }

    public List<AbnormalModuleCategoryVo> getModuleCategoryVoList() {
        return moduleCategoryVoList;
    }

    public void setModuleCategoryVoList(List<AbnormalModuleCategoryVo> moduleCategoryVoList) {
        this.moduleCategoryVoList = moduleCategoryVoList;
    }

    public Long getNodeScope() {
        return nodeScope;
    }

    public void setNodeScope(Long nodeScope) {
        this.nodeScope = nodeScope;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Long getPendingNumber() {
        return pendingNumber;
    }

    public void setPendingNumber(Long pendingNumber) {
        this.pendingNumber = pendingNumber;
    }

    public Long getProcessedNumber() {
        return processedNumber;
    }

    public void setProcessedNumber(Long processedNumber) {
        this.processedNumber = processedNumber;
    }
}
