package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.IotDataProcessHandler;
import cn.ygyg.quality.sleuth.application.model.bo.IotQualityMessageStatisticalBo;
import cn.ygyg.quality.sleuth.application.model.bo.IotQualitySourceJsonLogsBo;
import cn.ygyg.quality.sleuth.application.model.bo.QualityMonitoringBo;
import cn.ygyg.quality.sleuth.application.model.cmd.IotQualitySourceJsonLogsCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.SupplierQualityCmd;
import cn.ygyg.quality.sleuth.application.service.api.PreprocessingAppService;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.IotQualitySourceJsonLogsParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.IotQualityMessageStatisticalVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.IotQualitySourceJsonLogsVo;
import cn.ygyg.quality.sleuth.interfaces.model.param.PlatformMonitoringParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.QualityMonitoringVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/7/20 15:41
 * @menu 大数据平台预处理相关接口
 */
@RestController
@RequestMapping("/brain/preprocessing")
public class PreprocessingController {

    @Autowired
    private PreprocessingAppService preprocessingAppService;
    @Autowired
    private IotDataProcessHandler iotDataProcessHandler;

    @ApiOperation("大数据预处理统计（czy）")
    @PostMapping("/statistics/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<IotQualityMessageStatisticalVo> statisticsQuery() {
        IotQualityMessageStatisticalBo iotQualityMessageStatisticalBo =  preprocessingAppService.statisticsQuery();
        return Resp.ok(BeanMapperUtils.copyProperties(iotQualityMessageStatisticalBo, IotQualityMessageStatisticalVo.class));
    }

    @PostMapping("/pretreatment")
    @ApiOperation("大数据平台预处理列表(zjy)")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<IotQualitySourceJsonLogsVo>> queryPretreatmentList(@RequestBody IotQualitySourceJsonLogsParam param){
        IotQualitySourceJsonLogsCmd cmd = BeanMapperUtils.copyProperties(param,IotQualitySourceJsonLogsCmd.class);
        PagedResultVo<IotQualitySourceJsonLogsBo> bos = iotDataProcessHandler.queryIotErrorMessageLogs(cmd);
        List<IotQualitySourceJsonLogsVo> vos = BeanMapperUtils.copyProperties(bos.getRecords(),IotQualitySourceJsonLogsVo.class);
        return Resp.ok(PageConverter.pagedResult(vos,bos.getTotal(), bos.getPageNum(), bos.getPageSize()));
    }
}
