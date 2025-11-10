package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.ygyg.quality.sleuth.application.model.bo.AbnormalModuleCategoryBo;

import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/18 15:01
 * @menu 影响范围入参
 */
public class InfluenceRangeCmd {
    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 品类 0工业报警器 1家用报警器 2pe管
     */
    private Integer classType;
    /**
     * 质控项名称
     */
    private String itemName;
    /**
     * 节点范围 -1 未知 0单品 1批次
     */
    private Integer nodeScope;
    /**
     * 类目批次信息
     */
    private List<AbnormalModuleCategoryBo> moduleCategoryVoList;
    /**
     * 场景类型 -1未知 0成品 1半成品 2运营 3入库检测样品
     * Code generator automatic generation
     */
    private Integer sceneType;

    public Integer getSceneType() {
        return sceneType;
    }

    public void setSceneType(Integer sceneType) {
        this.sceneType = sceneType;
    }

    public List<AbnormalModuleCategoryBo> getModuleCategoryVoList() {
        return moduleCategoryVoList;
    }

    public void setModuleCategoryVoList(List<AbnormalModuleCategoryBo> moduleCategoryVoList) {
        this.moduleCategoryVoList = moduleCategoryVoList;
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

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Integer getNodeScope() {
        return nodeScope;
    }

    public void setNodeScope(Integer nodeScope) {
        this.nodeScope = nodeScope;
    }
}
