package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 质检项详情统计结果
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/6/8 17:53
 */
public class CheckItemDetailStatisticsBo implements Serializable {

    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 质检项
     */
    private String itemName;
    /**
     * 单位
     */
    private String dataUnit;
    /**
     * 单位名称
     */
    private String dataUnitName;
    /**
     * 最小标准值
     */
    private String minStandardValue;
    /**
     * 最大标准值
     */
    private String maxStandardValue;
    /**
     * 测量次数
     */
    private Integer computeNum;
    /**
     * 测量结果集
     */
    private List<BigDecimal> checkResultList;
    /**
     * 检测时间
     */
    private String checkTime;


    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getDataUnit() {
        return dataUnit;
    }

    public void setDataUnit(String dataUnit) {
        this.dataUnit = dataUnit;
    }

    public String getDataUnitName() {
        return dataUnitName;
    }

    public void setDataUnitName(String dataUnitName) {
        this.dataUnitName = dataUnitName;
    }

    public String getMinStandardValue() {
        return minStandardValue;
    }

    public void setMinStandardValue(String minStandardValue) {
        this.minStandardValue = minStandardValue;
    }

    public String getMaxStandardValue() {
        return maxStandardValue;
    }

    public void setMaxStandardValue(String maxStandardValue) {
        this.maxStandardValue = maxStandardValue;
    }

    public Integer getComputeNum() {
        return computeNum;
    }

    public void setComputeNum(Integer computeNum) {
        this.computeNum = computeNum;
    }

    public List<BigDecimal> getCheckResultList() {
        return checkResultList;
    }

    public void setCheckResultList(List<BigDecimal> checkResultList) {
        this.checkResultList = checkResultList;
    }

    public String getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(String checkTime) {
        this.checkTime = checkTime;
    }
}
