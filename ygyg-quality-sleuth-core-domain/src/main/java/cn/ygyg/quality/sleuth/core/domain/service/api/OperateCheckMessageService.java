package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.OperateCheckMessage;

import java.util.Date;

/**
 * operate_check_message
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/07/03 11:18
 */
public interface OperateCheckMessageService extends IBaseService<OperateCheckMessage> {


        void deleteTask(String uuid);

        void washMessage(Date startTime, Date endTime);

        void washTask(Date startTime, Date endTime);
        void washTaskDetail(Date startTime, Date endTime);
}