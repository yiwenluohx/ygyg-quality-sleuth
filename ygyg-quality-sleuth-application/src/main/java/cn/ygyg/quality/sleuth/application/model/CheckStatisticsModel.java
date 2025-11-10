package cn.ygyg.quality.sleuth.application.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/12/11 11:15
 * @menu 质控统计
 */
public class CheckStatisticsModel implements Serializable {
    /**
     * 品类
     */
    private List<String> categoryList;
    /**
     * 物联设备
     */
    private List<String> iotList;
    /**
     * 质控批次
     */
    private Integer checkBatchCount;
    /**
     * 批次总量
     */
    private Integer batchCount;
    /**
     * 正在运行实例
     */
    private List<String> runProjectsList = new ArrayList<>();
    /**
     * 总量实例
     */
    private List<String> projectsList;

    /**
     * Gets the value of categoryList
     *
     * @return the value of categoryList
     */
    public List<String> getCategoryList() {
        return categoryList;
    }

    /**
     * Sets the categoryList
     * <p>You can use getCategoryList() to get the value of categoryList</p>
     *
     * @param categoryList categoryList
     */
    public void setCategoryList(List<String> categoryList) {
        this.categoryList = categoryList;
    }

    /**
     * Gets the value of iotList
     *
     * @return the value of iotList
     */
    public List<String> getIotList() {
        return iotList;
    }

    /**
     * Sets the iotList
     * <p>You can use getIotList() to get the value of iotList</p>
     *
     * @param iotList iotList
     */
    public void setIotList(List<String> iotList) {
        this.iotList = iotList;
    }

    /**
     * Gets the value of checkBatchCount
     *
     * @return the value of checkBatchCount
     */
    public Integer getCheckBatchCount() {
        return checkBatchCount;
    }

    /**
     * Sets the checkBatchCount
     * <p>You can use getCheckBatchCount() to get the value of checkBatchCount</p>
     *
     * @param checkBatchCount checkBatchCount
     */
    public void setCheckBatchCount(Integer checkBatchCount) {
        this.checkBatchCount = checkBatchCount;
    }

    /**
     * Gets the value of batchCount
     *
     * @return the value of batchCount
     */
    public Integer getBatchCount() {
        return batchCount;
    }

    /**
     * Sets the batchCount
     * <p>You can use getBatchCount() to get the value of batchCount</p>
     *
     * @param batchCount batchCount
     */
    public void setBatchCount(Integer batchCount) {
        this.batchCount = batchCount;
    }

    /**
     * Gets the value of runProjectsList
     *
     * @return the value of runProjectsList
     */
    public List<String> getRunProjectsList() {
        return runProjectsList;
    }

    /**
     * Sets the runProjectsList
     * <p>You can use getRunProjectsList() to get the value of runProjectsList</p>
     *
     * @param runProjectsList runProjectsList
     */
    public void setRunProjectsList(List<String> runProjectsList) {
        this.runProjectsList = runProjectsList;
    }

    /**
     * Gets the value of projectsList
     *
     * @return the value of projectsList
     */
    public List<String> getProjectsList() {
        return projectsList;
    }

    /**
     * Sets the projectsList
     * <p>You can use getProjectsList() to get the value of projectsList</p>
     *
     * @param projectsList projectsList
     */
    public void setProjectsList(List<String> projectsList) {
        this.projectsList = projectsList;
    }
}
