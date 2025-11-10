package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.application.service.api.CheckProjectAppService;
import cn.ygyg.quality.sleuth.application.service.api.PlatformStandardAppService;
import cn.ygyg.quality.sleuth.application.service.api.SleuthProjectAppService;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeItemRuleConditionEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseEquipmentBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlanNodeItemBo;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.PlanNode2Setting;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.CheckProjectSearchParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.ProjectPlanSearchParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.ProjectSelectedSaveParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.*;
import cn.ygyg.quality.sleuth.interfaces.model.param.ItemInfoParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.CheckRuleInfoVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.EnterpriseEquipmentInfoVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.PlatformStandardSettingVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.ProjectPlanSearchVo;
import com.google.common.collect.Lists;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.*;
import javax.validation.Valid;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.toCollection;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/3 18:03
 * @menu 供应商实例New
 */
@RestController
@RequestMapping("/brain/supplier/project")
public class SupplierProjectController {

    @Autowired
    private CheckProjectAppService checkProjectAppService;

    @Autowired
    private SleuthProjectAppService sleuthProjectAppService;

    @Autowired
    private PlatformStandardAppService platformStandardAppService;

    @ApiOperation(value = "供应商实例列表czy")
    @PostMapping("/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<CheckProjectSearchVo>> checkProjectSearch(@RequestBody CheckProjectSearchParam searchParam) {
        CheckProjectSearchCmd checkProjectSearchCmd = BeanMapperUtils.copyProperties(searchParam, CheckProjectSearchCmd.class);
        checkProjectSearchCmd.setType(YesOrNo._1.getCode());
        PagedResultVo<CheckProjectSearchBo> resultBos = checkProjectAppService.checkProjectSearch(checkProjectSearchCmd);
        List<CheckProjectSearchVo> checkProjectSearchVos = BeanMapperUtils.copyProperties(resultBos.getRecords(), CheckProjectSearchVo.class);
        return Resp.ok(PageConverter.pagedResult(checkProjectSearchVos, resultBos.getTotal(), searchParam.getPageNum(), searchParam.getPageSize()));
    }

    @ApiOperation(value = "设备详情-zjy")
    @PostMapping("/equipment/detail")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<EnterpriseEquipmentInfoVo> queryEquipmentDetails(@RequestBody SingleParam<Long> param) {
        EnterpriseEquipmentInfoBo equipmentInfoBo = checkProjectAppService.queryEquipmentDetails(param.get());
        EnterpriseEquipmentInfoVo equipmentInfoVo = BeanMapperUtils.copyProperties(equipmentInfoBo, EnterpriseEquipmentInfoVo.class);
        return Resp.ok(equipmentInfoVo);
    }

    /**
     * 根据企业id查询该企业设备信息
     *
     * @return {@link RdfaResult}<{@link ArrayList}<{@link EnterpriseEquipmentVo}>>
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "根据企业id查询该企业设备信息")
    @PostMapping("/equipment/list")
    public RdfaResult<ArrayList<EnterpriseEquipmentVo>> selectEquipmentsByEid(@RequestBody SingleParam<Long> param) {
        List<EnterpriseEquipmentBo> equList = this.checkProjectAppService.selectEquipmentsByEid(param.get());
        return Resp.ok(BeanMapperUtils.copyProperties(equList, EnterpriseEquipmentVo.class));
    }

    @ApiOperation(value = "供应商创建实例方案列表czy")
    @PostMapping("/plan/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<ProjectPlanSearchVo>> projectPlanSearch(@RequestBody @Valid ProjectPlanSearchParam param) {
        ProjectPlanSearchCmd projectPlanSearchCmd = BeanMapperUtils.copyProperties(param, ProjectPlanSearchCmd.class);
        PagedResultVo<ProjectPlanSearchBo> resultBos = checkProjectAppService.projectPlanSearch(projectPlanSearchCmd);
        List<ProjectPlanSearchVo> projectPlanSearchVos = BeanMapperUtils.copyProperties(resultBos.getRecords(), ProjectPlanSearchVo.class);
        return Resp.ok(PageConverter.pagedResult(projectPlanSearchVos, resultBos.getTotal(), param.getPageNum(), param.getPageSize()));

    }

    /**
     * 根据方案id、场景查询实测类型数据项
     *
     * @return {@link RdfaResult}<{@link ArrayList}<{@link PlanNodeItemVo}>>
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "根据方案id、场景查询实测类型数据项")
    @PostMapping("/plan/node/items")
    public RdfaResult<ArrayList<PlanNodeItemVo>> queryPlanNodeItems(@RequestBody SingleParam<Long> planId) {
        List<PlanNodeItemBo> itemBos = this.checkProjectAppService.queryPlanNodeItems(planId.get());
        if (CollectionUtils.isEmpty(itemBos)) return Resp.ok(Lists.newArrayList());
        Map<Long, List<PlanNodeItemBo>> mapBo = itemBos.stream().collect(Collectors.groupingBy(PlanNodeItemBo::getSceneId));
        List<PlanNodeItemVo> itemVos = Lists.newArrayList();
        for (Map.Entry<Long, List<PlanNodeItemBo>> entry : mapBo.entrySet()) {
            PlanNodeItemVo item = new PlanNodeItemVo();
            item.setSceneId(entry.getKey());
            //不为空，进行去重、过滤掉计划对比标准
            List<PlanNode2Setting> node2Settings = Lists.newArrayList();
            entry.getValue().stream().forEach(k -> {
                PlanNode2Setting planNode2Setting = JsonUtil.toBean(k.getRuleConfig(), PlanNode2Setting.class);
                node2Settings.add(planNode2Setting);
            });
            List<ItemRuleConfig> ruleConfigs = node2Settings.stream().flatMap(x -> x.getRuleConfigs().stream()).filter(k -> !(PlanNodeItemRuleConditionEnum.JHvsBZ.name().equals(k.getRuleConditionCode()))).collect(Collectors.toList());
            List<PlanNodeItemVo.NodeItem> nodeItemList = Lists.newArrayList();
            if (!CollectionUtils.isEmpty(ruleConfigs)) {
                ruleConfigs.forEach(k -> {
                    PlanNodeItemVo.NodeItem nodeItem = new PlanNodeItemVo.NodeItem();
                    nodeItem.setNodeItemName(k.getSzValueName());
                    nodeItem.setNodeItemId(k.getSzValueCode());
                    nodeItemList.add(nodeItem);
                });
            }
            item.setNodeItems(nodeItemList.stream().collect(
                    collectingAndThen(
                            toCollection(() -> new TreeSet<>(Comparator.comparing(PlanNodeItemVo.NodeItem::getNodeItemId))), ArrayList::new)
            ));
            itemVos.add(item);
        }
        return Resp.ok(itemVos);
    }

    @ApiOperation(value = "创建页面1查询基本信息czy")
    @PostMapping("/detail/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ProjectDetailVo> queryDetail(@RequestBody SingleParam<Long> projectId) {
        ProjectDetailBo projectDetailBo = checkProjectAppService.queryDetail(projectId.get());
        ProjectDetailVo projectDetailVo = BeanMapperUtils.copyProperties(projectDetailBo, ProjectDetailVo.class);
        return Resp.ok(projectDetailVo);
    }

    /**
     * 实例详情-基本+质控规则+物联设备(wxn)
     *
     * @param projectId 实例id
     * @return
     */
    @PostMapping("/detail")
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "实例详情-基本+质控规则+物联设备(wxn)")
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
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "实例详情-配置质控规则-查看质控规则(wxn)")
    public RdfaResult<CheckRuleInfoVo> getCheckConfig(@Valid @RequestBody SingleParam<Long> projectNodeSettingId) {
        CheckRuleInfoBo checkRuleInfoBo = sleuthProjectAppService.getCheckConfig(projectNodeSettingId.get());
        return Resp.ok(BeanMapperUtils.copyProperties(checkRuleInfoBo, CheckRuleInfoVo.class));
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

    @Authorize
    @PostMapping("/selected/save")
    @ApiOperation(value = "保存-sd")
    public RdfaResult<Long> save(@Valid @RequestBody ProjectSelectedSaveParam param) {
        this.checkProjectAppService.selectedSave(param.getProjectId(), param.getSelectedProjectNodeSettingIds(),true,YesOrNo._1.getCode());
        return Resp.ok();
    }

}
