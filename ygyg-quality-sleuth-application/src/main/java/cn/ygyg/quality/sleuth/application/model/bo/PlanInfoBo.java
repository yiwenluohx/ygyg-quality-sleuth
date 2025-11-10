package cn.ygyg.quality.sleuth.application.model.bo;

import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlan;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlanNode;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlanNodeSetting;

import java.util.List;
import java.util.Map;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 上午10:29
 * @menu
 */
public class PlanInfoBo {

    private SleuthCheckPlan checkPlan;

    /**
     * key nodeId
     */
    private Map<Long,SleuthCheckPlanNode> sleuthCheckPlanNodes;

    /**
     * kye nodeId
     */
    private Map<Long,SleuthCheckPlanNodeSetting> sleuthCheckPlanNodeSettings;


    public SleuthCheckPlan getCheckPlan() {
        return checkPlan;
    }

    public void setCheckPlan(SleuthCheckPlan checkPlan) {
        this.checkPlan = checkPlan;
    }


    public Map<Long, SleuthCheckPlanNode> getSleuthCheckPlanNodes() {
        return sleuthCheckPlanNodes;
    }

    public void setSleuthCheckPlanNodes(Map<Long, SleuthCheckPlanNode> sleuthCheckPlanNodes) {
        this.sleuthCheckPlanNodes = sleuthCheckPlanNodes;
    }

    public Map<Long, SleuthCheckPlanNodeSetting> getSleuthCheckPlanNodeSettings() {
        return sleuthCheckPlanNodeSettings;
    }

    public void setSleuthCheckPlanNodeSettings(Map<Long, SleuthCheckPlanNodeSetting> sleuthCheckPlanNodeSettings) {
        this.sleuthCheckPlanNodeSettings = sleuthCheckPlanNodeSettings;
    }
}
