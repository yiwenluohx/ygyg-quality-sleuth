package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.Assert;
import cn.quality.framework.core.utils.DateUtils;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.data.yard.trace.client.dto.param.IotQualityDataParam;
import cn.ygyg.data.yard.trace.client.dto.param.IotQualityDataProcessParam;
import cn.ygyg.data.yard.trace.client.dto.param.IotQualityDataSourceParam;
import cn.ygyg.data.yard.trace.client.dto.param.IotQualitySourceJsonErrorLogsParam;
import cn.ygyg.data.yard.trace.client.dto.vo.*;
import cn.ygyg.data.yard.trace.client.dto.vo.*;
import cn.ygyg.data.yard.trace.client.service.IotQualityDataDubboService;
import cn.ygyg.data.yard.trace.client.service.IotQualityDataProcessDubboService;
import cn.ygyg.data.yard.trace.client.service.IotQualityMonitorDataDubboService;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.IotQualityDataBo;
import cn.ygyg.quality.sleuth.application.model.bo.IotQualityDataDetailBo;
import cn.ygyg.quality.sleuth.application.model.bo.IotQualitySourceJsonLogsBo;
import cn.ygyg.quality.sleuth.application.model.bo.IotQualityMessageStatisticalBo;
import cn.ygyg.quality.sleuth.application.model.cmd.IotDataListCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.IotQualitySourceJsonLogsCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.IotQualityDataSourceCmd;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import com.google.common.collect.Lists;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * 数据处理模型
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/12/16 10:41
 * @menu 数据处理模型
 */
@Component
public class IotDataProcessHandler {
    private static final Logger log = LoggerFactory.getLogger(IotDataProcessHandler.class);

    @DubboReference
    private IotQualityDataProcessDubboService iotQualityDataProcessDubboService;

    @DubboReference
    private IotQualityDataDubboService iotQualityDataDubboService;
    @DubboReference
    private IotQualityMonitorDataDubboService iotQualityMonitorDataDubboService;

    /**
     * 查询类目下数据处理模型
     *
     * @return
     */
    public List<IotQualityDataProcessVo> getIotQualityDataProcessDubboService(String categoryCode, String checkCode) {
        log.debug("根据categoryCode、checkCode查询类目下数据处理模型，请求入参：{}", categoryCode, categoryCode);
        IotQualityDataProcessParam param = new IotQualityDataProcessParam();
        param.setCategoryCode(categoryCode);
        if (null != checkCode) {
            param.setCheckCode(checkCode);
        }
        List<IotQualityDataProcessVo> vos = iotQualityDataProcessDubboService.queryIotQualityDataProcess(param);
        log.debug("数据处理模型出参：{}", JsonUtil.toJson(vos));
        if (CollectionUtils.isEmpty(vos)) {
            log.info("根据类目唯一编码集合查询类目下数据处理模型数据为空");
            return Lists.newArrayList();
        }
        return vos;
    }

    public String originalData(IotQualityDataSourceCmd iotQualityDataSourceCmd) {
        IotQualityDataSourceParam iotQualityDataSourceParam = BeanMapperUtils.copyProperties(iotQualityDataSourceCmd, IotQualityDataSourceParam.class);

        log.info("originalData-handler请求入参：{}", JsonUtil.toJson(iotQualityDataSourceParam));
        RdfaResult<IoTQualityDataSourceVo> result = iotQualityDataDubboService.iotQualityDataSourceQuery(iotQualityDataSourceParam);
        log.info("originalData-handler请求返回：{}", JsonUtil.toJson(result));
        IoTQualityDataSourceVo resData;
        if (result.isSuccess() && (resData = result.getData()) != null) {
            return resData.getMessage();
        }
        return "";
    }


    public List<IotQualityDataDetailBo> getIotQualityDataDetail(IotQualityDataSourceCmd iotQualityDataSourceCmd) {
        IotQualityDataSourceParam iotQualityDataSourceParams = BeanMapperUtils.copyProperties(iotQualityDataSourceCmd, IotQualityDataSourceParam.class);
        log.info("查询预处理数据，请求入参：{}", JsonUtil.toJson(iotQualityDataSourceParams));
        RdfaResult<ArrayList<IotQualityDataDetailVo>> arrayListRdfaResult = iotQualityDataDubboService.iotQualityDataDetailQuery(iotQualityDataSourceParams);
        log.info("查询预处理数据，请求出参：{}", JsonUtil.toJson(arrayListRdfaResult.getData()));
        if (!arrayListRdfaResult.isSuccess()) {
            log.error("查询预处理数据，出现异常，异常原因：{}", arrayListRdfaResult.getMessage());
            return Lists.newArrayList();
        }
        List<IotQualityDataDetailBo> iotQualityDataDetailBos = BeanMapperUtils.copyProperties(arrayListRdfaResult.getData(), IotQualityDataDetailBo.class);
        iotQualityDataDetailBos.forEach(a -> {
            arrayListRdfaResult.getData().forEach(b -> {
                if (a.getId() == b.getId()) {
                    if (b.getCheckTime() == 0l) {
                        a.setCheckTime("");
                    } else {
                        Date date = new Date(b.getCheckTime() * 1000);
                        a.setCheckTime(DateUtils.format(date, DateUtils.FMT_DEFAULT_DATATIME));
                    }
                }
            });
        });
        return iotQualityDataDetailBos;
    }

    public PagedResultVo<IotQualityDataBo> queryIotQualityData(IotDataListCmd cmd) {
        log.info("物联信息列表查询-queryIotQualityData请求入参：{}", JsonUtil.toJson(cmd));
        IotQualityDataParam iotQualityDataParam = BeanMapperUtils.copyProperties(cmd, IotQualityDataParam.class);
        iotQualityDataParam.setPageNum(cmd.getPageNum());
        iotQualityDataParam.setPageSize(cmd.getPageSize());

        PagedResultVo<IotQualityDataVo> vos = new PagedResultVo<>();
        try {
            vos = iotQualityDataDubboService.iotQualityDataQuery(iotQualityDataParam);
            log.info("物联信息列表查询-queryIotQualityData请求出参：{}", JsonUtil.toJson(vos));
        } catch (Exception e) {
            log.info("请求物联信息列表接口-queryIotQualityData-异常", e.getMessage());
            Assert.throwException("请求物联接口异常！");
        }
        if (!CollectionUtils.isEmpty(vos.getRecords())) {
            List<IotQualityDataBo> dataBos = BeanMapperUtils.copyProperties(vos.getRecords(), IotQualityDataBo.class);
            return PageConverter.pagedResult(dataBos, vos.getTotal(), cmd.getPageNum(), cmd.getPageSize());
        }
        return PageConverter.pagedResult(cmd.getPageNum(), cmd.getPageSize());
    }

    /**
     * 大数据平台预处理数据统计
     * @return
     */
    public IotQualityMessageStatisticalBo queryIotPreprocessingStatistics() {

        IotQualityMessageStatisticalBo qualityMessageStatisticalBos = new IotQualityMessageStatisticalBo();
        try {
            RdfaResult<IotQualityMessageStatisticalVo> iotQualityMessageStatisticalVoRdfaResult = iotQualityMonitorDataDubboService.countKafkaMessageWaitingConsumption();
            log.info("大数据平台预处理数据统计-countKafkaMessageWaitingConsumption：{}", JsonUtil.toJson(iotQualityMessageStatisticalVoRdfaResult.getData()));
            if (iotQualityMessageStatisticalVoRdfaResult.isSuccess()) {
                qualityMessageStatisticalBos = BeanMapperUtils.copyProperties(iotQualityMessageStatisticalVoRdfaResult.getData(), IotQualityMessageStatisticalBo.class);
            }
        } catch (Exception e) {
            log.error("大数据平台预处理数据统计-countKafkaMessageWaitingConsumption-异常:{}", e.getMessage());
        }

        //查询大数据平台预处理报警数
        try{
            Long count = iotQualityMonitorDataDubboService.countErrorMessageLogs().getData();
            log.info("查询大数据平台预处理报警数接口异常-countErrorMessageLogs请求出参：{}", count);
            qualityMessageStatisticalBos.setEarlyWarningCount(count);
        }catch (Exception e){
            log.error("查询大数据平台预处理报警数接口异常:{}",e.getMessage());
        }

        if(ObjectUtils.isEmpty(qualityMessageStatisticalBos.getEarlyWarningCount())){
            //为空返0
            qualityMessageStatisticalBos.setEarlyWarningCount(0L);
        }
        if(ObjectUtils.isEmpty(qualityMessageStatisticalBos.getKafkaWaitingForConsumptionMessages())){
            //为空返0
            qualityMessageStatisticalBos.setKafkaWaitingForConsumptionMessages(0L);
        }
        if(ObjectUtils.isEmpty(qualityMessageStatisticalBos.getRepeatMessages())){
            //为空返0
            qualityMessageStatisticalBos.setRepeatMessages(0L);
        }

        return qualityMessageStatisticalBos;
    }


    /**
     * 大数据平台预处理列表
     * @param cmd
     * @return
     */
    public PagedResultVo<IotQualitySourceJsonLogsBo> queryIotErrorMessageLogs(IotQualitySourceJsonLogsCmd cmd) {

        log.info("大数据平台预处理列表查询-queryIotErrorMessageLogs请求入参：{}", JsonUtil.toJson(cmd));
        IotQualitySourceJsonErrorLogsParam param = BeanMapperUtils.copyProperties(cmd, IotQualitySourceJsonErrorLogsParam.class);
        param.setPageNum(cmd.getPageNum());
        param.setPageSize(cmd.getPageSize());

        PagedResultVo<IotQualitySourceJsonErrorLogsVo> resultVo = new PagedResultVo<>();
        try {
            resultVo = iotQualityMonitorDataDubboService.queryErrorMessageLogs(param);
            log.info("大数据平台预处理列表查询-queryIotErrorMessageLogs请求出参：{}", JsonUtil.toJson(resultVo));
        } catch (Exception e) {
            log.info("请求物联信息列表接口-queryIotErrorMessageLogs请求异常：{}", e.getMessage());
            Assert.throwException("请求物联接口异常！");
        }

        if (!CollectionUtils.isEmpty(resultVo.getRecords())) {
            List<IotQualitySourceJsonLogsBo> dataBos = BeanMapperUtils.copyProperties(resultVo.getRecords(), IotQualitySourceJsonLogsBo.class);
            return PageConverter.pagedResult(dataBos, resultVo.getTotal(), cmd.getPageNum(), cmd.getPageSize());
        }
        return PageConverter.pagedResult(cmd.getPageNum(), cmd.getPageSize());
    }
}
