package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckItemErrorBaseCmd;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * 质控检测按天统计
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/18 19:34
 */
public class DayItemStatisticsParam implements Serializable {
    /**
     * 质控项
     */

    private String itemName;
    /**
     * 场景
     */
    private Integer sceneType;

    /**
     * 开始时间
     */
    @NotNull(message = "开始时间必填")
    private String startDate;
    /**
     * 结束时间
     */
    @NotNull(message = "结束时间必填")
    private String endDate;
    /**
     * 类目唯一编码集合
     */
    @NotNull(message = "类目必填")
    private List<String> categoryUniqueCodes;
    /**
     * 企业id
     */
    @NotNull(message = "企业id必填")
    private Long enterpriseId;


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

    public List<String> getCategoryUniqueCodes() {
        return categoryUniqueCodes;
    }

    public void setCategoryUniqueCodes(List<String> categoryUniqueCodes) {
        this.categoryUniqueCodes = categoryUniqueCodes;
    }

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


    public Integer getSceneType() {
        return sceneType;
    }


    public void setSceneType(Integer sceneType) {
        this.sceneType = sceneType;
    }
}
