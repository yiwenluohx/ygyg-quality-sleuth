package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.AbstractBaseController;
import cn.quality.framework.starter.config.Authorize;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.CheckProjectSearchBo;
import cn.ygyg.quality.sleuth.application.model.bo.SupplierScheduleQueryBo;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckProjectSearchCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.SupplierScheduleQueryCmd;
import cn.ygyg.quality.sleuth.application.service.api.CheckProjectAppService;
import cn.ygyg.quality.sleuth.application.service.api.ScheduleAppService;
import cn.ygyg.quality.sleuth.common.enums.RedisKeyEnum;
import cn.ygyg.quality.sleuth.common.enums.TemplateStateEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.SafeguardProjectRelCmd;
import cn.ygyg.quality.sleuth.core.domain.utils.RedisLock;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.SafeguardProjectRelParam;
import cn.ygyg.quality.sleuth.common.enums.ProjectStateEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.CategoryProjectParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.SupplierScheduleQueryParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.CheckProjectSearchVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.SupplierScheduleQueryVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;
import top.rdfa.framework.utils.collection.Lists;

import javax.validation.Valid;
import java.util.List;

/**
 * 质控大脑生产方排产计划
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/12/11 下午4:34
 * @menu 质控大脑生产方排产计划New
 */
@RestController
@RequestMapping("/brain/schedule")
public class SupplierScheduleController extends AbstractBaseController {

    @Autowired
    private ScheduleAppService scheduleAppService;

    @Autowired
    private CheckProjectAppService checkProjectAppService;

    @Autowired
    private RedisLock redisLock;

    /**
     * 生产方-排产管理列表
     *
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "生产方-排产管理列表分页查询")
    @PostMapping("/list/query")
    public RdfaResult<PagedResultVo<SupplierScheduleQueryVo>> queryWithPage(@Valid @RequestBody SupplierScheduleQueryParam param) {
        SupplierScheduleQueryCmd cmd = BeanMapperUtils.copyProperties(param, SupplierScheduleQueryCmd.class);

        PagedResultVo<SupplierScheduleQueryBo> pageBo = scheduleAppService.queryWithPage(cmd);
        List<SupplierScheduleQueryVo> vo  = BeanMapperUtils.copyProperties(pageBo.getRecords(), SupplierScheduleQueryVo.class);

        return Resp.ok(PageConverter.pagedResult(vo, pageBo.getTotal(), pageBo.getPageNum(), pageBo.getPageSize(), pageBo.getExtraData()));
    }

    @ApiOperation(value = "生产方-生产批次关联实例")
    @PostMapping("/rel/create")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult createBatchRelProject(@RequestBody @Valid SafeguardProjectRelParam param) {
        String key = String.format(RedisKeyEnum.SC_SUPPLIER_SCHEDULE_REL_CREATE.getFuncPrefixKey(), param.getBatchId());
        redisLock.syncWaitHandle(key, () -> {
            this.scheduleAppService.createBatchRelProject(BeanMapperUtils.copyProperties(param, SafeguardProjectRelCmd.class), this.getUserId());
            return null;
        }, "请求频繁，请稍后再试");
        return Resp.ok();
    }

    @ApiOperation(value = "类目下实例列表czy")
    @PostMapping("/project/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<CheckProjectSearchVo>> categoryProjectSearch(@RequestBody CategoryProjectParam searchParam) {
        CheckProjectSearchCmd checkProjectSearchCmd = BeanMapperUtils.copyProperties(searchParam, CheckProjectSearchCmd.class);
        checkProjectSearchCmd.setType(YesOrNo._1.getCode());
        checkProjectSearchCmd.setState(ProjectStateEnum.VALID.getCode());
        PagedResultVo<CheckProjectSearchBo> resultBos = checkProjectAppService.checkProjectSearch(checkProjectSearchCmd);
        List<CheckProjectSearchVo> checkProjectSearchVos = BeanMapperUtils.copyProperties(resultBos.getRecords(), CheckProjectSearchVo.class);
        return Resp.ok(PageConverter.pagedResult(checkProjectSearchVos, resultBos.getTotal(), searchParam.getPageNum(), searchParam.getPageSize()));

    }
}
