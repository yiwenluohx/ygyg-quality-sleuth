package cn.ygyg.quality.sleuth.interfaces.model.vo;

import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.HalfCheckItemTaskDetailVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.ItemInfoVo;

import javax.persistence.Column;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/15 14:30
 * @menu
 */
public class RawBatchDetailQueryVo {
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
    private List<HalfCheckItemTaskDetailVo>itemInfoVos;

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

    public List<HalfCheckItemTaskDetailVo> getItemInfoVos() {
        return itemInfoVos;
    }

    public void setItemInfoVos(List<HalfCheckItemTaskDetailVo> itemInfoVos) {
        this.itemInfoVos = itemInfoVos;
    }
}
