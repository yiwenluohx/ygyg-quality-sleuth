package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;


/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/29 11:25
 * @menu
 */
public class OperationItemVo extends ItemInfoVo{
    /**
     * 质检要项事件主键
     * Code generator automatic generation
     */
    private Long  operateItemTaskDetailId;
    /**
     * 质检要项事件主键
     * Code generator automatic generation
     */
    private Long operateItemTaskId;
    /**
     * 数据来源
     * Code generator automatic generation
     */
    private String detectSourceType;
    /**
     * 检测时间
     * Code generator automatic generation
     */
    private String checkTime;
    /**
     * 序号
     */
    private Integer orderNumber;

    public Integer getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(Integer orderNumber) {
        this.orderNumber = orderNumber;
    }

    public Long getOperateItemTaskDetailId() {
        return operateItemTaskDetailId;
    }

    public void setOperateItemTaskDetailId(Long operateItemTaskDetailId) {
        this.operateItemTaskDetailId = operateItemTaskDetailId;
    }

    public Long getOperateItemTaskId() {
        return operateItemTaskId;
    }

    public void setOperateItemTaskId(Long operateItemTaskId) {
        this.operateItemTaskId = operateItemTaskId;
    }

    public String getDetectSourceType() {
        return detectSourceType;
    }

    public void setDetectSourceType(String detectSourceType) {
        this.detectSourceType = detectSourceType;
    }

    public String getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(String checkTime) {
        this.checkTime = checkTime;
    }
}
