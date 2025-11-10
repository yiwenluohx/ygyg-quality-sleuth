package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.quality.framework.core.pager.PagerModel;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/16 14:32
 * @menu 供应商质量监督入参
 */
public class SupplierQualitySearchCmd extends PagerModel implements Serializable {
    /**
     * 品类 0工业报警器 1家用报警器 2pe管
     */
    @NotNull(message = "品类不能为空")
    private Integer classType;
    /**
     * 开始时间
     */
    private String beginTime;
    /**
     * 结束时间
     */
    private String endTime;
    private List<Long> enterpriseIds;
    private Integer disposeStatus;
    private List<String> itemNameGroup;

    public List<String> getItemNameGroup() {
        return itemNameGroup;
    }

    public void setItemNameGroup(List<String> itemNameGroup) {
        this.itemNameGroup = itemNameGroup;
    }

    public Integer getDisposeStatus() {
        return disposeStatus;
    }

    public void setDisposeStatus(Integer disposeStatus) {
        this.disposeStatus = disposeStatus;
    }

    public List<Long> getEnterpriseIds() {
        return enterpriseIds;
    }

    public void setEnterpriseIds(List<Long> enterpriseIds) {
        this.enterpriseIds = enterpriseIds;
    }

    public Integer getClassType() {
        return classType;
    }

    public void setClassType(Integer classType) {
        this.classType = classType;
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
