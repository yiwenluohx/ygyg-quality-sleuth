package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.DataModelCmd;
import cn.ygyg.quality.sleuth.application.service.api.CheckProjectAppService;
import cn.ygyg.quality.sleuth.application.service.api.SleuthProjectAppService;
import cn.ygyg.quality.sleuth.application.service.api.SupplierMonitorAppService;
import cn.ygyg.quality.sleuth.application.service.api.SupplierOverViewAppService;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ItemRelDataBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProjectBatchBo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.CheckWarnParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.DataModelParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.ProjectQueryParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.*;
import cn.ygyg.quality.sleuth.interfaces.model.vo.ItemRelDataVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 * 质控大脑生产方实时监控 New
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/12/15 16:58
 * @menu 质控大脑生产方实时监控 New
 */
@RestController
@RequestMapping("/monitorbrain")
public class MonitorBrainController {

    @Autowired
    private SleuthProjectAppService sleuthProjectAppService;

    @Autowired
    private SupplierMonitorAppService supplierMonitorAppService;

    @Resource
    private CheckProjectAppService checkProjectAppService;

    @Autowired
    private SupplierOverViewAppService supplierOverViewAppService;
    ;

    /**
     * 查询物联设备信息
     *
     * @param projectId 实例id
     * @return
     */
    @ApiOperation(value = "查询物联设备信息")
    @PostMapping("/iot/query")
    public RdfaResult<ArrayList<IotNodeInfoVo>> queryIotInfo(@Valid @RequestBody SingleParam<Long> projectId) {
        List<IotNodeInfoBo> iotNodeInfoBos = supplierMonitorAppService.queryIotInfo(projectId.get());
        return Resp.ok(BeanMapperUtils.copyProperties(iotNodeInfoBos, IotNodeInfoVo.class));
    }

    @PostMapping("/module/info/query")
    @ApiOperation(value = "实例模块和项信息")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<ProjectModuleInfoVo>> moduleInfoQuery(@Valid @RequestBody SingleParam<Long> projectId) {
        List<ProjectModuleInfoBo> projectModuleInfoBo = sleuthProjectAppService.queryProjectInfo(projectId.get());
        List<ProjectModuleInfoVo> projectModuleInfoVos = BeanMapperUtils.copyProperties(projectModuleInfoBo, ProjectModuleInfoVo.class);
        return Resp.ok(projectModuleInfoVos);
    }


    /**
     * 获取有效的实例列表
     *
     * @param param 入参信息
     * @return {@link RdfaResult}<{@link ArrayList}<{@link ProjectQueryVo}>>
     */
    @ApiOperation(value = "获取有效的实例列表-lz")
    @PostMapping("/project/query")
    public RdfaResult<ArrayList<ProjectQueryVo>> projectQuery(@Valid @RequestBody ProjectQueryParam param) {
        List<ProjectQueryBo> bos = this.checkProjectAppService.projectList(param.getEnterpriseId(), param.getCategoryCode());
        return Resp.ok(BeanMapperUtils.copyProperties(bos, ProjectQueryVo.class));
    }

    @ApiOperation(value = "获取数据模型")
    @PostMapping("/data/mode")
    public RdfaResult<ArrayList<IotDataModelVo>> queryDataModel(@Valid @RequestBody DataModelParam param) {
        DataModelCmd cmd = BeanMapperUtils.copyProperties(param, DataModelCmd.class);
        List<IotDataModelBo> bos = supplierMonitorAppService.queryDataModel(cmd);
        List<IotDataModelVo> vos = BeanMapperUtils.copyProperties(bos, IotDataModelVo.class);
        return Resp.ok(vos);
    }

    @ApiOperation(value = "获取实例配置的生产计划")
    @PostMapping("/batch/query")
    public RdfaResult<ArrayList<ProjectBatchVo>> queryProjectBatch(@Valid @RequestBody SingleParam<Long> projectId) {
        List<ProjectBatchBo> batchBos = supplierMonitorAppService.queryProjectBatch(projectId.get());
        return Resp.ok(BeanMapperUtils.copyProperties(batchBos, ProjectBatchVo.class));
    }

    /**
     * 待处理预警
     *
     * @return
     */
    @ApiOperation(value = "待处理预警")
    @PostMapping("/warn/list")
    public RdfaResult<CheckWarnVo> queryCheckWarn(@Valid @RequestBody CheckWarnParam checkWarnParam) {
        CheckWarnBo checkWarnBo = supplierOverViewAppService.queryCheckWarn(LocalContext.getEid()
                , checkWarnParam.getProjectId(), checkWarnParam.getBatchIdList());
        return Resp.ok(BeanMapperUtils.copyProperties(checkWarnBo, CheckWarnVo.class));
    }


    @ApiOperation(value = "实时数据")
    @PostMapping("/real/data")
    public RdfaResult<ItemRelDataVo> realData(@Valid @RequestBody CheckWarnParam checkWarnParam) {
        ItemRelDataBo itemRelDataBo = supplierMonitorAppService.relData(checkWarnParam.getProjectId(), checkWarnParam.getBatchIdList(), null);
        return Resp.ok(BeanMapperUtils.copyProperties(itemRelDataBo, ItemRelDataVo.class));
    }
}
