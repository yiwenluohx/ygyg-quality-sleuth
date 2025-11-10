package cn.ygyg.quality.sleuth.core.domain.model.bo;

import javax.persistence.Column;
import java.io.Serializable;
import java.util.List;

/**
 * 实例配置的生产计划bo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/12/16 下午2:27
 * @menu 实例配置的生产计划bo
 */
public class ItemRelDataBo implements Serializable {


    /**
     * 质检要项事件主键
     * Code generator automatic generation
     */
    private Long itemTaskId;


    /**
     * 实例项ID
     * Code generator automatic generation
     */
    private Long projectNodeSettingId;

    /**
     * 0影响范围  1批次 0单品
     * Code generator automatic generation
     */
    private Integer scopeType;

    /**
     * 项名称
     */
    private String itemName;

    /**
     * 单品
     */
    private String ennCode;

    /**
     * 批次
     */
    private String batchNo;

    /**
     * 结果
     */
    private Integer resultCode;

    /**
     * iot命中条件
     */
    private List<String> iotIpCondition;

    /**
     * iot命中条件
     */
    private List<String> iotMacCondition;
    /**
     * 模块命中条件
     */
    private List<String> modelCondition;

    /**
     * 项命中条件
     */
    private String itemCondition;

    /**
     * Detail
     */
    private List<Detail> details;


    public Long getItemTaskId() {
        return itemTaskId;
    }

    public void setItemTaskId(Long itemTaskId) {
        this.itemTaskId = itemTaskId;
    }

    public Long getProjectNodeSettingId() {
        return projectNodeSettingId;
    }

    public void setProjectNodeSettingId(Long projectNodeSettingId) {
        this.projectNodeSettingId = projectNodeSettingId;
    }

    public Integer getScopeType() {
        return scopeType;
    }

    public void setScopeType(Integer scopeType) {
        this.scopeType = scopeType;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }

    public List<String> getIotIpCondition() {
        return iotIpCondition;
    }

    public void setIotIpCondition(List<String> iotIpCondition) {
        this.iotIpCondition = iotIpCondition;
    }

    public List<String> getIotMacCondition() {
        return iotMacCondition;
    }

    public void setIotMacCondition(List<String> iotMacCondition) {
        this.iotMacCondition = iotMacCondition;
    }

    public List<String> getModelCondition() {
        return modelCondition;
    }

    public void setModelCondition(List<String> modelCondition) {
        this.modelCondition = modelCondition;
    }

    public String getItemCondition() {
        return itemCondition;
    }

    public void setItemCondition(String itemCondition) {
        this.itemCondition = itemCondition;
    }

    public List<Detail> getDetails() {
        return details;
    }

    public void setDetails(List<Detail> details) {
        this.details = details;
    }

    public static class Detail{
        private String name;
        private String scValueCode;
        private String value;
        private Integer resultCode;
        private String mac;
        private String ip;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public Integer getResultCode() {
            return resultCode;
        }

        public void setResultCode(Integer resultCode) {
            this.resultCode = resultCode;
        }

        public String getScValueCode() {
            return scValueCode;
        }

        public void setScValueCode(String scValueCode) {
            this.scValueCode = scValueCode;
        }

        public String getMac() {
            return mac;
        }

        public void setMac(String mac) {
            this.mac = mac;
        }

        public String getIp() {
            return ip;
        }

        public void setIp(String ip) {
            this.ip = ip;
        }
    }
}
