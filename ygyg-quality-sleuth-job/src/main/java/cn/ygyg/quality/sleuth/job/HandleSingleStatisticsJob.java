package cn.ygyg.quality.sleuth.job;

import cn.quality.framework.redis.utils.CacheUtils;
import cn.ygyg.quality.sleuth.application.model.CheckStatisticsDto;
import cn.ygyg.quality.sleuth.application.service.api.CheckStatisticsAppService;
import cn.ygyg.quality.sleuth.common.enums.RedisKeyEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckItemTaskService;
import com.google.common.collect.Lists;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import top.rdfa.timer.client.annotation.RdfaJob;
import top.rdfa.timer.client.handler.RdfaJobHandler;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 异常处理完处理单品统计数据
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/6/7 10:50
 */
@RdfaJob("handleSingleStatisticsJob")
@Component
public class HandleSingleStatisticsJob extends RdfaJobHandler {


    private static final Logger logger = LoggerFactory.getLogger(HandleSingleStatisticsJob.class);


    @Autowired
    private BrainCheckItemTaskService brainCheckItemTaskService;


    @Autowired
    private CheckStatisticsAppService checkStatisticsAppService;


    @Autowired
    RedisTemplate redisTemplate;

    @Override
    protected boolean doExecute(String s) {

        String singleKey = RedisKeyEnum.PROCESSED_TASK_IDS.getFuncPrefixKey();
        Long size = CacheUtils.lGetListSize(singleKey);
        while(size-- > 0L){
         Long taskId = (Long)redisTemplate.opsForList().leftPop(singleKey);
         //处理
         handle(taskId);
        }
        return true;
    }


    /**
     * 处理单个质控项统计
     * @param taskId
     */
    public void handle(Long taskId) {
        try {
            logger.info("HandleSingleStatisticsJob taskId:{}", taskId);
            BrainCheckItemTask anyTask = brainCheckItemTaskService.selectById(taskId);
            CheckStatisticsDto dto = new CheckStatisticsDto();
            dto.setTaskList(Lists.newArrayList(anyTask));
            dto.setBatchNo(anyTask.getBatchNo());
            dto.setEnterpriseId(anyTask.getEnterpriseId());
            dto.setCategoryUniqueCode(anyTask.getCategoryUniqueCode());
            dto.setProjectId(anyTask.getProjectId());
            checkStatisticsAppService.handleCheckStatistics(dto);
        }catch (Exception e){
            logger.error("handleSingleStatisticsJob handle single task error taskId:{}",taskId,e);
        }
    }
}
