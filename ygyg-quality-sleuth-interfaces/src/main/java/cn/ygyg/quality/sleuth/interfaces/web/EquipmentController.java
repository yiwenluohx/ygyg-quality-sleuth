package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.EnterpriseEquipmentInfoBo;
import cn.ygyg.quality.sleuth.application.model.bo.EnterpriseEquipmentListBo;
import cn.ygyg.quality.sleuth.common.enums.EquipmentTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.RedisKeyEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EquipmentListCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.EquipmentManageCmd;
import cn.ygyg.quality.sleuth.application.service.api.EnterpriseEquipmentAppService;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EquipmentUpdateCmd;
import cn.ygyg.quality.sleuth.core.domain.utils.RedisLock;
import cn.ygyg.quality.sleuth.interfaces.model.param.EquipmentInsertParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.EquipmentListParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.EquipmentManageParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.EquipmentUpdateParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.EnterpriseEquipmentInfoVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.EnterpriseEquipmentListVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.EquipmentListVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.validation.Valid;
import java.util.List;

/**
 * 设备管理
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/23 10:09
 * @menu 设备管理New
 */
@RestController
@RequestMapping("/equipment")
public class EquipmentController {

    @Autowired
    private EnterpriseEquipmentAppService enterpriseEquipmentAppService;
    @Autowired
    private RedisLock redisLock;

    @Authorize(type = Authorize.Type.OWNER, eid = "#eid")
    @ApiOperation(value = "平台运营--设备添加")
    @PostMapping("/enterprise/insert")
    public RdfaResult insertEquipment(@RequestBody @Validated EquipmentManageParam param) {
        EquipmentManageCmd equipmentManageCmd = BeanMapperUtils.copyProperties(param, EquipmentManageCmd.class);
        //设置设备类型为 平台
        equipmentManageCmd.setEquipmentType(EquipmentTypeEnum.PLATFORM.getCode());
        String key = String.format(RedisKeyEnum.EQUIPMENT_INSERT.getFuncPrefixKey(), LocalContext.getEid());
        return Resp.ok(redisLock.syncHandle(key, () -> enterpriseEquipmentAppService.insertInfo(equipmentManageCmd), "后台业务繁忙,请稍后进行"));
    }

    @Authorize(type = Authorize.Type.OWNER, eid = "#eid")
    @ApiOperation(value = "供应商--设备添加")
    @PostMapping("/supplier/insert")
    public RdfaResult supplierInsertEquipment(@RequestBody @Validated EquipmentInsertParam param) {
        EquipmentManageCmd equipmentManageCmd = BeanMapperUtils.copyProperties(param, EquipmentManageCmd.class);
        //设置设备类型为 企业
        equipmentManageCmd.setEquipmentType(EquipmentTypeEnum.ENTERPEISE.getCode());
        equipmentManageCmd.setEnterpriseId(LocalContext.getEid());
        String key = String.format(RedisKeyEnum.EQUIPMENT_INSERT.getFuncPrefixKey(), LocalContext.getEid());
        return Resp.ok(redisLock.syncHandle(key, () -> enterpriseEquipmentAppService.insertInfo(equipmentManageCmd), "后台业务繁忙,请稍后进行"));
    }

    @Authorize(type = Authorize.Type.OWNER, eid = "#eid")
    @ApiOperation(value = "设备详情")
    @PostMapping("/details")
    public RdfaResult<EnterpriseEquipmentInfoVo> queryEquipmentDetails(@RequestBody SingleParam<Long> enterpriseEquipmentId) {
        return Resp.ok(BeanMapperUtils.copyProperties(enterpriseEquipmentAppService.details(enterpriseEquipmentId.get()), EnterpriseEquipmentInfoVo.class));
    }

    @Authorize(type = Authorize.Type.OWNER, eid = "#eid")
    @ApiOperation(value = "平台运营--设备管理列表")
    @PostMapping("/platform/list")
    public RdfaResult<PagedResultVo<EquipmentListVo>> queryEnEqList(@RequestBody EquipmentListParam param) {
        EquipmentListCmd equipmentListCmd = BeanMapperUtils.copyProperties(param, EquipmentListCmd.class);
        PagedResultVo<EnterpriseEquipmentListBo> resultBo = enterpriseEquipmentAppService.queryEquipmentList(equipmentListCmd);
        List<EnterpriseEquipmentListVo> resultVos = BeanMapperUtils.copyProperties(resultBo.getRecords(), EnterpriseEquipmentListVo.class);
        return Resp.ok(PageConverter.pagedResult(resultVos, resultBo.getTotal(), resultBo.getPageNum(), resultBo.getPageSize()));
    }

    @Authorize(type = Authorize.Type.OWNER, eid = "#eid")
    @ApiOperation(value = "供应商--设备管理列表")
    @PostMapping("/supplier/list")
    public RdfaResult<PagedResultVo<EnterpriseEquipmentInfoVo>> querySupEnEqList(@RequestBody @Validated EquipmentListParam param) {
        EquipmentListCmd equipmentListCmd = BeanMapperUtils.copyProperties(param, EquipmentListCmd.class);
        PagedResultVo<EnterpriseEquipmentInfoBo> resultBo = enterpriseEquipmentAppService.queryEnterpriseEquipment(equipmentListCmd);
        List<EnterpriseEquipmentInfoVo> resultVos = BeanMapperUtils.copyProperties(resultBo.getRecords(), EnterpriseEquipmentInfoVo.class);
        return Resp.ok(PageConverter.pagedResult(resultVos, resultBo.getTotal(), resultBo.getPageNum(), resultBo.getPageSize()));
    }

    @Authorize(type = Authorize.Type.OWNER, eid = "#eid")
    @ApiOperation(value = "平台运营--设备信息修改")
    @PostMapping("/platform/update")
    public RdfaResult<Integer> platformUpdateInfo(@RequestBody @Valid EquipmentUpdateParam equipmentUpdateParam) {
        EquipmentUpdateCmd equipmentUpdateCmd = BeanMapperUtils.copyProperties(equipmentUpdateParam, EquipmentUpdateCmd.class);
        equipmentUpdateCmd.setEquipmentType(EquipmentTypeEnum.PLATFORM.getCode());
        return Resp.ok(enterpriseEquipmentAppService.updateEquipmentInfo(equipmentUpdateCmd));
    }

    @Authorize(type = Authorize.Type.OWNER, eid = "#eid")
    @ApiOperation(value = "供应商--设备信息修改")
    @PostMapping("/supplier/update")
    public RdfaResult<Integer> supplierUpdateInfo(@RequestBody @Valid EquipmentUpdateParam equipmentUpdateParam) {
        EquipmentUpdateCmd equipmentUpdateCmd = BeanMapperUtils.copyProperties(equipmentUpdateParam, EquipmentUpdateCmd.class);
        equipmentUpdateCmd.setEquipmentType(EquipmentTypeEnum.ENTERPEISE.getCode());
        return Resp.ok(enterpriseEquipmentAppService.updateEquipmentInfo(equipmentUpdateCmd));
    }
}
