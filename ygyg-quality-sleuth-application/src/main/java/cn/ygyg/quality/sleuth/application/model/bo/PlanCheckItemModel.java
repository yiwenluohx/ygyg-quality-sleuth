package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;
import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/11 17:22
 * @menu 设置适用范围页面
 */
public class PlanCheckItemModel implements Serializable {

    /**
     * 节点范围 0单品 1批次
     */
    private Integer nodeScope;

    /**
     * 方案信息
     */
    private List<CheckItemInfo> checkItemInfoList;


    public static class CheckItemInfo {
        /**
         * 方案唯一编码
         */
        private String planUniqueCode;
        /**
         * 方案id
         */
        private Long planId;
        /**
         * 质控项id
         */
        private String planNodeId;

        /**
         * 质控项名称
         */
        private String planNodeName;

        /**
         * 节点范围 0单品 1批次
         */
        private Integer nodeScope;

        /**
         * 是否可选
         */
        private Boolean disable = true;

        /**
         * Gets the value of planId
         *
         * @return the value of planId
         */
        public Long getPlanId() {
            return planId;
        }

        /**
         * Sets the planId
         * <p>You can use getPlanId() to get the value of planId</p>
         *
         * @param planId planId
         */
        public void setPlanId(Long planId) {
            this.planId = planId;
        }

        /**
         * Gets the value of nodeScope
         *
         * @return the value of nodeScope
         */
        public Integer getNodeScope() {
            return nodeScope;
        }

        /**
         * Sets the nodeScope
         * <p>You can use getNodeScope() to get the value of nodeScope</p>
         *
         * @param nodeScope nodeScope
         */
        public void setNodeScope(Integer nodeScope) {
            this.nodeScope = nodeScope;
        }

        /**
         * Gets the value of planUniqueCode
         *
         * @return the value of planUniqueCode
         */
        public String getPlanUniqueCode() {
            return planUniqueCode;
        }

        /**
         * Sets the planUniqueCode
         * <p>You can use getPlanUniqueCode() to get the value of planUniqueCode</p>
         *
         * @param planUniqueCode planUniqueCode
         */
        public void setPlanUniqueCode(String planUniqueCode) {
            this.planUniqueCode = planUniqueCode;
        }

        /**
         * Gets the value of planNodeId
         *
         * @return the value of planNodeId
         */
        public String getPlanNodeId() {
            return planNodeId;
        }

        /**
         * Sets the planNodeId
         * <p>You can use getPlanNodeId() to get the value of planNodeId</p>
         *
         * @param planNodeId planNodeId
         */
        public void setPlanNodeId(String planNodeId) {
            this.planNodeId = planNodeId;
        }

        /**
         * Gets the value of planNodeName
         *
         * @return the value of planNodeName
         */
        public String getPlanNodeName() {
            return planNodeName;
        }

        /**
         * Sets the planNodeName
         * <p>You can use getPlanNodeName() to get the value of planNodeName</p>
         *
         * @param planNodeName planNodeName
         */
        public void setPlanNodeName(String planNodeName) {
            this.planNodeName = planNodeName;
        }

        /**
         * Gets the value of disable
         *
         * @return the value of disable
         */
        public Boolean getDisable() {
            return disable;
        }

        /**
         * Sets the disable
         * <p>You can use getDisable() to get the value of disable</p>
         *
         * @param disable disable
         */
        public void setDisable(Boolean disable) {
            this.disable = disable;
        }
    }

    /**
     * Gets the value of nodeScope
     *
     * @return the value of nodeScope
     */
    public Integer getNodeScope() {
        return nodeScope;
    }

    /**
     * Sets the nodeScope
     * <p>You can use getNodeScope() to get the value of nodeScope</p>
     *
     * @param nodeScope nodeScope
     */
    public void setNodeScope(Integer nodeScope) {
        this.nodeScope = nodeScope;
    }

    /**
     * Gets the value of checkItemInfoList
     *
     * @return the value of checkItemInfoList
     */
    public List<CheckItemInfo> getCheckItemInfoList() {
        return checkItemInfoList;
    }

    /**
     * Sets the checkItemInfoList
     * <p>You can use getCheckItemInfoList() to get the value of checkItemInfoList</p>
     *
     * @param checkItemInfoList checkItemInfoList
     */
    public void setCheckItemInfoList(List<CheckItemInfo> checkItemInfoList) {
        this.checkItemInfoList = checkItemInfoList;
    }
}
