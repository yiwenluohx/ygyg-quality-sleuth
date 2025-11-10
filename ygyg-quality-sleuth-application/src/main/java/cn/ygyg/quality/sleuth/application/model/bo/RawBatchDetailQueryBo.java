package cn.ygyg.quality.sleuth.application.model.bo;

import cn.ygyg.quality.sleuth.application.model.HalfCheckItemTaskDetailBo;

import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/15 14:30
 * @menu
 */
public class RawBatchDetailQueryBo {
    /**
     * 同样品第几次数
     * Code generator automatic generation
     */
    private Integer recheckCount;
    /**
     * 最后检测时间
     * Code generator automatic generation
     */
    private String lastCheckTime;
    /**
     * 质检要项事件主键
     * Code generator automatic generation
     */
    private Long halfItemTaskId;
    /**
     * 1合格 2异常 0未检测
     * Code generator automatic generation
     */
    private Integer resultCode;
    private String resultCodeName;
    private List<HalfCheckItemTaskDetailBo>itemInfoVos;

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }

    public String getResultCodeName() {
        return resultCodeName;
    }

    public void setResultCodeName(String resultCodeName) {
        this.resultCodeName = resultCodeName;
    }

    public Integer getRecheckCount() {
        return recheckCount;
    }

    public void setRecheckCount(Integer recheckCount) {
        this.recheckCount = recheckCount;
    }

    public String getLastCheckTime() {
        return lastCheckTime;
    }

    public void setLastCheckTime(String lastCheckTime) {
        this.lastCheckTime = lastCheckTime;
    }

    public Long getHalfItemTaskId() {
        return halfItemTaskId;
    }

    public void setHalfItemTaskId(Long halfItemTaskId) {
        this.halfItemTaskId = halfItemTaskId;
    }

    public List<HalfCheckItemTaskDetailBo> getItemInfoVos() {
        return itemInfoVos;
    }

    public void setItemInfoVos(List<HalfCheckItemTaskDetailBo> itemInfoVos) {
        this.itemInfoVos = itemInfoVos;
    }
}
