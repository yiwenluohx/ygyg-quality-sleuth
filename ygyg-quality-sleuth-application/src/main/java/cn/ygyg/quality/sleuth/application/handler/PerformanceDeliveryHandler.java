package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.order.client.dto.ReceiveBatchDto;
import cn.ygyg.order.client.dto.param.ReceiveBatchQueryParam;
import cn.ygyg.order.client.service.ReceivePublicQueryService;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import com.google.common.collect.Sets;
import javafx.util.Pair;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 履约交付相关接口
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2023/5/17 14:36
 * @menu 履约交付相关接口
 */
@Component
public class PerformanceDeliveryHandler {

    /**
     * 日志
     */
    private final static Logger log = LoggerFactory.getLogger(PerformanceDeliveryHandler.class);

    @DubboReference
    private ReceivePublicQueryService receivePublicQueryService;


    /**
     * 发货明细
     *
     * @param pageNum                 页码
     * @param pageSize                每页条数
     * @param eid                     企业ID（供应商ID）
     * @param categoryCodeList        类目编码集合
     * @param goodsCodeAndBatchNoList 商品编码和批次编号集合
     * @return {@link PagedResultVo}<{@link Object}>
     */
    public PagedResultVo<ReceiveBatchDto> invoiceDetails(Integer pageNum, Integer pageSize, long eid, List<String> categoryCodeList, List<Pair<String, String>> goodsCodeAndBatchNoList) {
        // 请求服务
        ReceiveBatchQueryParam param = new ReceiveBatchQueryParam();
        param.setPageNo(pageNum);
        param.setPageSize(pageSize);
        param.setSupplierId(eid);
        param.setCategoryUniqueCodeList(categoryCodeList);
        if (CollectionUtils.isNotEmpty(goodsCodeAndBatchNoList)) {
            List<ReceiveBatchQueryParam.CategoryBatch> cbList = goodsCodeAndBatchNoList.stream().map(x -> {
                ReceiveBatchQueryParam.CategoryBatch cb = new ReceiveBatchQueryParam.CategoryBatch();
                cb.setPlatGoodsNo(x.getKey());
                cb.setBatchNo(x.getValue());
                return cb;
            }).collect(Collectors.toList());
            param.setGoodsCodeAndBatchNoList(cbList);
        }
        log.info("请求履约交付服务-[activationCodeSummation]-获取发货单明细，入参：{}", JsonUtil.toJson(param));
        RdfaResult<PagedResultVo<ReceiveBatchDto>> rdfaResult = receivePublicQueryService.queryReceiveInfoByBatchNo(param);
        log.info("请求履约交付服务-[activationCodeSummation]-获取发货单明细，出参：{}", JsonUtil.toJson(rdfaResult));
        if (rdfaResult.isSuccess()) {
            return rdfaResult.getData();
        }
        return PageConverter.pagedResult(pageNum, pageSize);
    }

    /**
     * 获取采购商收货总量
     *
     * @param eid
     * @param categoryCodeList
     * @return
     */
    public BigDecimal getReceivingCount(long eid, List<String> categoryCodeList) {
        log.info("进入查询采购商收货数量接口,请求参数为:企业id:{},类目唯一编码集合:{}", eid, JsonUtil.toJson(categoryCodeList));
        BigDecimal receivingCount = new BigDecimal("0");
        int pageNum = 1;
        int pageSize = 1000;
        while (true) {
            PagedResultVo<ReceiveBatchDto> pagedResultVo = invoiceDetails(pageNum, pageSize, eid, categoryCodeList, null);
            List<ReceiveBatchDto.ReceiveDetail> details = pagedResultVo.getRecords().stream()
                    .map(x -> x.getReceiveDetails()).flatMap(List::stream).collect(Collectors.toList());
            if (CollectionUtils.isNotEmpty(details)) {
                receivingCount = receivingCount.add(details.stream().map(x -> x.getGoodsNum()).reduce(BigDecimal::add).get());
            }
            if (pagedResultVo.getRecords().size() < pageSize) {
                break;
            }
            pageNum++;
        }
        return receivingCount;
    }

    /**
     * 被批接收数
     * 获取类目+批次对应的收货数量，以及相关企业
     *
     * @param eid                     企业ID
     * @param goodsCodeAndBatchNoList 商品编码和批次编码集合 key->商品编码，value->批次号
     * @return {@link Pair}<{@link BigDecimal}, {@link String}> key->数量,value->影响数量
     */
    public Pair<BigDecimal, String> getReceivingCountByBatch(long eid, List<Pair<String, String>> goodsCodeAndBatchNoList) {
        log.info("获取类目+批次对应的收货数量，以及相关企业,请求参数为:企业id:{},商品编码和批次号集合:{}", eid, JsonUtil.toJson(goodsCodeAndBatchNoList));
        Set<String> enterprise = Sets.newHashSet();
        BigDecimal allSum = new BigDecimal(0);
        int pageNum = 1, pageSize = 1000;
        while (true) {
            PagedResultVo<ReceiveBatchDto> pagedResult = invoiceDetails(pageNum, pageSize, eid, null, goodsCodeAndBatchNoList);
            // 计算数量，并放入企业名称
            if (pagedResult.getRecords().size() > 0) {
                BigDecimal sum = pagedResult.getRecords().stream().map(x -> {
                    enterprise.add(x.getReceiveEnterpriseName());
                    return x.getReceiveDetails();
                }).flatMap(List::stream).map(d -> d.getGoodsNum()).reduce(BigDecimal::add).get();
                allSum = allSum.add(sum);
            }
            // 如果返回结果小于1000，则直接结束
            if (pagedResult.getRecords().size() < pageSize) {
                break;
            }
            pageNum++;
        }
        return new Pair<>(allSum, enterprise.stream().collect(Collectors.joining(",")));
    }
}
