package cn.ygyg.quality.sleuth.core.domain.model.plannodesetting;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午4:00
 * @menu
 */
public class PlanNode1Setting {

    /**
     * 实施方
     */
    private String achieveParty;


    /**
     * 节点类型
     */
    private Integer nodeType;


    public String getAchieveParty() {
        return achieveParty;
    }

    public void setAchieveParty(String achieveParty) {
        this.achieveParty = achieveParty;
    }

    public Integer getNodeType() {
        return nodeType;
    }

    public void setNodeType(Integer nodeType) {
        this.nodeType = nodeType;
    }

    public PlanNode1Setting() {
    }

    public PlanNode1Setting(String achieveParty, Integer nodeType) {
        this.achieveParty = achieveParty;
        this.nodeType = nodeType;
    }
}
