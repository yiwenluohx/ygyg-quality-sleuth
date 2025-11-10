package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.CheckEventHandler;
import cn.ygyg.quality.sleuth.application.model.bo.EntEventDaySummaryBo;
import cn.ygyg.quality.sleuth.application.model.bo.EntEventItemBo;
import cn.ygyg.quality.sleuth.application.model.bo.EntEventRateBo;
import cn.ygyg.quality.sleuth.application.model.cmd.EntCheckEventCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.EntEventItemCmd;
import cn.ygyg.quality.sleuth.interfaces.model.vo.EntEventDaySummaryVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.EntEventItemVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.EntEventRateVo;
import cn.ygyg.quality.sleuth.interfaces.model.param.EntCheckEventParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.EntCheckEventQueryParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.EntEventItemParam;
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
 * 质量事件相关接口
 *
 * @author G.X
 * @version 1.0.0
 * @date 2023/05/18
 * @menu 质量事件相关接口
 */
@RestController
@RequestMapping("/check/event")
public class CheckEventController {

    @Autowired
    private CheckEventHandler checkEventHandler;

    /**
     * 查询企业质量问题分页列表
     *
     * @param param 参数
     * @return {@link RdfaResult}<{@link PagedResultVo}<{@link EntEventItemVo}>>
     */
    @ApiOperation(value = "查询企业质量问题分页列表")
    @PostMapping("/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<EntEventItemVo>> selectEntEventPage(@RequestBody @Valid EntEventItemParam param) {
        EntEventItemCmd cmd = BeanMapperUtils.copyProperties(param, EntEventItemCmd.class);
        PagedResultVo<EntEventItemBo> pagedResultVo = checkEventHandler.selectEntEventPage(cmd);
        List<EntEventItemVo> entEventItemVos = BeanMapperUtils.copyProperties(pagedResultVo.getRecords(), EntEventItemVo.class);
        return Resp.ok(PageConverter.pagedResult(entEventItemVos, pagedResultVo.getTotal(), pagedResultVo.getPageNum(), pagedResultVo.getPageSize()));
    }

    /**
     * 查询质量问题等级和各等级占比
     *
     * @param param 参数
     * @return {@link RdfaResult}<{@link ArrayList}<{@link EntEventRateVo}>>
     */
    @ApiOperation(value = "查询质量问题等级和各等级占比")
    @PostMapping("/level/rate")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<EntEventRateVo>> selectEventLevelSummary(@RequestBody @Valid EntCheckEventParam param) {
        EntCheckEventCmd eventCmd = BeanMapperUtils.copyProperties(param, EntCheckEventCmd.class);
        List<EntEventRateBo> rateBoList = checkEventHandler.selectEventLevelSummary(eventCmd);
        return Resp.ok(BeanMapperUtils.copyProperties(rateBoList, EntEventRateVo.class));
    }


    /**
     * 按天查询质量问题数量
     *
     * @param param 参数
     * @return {@link RdfaResult}<{@link ArrayList}<{@link EntEventDaySummaryVo}>>
     */
    @ApiOperation(value = "按天查询质量问题数量")
    @PostMapping("/day/collect")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<EntEventDaySummaryVo>> selectEventLevelDaySummary(@RequestBody @Valid EntCheckEventQueryParam param) {
        EntCheckEventCmd eventCmd = BeanMapperUtils.copyProperties(param, EntCheckEventCmd.class);
        List<EntEventDaySummaryBo> daySummaryBoList = checkEventHandler.selectEventLevelDaySummary(eventCmd);
        return Resp.ok(BeanMapperUtils.copyProperties(daySummaryBoList, EntEventDaySummaryVo.class));
    }

}
