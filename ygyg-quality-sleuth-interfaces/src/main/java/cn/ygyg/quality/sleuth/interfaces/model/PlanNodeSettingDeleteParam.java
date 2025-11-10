package cn.ygyg.quality.sleuth.interfaces.model;

import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.PlanNode2Setting;

import javax.persistence.Column;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午3:41
 * @menu
 */
public class PlanNodeSettingDeleteParam {



    /**
     * 节点配置主键ID
     * Code generator automatic generation
     */
   private Long planNodeSettingId;
    /**
     * 节点等级
     */
   private Integer nodeLevel;
    /**
     * 全局锁
     */
   private Integer globalLock;


    public Long getPlanNodeSettingId() {
        return planNodeSettingId;
    }

    public void setPlanNodeSettingId(Long planNodeSettingId) {
        this.planNodeSettingId = planNodeSettingId;
    }

    public Integer getNodeLevel() {
        return nodeLevel;
    }

    public void setNodeLevel(Integer nodeLevel) {
        this.nodeLevel = nodeLevel;
    }

    public Integer getGlobalLock() {
        return globalLock;
    }

    public void setGlobalLock(Integer globalLock) {
        this.globalLock = globalLock;
    }
}
