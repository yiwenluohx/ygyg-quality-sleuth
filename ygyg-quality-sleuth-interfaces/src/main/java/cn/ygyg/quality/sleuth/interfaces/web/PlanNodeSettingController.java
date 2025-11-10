package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.quality.sleuth.application.model.bo.PlanItemNodeInfoBo;
import cn.ygyg.quality.sleuth.application.model.cmd.PlanNodeSettingCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.PlanNodeSettingItemCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.PlanNodeSettingModelCmd;
import cn.ygyg.quality.sleuth.application.service.api.PlanNodeSettingAppService;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeAchievePartyEnum;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeLevelEnum;
import cn.ygyg.quality.sleuth.interfaces.model.PlanNodeSettingDeleteParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.PlanItemInfoParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.PlanNodeSettingItemParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.PlanNodeSettingModelParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.PlanItemNodeInfoVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.PlanNodeSettingItemVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.PlanNodeSettingModelVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.PlanNodeSettingUAVo;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.validation.Valid;

/**
 * 方案配置New
 *
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午3:33
 * @menu 方案配置New
 */
@RestController
@RequestMapping("/plan/node/setting")
public class PlanNodeSettingController {

    @Autowired
    private PlanNodeSettingAppService planNodeSettingAppService;

    /**
     * 模块添加修改
     *
     * @return
     */
    @ApiOperation(value = "模块添加修改")
    @PostMapping("/model/addup")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<PlanNodeSettingUAVo> addOrUpdateByModel(@Valid @RequestBody PlanNodeSettingModelParam updateParam) {
        Pair<Long, Integer> longIntegerPair = planNodeSettingAppService.addOrUpdate(BeanMapperUtils.copyProperties(updateParam, PlanNodeSettingModelCmd.class));
        PlanNodeSettingUAVo planNodeSettingUAVo = new PlanNodeSettingUAVo();
        planNodeSettingUAVo.setGlobalLock(longIntegerPair.getRight());
        planNodeSettingUAVo.setPlanNodeSettingId(longIntegerPair.getLeft());
        return Resp.ok(planNodeSettingUAVo);

    }

    @ApiOperation(value = "模块展示")
    @PostMapping("/model/view")
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    public RdfaResult<PlanNodeSettingModelVo> modelView(@Valid @RequestBody SingleParam<Long> planNodeSettingId) {
        PlanNodeSettingCmd view = planNodeSettingAppService.view(planNodeSettingId.get(), PlanNodeLevelEnum.LEVEL_1.getLevel());
        PlanNodeSettingModelVo planNodeSettingModelVo = BeanMapperUtils.copyProperties(view, PlanNodeSettingModelVo.class);
        planNodeSettingModelVo.setAchievePartyName(PlanNodeAchievePartyEnum.descByCode(planNodeSettingModelVo.getAchieveParty()));
        return Resp.ok(planNodeSettingModelVo);
    }

    @ApiOperation(value = "测试")
    @GetMapping("/test")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult test(Long planNodeSettingId, String planNodeSettingName, Integer nodeLevel, Long planId, Long planNodeId, Boolean addVersionFlag) {
        planNodeSettingAppService.addItemSetting(planNodeSettingId, addVersionFlag, planNodeSettingName, nodeLevel, planId, planNodeId);
        return Resp.ok();
    }


    @ApiOperation(value = "质检项添加修改")
    @PostMapping("/item/addup")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<PlanNodeSettingUAVo> addOrUpdateByItem(@Valid @RequestBody PlanNodeSettingItemParam updateParam) {
        Pair<Long, Integer> longIntegerPair = planNodeSettingAppService.addOrUpdate(BeanMapperUtils.copyProperties(updateParam, PlanNodeSettingItemCmd.class));
        PlanNodeSettingUAVo planNodeSettingUAVo = new PlanNodeSettingUAVo();
        planNodeSettingUAVo.setGlobalLock(longIntegerPair.getRight());
        planNodeSettingUAVo.setPlanNodeSettingId(longIntegerPair.getLeft());
        return Resp.ok(planNodeSettingUAVo);
    }

    @ApiOperation(value = "质检项展示")
    @PostMapping("/item/view")
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    public RdfaResult<PlanItemNodeInfoVo> itemView(@Valid @RequestBody PlanItemInfoParam planItemInfoParam) {
        PlanItemNodeInfoBo planNodeInfoBo = planNodeSettingAppService.planSecondItemInfo(planItemInfoParam.getItemNodeSettingId(),planItemInfoParam.getModelNodeSettingId());
        PlanItemNodeInfoVo planItemNodeInfoVo = new PlanItemNodeInfoVo();
        planItemNodeInfoVo.setPlanNodeSettingItemVo(BeanMapperUtils.copyProperties(planNodeInfoBo.getPlanNodeSettingItemBo(), PlanNodeSettingItemVo.class));
        planItemNodeInfoVo.setPlanNodeSettingModelVo(BeanMapperUtils.copyProperties(planNodeInfoBo.getPlanNodeSettingModelBo(),PlanNodeSettingModelVo.class));
        return Resp.ok(planItemNodeInfoVo);
    }


    @ApiOperation(value = "删除")
    @PostMapping("/delete")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<Integer> delete(@Valid @RequestBody PlanNodeSettingDeleteParam deleteParam) {
        return Resp.ok(planNodeSettingAppService.delete(deleteParam.getPlanNodeSettingId(), deleteParam.getNodeLevel(), deleteParam.getGlobalLock()));
    }


}
