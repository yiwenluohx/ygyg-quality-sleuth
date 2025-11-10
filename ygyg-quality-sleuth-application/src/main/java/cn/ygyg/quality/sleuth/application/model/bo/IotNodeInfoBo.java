package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/12/4 10:45
 * @menu
 */
public class IotNodeInfoBo implements Serializable {

    /**
     * 实例主键
     */
    private Long projectId;
    /**
     * 唯一类目编码
     */
    private String categoryUniqueCode;
    /**
     * 节点id
     */
    private Long iotNodeId;
    /**
     * 场景id
     */
    private Long planNodeId;
    /**
     * 场景
     */
    private String iotNodeName;
    /**
     * 排序编号
     */
    private Integer sortNo;
    /**
     * 物联信息
     */
    private List<IotInfo> iotInfoList;

    /**
     * Gets the value of iotNodeId
     *
     * @return the value of iotNodeId
     */
    public Long getIotNodeId() {
        return iotNodeId;
    }

    /**
     * Sets the iotNodeId
     * <p>You can use getIotNodeId() to get the value of iotNodeId</p>
     *
     * @param iotNodeId iotNodeId
     */
    public void setIotNodeId(Long iotNodeId) {
        this.iotNodeId = iotNodeId;
    }

    /**
     * Gets the value of planNodeId
     *
     * @return the value of planNodeId
     */
    public Long getPlanNodeId() {
        return planNodeId;
    }

    /**
     * Sets the planNodeId
     * <p>You can use getPlanNodeId() to get the value of planNodeId</p>
     *
     * @param planNodeId planNodeId
     */
    public void setPlanNodeId(Long planNodeId) {
        this.planNodeId = planNodeId;
    }

    /**
     * Gets the value of iotNodeName
     *
     * @return the value of iotNodeName
     */
    public String getIotNodeName() {
        return iotNodeName;
    }

    /**
     * Sets the iotNodeName
     * <p>You can use getIotNodeName() to get the value of iotNodeName</p>
     *
     * @param iotNodeName iotNodeName
     */
    public void setIotNodeName(String iotNodeName) {
        this.iotNodeName = iotNodeName;
    }

    /**
     * Gets the value of sortNo
     *
     * @return the value of sortNo
     */
    public Integer getSortNo() {
        return sortNo;
    }

    /**
     * Sets the sortNo
     * <p>You can use getSortNo() to get the value of sortNo</p>
     *
     * @param sortNo sortNo
     */
    public void setSortNo(Integer sortNo) {
        this.sortNo = sortNo;
    }

    /**
     * Gets the value of projectId
     *
     * @return the value of projectId
     */
    public Long getProjectId() {
        return projectId;
    }

    /**
     * Sets the projectId
     * <p>You can use getProjectId() to get the value of projectId</p>
     *
     * @param projectId projectId
     */
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    /**
     * Gets the value of categoryUniqueCode
     *
     * @return the value of categoryUniqueCode
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the categoryUniqueCode
     * <p>You can use getCategoryUniqueCode() to get the value of categoryUniqueCode</p>
     *
     * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * Gets the value of iotInfoList
     *
     * @return the value of iotInfoList
     */
    public List<IotInfo> getIotInfoList() {
        return iotInfoList;
    }

    /**
     * Sets the iotInfoList
     * <p>You can use getIotInfoList() to get the value of iotInfoList</p>
     *
     * @param iotInfoList iotInfoList
     */
    public void setIotInfoList(List<IotInfo> iotInfoList) {
        this.iotInfoList = iotInfoList;
    }

    public static class IotInfo {

        private String conditionCode;
        /**
         * 业务主键ID,level1是设备ID,level2实测值Code
         */
        private String bizCode;
        /**
         * 设备名称
         */
        private String equipmentName;
        /**
         * IP地址
         */
        private String ipAddress;
        /**
         * mac地址
         */
        private String macCode;
        /**
         * 图片地址
         */
        private String imageUrl;
        /**
         * 排序编号
         */
        private Integer sortNo;

        /**
         * Gets the value of imageUrl
         *
         * @return the value of imageUrl
         */
        public String getImageUrl() {
            return imageUrl;
        }

        /**
         * Sets the imageUrl
         * <p>You can use getImageUrl() to get the value of imageUrl</p>
         *
         * @param imageUrl imageUrl
         */
        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }

        /**
         * Gets the value of bizCode
         *
         * @return the value of bizCode
         */
        public String getBizCode() {
            return bizCode;
        }

        /**
         * Sets the bizCode
         * <p>You can use getBizCode() to get the value of bizCode</p>
         *
         * @param bizCode bizCode
         */
        public void setBizCode(String bizCode) {
            this.bizCode = bizCode;
        }

        /**
         * Gets the value of equipmentName
         *
         * @return the value of equipmentName
         */
        public String getEquipmentName() {
            return equipmentName;
        }

        /**
         * Sets the equipmentName
         * <p>You can use getEquipmentName() to get the value of equipmentName</p>
         *
         * @param equipmentName equipmentName
         */
        public void setEquipmentName(String equipmentName) {
            this.equipmentName = equipmentName;
        }

        /**
         * Gets the value of ipAddress
         *
         * @return the value of ipAddress
         */
        public String getIpAddress() {
            return ipAddress;
        }

        /**
         * Sets the ipAddress
         * <p>You can use getIpAddress() to get the value of ipAddress</p>
         *
         * @param ipAddress ipAddress
         */
        public void setIpAddress(String ipAddress) {
            this.ipAddress = ipAddress;
        }

        /**
         * Gets the value of macCode
         *
         * @return the value of macCode
         */
        public String getMacCode() {
            return macCode;
        }

        /**
         * Sets the macCode
         * <p>You can use getMacCode() to get the value of macCode</p>
         *
         * @param macCode macCode
         */
        public void setMacCode(String macCode) {
            this.macCode = macCode;
        }

        /**
         * Gets the value of sortNo
         *
         * @return the value of sortNo
         */
        public Integer getSortNo() {
            return sortNo;
        }

        /**
         * Sets the sortNo
         * <p>You can use getSortNo() to get the value of sortNo</p>
         *
         * @param sortNo sortNo
         */
        public void setSortNo(Integer sortNo) {
            this.sortNo = sortNo;
        }

        public String getConditionCode() {
            return conditionCode;
        }

        public void setConditionCode(String conditionCode) {
            this.conditionCode = conditionCode;
        }
    }

}
