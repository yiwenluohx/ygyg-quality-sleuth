package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**
 * 质检方案数据项bo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/12/4 下午4:48
 * @menu 质检方案数据项bo
 */
public class PlanNodeItemBo implements Serializable {

    /**
     * 场景id
     */
    private Long sceneId;

    /**
     * 质检方案数据项Id
     */
    private String nodeItemId;

    /**
     * 质检方案数据项名称
     */
    private String nodeItemName;

    /**
     * 规则配置
     */
    private String ruleConfig;

    /**
     * Gets the value of sceneId.
     *
     * @return the value of sceneId
     */
    public Long getSceneId() {
        return sceneId;
    }

    /**
     * Sets the sceneId. *
     * <p>You can use getSceneId() to get the value of sceneId</p>
     * * @param sceneId sceneId
     */
    public void setSceneId(Long sceneId) {
        this.sceneId = sceneId;
    }

    /**
     * Gets the value of nodeItemId.
     *
     * @return the value of nodeItemId
     */
    public String getNodeItemId() {
        return nodeItemId;
    }

    /**
     * Sets the nodeItemId. *
     * <p>You can use getNodeItemId() to get the value of nodeItemId</p>
     * * @param nodeItemId nodeItemId
     */
    public void setNodeItemId(String nodeItemId) {
        this.nodeItemId = nodeItemId;
    }

    /**
     * Gets the value of nodeItemName.
     *
     * @return the value of nodeItemName
     */
    public String getNodeItemName() {
        return nodeItemName;
    }

    /**
     * Sets the nodeItemName. *
     * <p>You can use getNodeItemName() to get the value of nodeItemName</p>
     * * @param nodeItemName nodeItemName
     */
    public void setNodeItemName(String nodeItemName) {
        this.nodeItemName = nodeItemName;
    }

    /**
     * Gets the value of ruleConfig.
     *
     * @return the value of ruleConfig
     */
    public String getRuleConfig() {
        return ruleConfig;
    }

    /**
     * Sets the ruleConfig. *
     * <p>You can use getRuleConfig() to get the value of ruleConfig</p>
     * * @param ruleConfig ruleConfig
     */
    public void setRuleConfig(String ruleConfig) {
        this.ruleConfig = ruleConfig;
    }
}
