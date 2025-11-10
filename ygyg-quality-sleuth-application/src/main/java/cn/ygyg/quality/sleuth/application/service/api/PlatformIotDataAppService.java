package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.BrainCheckMsgBo;
import cn.ygyg.quality.sleuth.application.model.bo.IotQualityDataDetailBo;
import cn.ygyg.quality.sleuth.application.model.cmd.IotQualityDataSourceCmd;
import cn.ygyg.quality.sleuth.application.model.bo.SleuthIotCountBo;
import cn.ygyg.quality.sleuth.application.model.cmd.IotMonitorSearchCmd;


import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/2/17 上午10:42
 * @menu
 */
public interface PlatformIotDataAppService {


    String originalData(IotQualityDataSourceCmd iotQualityDataSourceCmd);

    /**
     * 查询预处理数据
     * @param iotQualityDataSourceCmd
     * @return
     */
    List<IotQualityDataDetailBo> preprocessingDetail(IotQualityDataSourceCmd iotQualityDataSourceCmd);

    /**
     * 分页查询
     * @param monitorCmd
     * @return
     */
    PagedResultVo<BrainCheckMsgBo> pageSearch(IotMonitorSearchCmd monitorCmd);

    SleuthIotCountBo msgCount();
}
