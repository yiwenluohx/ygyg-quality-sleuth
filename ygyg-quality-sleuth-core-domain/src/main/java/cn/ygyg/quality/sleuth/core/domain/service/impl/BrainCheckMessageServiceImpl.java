package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.SuccessFlagEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckMessage;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.IotMonitorCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.BrainCheckMessageMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckMessageService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.google.common.collect.Lists;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.Date;
import java.util.List;

import java.util.List;

/**
 * brain_check_message
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/06 11:11
 */
@Service("brainCheckMessageService")
public class BrainCheckMessageServiceImpl extends BaseService<BrainCheckMessage, BrainCheckMessageMapper> implements BrainCheckMessageService {

    /**
     * 执行次数
     **/
    private static final int OFFSETS_COUNT = 12;

    @Override
    public List<BrainCheckMessage> findOffsetsList(Integer limitSize) {
        List<BrainCheckMessage> offsetsList = getMapper().offsetsList(OFFSETS_COUNT, limitSize, SuccessFlagEnum.FAIL_ENNCODE,SuccessFlagEnum.FAIL_SETTING);
        return offsetsList == null ? Lists.newArrayList() : offsetsList;
    }

    public List<BrainCheckMessage> dy(Long messageId, int limit, Integer successFlag, Long eid, Date updateTime) {
        return this.getMapper().dy(messageId, limit, successFlag, eid, updateTime);
    }


    @Override
    public Page<BrainCheckMessage> pageSearch(IotMonitorCmd monitorCmd){
        return PageHelper.startPage(monitorCmd.getPageNum(),monitorCmd.getPageSize())
                .doSelectPage(()->this.getMapper().pageSearch(monitorCmd));
    }


    @Override
    public Long countIotData(String startTime,String endTime){
        return this.getMapper().countIotData(startTime,endTime);
    }
}