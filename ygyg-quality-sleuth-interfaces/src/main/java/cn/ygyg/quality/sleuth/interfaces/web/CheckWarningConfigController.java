package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.CheckWarningConfigBo;
import cn.ygyg.quality.sleuth.application.model.bo.PlanCheckItemModel;
import cn.ygyg.quality.sleuth.application.model.bo.WarningConfigDetailBo;
import cn.ygyg.quality.sleuth.application.model.cmd.WarningConfigCmd;
import cn.ygyg.quality.sleuth.application.service.api.CheckWarningConfigAppService;
import cn.ygyg.quality.sleuth.common.enums.RedisKeyEnum;
import cn.ygyg.quality.sleuth.core.domain.utils.RedisLock;
import cn.ygyg.quality.sleuth.interfaces.model.param.WarningConfigParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.WarningConfigDetailVo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.WarningListCmd;
import cn.ygyg.quality.sleuth.interfaces.model.param.WarningListParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.CheckWarningConfigVo;
import io.swagger.annotations.Api;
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
 * @date: 2022/11/30 10:04
 * @menu 告警规则New
 */
@Api(tags = "告警规则")
@RestController
@RequestMapping("/check/warn")
public class CheckWarningConfigController {

    @Autowired
    CheckWarningConfigAppService checkWarningConfigAppService;

    @Autowired
    RedisLock redisLock;

    /**
     * 查询方案下的质检项
     *
     * @param planUniqueCode 方案唯一code
     * @return
     */
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    @ApiOperation(value = "查询方案下的质检项")
    @PostMapping("/checkitem/get")
    public RdfaResult<ArrayList<PlanCheckItemModel>> getCheckItem(@Valid @RequestBody SingleParam<String> planUniqueCode) {
        return Resp.ok(checkWarningConfigAppService.getNotSettingCheckItem(planUniqueCode.get()));
    }

    /**
     * 告警设置删除
     *
     * @param warningConfigId
     * @return
     */
    @Authorize(type = Authorize.Type.BILL_ACTION)
    @ApiOperation(value = "告警设置删除")
    @PostMapping("/delete")
    public RdfaResult deleteWarning(@RequestBody SingleParam<Long> warningConfigId) {
        return Resp.ok(checkWarningConfigAppService.deleteWarning(warningConfigId.get()));
    }

    /**
     * 告警设置列表
     *
     * @param param
     * @return
     */
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    @ApiOperation(value = "预警规则设置设置列表")
    @PostMapping("/warning/list")
    public RdfaResult<PagedResultVo<CheckWarningConfigVo>> warningList(@RequestBody WarningListParam param) {
        WarningListCmd warningListCmd = BeanMapperUtils.copyProperties(param, WarningListCmd.class);
        PagedResultVo<CheckWarningConfigBo> configBos = checkWarningConfigAppService.selectWarningList(warningListCmd);
        List<CheckWarningConfigVo> warningConfigs = BeanMapperUtils.copyProperties(configBos.getRecords(), CheckWarningConfigVo.class);
        return Resp.ok(PageConverter.pagedResult(warningConfigs, configBos.getTotal(),configBos.getPageNum(), configBos.getPageSize()));
    }


    /**
     * 告警规则下单个详情
     *
     * @param warningConfigId 预警配置id
     * @return
     */
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    @ApiOperation(value = "告警规则下单个详情")
    @PostMapping("/config/get")
    public RdfaResult<WarningConfigDetailVo> getWarnInfo(@Valid @RequestBody SingleParam<Long> warningConfigId) {
        WarningConfigDetailBo warningConfigDetailBo = checkWarningConfigAppService.getWarnInfo(warningConfigId.get());
        return Resp.ok(BeanMapperUtils.copyProperties(warningConfigDetailBo, WarningConfigDetailVo.class));
    }

    /**
     * 保存告警规则
     *
     * @param param
     * @return
     */
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    @ApiOperation(value = "保存告警规则")
    @PostMapping("/config/save")
    public RdfaResult saveWarnInfo(@Valid @RequestBody WarningConfigParam param) {
        String redisKey = String.format(RedisKeyEnum.PLAN_WARN_CONFIG.getFuncPrefixKey(), param.getPlanUniqueCode());
        redisLock.syncHandle(redisKey, () -> {
            return checkWarningConfigAppService.saveWarnInfo(BeanMapperUtils.copyProperties(param, WarningConfigCmd.class));
        }, "有他人在操作该方案的告警规则,稍后重试");
        return Resp.ok();
    }

}
