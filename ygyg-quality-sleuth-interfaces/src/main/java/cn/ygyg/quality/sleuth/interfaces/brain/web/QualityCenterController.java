package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.CategoryBaseBo;
import cn.ygyg.quality.sleuth.application.model.bo.GoodsBatchProjectItemBo;
import cn.ygyg.quality.sleuth.application.model.cmd.HandleSampleItemCmd;
import cn.ygyg.quality.sleuth.application.service.api.QualityCenterAppService;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.GoodsBatchInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ItemSampleSearchBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ItemSampleSearchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ProBatchSearchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.TaskItemQueryCmd;
import cn.ygyg.quality.sleuth.interfaces.model.param.HandleSampleItemParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.ItemSampleSearchParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.ProBatchSearchParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.TaskItemQueryParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.*;
import io.swagger.annotations.ApiOperation;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;
import top.rdfa.timer.client.RdfaTimerClient;

import java.util.ArrayList;
import java.util.List;

/**
 *质控中心New
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/11 10:11
 *
 */
@RestController
@RequestMapping("/quality/center")
public class QualityCenterController {


    @Autowired
    QualityCenterAppService qualityCenterAppService;

    @ApiOperation("质控中心类目列表(suqingbo)")
    @PostMapping("/category/list")
    public RdfaResult<ArrayList<CategoryBaseVo>> projectCategoryList(@RequestBody SingleParam<Long> param){
        List<CategoryBaseBo> categoryBaseBoList = qualityCenterAppService.projectCategoryList(param.get());
        List<CategoryBaseVo> categoryBaseVos = BeanMapperUtils.copyProperties(categoryBaseBoList,CategoryBaseVo.class);
        return Resp.ok(categoryBaseVos);
    }


    @ApiOperation("质控中心列表(suqingbo)")
    @PostMapping("/list")
    public RdfaResult<PagedResultVo<GoodsBatchInfoVo>> search(@RequestBody ProBatchSearchParam param){
        PagedResultVo<GoodsBatchInfoBo> batchInfoBos = qualityCenterAppService.search(BeanMapperUtils.copyProperties(param,ProBatchSearchCmd.class));
        List<GoodsBatchInfoVo> goodsBatchInfoVos = BeanMapperUtils.copyProperties(batchInfoBos.getRecords(),GoodsBatchInfoVo.class);
        PagedResultVo pagedResultVo = PageConverter.pagedResult(goodsBatchInfoVos, batchInfoBos.getTotal(), param.getPageNum(), param.getPageSize());
        return Resp.ok(pagedResultVo);
    }

    @ApiOperation("质控项列表(suqingbo)")
    @PostMapping("/batch/item/list")
    public RdfaResult<ArrayList<GoodsBatchProjectItemVo>> listSearch(@RequestBody @Validated TaskItemQueryParam queryParam){
        TaskItemQueryCmd queryCmd = BeanMapperUtils.copyProperties(queryParam, TaskItemQueryCmd.class);
        List<GoodsBatchProjectItemBo> pagedResultVo = qualityCenterAppService.projectItem(queryCmd);
        List<GoodsBatchProjectItemVo> projectItemVos = BeanMapperUtils.copyProperties(pagedResultVo, GoodsBatchProjectItemVo.class);
        return Resp.ok(projectItemVos);
    }

    @ApiOperation("检测对象列表(suqingbo)")
    @PostMapping("/item/sample/list")
    public RdfaResult<PagedResultVo<ItemSampleSearchVo>> pageSearch(@RequestBody ItemSampleSearchParam param){
        PagedResultVo<ItemSampleSearchBo> pagedResultVo = qualityCenterAppService.searchSampleList(BeanMapperUtils.copyProperties(param, ItemSampleSearchCmd.class));
        List<ItemSampleSearchVo> searchVos = BeanMapperUtils.copyProperties(pagedResultVo.getRecords(),ItemSampleSearchVo.class);
        PagedResultVo pagedResultVo1 = PageConverter.pagedResult(searchVos, pagedResultVo.getTotal(), param.getPageNum(), param.getPageSize());
        return Resp.ok(pagedResultVo1);
    }

    @ApiOperation("处理不合格项(suqingbo)")
    @PostMapping("/item/handle")
    public RdfaResult doHandle(@RequestBody @Validated HandleSampleItemParam itemParam){
        qualityCenterAppService.handle(BeanMapperUtils.copyProperties(itemParam, HandleSampleItemCmd.class));
        return Resp.ok();
    }


    @ApiOperation("查询所有生产商(suqingbo)")
    @PostMapping("/all/enterprise")
    public RdfaResult<ArrayList<EnterpriseInfoVo>> selectAllEnterprise(@RequestBody SingleParam<String> singleParam){
        List<EnterpriseInfoBo> infoBos = qualityCenterAppService.selectAllEnterprise(singleParam.get());
        List<EnterpriseInfoVo> infoVos = BeanMapperUtils.copyProperties(infoBos,EnterpriseInfoVo.class);
        return Resp.ok(infoVos);
    }
}
