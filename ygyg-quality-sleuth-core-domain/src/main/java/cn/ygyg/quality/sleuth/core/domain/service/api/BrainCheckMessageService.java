package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckMessage;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.IotMonitorCmd;
import com.github.pagehelper.Page;

import java.util.Date;
import java.util.List;

/**
 * brain_check_message
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/06 11:11
 */
public interface BrainCheckMessageService extends IBaseService<BrainCheckMessage> {


    /**
     * 查找需要补偿的列表
     *
     * @param limitSize 获取大小
     * @return {@link List}<{@link BrainCheckMessage}>
     */
    List<BrainCheckMessage> findOffsetsList(Integer limitSize);

    List<BrainCheckMessage> dy(Long messageId, int limit, Integer successFlag, Long id, Date updateTime);

    /**
     * 生产阶段报文列表查询
     * @param monitorCmd
     * @return
     */
    Page<BrainCheckMessage> pageSearch(IotMonitorCmd monitorCmd);

    Long countIotData(String startTime, String endTime);
}