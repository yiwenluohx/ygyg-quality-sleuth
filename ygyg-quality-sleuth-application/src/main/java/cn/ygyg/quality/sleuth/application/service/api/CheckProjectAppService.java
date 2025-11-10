package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckProjectSearchCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.ProjectPlanSearchCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.ProjectIotSaveCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.ProjectPublishCmd;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseEquipmentBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlanNodeItemBo;

import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/3 18:14
 * @menu
 */
public interface CheckProjectAppService {
    /**
     * 供应商实例列表查询
     *
     * @param checkProjectSearchCmd
     * @return
     */
    PagedResultVo<CheckProjectSearchBo> checkProjectSearch(CheckProjectSearchCmd checkProjectSearchCmd);

    /**
     * 根据设备主键查询设备详情
     *
     * @param enterpriseEquipmentId
     * @return
     */
    EnterpriseEquipmentInfoBo queryEquipmentDetails(Long enterpriseEquipmentId);

    /**
     * 物联网节点保存
     *
     * @param cmd cmd
     * @return long 返回实例ID
     */
    long iotNodeSave(ProjectIotSaveCmd cmd);

    /**
     * 实例发布
     *
     * @param cmd cmd
     * @return long
     */
    long publish(ProjectPublishCmd cmd);

    long publishTest(Long projectId);


    /**
     * 根据企业id查询该企业设备信息
     *
     * @param eid
     * @return
     */
    List<EnterpriseEquipmentBo> selectEquipmentsByEid(Long eid);

    /**
     * 创建实例中方案列表
     *
     * @param projectPlanSearchCmd
     * @return
     */
    PagedResultVo<ProjectPlanSearchBo> projectPlanSearch(ProjectPlanSearchCmd projectPlanSearchCmd);

    /**
     * 根据方案id、场景查询实测类型数据项
     *
     * @param planId
     * @return
     */
    List<PlanNodeItemBo> queryPlanNodeItems(Long planId);

    /**
     * 实例基本信息查询
     *
     * @param aLong
     * @return
     */
    ProjectDetailBo queryDetail(Long aLong);


    /**
     * 实例类表
     *
     * @param eid          企业ID
     * @param categoryCode 类目编码
     * @return {@link List}<{@link ProjectQueryBo}>
     */
    List<ProjectQueryBo> projectList(Long eid, String categoryCode);

    /**
     * 修改已选择
     *
     * @param projectId
     * @param selectedProjectNodeSettingIds
     */
    void selectedSave(Long projectId, List<Long> selectedProjectNodeSettingIds, boolean checkState,Integer source);
}
