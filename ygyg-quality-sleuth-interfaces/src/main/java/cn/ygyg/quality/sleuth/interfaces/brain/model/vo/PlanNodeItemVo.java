package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.List;

/**
 * 质检方案数据项vo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/12/4 下午4:22
 * @menu 质检方案数据项vo
 */
@ApiModel(value = "质检方案数据项vo")
public class PlanNodeItemVo implements Serializable {

    /**
     * 场景id
     */
    @ApiModelProperty(value = "场景id")
    private Long sceneId;

    /**
     * 质检方案数据项集合
     */
    @ApiModelProperty(value = "质检方案数据项集合")
    private List<NodeItem> nodeItems;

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
     * Gets the value of nodeItems.
     *
     * @return the value of nodeItems
     */
    public List<NodeItem> getNodeItems() {
        return nodeItems;
    }

    /**
     * Sets the nodeItems. *
     * <p>You can use getNodeItems() to get the value of nodeItems</p>
     * * @param nodeItems nodeItems
     */
    public void setNodeItems(List<NodeItem> nodeItems) {
        this.nodeItems = nodeItems;
    }

    public static class NodeItem {
        /**
         * 质检方案实测项code
         */
        @ApiModelProperty(value = "质检方案数据项Id")
        private String nodeItemId;

        /**
         * 质检方案实测项名称
         */
        @ApiModelProperty(value = "质检方案数据项名称")
        private String nodeItemName;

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
    }
}
