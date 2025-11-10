package cn.ygyg.quality.sleuth.job;

import cn.ygyg.quality.sleuth.application.task.service.EventTaskService;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckMessage;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckMessageService;
import org.apache.commons.collections4.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import top.rdfa.timer.client.annotation.RdfaJob;
import top.rdfa.timer.client.handler.RdfaJobHandler;

import javax.annotation.Resource;
import java.util.List;


/**
 * 大数据推送计算数据补偿执行计算
 * - cron = 0 0 0/4 * * ? *
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2023/1/9 18:23
 * @menu 大数据推送计算数据补偿执行计算
 */
@Component
@RdfaJob("brainCheckMessageOffsets-task-job")
public class BrainCheckMessageOffsetsJob extends RdfaJobHandler {

    /**
     * 日志
     */
    private final static Logger log = LoggerFactory.getLogger(BrainCheckMessageOffsetsJob.class);

    @Resource
    private BrainCheckMessageService checkMessageService;

    @Resource
    private EventTaskService eventTaskService;


    private static final Integer LIMIT_SIZE = 100;

    @Override
    public boolean doExecute(String s) {
        log.info("大数据推送消息，无法计算结果，调度补偿，开始执行");
        // 是否继续执行
        boolean isGoing = true;
        int total = 0;
        // 循环处理，每次从数据库取LIMIT_SIZE条数据，直到查询数据小于LIMIT_SIZE，则结束执行。
        while (isGoing) {
            // 获取要补偿的数据
            List<BrainCheckMessage> offsetsList = this.checkMessageService.findOffsetsList(LIMIT_SIZE);
            if (CollectionUtils.isEmpty(offsetsList) || offsetsList.size() < LIMIT_SIZE) {
                if (CollectionUtils.isEmpty(offsetsList) && total == 0) {
                    log.info("大数据推送消息，无法计算结果，调度补偿，未查询到补偿数据");
                    return true;
                }
                isGoing = false;
            }
            total += offsetsList.size();
            //循环调用宋迪方法进行处理补偿
            offsetsList.forEach(msg -> {
                eventTaskService.repairTask(msg);
            });
        }
        log.info("大数据推送消息，无法计算结果，调度补偿，执行结束，本次执行：{}条", total);
        return true;
    }


}
