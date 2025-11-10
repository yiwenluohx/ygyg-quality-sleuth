package cn.ygyg.quality.sleuth.application.eventlocal.event;

import cn.ygyg.quality.sleuth.application.task.dto.msg.ProductionBatchDataMsg;
import org.springframework.context.ApplicationEvent;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/2/9 15:30
 * @menu
 */
public class PlanItemCheckEvent extends ApplicationEvent {

    // 批次与计划对比参数
    public ProductionBatchDataMsg msg;


    public PlanItemCheckEvent(Object source,ProductionBatchDataMsg msg) {
        super(source);
        this.msg = msg;
    }

    public ProductionBatchDataMsg getMsg() {
        return msg;
    }

    public void setMsg(ProductionBatchDataMsg msg) {
        this.msg = msg;
    }
}
