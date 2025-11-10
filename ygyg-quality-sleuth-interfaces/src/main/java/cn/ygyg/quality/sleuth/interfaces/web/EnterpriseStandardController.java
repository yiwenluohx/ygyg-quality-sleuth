package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.AbstractBaseController;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.EnterpriseInfoModel;
import cn.ygyg.quality.sleuth.application.model.bo.EnterpriseStandardApplyAppPageBo;
import cn.ygyg.quality.sleuth.application.model.bo.EnterpriseStandardApplyDetailBo;
import cn.ygyg.quality.sleuth.application.model.bo.StandardDetailBo;
import cn.ygyg.quality.sleuth.application.model.cmd.EnterpriseStandardApplyFeedbackCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.EnterpriseStandardApplySubmitCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.StandardDetailCmd;
import cn.ygyg.quality.sleuth.application.service.api.EnterpriseStandardAppService;
import cn.ygyg.quality.sleuth.application.service.api.EnterpriseStandardApplyAppService;
import cn.ygyg.quality.sleuth.application.service.api.PlatformStandardAppService;
import cn.ygyg.quality.sleuth.common.enums.RedisKeyEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardStateEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ApplyStandardListBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseStandardQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.StandardApplyQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.StandardPoolQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EnterpriseStandardApplyPageCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EnterpriseStandardQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.StandardApplyQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.UsedEnterpriseCmd;
import cn.ygyg.quality.sleuth.core.domain.utils.RedisLock;
import cn.ygyg.quality.sleuth.interfaces.model.param.*;
import cn.ygyg.quality.sleuth.interfaces.model.vo.*;
import com.github.pagehelper.Page;
import io.swagger.annotations.ApiOperation;
import javafx.util.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;
import top.rdfa.framework.utils.collection.Lists;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 企业标准
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/11 15:59
 * @menu 企业标准New
 */
@RestController
@RequestMapping("/enterprise/standard")
public class EnterpriseStandardController extends AbstractBaseController {

    @Resource
    private EnterpriseStandardApplyAppService applyAppService;

    @Autowired
    private EnterpriseStandardAppService standardAppService;
    @Autowired
    private PlatformStandardAppService platformStandardAppService;

    @Autowired
    private RedisLock redisLock;

    /**
     * 企业标准申请单分页列表-lz
     *
     * @param param 入参对象
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "企业标准申请分页列表-O3-3-2-lz")
    @PostMapping("/apply/page")
    public RdfaResult<PagedResultVo<EnterpriseStandardApplyPageVo>> applyPageSearch(@Valid @RequestBody EnterpriseStandardApplyPageParam param) {
        EnterpriseStandardApplyPageCmd cmd = BeanMapperUtils.copyProperties(param, EnterpriseStandardApplyPageCmd.class);
        cmd.setEid(LocalContext.getEid());
        PagedResultVo<EnterpriseStandardApplyAppPageBo> resultBo = this.applyAppService.pageSearch(cmd);
        List<EnterpriseStandardApplyPageVo> dataList = resultBo.getRecords().stream().map(r -> BeanMapperUtils.copyProperties(r, EnterpriseStandardApplyPageVo.class)).collect(Collectors.toList());
        return Resp.ok(PageConverter.pagedResult(dataList, resultBo.getTotal(), resultBo.getPageNum(), resultBo.getPageSize()));
    }

    /**
     * 企业标准申请单提交-lz
     *
     * @param param 检索条件
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "企业标准申请提交-O3-3-2-lz")
    @PostMapping("/apply/submit")
    public RdfaResult applySubmit(@Valid @RequestBody EnterpriseStandardApplySubmitParam param) {
        EnterpriseStandardApplySubmitCmd cmd = BeanMapperUtils.copyProperties(param, EnterpriseStandardApplySubmitCmd.class);
        String lockKey = String.format(RedisKeyEnum.ENTERPRISE_STANDARD_APPLY_SUBMIT.getFuncPrefixKey(), LocalContext.getEid());
        redisLock.syncHandle(lockKey, () -> {
            this.applyAppService.applySubmit(cmd);
            return 0;
        }, "请求频繁，请稍后再试");
        return Resp.ok();
    }

    /**
     * 我的标准分页列表查询
     *
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "我的标准分页列表查询")
    @PostMapping("/list/query")
    public RdfaResult<PagedResultVo<EnterpriseStandardQueryVo>> queryMyStandard(@Valid @RequestBody EnterpriseStandardQueryParam param) {
        Page<EnterpriseStandardQueryBo> pageBoList = standardAppService.queryMyStandard(BeanMapperUtils.copyProperties(param, EnterpriseStandardQueryCmd.class));
        List<EnterpriseStandardQueryVo> queryVos = Lists.newArrayList();
        if (!CollectionUtils.isEmpty(pageBoList.getResult()))
            queryVos = BeanMapperUtils.copyProperties(pageBoList.getResult(), EnterpriseStandardQueryVo.class);
        return Resp.ok(PageConverter.pagedResult(queryVos, pageBoList.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    /**
     * 平台标准池分页列表查询
     *
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "平台标准池分页列表查询")
    @PostMapping("/pool/query")
    public RdfaResult<PagedResultVo<StandardPoolQueryVo>> queryStandardPool(@Valid @RequestBody EnterpriseStandardQueryParam param) {
        PagedResultVo<StandardPoolQueryBo> pageBoList = standardAppService.queryStandardPool(BeanMapperUtils.copyProperties(param, EnterpriseStandardQueryCmd.class));
        List<StandardPoolQueryVo> queryVos = Lists.newArrayList();
        if (!CollectionUtils.isEmpty(pageBoList.getRecords()))
            queryVos = BeanMapperUtils.copyProperties(pageBoList.getRecords(), StandardPoolQueryVo.class);
        return Resp.ok(PageConverter.pagedResult(queryVos, pageBoList.getTotal(), param.getPageNum(), param.getPageSize(), pageBoList.getExtraData()));
    }

    /**
     * 企业标准申请单详情-lz
     *
     * @param param 企业标准申请单ID
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "企业标准申请详情-O3-3-3-lz")
    @PostMapping("/apply/detail")
    public RdfaResult<EnterpriseStandardApplyDetailVo> applyDetail(@Valid @RequestBody SingleParam<Long> param) {
        EnterpriseStandardApplyDetailBo bo = this.applyAppService.applyDetail(param.get(), LocalContext.getEid());
        return Resp.ok(BeanMapperUtils.copyProperties(bo, EnterpriseStandardApplyDetailVo.class));
    }

    /**
     * 运营审核 - 企业标准申请单分页列表-lz
     *
     * @param param 检索条件
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "运营审核-企业标准申请分页列表-O3-4-1-lz")
    @PostMapping("/apply/accept/page")
    public RdfaResult<PagedResultVo<EnterpriseStandardApplyPageVo>> applyAcceptPageSearch(@Valid @RequestBody EnterpriseStandardApplyPageParam param) {
        EnterpriseStandardApplyPageCmd cmd = BeanMapperUtils.copyProperties(param, EnterpriseStandardApplyPageCmd.class);
        PagedResultVo<EnterpriseStandardApplyAppPageBo> resultBo = this.applyAppService.pageSearch(cmd);
        List<EnterpriseStandardApplyPageVo> dataList = resultBo.getRecords().stream().map(r -> BeanMapperUtils.copyProperties(r, EnterpriseStandardApplyPageVo.class)).collect(Collectors.toList());
        return Resp.ok(PageConverter.pagedResult(dataList, resultBo.getTotal(), resultBo.getPageNum(), resultBo.getPageSize()));
    }

    /**
     * 运营审核-企业标准申请分页列表-获取已经申请企业列表-lz
     *
     * @return {@link RdfaResult}<{@link ArrayList}<{@link StandardApplyEntListVo}>>
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "运营审核-企业标准申请分页列表-获取已经申请企业列表-O3-4-1-lz")
    @PostMapping("/apply/accept/entlist")
    public RdfaResult<ArrayList<StandardApplyEntListVo>> applyAcceptEntList() {
        List<EnterpriseInfoModel> entList = this.applyAppService.applyEnterpriseList();
        return Resp.ok(BeanMapperUtils.copyProperties(entList, StandardApplyEntListVo.class));
    }

    /**
     * 运营审核-获取状态统计-lz
     *
     * @return {@link RdfaResult}<{@link ArrayList}<{@link StandardApplyEntListVo}>>
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "运营审核-获取状态统计-lz")
    @PostMapping("/apply/accept/statecount")
    public RdfaResult<StandardApplyStateCountVo> findStateCount() {
        Pair<Integer, Integer> count = this.applyAppService.findSubmitAndAcceptStateCount();
        return Resp.ok(new StandardApplyStateCountVo(count.getKey(), count.getValue()));
    }

    /**
     * 运营审核 - 企业标准申请单详情-lz
     *
     * @param param 企业标准申请单ID
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "运营审核 - 企业标准申请详情-O3-4-2-lz")
    @PostMapping("/apply/accept/detail")
    public RdfaResult<EnterpriseStandardApplyDetailVo> applyAcceptDetail(@Valid @RequestBody EnterpriseStandardApplyDetailParam param) {
        EnterpriseStandardApplyDetailBo bo = this.applyAppService.applyDetail(param.getApplyId(), param.getEid());
        return Resp.ok(BeanMapperUtils.copyProperties(bo, EnterpriseStandardApplyDetailVo.class));
    }

    /**
     * 运营审核-申请单批量受理-lz
     *
     * @param param 企业标准申请单ID集合
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "运营审核-批量受理-O3-4-1,O3-4-2-lz")
    @PostMapping("/apply/accept/batchaccept")
    public RdfaResult applyAcceptBatch(@Valid @RequestBody SingleParam<List<Long>> param) {
        String lockKey = String.format(RedisKeyEnum.ENTERPRISE_STANDARD_APPLY_ACCEPT.getFuncPrefixKey(), LocalContext.getEid());
        redisLock.syncHandle(lockKey, () -> {
            this.applyAppService.batchAccept(param.get());
            return 0;
        }, "请求频繁，请稍后再试");
        return Resp.ok();
    }

    /**
     * 运营审核-申请单反馈-lz
     *
     * @param param 入参对象
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "运营审核-申请单反馈-O3-4-3-lz")
    @PostMapping("/apply/accept/feedback")
    public RdfaResult applyAcceptFeedback(@Valid @RequestBody EnterpriseStandardApplyFeedbackParam param) {
        if (param.getFeedbackType().equals(1) && param.getStandardId() == null) {
            Resp.error("缺少标准信息");
        }
        EnterpriseStandardApplyFeedbackCmd cmd = BeanMapperUtils.copyProperties(param, EnterpriseStandardApplyFeedbackCmd.class);
        String lockKey = String.format(RedisKeyEnum.ENTERPRISE_STANDARD_APPLY_FEEDBACK.getFuncPrefixKey(), param.getApplyId());
        redisLock.syncHandle(lockKey, () -> {
            this.applyAppService.feedback(cmd);
            return 0;
        }, "请求频繁，请稍后再试");
        return Resp.ok();
    }

    /**
     * 获取使用此标准企业分页
     *
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "获取使用此标准企业分页")
    @PostMapping("/used/enterprise")
    public RdfaResult<PagedResultVo<EnterpriseInfoModel>> queryUsedEnterprise(@Valid @RequestBody UsedEnterpriseParam param) {
        PagedResultVo<EnterpriseInfoModel> resultVo = standardAppService.queryUsedEnterprise(BeanMapperUtils.copyProperties(param, UsedEnterpriseCmd.class));
        return Resp.ok(resultVo);
    }

    /**
     * 我的质量标准删除操作
     *
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "我的质量标准删除操作")
    @PostMapping("/delete")
    public RdfaResult delete(@Valid @RequestBody SingleParam<Long> enterpriseStandardId) {
        standardAppService.delete(enterpriseStandardId.get());
        return Resp.ok();
    }

    /**
     * 平台标准池标准添加至我的标准
     *
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "平台标准池标准添加至我的标准")
    @PostMapping("/add")
    public RdfaResult publish(@Valid @RequestBody SingleParam<String> platformStandardUniqueCode) {
        return Resp.ok(standardAppService.add(platformStandardUniqueCode.get()));
    }

    @ApiOperation(value = "企业标准详情")
    @PostMapping("/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<StandardDetailVo> standardDetailQuery(@RequestBody StandardDetailParam standardDetailParam) {
        StandardDetailCmd standardDetailCmd = BeanMapperUtils.copyProperties(standardDetailParam, StandardDetailCmd.class);
        standardDetailCmd.setState(StandardStateEnum.VALID.getCode());
        StandardDetailBo standardNameBo = platformStandardAppService.standardDetailQuery(standardDetailCmd);
        StandardNameVo standardNameVos = BeanMapperUtils.copyProperties(standardNameBo, StandardNameVo.class);
        return Resp.ok(standardNameVos);
    }

    /**
     * 质量标准申请列表查询
     *
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "质量标准申请列表查询")
    @PostMapping("/apply/query")
    public RdfaResult<PagedResultVo<StandardApplyQueryVo>> queryStandardApply(@Valid @RequestBody StandardApplyQueryParam param) {
        PagedResultVo<StandardApplyQueryBo> resultVos = applyAppService.queryStandardApply(BeanMapperUtils.copyProperties(param, StandardApplyQueryCmd.class));
        List<StandardApplyQueryVo> dataList = resultVos.getRecords().stream().map(r -> BeanMapperUtils.copyProperties(r, StandardApplyQueryVo.class)).collect(Collectors.toList());
        return Resp.ok(PageConverter.pagedResult(dataList, resultVos.getTotal(), resultVos.getPageNum(), resultVos.getPageSize(), resultVos.getExtraData()));
    }

    /**
     * 获取反馈页面标准名称列表
     *
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "获取反馈页面标准名称列表")
    @PostMapping("/apply/select")
    public RdfaResult<ArrayList<ApplyStandardListVo>> selectApplyStandards(@Valid @RequestBody SelectStandardNameParam param) {
        List<ApplyStandardListBo> applyStandardListBos = applyAppService.selectApplyStandards(param.getEid(), param.getCategoryUniqueCode());
        return Resp.ok(BeanMapperUtils.copyProperties(applyStandardListBos, ApplyStandardListVo.class));
    }

    @ApiOperation(value = "企业标准详情")
    @PostMapping("/get")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<EnterpriseStandardDetailVo> EnterpriseStandardDetailQuery(@RequestBody StandardDetailParam standardDetailParam) {
        StandardDetailCmd standardDetailCmd = BeanMapperUtils.copyProperties(standardDetailParam, StandardDetailCmd.class);
        StandardDetailBo standardNameBo = standardAppService.standardDetailQuery(standardDetailCmd);
        EnterpriseStandardDetailVo enterpriseStandardDetailVo = BeanMapperUtils.copyProperties(standardNameBo, EnterpriseStandardDetailVo.class);
        return Resp.ok(enterpriseStandardDetailVo);
    }
}

