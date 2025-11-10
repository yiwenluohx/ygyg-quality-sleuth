package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.Assert;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.event.client.dto.*;
import cn.ygyg.quality.event.client.param.CheckEventParam;
import cn.ygyg.quality.event.client.param.EntEventQueryParam;
import cn.ygyg.quality.event.client.service.CheckEventDubboService;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckEventCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.EntCheckEventCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.EntEventItemCmd;
import com.alibaba.fastjson.JSON;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import top.rdfa.framework.biz.ro.PagedRdfaResult;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.ArrayList;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/17 9:33
 * @menu 质量事件相关dubbo接口
 */
@Component
public class CheckEventHandler {
    private static Logger logger = LoggerFactory.getLogger(CheckEventHandler.class);

    @DubboReference
    CheckEventDubboService checkEventDubboService;

    /**
     * 批量查询质量问题数
     *
     * @param checkEventCmd
     * @return
     */
    public List<CheckEventEntBo> selectEnterpriseEventCount(CheckEventCmd checkEventCmd) {
        logger.info("[event-client - selectEnterpriseEventCount] - 质量问题数，入参：{}", JSON.toJSONString(checkEventCmd));
        CheckEventParam checkEventParam = BeanMapperUtils.copyProperties(checkEventCmd, CheckEventParam.class);
        RdfaResult<ArrayList<CheckEventEntDto>> arrayListRdfaResult = new RdfaResult<>();
        try {
            arrayListRdfaResult = checkEventDubboService.queryEnterpriseEventCount(checkEventParam);
        } catch (Exception e) {
            logger.error("selectEnterpriseEventCount-error", e);
            return null;
        }
        logger.info("[event-client - selectEnterpriseEventCount] - 质量问题数，出参：{}", JSON.toJSONString(arrayListRdfaResult));
        List<CheckEventEntBo> checkEventEntBos = BeanMapperUtils.copyProperties(arrayListRdfaResult.getData(), CheckEventEntBo.class);
        return checkEventEntBos;
    }

    /**
     * 查询质量问题数
     *
     * @param checkEventCmd
     * @return
     */
    public Integer selectEventCount(CheckEventCmd checkEventCmd) {
        logger.info("[event-client - selectEventCount] - 质量问题数，入参：{}", JSON.toJSONString(checkEventCmd));
        CheckEventParam checkEventParam = BeanMapperUtils.copyProperties(checkEventCmd, CheckEventParam.class);
        try {
            RdfaResult<Integer> integerRdfaResult = checkEventDubboService.queryEventCount(checkEventParam);
            logger.info("[event-client - selectEventCount] - 质量问题数，出参：{}", JSON.toJSONString(integerRdfaResult));
            return integerRdfaResult.getData();
        } catch (Exception e) {
            logger.error("selectEventCount-error", e);
            return null;
        }
    }

    /**
     * 查询质量问题等级和各等级占比
     *
     * @param eventCmd 事件cmd
     * @return {@link List}<{@link EntEventRateBo}>
     */
    public List<EntEventRateBo> selectEventLevelSummary(EntCheckEventCmd eventCmd) {
        logger.info("selectEventLevelSummary_请求参数：{}", JSON.toJSONString(eventCmd));
        CheckEventParam param = BeanMapperUtils.copyProperties(eventCmd, CheckEventParam.class);
        RdfaResult<ArrayList<EntEventRateDto>> rdfaResult = checkEventDubboService.selectEventLevelSummary(param);
        if (!rdfaResult.isSuccess()) {
            Assert.throwException("查询质量问题等级和各等级占比出现异常，异常原因：" + rdfaResult.getMessage());
        }
        logger.info("selectEventLevelSummary_返回结果：{}", JSON.toJSONString(rdfaResult.getData()));
        return BeanMapperUtils.copyProperties(rdfaResult.getData(), EntEventRateBo.class);
    }

    /**
     * 按天查询质量问题数量
     *
     * @param eventCmd 事件cmd
     * @return {@link List}<{@link EntEventDaySummaryBo}>
     */
    public List<EntEventDaySummaryBo> selectEventLevelDaySummary(EntCheckEventCmd eventCmd) {
        logger.info("selectEventLevelDaySummary_请求参数：{}", JSON.toJSONString(eventCmd));
        CheckEventParam param = BeanMapperUtils.copyProperties(eventCmd, CheckEventParam.class);
        RdfaResult<ArrayList<EntEventDateSummaryDto>> rdfaResult = checkEventDubboService.selectEventLevelDaySummary(param);
        if (!rdfaResult.isSuccess()) {
            Assert.throwException("按天查询质量问题数量出现异常，异常原因：" + rdfaResult.getMessage());
        }
        logger.info("selectEventLevelDaySummary_返回结果：{}", JSON.toJSONString(rdfaResult.getData()));
        return BeanMapperUtils.copyProperties(rdfaResult.getData(), EntEventDaySummaryBo.class);
    }

    /**
     * 查询企业质量问题分页列表
     *
     * @param cmd cmd
     * @return {@link PagedResultVo}<{@link EntEventItemBo}>
     */
    public PagedResultVo<EntEventItemBo> selectEntEventPage(EntEventItemCmd cmd) {
        logger.info("selectEntEventPage_请求参数：{}", JSON.toJSONString(cmd));
        EntEventQueryParam param = BeanMapperUtils.copyProperties(cmd, EntEventQueryParam.class);
        PagedRdfaResult<EntEventItemPageDto> rdfaResult = checkEventDubboService.selectEntEventPage(param);
        if (!rdfaResult.isSuccess()) {
            Assert.throwException("查询企业质量问题分页列表出现异常，异常原因：" + rdfaResult.getMessage());
        }
        logger.info("selectEntEventPage_返回结果：{}", JSON.toJSONString(rdfaResult.getData()));
        List<EntEventItemBo> itemBoList = BeanMapperUtils.copyProperties(rdfaResult.getData(), EntEventItemBo.class);
        return PageConverter.pagedResult(itemBoList, rdfaResult.getTotalCount(), rdfaResult.getPageNum(), rdfaResult.getPageSize());
    }

    /**
     * 查询企业质量问题影响的批次数和商品数量
     *
     * @param enterpriseId        企业ID
     * @param categoryUniqueCodes 类目唯一编码
     * @return {@link EntEventAffectCountBo}
     */
    public EntEventAffectCountBo selectEntEventSummaryCount(Long enterpriseId, List<String> categoryUniqueCodes) {
        logger.info("selectEntEventSummaryCount_请求参数：{}-{}", enterpriseId, categoryUniqueCodes);
        RdfaResult<EntEventSummaryCountDto> rdfaResult = checkEventDubboService.selectEntEventSummaryCount(enterpriseId, categoryUniqueCodes);
        if (!rdfaResult.isSuccess()) {
            Assert.throwException("查询企业质量问题影响的批次数和商品数量出现异常，异常原因：" + rdfaResult.getMessage());
        }
        logger.info("selectEntEventSummaryCount_返回结果：{}", JSON.toJSONString(rdfaResult.getData()));
        return BeanMapperUtils.copyProperties(rdfaResult.getData(), EntEventAffectCountBo.class);
    }

}
