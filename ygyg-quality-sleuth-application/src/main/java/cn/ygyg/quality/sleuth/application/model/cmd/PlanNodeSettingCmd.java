package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.PlanNode2Setting;

import javax.persistence.Column;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午3:41
 * @menu
 */
public abstract class PlanNodeSettingCmd {


    /**
     * 节点配置主键ID
     * Code generator automatic generation
     */
    private Long planNodeSettingId;


    /**
     * 节点等级 0场景 1模块 2质检项
     * Code generator automatic generation
     */
    private Integer nodeLevel;
    /**
     * 节点名称
     * Code generator automatic generation
     */
    private String planNodeName;

    private Long planId;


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


    public String getPlanNodeName() {
        return planNodeName;
    }

    public void setPlanNodeName(String planNodeName) {
        this.planNodeName = planNodeName;
    }

    public Integer getGlobalLock() {
        return globalLock;
    }

    public void setGlobalLock(Integer globalLock) {
        this.globalLock = globalLock;
    }

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }
}
