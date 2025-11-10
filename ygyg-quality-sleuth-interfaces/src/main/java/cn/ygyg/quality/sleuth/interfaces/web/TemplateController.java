package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.AbstractBaseController;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.cmd.ScTemplateCreateOrEditCmd;
import cn.ygyg.quality.sleuth.application.service.api.TemplateAppService;
import cn.ygyg.quality.sleuth.common.enums.RedisKeyEnum;
import cn.ygyg.quality.sleuth.common.enums.TemplateStateEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.core.domain.model.bo.IndustryTemplateQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.IndustryTemplateQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.utils.RedisLock;
import cn.ygyg.quality.sleuth.interfaces.model.param.IndustryTemplateQueryParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.ScTemplateCreateOrEditParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.IndustryTemplateQueryVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.TemplateDetailVo;
import com.github.pagehelper.Page;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;
import top.rdfa.framework.utils.collection.Lists;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

/**
 * 行业控制模板
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/23 13:46
 * @menu 行业控制模板New
 */
@RestController
@RequestMapping("/template/")
public class TemplateController extends AbstractBaseController {


    @Resource
    private TemplateAppService templateAppService;

    @Autowired
    private RedisLock redisLock;

    /**
     * 模板保存-lz
     *
     * @param param 入参对象
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "模板保存-lz")
    @PostMapping("/save")
    public RdfaResult<Long> templateSave(@Validated({ScTemplateCreateOrEditParam.Save.class}) @RequestBody ScTemplateCreateOrEditParam param) {
        ScTemplateCreateOrEditCmd cmd = BeanMapperUtils.copyProperties(param, ScTemplateCreateOrEditCmd.class);
        String key = String.format(RedisKeyEnum.SC_TEMPLATE_SAVE_OR_PUSH.getFuncPrefixKey(), LocalContext.getEid());
        Long id = redisLock.syncHandle(key, () -> this.templateAppService.createOrEdit(cmd, TemplateStateEnum.NOT_PUSH), "请求频繁，请稍后再试");
        return Resp.ok(id);
    }

    /**
     * 模板发布-lz
     *
     * @param param 入参对象
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "模板发布-lz")
    @PostMapping("/push")
    public RdfaResult<Long> templatePush(@Validated({ScTemplateCreateOrEditParam.Push.class}) @RequestBody ScTemplateCreateOrEditParam param) {
        ScTemplateCreateOrEditCmd cmd = BeanMapperUtils.copyProperties(param, ScTemplateCreateOrEditCmd.class);
        String key = String.format(RedisKeyEnum.SC_TEMPLATE_SAVE_OR_PUSH.getFuncPrefixKey(), LocalContext.getEid());
        Long id = redisLock.syncHandle(key, () -> this.templateAppService.createOrEdit(cmd, TemplateStateEnum.PUSH), "请求频繁，请稍后再试");
        return Resp.ok(id);
    }

    /**
     * 行业质控模板列表查询
     *
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "行业质控模板列表查询")
    @PostMapping("/list/query")
    public RdfaResult<PagedResultVo<IndustryTemplateQueryVo>> queryTempWithPage(@Valid @RequestBody IndustryTemplateQueryParam param) {
        Page<IndustryTemplateQueryBo> pageBoList = this.templateAppService.queryTempWithPage(BeanMapperUtils.copyProperties(param, IndustryTemplateQueryCmd.class));
        List<IndustryTemplateQueryVo> queryVos = Lists.newArrayList();
        if (!CollectionUtils.isEmpty(pageBoList.getResult()))
            queryVos = BeanMapperUtils.copyProperties(pageBoList.getResult(), IndustryTemplateQueryVo.class);
        return Resp.ok(PageConverter.pagedResult(queryVos, pageBoList.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    @ApiOperation(value = "质控模板详情")
    @PostMapping("/detail/info")
    @Authorize(type = Authorize.Type.BILL_DETAIL)
    public RdfaResult<TemplateDetailVo> templateDetail(@RequestBody @Valid SingleParam<Long> templateId) {
        return Resp.ok(BeanMapperUtils.copyProperties(this.templateAppService.getTemplateDetail(templateId.get()), TemplateDetailVo.class));
    }

    /**
     * 删除质控模版操作
     *
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "删除质控模版操作")
    @PostMapping("/delete")
    public RdfaResult delete(@Valid @RequestBody SingleParam<Long> templateId) {
        String lockKey = String.format(RedisKeyEnum.TEMPLATE_DELETE_OPERATOR.getFuncPrefixKey(), templateId);
        redisLock.syncWaitHandle(lockKey, () -> {
            this.templateAppService.delete(templateId.get());
            return null;
        }, "已有其他人在进行操作,请稍后刷新重试");
        return Resp.ok();
    }
}
