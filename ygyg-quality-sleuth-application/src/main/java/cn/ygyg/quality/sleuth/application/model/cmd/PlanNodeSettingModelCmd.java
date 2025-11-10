package cn.ygyg.quality.sleuth.application.model.cmd;

import javax.persistence.Column;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午3:41
 * @menu
 */
public class PlanNodeSettingModelCmd extends PlanNodeSettingCmd {




    /**
     * 节点范围 0单品 1批次 2原材料
     * Code generator automatic generation
     */
    private Integer nodeScope;

    /**
     * 实施方法
     */
    private Integer achieveParty;


    /**
     * 节点类型
     */
    private Integer checkNodeType;


    public Integer getNodeScope() {
        return nodeScope;
    }

    public void setNodeScope(Integer nodeScope) {
        this.nodeScope = nodeScope;
    }

    public Integer getAchieveParty() {
        return achieveParty;
    }

    public void setAchieveParty(Integer achieveParty) {
        this.achieveParty = achieveParty;
    }

    public Integer getCheckNodeType() {
        return checkNodeType;
    }

    public void setCheckNodeType(Integer checkNodeType) {
        this.checkNodeType = checkNodeType;
    }
}
