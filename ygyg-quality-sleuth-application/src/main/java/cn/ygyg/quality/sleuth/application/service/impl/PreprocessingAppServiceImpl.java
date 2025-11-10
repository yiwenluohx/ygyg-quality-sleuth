package cn.ygyg.quality.sleuth.application.service.impl;

import cn.ygyg.quality.sleuth.application.handler.IotDataProcessHandler;
import cn.ygyg.quality.sleuth.application.model.bo.IotQualityMessageStatisticalBo;
import cn.ygyg.quality.sleuth.application.service.api.PreprocessingAppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/7/20 15:56
 * @menu
 */
@Service
public class PreprocessingAppServiceImpl implements PreprocessingAppService {
    @Autowired
    private IotDataProcessHandler iotDataProcessHandler;


    @Override
    public IotQualityMessageStatisticalBo statisticsQuery() {
        return iotDataProcessHandler.queryIotPreprocessingStatistics();
    }
}
