package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/22 16:45
 * @menu
 */
public class ClassifyQueryVo implements Serializable {
    private String name;
    private Integer code;
    private List<String> categoryUniqueCodes;
    /**
     * 统计时间
     * @return
     */
    private String statisticsTime;

    public List<String> getCategoryUniqueCodes() {
        return categoryUniqueCodes;
    }

    public void setCategoryUniqueCodes(List<String> categoryUniqueCodes) {
        this.categoryUniqueCodes = categoryUniqueCodes;
    }

    public String getStatisticsTime() {
        return statisticsTime;
    }

    public void setStatisticsTime(String statisticsTime) {
        this.statisticsTime = statisticsTime;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
