package cn.ygyg.quality.sleuth.application.task.dto.msg;


import java.io.Serializable;

/**
 * 大数据推送质检数据消息
 *
 * @author sd
 * @version 1.0.0
 * @date: 2022/9/5 11:23
 * @menu 大数据推送质检数据消息
 */
public class IotCheckDataMsg implements DataMsg,Serializable{

    /**
     * 企业编码
     */
    private Long enterpriseId;
    /**
     * 企业名称
     */
    private String companyName;
    /**
     * 类目编码
     */
    private String categoryCode;
    /**
     * 检测key的值
     */
    private String checkKeyValue;
    /**
     * 检测key的类型：enn_code
     、schedule_batch_number
     、raw_material_batchno
     */
    private String checkKeyType;

    private String uuid;


    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

    public String getCheckKeyValue() {
        return checkKeyValue;
    }

    public void setCheckKeyValue(String checkKeyValue) {
        this.checkKeyValue = checkKeyValue;
    }

    public String getCheckKeyType() {
        return checkKeyType;
    }

    public void setCheckKeyType(String checkKeyType) {
        this.checkKeyType = checkKeyType;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }
}
