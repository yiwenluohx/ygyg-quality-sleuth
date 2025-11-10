package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.quality.sleuth.application.model.bo.IotDataModelBo;
import cn.ygyg.quality.sleuth.application.model.bo.IotNodeInfoBo;
import cn.ygyg.quality.sleuth.application.model.cmd.DataModelCmd;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ItemRelDataBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProjectBatchBo;

import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/12/15 16:39
 * @menu
 */
public interface SupplierMonitorAppService {

    /**
     * 查询设备信息
     *
     * @param projectId
     * @return
     */
    List<IotNodeInfoBo> queryIotInfo(Long projectId);

    /**
     * 查询数据模型
     *
     * @param param
     * @return
     */
    List<IotDataModelBo> queryDataModel(DataModelCmd param);

    /**
     * 获取实例配置的生产计划
     *
     * @param projectId
     * @return
     */
    List<ProjectBatchBo> queryProjectBatch(Long projectId);


    /**
     * 实时数据
     *
     * @param projectId
     * @return
     */
    ItemRelDataBo relData(Long projectId, List<Long> productionBatchIds,Long eId);
}
