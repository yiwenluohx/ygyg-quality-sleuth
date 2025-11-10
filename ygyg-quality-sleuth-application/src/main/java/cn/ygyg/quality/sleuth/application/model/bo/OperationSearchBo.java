package cn.ygyg.quality.sleuth.application.model.bo;

import org.springframework.data.mongodb.core.mapping.Field;

import java.util.Date;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/28 10:01
 * @menu
 */
public class OperationSearchBo {

    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    private String categoryUniqueCode;
    /**
     * 类目名称
     * Code generator automatic generation
     */
    private String categoryName;
    /**
     * 企业id
     * Code generator automatic generation
     */
    private Long enterpriseId;
    /**
     * 企业名称
     * Code generator automatic generation
     */
    private String enterpriseName;
    /**
     * 传感器等编码
     * Code generator automatic generation
     */
    private String snCode;
    /**
     * 新奥追溯码
     * Code generator automatic generation
     */
    private String ennCode;
    /**
     * 批次号
     * Code generator automatic generation
     */
    private String batchNo;
    /**
     * 物联检测时间
     * Code generator automatic generation
     */
    private String lastCheckTime;
    /**
     * 检测样本不合格数
     */
    private Integer disqualificationCount;
    /**
     * 检测样本失效数
     */
    private Integer loseEfficacyCount;
    /**
     * 总数
     */
    private Integer allCount;
    /**
     * 同样品第几次数
     * Code generator automatic generation
     */
    private Integer recheckCount;
    /**
     * 物联检测时间
     * Code generator automatic generation
     */
    private Date iotCheckTime;
    /**
     * 不达标数
     */
    private Integer nonstandardCount;

    public Integer getNonstandardCount() {
        return nonstandardCount;
    }

    public void setNonstandardCount(Integer nonstandardCount) {
        this.nonstandardCount = nonstandardCount;
    }

    public Date getIotCheckTime() {
        return iotCheckTime;
    }

    public void setIotCheckTime(Date iotCheckTime) {
        this.iotCheckTime = iotCheckTime;
    }

    public Integer getRecheckCount() {
        return recheckCount;
    }

    public void setRecheckCount(Integer recheckCount) {
        this.recheckCount = recheckCount;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    public String getSnCode() {
        return snCode;
    }

    public void setSnCode(String snCode) {
        this.snCode = snCode;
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

    public String getLastCheckTime() {
        return lastCheckTime;
    }

    public void setLastCheckTime(String lastCheckTime) {
        this.lastCheckTime = lastCheckTime;
    }

    public Integer getDisqualificationCount() {
        return disqualificationCount;
    }

    public void setDisqualificationCount(Integer disqualificationCount) {
        this.disqualificationCount = disqualificationCount;
    }

    public Integer getLoseEfficacyCount() {
        return loseEfficacyCount;
    }

    public void setLoseEfficacyCount(Integer loseEfficacyCount) {
        this.loseEfficacyCount = loseEfficacyCount;
    }

    public Integer getAllCount() {
        return allCount;
    }

    public void setAllCount(Integer allCount) {
        this.allCount = allCount;
    }
}
