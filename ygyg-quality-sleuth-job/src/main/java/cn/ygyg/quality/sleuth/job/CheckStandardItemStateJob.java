package cn.ygyg.quality.sleuth.job;

import cn.ygyg.framework.core.util.DigestUtils;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.enums.config.StandardStateEnum;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandard;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import top.rdfa.timer.client.annotation.RdfaJob;
import top.rdfa.timer.client.handler.RdfaJobHandler;
import top.rdfa.timer.client.log.JobLogger;

import java.util.List;
import java.util.UUID;


/*@Component
@RdfaJob("CheckStandardItem-state-job")*/
public class CheckStandardItemStateJob extends RdfaJobHandler {
    private final static Logger logger = LoggerFactory.getLogger(CheckStandardItemStateJob.class);

    @Autowired
    private SleuthPlatformStandardService sleuthPlatformStandardService;

    protected boolean doExecute(String s) {
        logger.info("---checkStandardItem-state-job---开始执行");
        logger.info(JsonUtil.toJson("checkStandardItem-state-job-ss:" + JsonUtil.toJson(MDC.getMDCAdapter())));
        logger.info("checkStandardItem-state-job-aa:" + JsonUtil.toJson(MDC.getCopyOfContextMap()));
        MDC.put("apm_traceId", "4b8ae4cead8741119e0bd2040003f3ea.160.16782560729190137");

        logger.info(JsonUtil.toJson("checkStandardItem-state-job-bb:" +JsonUtil.toJson( MDC.getMDCAdapter())));
        logger.info(JsonUtil.toJson("checkStandardItem-state-job-dd:" + JsonUtil.toJson(MDC.getMDCAdapter())));
        logger.info("checkStandardItem-state-job-执行自己的任务初始化放入traceId{}", MDC.get("apm_traceId"));

        /*List<SleuthPlatformStandard> sleuthPlatformStandards = sleuthPlatformStandardService.findToValidData();

        for (SleuthPlatformStandard standard : sleuthPlatformStandards) {
            SleuthPlatformStandard upVersionPlatformStandard = sleuthPlatformStandardService.selectValidOne(standard.getPlatformStandardUniqueCode());
            if (upVersionPlatformStandard != null) {
                //修改上个版本
                upVersionPlatformStandard.setState(StandardStateEnum.NO_VALID.getCode());
                upVersionPlatformStandard.setLatestFlag(YesOrNo._0.getCode());
                sleuthPlatformStandardService.update(upVersionPlatformStandard);
            }

            standard.setState(StandardStateEnum.VALID.getCode());
            standard.setLatestFlag(YesOrNo._1.getCode());
            sleuthPlatformStandardService.update(standard);
        }*/
        JobLogger.log("---checkStandardItem-state-job-条数{}--开始结束", 1);
        return true;
    }
}
