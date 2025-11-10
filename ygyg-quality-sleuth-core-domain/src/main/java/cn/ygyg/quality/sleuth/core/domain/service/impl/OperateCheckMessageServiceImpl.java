package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainOperateCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainOperateCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.entity.OperateCheckMessage;
import cn.ygyg.quality.sleuth.core.domain.mongo.entity.OperateCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.mongo.entity.OperateCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.mongo.repository.WashRepository;
import cn.ygyg.quality.sleuth.core.domain.repository.*;
import cn.ygyg.quality.sleuth.core.domain.service.api.OperateCheckMessageService;
import com.google.common.collect.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * operate_check_message
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/07/03 11:18
 */
@Service("operateCheckMessageService")
public class OperateCheckMessageServiceImpl extends BaseService<OperateCheckMessage, OperateCheckMessageMapper> implements OperateCheckMessageService {

    @Autowired
    private BrainOperateCheckItemTaskDetailMapper operateCheckItemTaskDetailMapper;

    @Autowired
    private BrainOperateCheckItemTaskMapper operateCheckItemTaskMapper;

    @Autowired
    private WashRepository washRepository;

    @Override
    @Transactional
    public void deleteTask(String uuid) {
        operateCheckItemTaskDetailMapper.deleteLogicTaskDetailByUuid(uuid);
        operateCheckItemTaskMapper.deleteLogicTaskByUuid(uuid);
        this.getMapper().deleteMessageByUuid(uuid);
    }

    @Override
    public void washMessage(Date startTime, Date endTime) {
        int page = 1;
        int fullSize = 0;
        do {
            List<cn.ygyg.quality.sleuth.core.domain.mongo.entity.OperateCheckMessage> operateCheckMessages = washRepository.queryMessage(startTime, endTime, page);
            page++;
            fullSize = operateCheckMessages.size();
            if (operateCheckMessages.isEmpty()) {
                return;
            }
            List<OperateCheckMessage> insert = BeanMapperUtils.copyProperties(operateCheckMessages, OperateCheckMessage.class);

            this.getMapper().insertListHasTime(insert);
        } while (fullSize == 500);
    }

    @Override
    public void washTask(Date startTime, Date endTime) {
        int page = 1;
        int fullSize = 0;
        do {
            List<OperateCheckItemTask> operateCheckItemTasks = washRepository.queryTask(startTime, endTime, page);
            page++;
            fullSize = operateCheckItemTasks.size();
            if (operateCheckItemTasks.isEmpty()) {
                return;
            }
            List<BrainOperateCheckItemTask> insert = Lists.newArrayList();
            for (OperateCheckItemTask data: operateCheckItemTasks) {
                BrainOperateCheckItemTask itemTask = BeanMapperUtils.copyProperties(data, BrainOperateCheckItemTask.class);
                insert.add(itemTask);
            }
            operateCheckItemTaskMapper.insertListHasTime(insert);
        } while (fullSize == 500);
    }

    @Override
    public void washTaskDetail(Date startTime, Date endTime) {
        int page = 1;
        int fullSize = 0;
        do {
            List<OperateCheckItemTaskDetail> operateCheckMessages = washRepository.queryTaskDetail(startTime, endTime, page);
            page++;
            fullSize = operateCheckMessages.size();
            if (operateCheckMessages.isEmpty()) {
                return;
            }
            List<BrainOperateCheckItemTaskDetail> insert = Lists.newArrayList();
            for (OperateCheckItemTaskDetail data: operateCheckMessages) {
                BrainOperateCheckItemTaskDetail brainOperateCheckItemTaskDetail = BeanMapperUtils.copyProperties(data, BrainOperateCheckItemTaskDetail.class);
                if(brainOperateCheckItemTaskDetail.getIotCheckTime() == null){
                    brainOperateCheckItemTaskDetail.setIotCheckTime(data.getCreateTime());
                }
                insert.add(brainOperateCheckItemTaskDetail);
            }
            operateCheckItemTaskDetailMapper.insertListHasTime(insert);
        } while (fullSize == 500);
    }


}