package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.application.service.api.CheckProjectAppService;
import cn.ygyg.quality.sleuth.application.service.api.QualityCenterAppService;
import cn.ygyg.quality.sleuth.application.service.api.SleuthProjectAppService;
import cn.ygyg.quality.sleuth.common.enums.RedisKeyEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseInfoBo;
import cn.ygyg.quality.sleuth.core.domain.utils.RedisLock;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.CheckProjectSearchParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.ProjectPublishParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.ProjectSelectedSaveParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.CheckProjectSearchVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.ProjectInfoVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.ProjectNodeSettingItemVo;
import cn.ygyg.quality.sleuth.interfaces.model.param.PlatformProjectInitParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.PlatformProjectPlanSearchParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.CheckRuleInfoVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.EnterpriseEquipmentInfoVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.EnterpriseInfoVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.ProjectPlanSearchVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 * 平台实例New
 *
 * @author sd
 * @version 1.0.0
 * @date: 2022/12/3 19:31
 */
@RestController
@RequestMapping("/platform/project")
public class PlatformProjectController {

    @Autowired
    private SleuthProjectAppService sleuthProjectAppService;
    @Autowired
    private CheckProjectAppService checkProjectAppService;

    @Autowired
    private RedisLock redisLock;
    @Autowired
    QualityCenterAppService qualityCenterAppService;

    /**
     * 质检项展示(sd)
     *
     * @param projectNodeSettingId
     * @return
     */
    @ApiOperation(value = "质检项展示(sd)")
    @PostMapping("/item/view")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ProjectNodeSettingItemVo> itemView(@Valid @RequestBody SingleParam<Long> projectNodeSettingId) {
        ProjectNodeSettingItemBo projectNodeSettingItemBo = sleuthProjectAppService.viewItem(projectNodeSettingId.get());
        return Resp.ok(BeanMapperUtils.copyProperties(projectNodeSettingItemBo, ProjectNodeSettingItemVo.class));
    }

    @ApiOperation(value = "设备详情-zjy")
    @PostMapping("/equipment/detail")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<EnterpriseEquipmentInfoVo> queryEquipmentDetails(@RequestBody SingleParam<Long> param) {
        EnterpriseEquipmentInfoBo equipmentInfoBo = checkProjectAppService.queryEquipmentDetails(param.get());
        EnterpriseEquipmentInfoVo equipmentInfoVo = BeanMapperUtils.copyProperties(equipmentInfoBo, EnterpriseEquipmentInfoVo.class);
        return Resp.ok(equipmentInfoVo);
    }

    @ApiOperation(value = "平台实例列表czy")
    @PostMapping("/search")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<PagedResultVo<CheckProjectSearchVo>> checkProjectSearch(@RequestBody CheckProjectSearchParam searchParam) {
        CheckProjectSearchCmd checkProjectSearchCmd = BeanMapperUtils.copyProperties(searchParam, CheckProjectSearchCmd.class);
        checkProjectSearchCmd.setType(YesOrNo._0.getCode());
        PagedResultVo<CheckProjectSearchBo> resultBos = checkProjectAppService.checkProjectSearch(checkProjectSearchCmd);
        List<CheckProjectSearchVo> checkProjectSearchVos = BeanMapperUtils.copyProperties(resultBos.getRecords(), CheckProjectSearchVo.class);
        return Resp.ok(PageConverter.pagedResult(checkProjectSearchVos, resultBos.getTotal(), searchParam.getPageNum(), searchParam.getPageSize()));

    }

    /**
     * 实例详情-基本+质控规则+物联设备(wxn)
     *
     * @param projectId 实例id
     * @return
     */
    @PostMapping("/detail")
    @ApiOperation(value = "实例详情-基本+质控规则+物联设备(wxn)")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ProjectInfoVo> getProjectInfo(@Valid @RequestBody SingleParam<Long> projectId) {
        ProjectDetailCmd param=new ProjectDetailCmd();
        param.setProjectId(projectId.get());
        param.setUserType(YesOrNo._0.getCode());
        ProjectInfoBo projectInfoBo = sleuthProjectAppService.getProjectInfo(param);
        return Resp.ok(BeanMapperUtils.copyProperties(projectInfoBo, ProjectInfoVo.class));
    }

    /**
     * 实例详情-配置质控规则-查看质控规则(wxn)
     *
     * @param projectNodeSettingId 节点id
     * @return
     */
    @PostMapping("/check/config/get")
    @ApiOperation(value = "实例详情-配置质控规则-查看质控规则(wxn)")
    public RdfaResult<CheckRuleInfoVo> getCheckConfig(@Valid @RequestBody SingleParam<Long> projectNodeSettingId) {
        CheckRuleInfoBo checkRuleInfoBo = sleuthProjectAppService.getCheckConfig(projectNodeSettingId.get());
        return Resp.ok(BeanMapperUtils.copyProperties(checkRuleInfoBo, CheckRuleInfoVo.class));
    }


    /**
     * 实例发布-lz
     *
     * @param param 参数
     * @return {@link RdfaResult}<{@link ProjectInfoVo}>
     */
    @PostMapping("/publish")
    @ApiOperation(value = "实例发布-sd")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<Long> projectPublish(@Valid @RequestBody ProjectPublishParam param) {
        ProjectPublishCmd cmd = BeanMapperUtils.copyProperties(param, ProjectPublishCmd.class);
        cmd.setSource(YesOrNo._0.getCode());
        String key = String.format(RedisKeyEnum.PROJECT_PUBLISH.getFuncPrefixKey(), param.getProjectId());
        Long id = redisLock.syncHandle(key, () -> this.checkProjectAppService.publish(cmd), "请求频繁，请稍后再试");
        return Resp.ok(id);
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
        return Resp.ok(sleuthProjectAppService.edit(projectId.get(),YesOrNo._0.getCode()));
    }


    @Authorize
    @PostMapping("/selected/save")
    @ApiOperation(value = "保存-sd")
    public RdfaResult<Long> save(@Valid @RequestBody ProjectSelectedSaveParam param) {
        this.checkProjectAppService.selectedSave(param.getProjectId(), param.getSelectedProjectNodeSettingIds(),true,YesOrNo._0.getCode());
        return Resp.ok();
    }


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
        sleuthProjectAppService.disableProject(projectId.get(),YesOrNo._0.getCode());
        return Resp.ok();
    }


    @ApiOperation("实例删除(suqingbo)")
    @PostMapping("/delete")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult deleteProject(@RequestBody @Validated SingleParam<Long> projectId) {
        sleuthProjectAppService.deleteProject(projectId.get(),YesOrNo._0.getCode());
        return Resp.ok();
    }

    /**
     * 创建项目步骤1
     *
     * @return {@link RdfaResult}<{@link Long}>
     */
    @PostMapping("/step1/init")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<Long> createProjectStep1(@RequestBody @Valid PlatformProjectInitParam param) {
        SleuthProjectInitCmd cmd = BeanMapperUtils.copyProperties(param, SleuthProjectInitCmd.class);
        Long projectId = sleuthProjectAppService.init(cmd, YesOrNo._0.getCode());
        return Resp.ok(projectId);
    }

    @ApiOperation(value = "供应商创建实例方案列表lz")
    @PostMapping("/plan/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<ProjectPlanSearchVo>> projectPlanSearch(@RequestBody @Valid PlatformProjectPlanSearchParam param) {
        PagedResultVo<ProjectPlanSearchBo> bos = checkProjectAppService.projectPlanSearch(BeanMapperUtils.copyProperties(param, ProjectPlanSearchCmd.class));
        List<ProjectPlanSearchVo> projectPlanSearchVos = BeanMapperUtils.copyProperties(bos.getRecords(), ProjectPlanSearchVo.class);
        return Resp.ok(PageConverter.pagedResult(projectPlanSearchVos, bos.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    @ApiOperation("查询所有生产商(suqingbo)")
    @PostMapping("/all/enterprise")
    public RdfaResult<ArrayList<EnterpriseInfoVo>> selectAllEnterprise(@RequestBody SingleParam<String> singleParam){
        List<EnterpriseInfoBo> infoBos = qualityCenterAppService.selectAllEnterprise(singleParam.get());
        List<EnterpriseInfoVo> infoVos = BeanMapperUtils.copyProperties(infoBos,EnterpriseInfoVo.class);
        return Resp.ok(infoVos);
    }



    @ApiOperation("查询实例所有企业")
    @PostMapping("/all/link/enterprise")
    public RdfaResult<ArrayList<EnterpriseInfoVo>> selectProjectLinkEnterprise(){
        List<EnterpriseInfoBo> infoBos = qualityCenterAppService.selectAllProjectEnterprise();
        List<EnterpriseInfoVo> infoVos = BeanMapperUtils.copyProperties(infoBos,EnterpriseInfoVo.class);
        return Resp.ok(infoVos);
    }
}
