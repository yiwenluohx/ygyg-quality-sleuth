package cn.ygyg.quality.sleuth.application.model.bo;

import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectNodeSetting;

import java.io.Serializable;

/**
 * 检测样品总数 不合格数
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/12/11 21:39
 * @menu 检测样品总数 不合格数
 */
public class NodeSettingCountBo extends SleuthCheckProjectNodeSetting implements Serializable {
    /**
     * 检测样品数
     */
    private Integer checkCount;
    /**
     * 不合格数
     */
    private Integer unqualifiedCount;
    /**
     * 日期
     */
    private String lastDate;

    public Integer getCheckCount() {
        return checkCount;
    }

    public void setCheckCount(Integer checkCount) {
        this.checkCount = checkCount;
    }

    public Integer getUnqualifiedCount() {
        return unqualifiedCount;
    }

    public void setUnqualifiedCount(Integer unqualifiedCount) {
        this.unqualifiedCount = unqualifiedCount;
    }

    public String getLastDate() {
        return lastDate;
    }

    public void setLastDate(String lastDate) {
        this.lastDate = lastDate;
    }
}
