package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.quality.sleuth.application.model.bo.PlanBaseInfoBo;
import cn.ygyg.quality.sleuth.application.model.bo.PlanControlSceneBo;
import cn.ygyg.quality.sleuth.application.model.bo.PlanDetailBo;
import cn.ygyg.quality.sleuth.application.model.bo.StandardChangeHintBo;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckPlanDetailCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckPlanEditSaveOrCommitCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckPlanSaveOrCommitCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.StandardChangeHintCmd;
import cn.ygyg.quality.sleuth.application.service.api.CheckPlanAppService;
import cn.ygyg.quality.sleuth.application.service.api.SleuthPlanAppService;
import cn.ygyg.quality.sleuth.common.constant.LogDiffField;
import cn.ygyg.quality.sleuth.common.enums.RedisKeyEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlan;
import cn.ygyg.quality.sleuth.core.domain.model.ModifyLogInfo;
import cn.ygyg.quality.sleuth.core.domain.utils.RedisLock;
import cn.ygyg.quality.sleuth.interfaces.model.param.*;
import cn.ygyg.quality.sleuth.interfaces.model.vo.*;
import com.google.common.collect.Lists;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import cn.ygyg.quality.sleuth.application.model.bo.StandardInfoBo;
import cn.ygyg.quality.sleuth.application.service.api.PlatformStandardAppService;
import cn.ygyg.quality.sleuth.application.service.api.TemplateAppService;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlanTemplateQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlanTemplateQueryCmd;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * 质控方案
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/29 14:43
 * @menu 质控方案New
 */
@RestController
@RequestMapping("/plan")
public class SleuthPlanController {

    @Autowired
    SleuthPlanAppService sleuthPlanAppService;

    @Autowired
    PlatformStandardAppService platformStandardAppService;

    @Autowired
    private TemplateAppService templateAppService;

    @Resource
    private CheckPlanAppService checkPlanAppService;


    @Autowired
    private RedisLock redisLock;


    @ApiOperation("方案禁用")
    @PostMapping("/disable")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult disablePlan(@RequestBody @Validated SingleParam<Long> planId) {
        sleuthPlanAppService.disablePlan(planId.get());
        return Resp.ok();
    }

    @ApiOperation("方案详情")
    @PostMapping("/detail")
    @Authorize(type = Authorize.Type.BILL_DETAIL)
    public RdfaResult<PlanDetailVo> view(@RequestBody CheckPlanDetailParam checkPlanDetailParam) {
        CheckPlanDetailCmd checkPlanDetailCmd = BeanMapperUtils.copyProperties(checkPlanDetailParam, CheckPlanDetailCmd.class);
        PlanDetailBo planDetailBo = sleuthPlanAppService.viewPlan(checkPlanDetailCmd);
        return Resp.ok(BeanMapperUtils.copyProperties(planDetailBo, PlanDetailVo.class));
    }


    @ApiOperation("方案最新详情（方案复制使用）")
    @PostMapping("/latest/detail")
    @Authorize(type = Authorize.Type.BILL_DETAIL)
    public RdfaResult<PlanDetailVo> latestDetail(@RequestBody @Validated SingleParam<String> planNo) {
        PlanDetailBo planDetailBo = sleuthPlanAppService.latestDetail(planNo.get());
        return Resp.ok(BeanMapperUtils.copyProperties(planDetailBo, PlanDetailVo.class));
    }

    /**
     * 只读方案详情-不需要单据权限-lz
     *
     * @param planUniqueCode 计划id
     * @return {@link RdfaResult}<{@link PlanReadDetailVo}>
     */
    @ApiOperation("只读方案详情-不需要单据权限-lz")
    @PostMapping("/read/detail")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PlanReadDetailVo> readPlanDetail(@RequestBody @Validated SingleParam<String> planUniqueCode) {
        CheckPlanDetailCmd checkPlanDetailCmd = new CheckPlanDetailCmd();
        checkPlanDetailCmd.setPlanUniqueCode(planUniqueCode.get());
        PlanDetailBo bo = sleuthPlanAppService.viewPlan(checkPlanDetailCmd);
        return Resp.ok(BeanMapperUtils.copyProperties(bo, PlanReadDetailVo.class));
    }

    @PostMapping("/base/info")
    @ApiOperation("方案基本信息")
    @Authorize(type = Authorize.Type.BILL_DETAIL)
    public RdfaResult<PlanBaseInfoVo> planBaseInfo(@RequestBody @Validated SingleParam<Long> planId) {
        PlanBaseInfoBo planBaseInfoBo = sleuthPlanAppService.planBaseInfo(planId.get());
        return Resp.ok(BeanMapperUtils.copyProperties(planBaseInfoBo, PlanBaseInfoVo.class));
    }


    /**
     * 根据类目编码查询生效标准列表
     *
     * @param categoryUniqueCode 类目唯一编码
     * @return
     */
    @PostMapping("/standard/query")
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    public RdfaResult<ArrayList<StandardInfoVo>> queryStandard(@Valid @RequestBody SingleParam<String> categoryUniqueCode) {
        List<StandardInfoBo> standardInfoBoList = platformStandardAppService.queryStandard(categoryUniqueCode.get());
        return Resp.ok(BeanMapperUtils.copyProperties(standardInfoBoList, StandardInfoVo.class));
    }

    /**
     * 质检方案创建时查询的模板列表
     *
     * @param param
     * @return
     */
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    @ApiOperation(value = "质检方案创建时查询的模板列表")
    @PostMapping("/template/query")
    public RdfaResult<ArrayList<PlanTemplateQueryVo>> queryTemplateNoPage(@Valid @RequestBody PlanTemplateQueryParam param) {
        List<PlanTemplateQueryBo> queryBos = templateAppService.queryTemplateNoPage(BeanMapperUtils.copyProperties(param, PlanTemplateQueryCmd.class), param.getLimit());
        return Resp.ok(BeanMapperUtils.copyProperties(queryBos, PlanTemplateQueryVo.class));
    }

    /**
     * 根据模板id获取质控模板详情
     *
     * @param templateId
     * @return
     */
    @ApiOperation(value = "根据模板id获取质控模板详情")
    @PostMapping("/template/info")
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    public RdfaResult<PlanTemplateInfoVo> templateDetail(@RequestBody @Valid SingleParam<Long> templateId) {
        return Resp.ok(BeanMapperUtils.copyProperties(this.templateAppService.getTemplateDetail(templateId.get()), PlanTemplateInfoVo.class));
    }


    /**
     * 方案保存-非编辑-lz
     *
     * @param param 参数
     * @return {@link RdfaResult}<{@link Long}>
     */
    @ApiOperation(value = "方案保存-非编辑-lz")
    @PostMapping("/save")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<Long> planSave(@RequestBody @Validated(value = {CheckPlanSaveOrCommitParam.Def.class}) CheckPlanSaveOrCommitParam param) {
        // 加锁
        CheckPlanSaveOrCommitCmd cmd = BeanMapperUtils.copyProperties(param, CheckPlanSaveOrCommitCmd.class);
        String key = String.format(RedisKeyEnum.PLAN_CREATE_SAVE_OR_COMMIT.getFuncPrefixKey(), LocalContext.getEid());
        SleuthCheckPlan plan = redisLock.syncHandle(key, () -> this.checkPlanAppService.saveOrCommit(cmd, false), "请求频繁，请稍后再试");
        return Resp.ok(plan.getPlanId());
    }


    /**
     * 方案提交-非编辑-lz
     *
     * @param param 参数
     * @return {@link RdfaResult}<{@link Long}>
     */
    @ApiOperation(value = "方案提交-非编辑-lz")
    @PostMapping("/commit")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<SleuthCheckPlan> planCommit(@RequestBody
                                       @Validated(value = {CheckPlanSaveOrCommitParam.Commit.class, CheckPlanSaveOrCommitParam.Def.class})
                                       CheckPlanSaveOrCommitParam param) {
        CheckPlanSaveOrCommitCmd cmd = BeanMapperUtils.copyProperties(param, CheckPlanSaveOrCommitCmd.class);
        String key = String.format(RedisKeyEnum.PLAN_CREATE_SAVE_OR_COMMIT.getFuncPrefixKey(), LocalContext.getEid());
        SleuthCheckPlan plan = redisLock.syncHandle(key, () -> this.checkPlanAppService.saveOrCommit(cmd, true), "请求频繁，请稍后再试");
        return Resp.ok(plan.getPlanUniqueCode());
    }

    /**
     * 方案保存-编辑-lz
     *
     * @param param 参数
     * @return {@link RdfaResult}<{@link Long}>
     */
    @ApiOperation(value = "方案保存-编辑-lz")
    @PostMapping("/edit/save")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<Long> planEditSave(@RequestBody
                                         @Validated(value = {CheckPlanEditSaveOrCommitParam.Def.class})
                                         CheckPlanEditSaveOrCommitParam param) {
        CheckPlanEditSaveOrCommitCmd cmd = BeanMapperUtils.copyProperties(param, CheckPlanEditSaveOrCommitCmd.class);
        String key = String.format(RedisKeyEnum.PLAN_EDIT_SAVE_OR_COMMIT.getFuncPrefixKey(), cmd.getPlanId());
        SleuthCheckPlan plan = redisLock.syncHandle(key, () -> this.checkPlanAppService.editSaveOrCommit(cmd, false), "请求频繁，请稍后再试");
        return Resp.ok(plan.getPlanId());
    }

    /**
     * 方案提交-编辑-lz
     *
     * @param param 参数
     * @return {@link RdfaResult}<{@link Long}>
     */
    @ApiOperation(value = "方案提交-编辑-lz")
    @PostMapping("/edit/commit")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<String> planEditCommit(@RequestBody
                                           @Validated(value = {CheckPlanEditSaveOrCommitParam.Commit.class, CheckPlanEditSaveOrCommitParam.Def.class})
                                           CheckPlanEditSaveOrCommitParam param) {
        CheckPlanEditSaveOrCommitCmd cmd = BeanMapperUtils.copyProperties(param, CheckPlanEditSaveOrCommitCmd.class);
        String key = String.format(RedisKeyEnum.PLAN_EDIT_SAVE_OR_COMMIT.getFuncPrefixKey(), cmd.getPlanId());
        SleuthCheckPlan plan = redisLock.syncHandle(key, () -> this.checkPlanAppService.editSaveOrCommit(cmd, true), "请求频繁，请稍后再试");
        return Resp.ok(plan.getPlanUniqueCode());
    }


    /**
     * 验证编辑-编辑-lz
     *
     * @param param 参数
     * @return {@link RdfaResult}<{@link Long}>
     */
    @ApiOperation(value = "验证编辑-编辑-lz")
    @PostMapping("/check/edit")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<PlanCheckEditVo> planCheckEdit(@RequestBody @Valid SingleParam<String> param) {
        return Resp.ok(BeanMapperUtils.copyProperties(this.checkPlanAppService.checkEdit(param.get()), PlanCheckEditVo.class));
    }


    @ApiOperation(value = "标准变更弹窗提示")
    @PostMapping("/standard/change/hint")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<ArrayList<StandardChangeHintVo>> standardChangeHint(@RequestBody @Valid StandardChangeHintParam standardChangeHintParam) {
        StandardChangeHintCmd standardChangeHintCmd = BeanMapperUtils.copyProperties(standardChangeHintParam, StandardChangeHintCmd.class);
        List<StandardChangeHintBo>standardChangeHint=checkPlanAppService.standardChangeHint(standardChangeHintCmd);
        List<StandardChangeHintVo> standardChangeHintVos = BeanMapperUtils.copyProperties(standardChangeHint, StandardChangeHintVo.class);
        return Resp.ok(standardChangeHintVos);
    }

    @ApiOperation(value = "将记录改为已阅")
    @PostMapping("/log/update")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<Boolean> updateLogReadFlag(@RequestBody @Valid SingleParam<String> platformStandardUniqueCode) {
     return Resp.ok(checkPlanAppService.updateLogReadFlag(platformStandardUniqueCode.get()));
    }

}
