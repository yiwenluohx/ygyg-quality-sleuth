package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.BigDataSleuthHandler;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckPlanSearchCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.ProjectHandleCmd;
import cn.ygyg.quality.sleuth.application.service.api.CheckPlanAppService;
import cn.ygyg.quality.sleuth.application.service.api.SleuthProjectAppService;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.CheckPlanSearchVo;
import cn.ygyg.quality.sleuth.interfaces.model.param.CheckPlanSearchParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.IotSceneItemsParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.*;
import cn.ygyg.quality.sleuth.interfaces.model.vo.*;
import com.google.common.collect.Lists;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.StringUtils;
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
import java.util.stream.Collectors;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/29 14:48
 * @menu 全链方案相关接口New
 */
@RestController
@RequestMapping("/check/plan")
public class CheckPlanController {

    @Autowired
    private CheckPlanAppService checkPlanAppService;
    @Autowired
    private BigDataSleuthHandler bigDataSleuthHandler;

    @Autowired
    private SleuthProjectAppService sleuthProjectAppService;

    @ApiOperation(value = "方案-列表（分页）")
    @PostMapping("/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<CheckPlanSearchVo>> searchCheckPlanList(@RequestBody CheckPlanSearchParam checkPlanSearchParam) {
        CheckPlanSearchCmd checkPlanSearchCmd = BeanMapperUtils.copyProperties(checkPlanSearchParam, CheckPlanSearchCmd.class);
        PagedResultVo<CheckPlanSearchBo> resultBo = checkPlanAppService.searchCheckPlanList(checkPlanSearchCmd);
        List<CheckPlanSearchVo> checkPlanSearchVo = BeanMapperUtils.copyProperties(resultBo.getRecords(), CheckPlanSearchVo.class);
        return Resp.ok(PageConverter.pagedResult(checkPlanSearchVo, resultBo.getTotal(), checkPlanSearchParam.getPageNum(), checkPlanSearchParam.getPageSize()));
    }

    @ApiOperation(value = "方案-指标项下拉列表")
    @PostMapping("/standard/item/query")
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    public RdfaResult<ArrayList<StandardItemGroupVo>> queryStandardItemList(@RequestBody @Valid SingleParam<String> standardUniqueCode) {
        List<StandardItemGroupBo> standardInfoBoList = checkPlanAppService.queryStandardItemList(standardUniqueCode.get());
        List<StandardItemGroupVo> standardInfoVos = BeanMapperUtils.copyProperties(standardInfoBoList, StandardItemGroupVo.class);
        return Resp.ok(standardInfoVos);
    }

    @ApiOperation(value = "方案-实测项下拉列表")
    @PostMapping("/actual/inspection/items")
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    public RdfaResult<ArrayList<StandardItemVo>> actualInspectionItems(@RequestBody @Valid SingleParam<String> categoryUniqueCode) {
        List<StandardItemBo> standardItemBos = bigDataSleuthHandler.queryCheckItem(categoryUniqueCode.get());

        return Resp.ok(BeanMapperUtils.copyProperties(standardItemBos, StandardItemVo.class));
    }

    @ApiOperation(value = "方案-计划项下拉列表")
    @PostMapping("/production/plan")
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    public RdfaResult<ArrayList<CommonVo>> queryProductionPlanOptEnums() {
        List<CommonVo> list = new ArrayList();
        for (ProductionPlanOptEnums productionPlanOptEnums : ProductionPlanOptEnums.values()) {
            CommonVo commonVo = new CommonVo();
            commonVo.setDesc(productionPlanOptEnums.getDesc());
            commonVo.setOpt(productionPlanOptEnums.getOpt());
            list.add(commonVo);
        }
        return Resp.ok(list);
    }

    @ApiOperation(value = "方案-模块实施方下拉列表")
    @PostMapping("/node/achieve/party")
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    public RdfaResult<ArrayList<CommonVo>> queryPlanNodeAchievePartyEnum() {
        List<CommonVo> list = new ArrayList();
        for (PlanNodeAchievePartyEnum planNodeAchievePartyEnum : PlanNodeAchievePartyEnum.values()) {
            CommonVo commonVo = new CommonVo();
            commonVo.setDesc(planNodeAchievePartyEnum.getDesc());
            commonVo.setOpt(planNodeAchievePartyEnum.name());
            commonVo.setCode(planNodeAchievePartyEnum.getCode());
            list.add(commonVo);
        }
        return Resp.ok(list);
    }

    @ApiOperation(value = "方案-条件类型下拉列表")
    @PostMapping("/condition/types")
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    public RdfaResult<ArrayList<CommonVo>> queryConditionTypesEnum() {
        List<CommonVo> list = new ArrayList();
        for (PlanNodeItemRuleConditionEnum planNodeItemRuleConditionEnum : PlanNodeItemRuleConditionEnum.values()) {
            CommonVo commonVo = new CommonVo();
            commonVo.setDesc(planNodeItemRuleConditionEnum.getDesc());
            commonVo.setOpt(planNodeItemRuleConditionEnum.name());
            list.add(commonVo);
        }
        return Resp.ok(list);
    }

    @ApiOperation(value = "方案-逻辑运算下拉列表")
    @PostMapping("/operator")
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    public RdfaResult<ArrayList<CommonVo>> queryOperatorEnum() {
        List<CommonVo> list = new ArrayList();
        for (OperatorEnum operatorEnum : OperatorEnum.values()) {
            CommonVo commonVo = new CommonVo();
            commonVo.setDesc(operatorEnum.name());
            commonVo.setOpt(operatorEnum.name());
            list.add(commonVo);
        }
        return Resp.ok(list);
    }

    @ApiOperation(value = "待生效方案删除")
    @PostMapping("/delete")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<Long> delSleuthPlan(@RequestBody @Valid SingleParam<Long> param) {
        //执行删除操作
        checkPlanAppService.deletePlan(param.get());
        return Resp.ok(param.get());
    }

    @ApiOperation(value = "方案-来源下拉列表")
    @PostMapping("/source")
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    public RdfaResult<ArrayList<CommonVo>> querySourceEnum(@RequestBody @Validated SingleParam<Integer> achieveParty) {
        List<CommonVo> list = new ArrayList();
        int achievePartyValue = achieveParty.get();
        if(achievePartyValue == PlanNodeAchievePartyEnum.CGS.getCode()){
            CommonVo commonVo = new CommonVo();
            commonVo.setDesc(DetectSourceTypeEnum.OPERATION_IOT.getDesc());
            commonVo.setOpt(DetectSourceTypeEnum.OPERATION_IOT.name());
            list.add(commonVo);
        } else if(achievePartyValue == PlanNodeAchievePartyEnum.YGS.getCode()){
            list = Lists.newArrayList(DetectSourceTypeEnum.PROD_PLAN,DetectSourceTypeEnum.PROD_IOT)
                    .stream().map(x->{
                CommonVo commonVo = new CommonVo();
                commonVo.setDesc(x.getDesc());
                commonVo.setOpt(x.name());
                return commonVo;
            }).collect(Collectors.toList());
        }
        return Resp.ok(list);
    }

    /**
     * 方案iot场景
     *
     * @param param
     * @return
     */
    @ApiOperation(value = "方案iot场景")
    @PostMapping("/iot/scene")
    public RdfaResult<ArrayList<PlanControlSceneVo>> planControlScene(@Validated @RequestBody SceneParam param) {
        String remark = StringUtils.equals(param.getSceneType(),DetectSourceTypeEnum.PROD_IOT.name()) ? "1" : "2";
        List<PlanControlSceneBo> sceneBos = bigDataSleuthHandler.selectCheckSceneByCategoryCode(param.getCategoryUniqueCode(),remark);
        List<PlanControlSceneVo> sceneVos = BeanMapperUtils.copyProperties(sceneBos, PlanControlSceneVo.class);
        return Resp.ok(sceneVos);
    }


    /**
     * 方案iot场景检测项
     *
     * @param param
     * @return
     */
    @ApiOperation(value = "方案iot场景检测项")
    @PostMapping("/iot/scene/items")
    public RdfaResult<ArrayList<StandardItemVo>> planControlScene(@Validated @RequestBody IotSceneItemsParam param) {
        String remark = StringUtils.equals(param.getSceneType(),DetectSourceTypeEnum.PROD_IOT.name()) ? "1" : "2";
        List<StandardItemBo> itemBos = bigDataSleuthHandler.checkItemBySceneCode(param.getCategoryUniqueCode(), param.getScenarioCode(),remark);
        List<StandardItemVo> itemVos = BeanMapperUtils.copyProperties(itemBos, StandardItemVo.class);
        return Resp.ok(itemVos);
    }

    @ApiOperation(value = "方案-模块类型下拉列表")
    @PostMapping("/module/type")
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    public RdfaResult<ArrayList<CommonVo>> queryModuleTypeEnum() {
        List<CommonVo> list = new ArrayList();
        for (CheckNodeTypeEnum operatorEnum : CheckNodeTypeEnum.values()) {
            CommonVo commonVo = new CommonVo();
            if (operatorEnum.getCode() == CheckNodeTypeEnum.ENN_CODE.getCode()) {
                commonVo.setDesc("成品生产质控");
                commonVo.setCode(operatorEnum.getCode());
                commonVo.setAchieveType(ProjectAchievePartyEnum.YGS.getCode());
                commonVo.setOpt("生产商");
            }
            if (operatorEnum.getCode() == CheckNodeTypeEnum.HALF.getCode()) {
                commonVo.setDesc("原材料/元器件产前质控");
                commonVo.setCode(operatorEnum.getCode());
                commonVo.setAchieveType(ProjectAchievePartyEnum.YGS.getCode());
                commonVo.setOpt("生产商");
            }
            if(operatorEnum.getCode() == CheckNodeTypeEnum.OPERATE.getCode()){
                commonVo.setDesc("成品安装运营质控");
                commonVo.setCode(operatorEnum.getCode());
                commonVo.setAchieveType(ProjectAchievePartyEnum.CGS.getCode());
                commonVo.setOpt(ProjectAchievePartyEnum.CGS.getDesc());
            }
            if (operatorEnum.getCode() != CheckNodeTypeEnum.NON.getCode()) {
                list.add(commonVo);
            }
        }
        return Resp.ok(list);
    }

    /**
     * 方案关联实例列表
     *
     * @param param
     * @return
     */
    @ApiOperation("方案关联的实例列表")
    @PostMapping("/linked/project")
    public RdfaResult<PagedResultVo<LinkedProjectInfoVo>> linkProjectList(@Validated @RequestBody PlanLinkedProjectParam param) {
        param.setPageSize(10);
        PagedResultVo<LinkedProjectInfoBo> pagedResultVo = sleuthProjectAppService.linkedProject(param);
        List<LinkedProjectInfoVo> infoVos = BeanMapperUtils.copyProperties(pagedResultVo.getRecords(), LinkedProjectInfoVo.class);
        return Resp.ok(PageConverter.pagedResult(infoVos, pagedResultVo.getTotal(), param.getPageNum(), param.getPageSize()));
    }


    /**
     * 方案关联的实例批量发布
     * @return
     */
    @ApiOperation("实例批量发布")
    @PostMapping("/project/batch/publish")
    public RdfaResult batchHandle(@RequestBody @Valid ProjectHandleParam param){
        sleuthProjectAppService.autoCreateProject(BeanMapperUtils.copyProperties(param, ProjectHandleCmd.class));
        return Resp.ok();
    }


}
