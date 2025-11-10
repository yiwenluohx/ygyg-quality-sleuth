package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.common.enums.SuccessFlagEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckMessage;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.IotMonitorCmd;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * brain_check_message
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/06 11:11
 */
public interface BrainCheckMessageMapper extends Mapper<BrainCheckMessage> {

    /**
     * 补偿列表
     *
     * @param limitJobCount 小于的执行次数
     * @param limitSize     限制条数
     * @param flags         标志位集合
     * @return {@link List}<{@link BrainCheckMessage}>
     */
    List<BrainCheckMessage> offsetsList(@Param("limitJobCount") int limitJobCount, @Param("limitSize") int limitSize, @Param("flags") SuccessFlagEnum... flags);


    List<BrainCheckMessage> dy(@Param("messageId") Long messageId, @Param("limit") int limit, @Param("successFlag") Integer successFlag,@Param("eid")Long eid,@Param("updateTime") Date updateTime);



    Page<BrainCheckMessage> pageSearch(IotMonitorCmd monitorCmd);

    Long countIotData(@Param("startTime") String startTime,@Param("endTime") String endTime);
}