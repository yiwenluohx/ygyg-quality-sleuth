package cn.ygyg.quality.sleuth.application.model.cmd;

import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/16 17:34
 * @menu
 */
public class SampleStatisticsCmd {
    private List<Long>enterpriseIds;
    /**
     * 类目编码
     */
    private List<String> categoryUniqueCode;
    /**
     * 开始时间
     */
    private String beginTime;
    /**
     * 结束时间
     */
    private String endTime;
    /**
     * 项List
     */
    List<String> itemNameByGroup;

    public List<String> getItemNameByGroup() {
        return itemNameByGroup;
    }

    public void setItemNameByGroup(List<String> itemNameByGroup) {
        this.itemNameByGroup = itemNameByGroup;
    }

    public List<Long> getEnterpriseIds() {
        return enterpriseIds;
    }

    public void setEnterpriseIds(List<Long> enterpriseIds) {
        this.enterpriseIds = enterpriseIds;
    }

    public List<String> getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(List<String> categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getBeginTime() {
        return beginTime;
    }

    public void setBeginTime(String beginTime) {
        this.beginTime = beginTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }
}
