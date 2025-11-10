package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.application.service.api.CheckProjectAppService;
import cn.ygyg.quality.sleuth.application.service.api.PlanNodeSettingAppService;
import cn.ygyg.quality.sleuth.application.service.api.PlatformStandardAppService;
import cn.ygyg.quality.sleuth.application.service.api.SleuthProjectAppService;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeAchievePartyEnum;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeLevelEnum;
import cn.ygyg.quality.sleuth.common.enums.RedisKeyEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.utils.RedisLock;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.*;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.*;
import cn.ygyg.quality.sleuth.interfaces.model.param.ItemInfoParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.PlanItemInfoParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.PlanItemNodeInfoVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.PlanNodeSettingItemVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.PlanNodeSettingModelVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.PlatformStandardSettingVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Objects;

/**
 * 质控实例New
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/3 19:31
 * @menu 质控实例New
 */
@RestController
@RequestMapping("/brain/project")
public class SleuthProjectController {

    @Autowired
    private SleuthProjectAppService sleuthProjectAppService;
    @Autowired
    private CheckProjectAppService checkProjectAppService;

    @Resource
    private RedisLock redisLock;

    @Autowired
    private PlanNodeSettingAppService planNodeSettingAppService;

    @Autowired
    private PlatformStandardAppService platformStandardAppService;

    /**
     * 实例停用
     *
     * @param projectId
     * @return
     */
    @ApiOperation("实例禁用(suqingbo)")
    @PostMapping("/disable")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult invalidProject(@RequestBody @Validated SingleParam<Long> projectId) {
        sleuthProjectAppService.disableProject(projectId.get(),YesOrNo._1.getCode());
        return Resp.ok();
    }


    @ApiOperation("实例删除(suqingbo)")
    @PostMapping("/delete")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult deleteProject(@RequestBody @Validated SingleParam<Long> projectId) {
        sleuthProjectAppService.deleteProject(projectId.get(),YesOrNo._1.getCode());
        return Resp.ok();
    }

    /**
     * 查看方案详情
     *
     * @param planUniqueCode
     * @return
     */
    @ApiOperation("方详情(suqingbo)")
    @PostMapping("/plan/detail")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ProjectPlanDetailVo> planDetail(@RequestBody @Validated SingleParam<String> planUniqueCode) {
        ProjectPlanDetailBo projectPlanDetailBo = sleuthProjectAppService.planDetail(planUniqueCode.get());
        return Resp.ok(BeanMapperUtils.copyProperties(projectPlanDetailBo, ProjectPlanDetailVo.class));
    }

    /**
     * 方案模块详情
     *
     * @param planNodeSettingId
     * @return
     */
    @ApiOperation(value = "方案模块详情(suqingbo)")
    @PostMapping("/plan/model/view")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PlanNodeSettingModelVo> planModelView(@Valid @RequestBody SingleParam<Long> planNodeSettingId) {
        PlanNodeSettingCmd view = planNodeSettingAppService.view(planNodeSettingId.get(), PlanNodeLevelEnum.LEVEL_1.getLevel());
        PlanNodeSettingModelVo planNodeSettingModelVo = BeanMapperUtils.copyProperties(view, PlanNodeSettingModelVo.class);
        if (Objects.nonNull(planNodeSettingModelVo)) {
            planNodeSettingModelVo.setAchievePartyName(PlanNodeAchievePartyEnum.descByCode(planNodeSettingModelVo.getAchieveParty()));
        }
        return Resp.ok(planNodeSettingModelVo);
    }

    /**
     * 方案质检项展示
     *
     * @param param
     * @return
     */
    @ApiOperation(value = "方案质检项展示(suqingbo)")
    @PostMapping("/plan/item/view")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PlanItemNodeInfoVo> planItemView(@Valid @RequestBody PlanItemInfoParam param) {
        PlanItemNodeInfoBo planNodeInfoBo = planNodeSettingAppService.planSecondItemInfo(param.getItemNodeSettingId(),param.getModelNodeSettingId());
        PlanItemNodeInfoVo planItemNodeInfoVo = new PlanItemNodeInfoVo();
        planItemNodeInfoVo.setPlanNodeSettingItemVo(BeanMapperUtils.copyProperties(planNodeInfoBo.getPlanNodeSettingItemBo(), PlanNodeSettingItemVo.class));
        planItemNodeInfoVo.setPlanNodeSettingModelVo(BeanMapperUtils.copyProperties(planNodeInfoBo.getPlanNodeSettingModelBo(),PlanNodeSettingModelVo.class));
        return Resp.ok(planItemNodeInfoVo);
    }

    /**
     * 节点规则配置
     *
     * @param param
     * @return
     */
    @ApiOperation("实例规则保存(suqingbo)")
    @PostMapping("/node/config")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult projectNodeConfig(@RequestBody @Validated ProjectNodeConfigParam param) {
        sleuthProjectAppService.saveConfig(BeanMapperUtils.copyProperties(param, ProjectNodeConfigCmd.class));
        return Resp.ok();
    }


    /**
     * 第一步保存(sd)
     *
     * @param sleuthProjectInitParam
     * @return
     */
    @PostMapping("/step1/init")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<Long> init(@RequestBody @Validated SleuthProjectInitParam sleuthProjectInitParam) {
        Long projectId = sleuthProjectAppService.init(BeanMapperUtils.copyProperties(sleuthProjectInitParam, SleuthProjectInitCmd.class), YesOrNo._1.getCode());
        return Resp.ok(projectId);
    }

    /**
     * 编辑(sd)
     *
     * @param projectId
     * @return
     */
    @PostMapping("/edit")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<Long> edit(@RequestBody @Valid SingleParam<Long> projectId) {
        return Resp.ok(sleuthProjectAppService.edit(projectId.get(),YesOrNo._1.getCode()));
    }

    /**
     * 实例质检项展示(sd)
     *
     * @param projectNodeSettingId
     * @return
     */
    @ApiOperation(value = "质检项展示")
    @PostMapping("/item/view")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ProjectNodeSettingItemVo> itemView(@Valid @RequestBody SingleParam<Long> projectNodeSettingId) {
        ProjectNodeSettingItemBo projectNodeSettingItemBo = sleuthProjectAppService.viewItem(projectNodeSettingId.get());
        return Resp.ok(BeanMapperUtils.copyProperties(projectNodeSettingItemBo, ProjectNodeSettingItemVo.class));
    }

    /**
     * 物联设备保存 - lz
     *
     * @param param 参数
     * @return {@link RdfaResult}<{@link ProjectInfoVo}>
     */
    @Authorize
    @PostMapping("/iot/save")
    @ApiOperation(value = "物联设备保存-lz")
    public RdfaResult<Long> iotSave(@Valid @RequestBody ProjectIotSaveParam param) {
        ProjectIotSaveCmd cmd = BeanMapperUtils.copyProperties(param, ProjectIotSaveCmd.class);
        long id = this.checkProjectAppService.iotNodeSave(cmd);
        return Resp.ok(id);
    }

    /**
     * 实例发布-lz
     *
     * @param param 参数
     * @return {@link RdfaResult}<{@link ProjectInfoVo}>
     */
    @Authorize
    @PostMapping("/publish")
    @ApiOperation(value = "实例发布-lz")
    public RdfaResult<Long> projectPublish(@Valid @RequestBody ProjectPublishParam param) {
        ProjectPublishCmd cmd = BeanMapperUtils.copyProperties(param, ProjectPublishCmd.class);
        cmd.setSource(YesOrNo._1.getCode());
        String key = String.format(RedisKeyEnum.PROJECT_PUBLISH.getFuncPrefixKey(), param.getProjectId());
        Long id = redisLock.syncHandle(key, () -> this.checkProjectAppService.publish(cmd), "请求频繁，请稍后再试");
        return Resp.ok(id);
    }

    /**
     * 通过实例noteSettingId查询 整个树信息
     *
     * @param nodeSettingId
     * @return
     */
    @Authorize
    @PostMapping("/tree")
    @ApiOperation(value = "实例树信息")
    public RdfaResult<ProjectTreeVo> projectTree(@Valid @RequestBody SingleParam<Long> nodeSettingId) {
        ProjectTreeBo projectTreeBo = sleuthProjectAppService.queryProjectSettingInfo(nodeSettingId.get());
        ProjectTreeVo projectTreeVo = BeanMapperUtils.copyProperties(projectTreeBo, ProjectTreeVo.class);
        return Resp.ok(projectTreeVo);
    }

    /**
     * 通过实例noteSettingId查询节点路径信息
     *
     * @param nodeSettingId
     * @return
     */
    @Authorize
    @PostMapping("/path")
    @ApiOperation(value = "实例路径信息")
    public RdfaResult<ProjectPathVo> projectPath(@Valid @RequestBody SingleParam<Long> nodeSettingId) {
        ProjectPathBo projectPathBo = sleuthProjectAppService.queryProjectPath(nodeSettingId.get());
        ProjectPathVo projectPathVo = BeanMapperUtils.copyProperties(projectPathBo, ProjectPathVo.class);
        return Resp.ok(projectPathVo);
    }

    /**
     * 查看标准值
     *
     * @param itemInfoParam
     * @return
     */
    @ApiOperation(value = "查看标准值-zjy")
    @PostMapping("/item/info")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<PlatformStandardSettingVo> queryStandardItemInfo(@RequestBody @Valid ItemInfoParam itemInfoParam) {
        ItemInfoCmd itemInfoCmd=BeanMapperUtils.copyProperties(itemInfoParam,ItemInfoCmd.class);
        PlatformStandardSettingBo platformStandardSettingBo = platformStandardAppService.queryStandardItemInfo(itemInfoCmd);
        PlatformStandardSettingVo platformStandardSettingVo = BeanMapperUtils.copyProperties(platformStandardSettingBo, PlatformStandardSettingVo.class);
        return Resp.ok(platformStandardSettingVo);
    }



    @ApiOperation(value = "企业授权")
    @PostMapping("/enterprise/auth")
    public RdfaResult enterpriseAuth(@RequestBody EntAuthParam authParam){
        String key = String.format(RedisKeyEnum.ENT_AUTH_CONTRACT_SIGN.getFuncPrefixKey(), authParam.getEnterpriseId());
        Long id = redisLock.syncHandle(key,()->sleuthProjectAppService.enterpriseAuth(authParam,Boolean.FALSE),"请求频繁，请稍后再试");
        return Resp.ok(id);
    }
}
