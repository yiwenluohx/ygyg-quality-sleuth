package cn.ygyg.quality.sleuth.application.eventlocal.listener;

import cn.ygyg.quality.sleuth.application.eventlocal.event.PlanItemCheckEvent;
import cn.ygyg.quality.sleuth.application.task.service.EventTaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * 监听器
 *
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/2/9 15:37
 * @menu 监听器
 */
@Component
public class PlanItemCheckListener {
    private static final Logger log = LoggerFactory.getLogger(PlanItemCheckListener.class);

    @Autowired
    private EventTaskService eventTaskService;

    @Async
    @EventListener
    public void PlanItemCheckLister(PlanItemCheckEvent event){

        /**
         *   不在 有计划相关的 业务
         */
            /* eventTaskService.createNotIotTask(event.getMsg());


        //补偿无效 实测对比计划
        eventTaskService.repairInvalid(event.msg.getProductionBatchId());*/


    }


}


