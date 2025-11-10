package cn.ygyg.quality.sleuth.application.task.service;

import cn.ygyg.quality.sleuth.application.task.dto.msg.IotCheckDataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.ItemTaskInfo;
import cn.ygyg.quality.sleuth.application.task.dto.LogInfo;
import cn.ygyg.quality.sleuth.application.task.dto.msg.OperateCheckDataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.msg.ProductionBatchDataMsg;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckMessage;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface EventTaskService {

    /**
     * 创建任务
     *
     * @param iotCheckDataMsg 物联网检测消息
     */
    void createTask(IotCheckDataMsg iotCheckDataMsg);

    /**
     *
     * 重试任务
     *
     * @param brainCheckMessage 物联网检测消息
     * @author songdic
     * @version 1.0.0
     * @date
     */
    void repairTask(BrainCheckMessage brainCheckMessage);

    /**
     * 创建非报文任务
     *
     * @param productionBatchDataMsg 生产计划物联网检测消息
     * @author songdic
     * @version 1.0.0
     * @date
     */
    void createNotIotTask(ProductionBatchDataMsg productionBatchDataMsg);

    /**
     * 创建运营任务
     *
     * @param operateCheckDataMsg 运营物联网检测消息
     * @author songdic
     * @version 1.0.0
     * @date
     */
    void createOperateTask(OperateCheckDataMsg operateCheckDataMsg);

    /**
     * 创建任务操作测试
     *
     * @param operateCheckDataMsg 运营物联网检测消息
     * @param del               是否删除之前已检测过的数据
     * @author songdic
     * @version 1.0.0
     * @date
     */
    void createOperateTaskTest(OperateCheckDataMsg operateCheckDataMsg,boolean del);

    /**
     * 创建任务测试
     *
     * @param iotCheckDataMsg 物联网检查数据
     * @author songdic
     * @version 1.0.0
     * @date
     */
    void createTaskTest(IotCheckDataMsg iotCheckDataMsg);

    /**
     * 重试无效生产计划
     *
     * @param productionBatchId 生产批次标识
     * @author songdic
     * @version 1.0.0
     * @date
     */
    void repairInvalid(Long productionBatchId);

    /**
     * 构建日志信息
     *
     * @param tasks 任务
     * @return {@link LogInfo}
     * @author songdic
     * @version 1.0.0
     * @date
     */
    LogInfo buildLogInfo(List<ItemTaskInfo> tasks);
}
