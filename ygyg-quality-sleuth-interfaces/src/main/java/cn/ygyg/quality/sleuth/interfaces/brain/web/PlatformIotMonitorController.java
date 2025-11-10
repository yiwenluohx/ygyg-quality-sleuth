package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.IotDataProcessHandler;
import cn.ygyg.quality.sleuth.application.model.bo.BrainCheckMsgBo;
import cn.ygyg.quality.sleuth.application.model.bo.IotQualityDataBo;
import cn.ygyg.quality.sleuth.application.model.bo.SleuthIotCountBo;
import cn.ygyg.quality.sleuth.application.model.cmd.IotMonitorSearchCmd;
import cn.ygyg.quality.sleuth.application.service.api.PlatformIotDataAppService;
import cn.ygyg.quality.sleuth.application.task.kafka.OverOffSetHandler;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.IotMonitorParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.BrainCheckMsgVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.IotQualityDataVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.SleuthIotCountVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.List;

/**
 * 物联数据监控
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/7/19 16:52
 * @menu 物联数据监控
 */
@RestController
@RequestMapping("/brain/platform/supplier/iot")
public class PlatformIotMonitorController {

    @Autowired
    private PlatformIotDataAppService platformIotDataAppService;

    @Autowired
    private OverOffSetHandler overOffSetHandler;


    @ApiOperation("物联消息列表")
    @PostMapping("/data/list")
    public RdfaResult<PagedResultVo<BrainCheckMsgVo>> queryIotInfoList(@RequestBody IotMonitorParam param){
        IotMonitorSearchCmd monitorSearchCmd = BeanMapperUtils.copyProperties(param, IotMonitorSearchCmd.class);
        PagedResultVo<BrainCheckMsgBo> pagedResultVo = platformIotDataAppService.pageSearch(monitorSearchCmd);
        List<BrainCheckMsgVo> msgVoList = BeanMapperUtils.copyProperties(pagedResultVo.getRecords(),BrainCheckMsgVo.class);
        return Resp.ok(PageConverter.pagedResult(msgVoList, pagedResultVo.getTotal(), pagedResultVo.getPageNum(),pagedResultVo.getPageSize()));
    }


    @ApiOperation("质控待处理")
    @PostMapping("/pending/count")
    public RdfaResult<SleuthIotCountVo> sleuthPending(){
        SleuthIotCountBo iotCountBo = platformIotDataAppService.msgCount();
        SleuthIotCountVo countVo = BeanMapperUtils.copyProperties(iotCountBo,SleuthIotCountVo.class);
        return Resp.ok(countVo);
    }


}
