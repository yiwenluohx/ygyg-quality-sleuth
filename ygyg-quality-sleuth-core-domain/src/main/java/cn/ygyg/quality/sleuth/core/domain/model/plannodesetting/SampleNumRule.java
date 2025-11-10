package cn.ygyg.quality.sleuth.core.domain.model.plannodesetting;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 下午1:57
 * @menu
 */
public class SampleNumRule {

    /**
     * 规则类型 SampleNumTypeRuleEnum.class   * GDS(0,"固定数"),BL(1,"比例"), JT(2,"阶梯"),
     */
    private int ruleType;

    /**
     * 单个
     */
    private BigDecimal value;

    /**
     * 阶梯
     */
    private List<LadderNum> ladderNums;

    /**
     * node
     */
    private List<Long> nodeId;

    /**
     * 名称
     */
    private List<String> nodeName;

    public int getRuleType() {
        return ruleType;
    }

    public void setRuleType(int ruleType) {
        this.ruleType = ruleType;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    public List<LadderNum> getLadderNums() {
        return ladderNums;
    }

    public void setLadderNums(List<LadderNum> ladderNums) {
        this.ladderNums = ladderNums;
    }

    public List<Long> getNodeId() {
        return nodeId;
    }

    public void setNodeId(List<Long> nodeId) {
        this.nodeId = nodeId;
    }

    public List<String> getNodeName() {
        return nodeName;
    }

    public void setNodeName(List<String> nodeName) {
        this.nodeName = nodeName;
    }
}
