package cn.ygyg.quality.sleuth.application.model.cmd;

import java.io.Serializable;
import java.util.List;

/**
 * 质检项统计入参
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/18 18:57
 */
public class CheckItemCountCmd implements Serializable {
    /**
     * 开始时间
     */
    private String startDate;
    /**
     * 结束时间
     */
    private String endDate;

    /**
     * 类目
     */
    private List<String> categoryUniqueCodes;

    /**
     * 品类
     */
    private Integer classType;

    public Integer getClassType() {
        return classType;
    }

    public void setClassType(Integer classType) {
        this.classType = classType;
    }

    public List<String> getCategoryUniqueCodes() {
        return categoryUniqueCodes;
    }

    public void setCategoryUniqueCodes(List<String> categoryUniqueCodes) {
        this.categoryUniqueCodes = categoryUniqueCodes;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

}
