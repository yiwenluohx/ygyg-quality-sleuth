package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.BigDataSleuthHandler;
import cn.ygyg.quality.sleuth.application.model.bo.InvoiceDetailsBo;
import cn.ygyg.quality.sleuth.application.model.bo.OperationInfoBo;
import cn.ygyg.quality.sleuth.application.model.cmd.SupplyDetailCmd;
import cn.ygyg.quality.sleuth.application.service.api.AbnormalSynergiaAppService;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.GoodsApplyInfoParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.SupplyDetailParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.OperationInfoVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.SupplyDetailsVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2023/05/17 16:58
 * @menu 质量异常协同信息
 */
@RestController
@RequestMapping("/brain/synergia")
public class SupplierAbnormalSynergiaController {

    @Autowired
    AbnormalSynergiaAppService synergiaAppService;

    @Autowired
    BigDataSleuthHandler bigDataSleuthHandler;

    /**
     * 供货使用明细/收货信息
     *
     * @return
     */
    @ApiOperation(value = "供货使用明细/收货信息")
    @PostMapping("/supply/detail")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<SupplyDetailsVo>> supplyDetail(@Valid @RequestBody SupplyDetailParam supplyDetailParam) {
        SupplyDetailCmd supplyDetailCmd = BeanMapperUtils.copyProperties(supplyDetailParam, SupplyDetailCmd.class);
        PagedResultVo<InvoiceDetailsBo> pagedResultVo = synergiaAppService.supplyDetail(supplyDetailParam.getEid() == null ?
                LocalContext.getEid() : supplyDetailParam.getEid(), supplyDetailCmd);
        List<SupplyDetailsVo> supplyDetailsVos = BeanMapperUtils.copyProperties(pagedResultVo.getRecords(), SupplyDetailsVo.class);
        return Resp.ok(PageConverter.pagedResult(supplyDetailsVos, pagedResultVo.getTotal(), pagedResultVo.getPageNum(), pagedResultVo.getPageSize()));
    }

    /**
     * 运营信息/商品流向-商品应用信息(报警器)
     *
     * @return
     */
    @ApiOperation(value = "运营信息/商品流向-商品应用信息(报警器)")
    @PostMapping("/operation/info")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<OperationInfoVo>> operationInfo(@Valid @RequestBody GoodsApplyInfoParam param) {
        PagedResultVo<OperationInfoBo> pagedResultVo = bigDataSleuthHandler.alarmOperationList(param.getEid() == null ? LocalContext.getEid() : param.getEid(),
                param.getCategoryUniqueCodeList(), param.getEnnCodeList(), param.getBatchNoList(), param.getPageNum(), param.getPageSize());
        List<OperationInfoVo> operationInfoVos = BeanMapperUtils.copyProperties(pagedResultVo.getRecords(), OperationInfoVo.class);
        return Resp.ok(PageConverter.pagedResult(operationInfoVos, pagedResultVo.getTotal(), pagedResultVo.getPageNum(), pagedResultVo.getPageSize()));
    }

}
