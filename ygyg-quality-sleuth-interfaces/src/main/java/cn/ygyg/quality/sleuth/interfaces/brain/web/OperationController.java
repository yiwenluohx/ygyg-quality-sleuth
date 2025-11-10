package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.OperationDetailBo;
import cn.ygyg.quality.sleuth.application.model.bo.OperationItemBo;
import cn.ygyg.quality.sleuth.application.model.bo.OperationSearchBo;
import cn.ygyg.quality.sleuth.application.model.bo.ProjectItemBo;
import cn.ygyg.quality.sleuth.application.model.cmd.OperationDetailCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.OperationSearchCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.ProjectItemQueryCmd;
import cn.ygyg.quality.sleuth.application.service.api.OperationAppService;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.OperationItemParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.OperationItemVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.OperationDetailParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.OperationSearchParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.ProjectItemQueryParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.OperationDetailVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.OperationSearchVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.ProjectItemVo;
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
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/28 9:52
 * @menu 运营阶段平台运营相关接口
 */
@RestController
@RequestMapping("/operation")
public class OperationController {

    @Autowired
    private OperationAppService operationAppService;


    @ApiOperation("运营阶段一级列表-chenzhongyu")
    @PostMapping("/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<OperationSearchVo>> operationSearch(@Valid @RequestBody OperationSearchParam param) {
        OperationSearchCmd operationSearchCmd = BeanMapperUtils.copyProperties(param, OperationSearchCmd.class);
        PagedResultVo<OperationSearchBo> boPagedResultVo = operationAppService.operationSearch(operationSearchCmd);
        List<OperationSearchVo> operationSearchVos = BeanMapperUtils.copyProperties(boPagedResultVo.getRecords(), OperationSearchVo.class);
        return Resp.ok(PageConverter.pagedResult(operationSearchVos, boPagedResultVo.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    @ApiOperation("运营阶段二级列表-chenzhongyu")
    @PostMapping("/project/item/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<ProjectItemVo>> projectItemQuery(@Valid @RequestBody ProjectItemQueryParam param) {
        ProjectItemQueryCmd projectItemQueryCmd = BeanMapperUtils.copyProperties(param, ProjectItemQueryCmd.class);
        List<ProjectItemBo> projectItemQuery = operationAppService.projectItemQuery(projectItemQueryCmd);
        List<ProjectItemVo> projectItemVos = BeanMapperUtils.copyProperties(projectItemQuery, ProjectItemVo.class);
        return Resp.ok(projectItemVos);
    }

    @ApiOperation("运营阶段三级列表-chenzhongyu")
    @PostMapping("/item/info/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<OperationItemVo>> projectItemInfoSearch(@Valid @RequestBody OperationItemParam param) {
        ProjectItemQueryCmd projectItemQueryCmd = BeanMapperUtils.copyProperties(param, ProjectItemQueryCmd.class);
        PagedResultVo<OperationItemBo> projectItemQuery = operationAppService.projectItemInfoSearch(projectItemQueryCmd);
        List<OperationItemVo> projectItemVos = BeanMapperUtils.copyProperties(projectItemQuery.getRecords(), OperationItemVo.class);
        return Resp.ok(PageConverter.pagedResult(projectItemVos, projectItemQuery.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    @ApiOperation("运营阶段--详情信息列表-zhangjiyuan")
    @PostMapping("/item/detail/list")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<OperationDetailVo> queryOperationDetailList(@Valid @RequestBody OperationDetailParam param) {
        OperationDetailCmd operationDetailCmd = BeanMapperUtils.copyProperties(param, OperationDetailCmd.class);
        OperationDetailBo operationDetailBo = operationAppService.queryOperationDetail(operationDetailCmd);
        OperationDetailVo operationDetailVo = BeanMapperUtils.copyProperties(operationDetailBo, OperationDetailVo.class);
        return Resp.ok(operationDetailVo);
    }

    @ApiOperation("运营阶段--详情三级列表-zhangjiyuan")
    @PostMapping("/item/detail/three")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<OperationItemVo>> queryOperationDetail(@Valid @RequestBody OperationItemParam param) {
        ProjectItemQueryCmd projectItemQueryCmd = BeanMapperUtils.copyProperties(param, ProjectItemQueryCmd.class);
        PagedResultVo<OperationItemBo> projectItemQuery = operationAppService.detailItemInfoSearch(projectItemQueryCmd);
        List<OperationItemVo> projectItemVos = BeanMapperUtils.copyProperties(projectItemQuery.getRecords(), OperationItemVo.class);
        return Resp.ok(PageConverter.pagedResult(projectItemVos, projectItemQuery.getTotal(), param.getPageNum(), param.getPageSize()));
    }
}
