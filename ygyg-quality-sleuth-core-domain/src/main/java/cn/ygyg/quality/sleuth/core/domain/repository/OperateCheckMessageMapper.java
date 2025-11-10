package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.OperateCheckMessage;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * operate_check_message
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/07/03 11:18
 */
public interface OperateCheckMessageMapper extends Mapper<OperateCheckMessage> {

    void deleteMessageByUuid(@Param("uuid") String uuid);

    void insertListHasTime(List<OperateCheckMessage> insert);
}