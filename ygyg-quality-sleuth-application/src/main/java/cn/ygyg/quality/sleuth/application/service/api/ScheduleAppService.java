package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.SupplierScheduleQueryBo;
import cn.ygyg.quality.sleuth.application.model.cmd.SupplierScheduleQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.model.BatchRelProject;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.SafeguardProjectRelCmd;

import java.util.List;

/**
 * 质控大脑-排产计划
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/12/11 下午4:48
 * @menu 质控大脑-排产计划
 */
public interface ScheduleAppService {

    /**
     * 生产方-排产管理列表分页查询
     *
     * @param cmd
     * @return
     */
    PagedResultVo<SupplierScheduleQueryBo> queryWithPage(SupplierScheduleQueryCmd cmd);

    /**
     * 生产方-生产批次关联实例
     *
     * @param cmd
     * @param userId
     */
    void createBatchRelProject(SafeguardProjectRelCmd cmd, Long userId);

    /**
     * 自动创建生产批次关联实例
     *
     * @param projectId          实例ID，最新的实例
     * @param categoryUniqueCode 类目唯一编码
     * @param eid                企业ID
     * @param batchList          关联的批次ID
     * @param isNotifyTrace      是否通知一码追溯服务
     */
    void createBatchRelProjectOfAutomatic(Long projectId, String categoryUniqueCode, Long eid, List<BatchRelProject> batchList, boolean isNotifyTrace, Integer rawMaterialRelType);



    /**
     * 查询未设置排产的批号
     *
     * @param eid
     * @param pageNum
     * @param pageSize
     * @return
     */
    PagedResultVo<SupplierScheduleQueryBo> queryNotSchedule(Long eid, Integer pageNum, Integer pageSize);
}
