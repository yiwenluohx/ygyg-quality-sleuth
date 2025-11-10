package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.order.client.dto.ReceiveBatchDto;
import cn.ygyg.quality.sleuth.application.handler.PerformanceDeliveryHandler;
import cn.ygyg.quality.sleuth.application.model.bo.InvoiceDetailsBo;
import cn.ygyg.quality.sleuth.application.model.cmd.SupplyDetailCmd;
import cn.ygyg.quality.sleuth.application.service.api.AbnormalSynergiaAppService;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import com.google.common.collect.Lists;
import javafx.util.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2023/5/17 17:10
 * @menu
 */
@Service
public class AbnormalSynergiaAppServiceImpl implements AbnormalSynergiaAppService {

    @Autowired
    PerformanceDeliveryHandler deliveryHandler;

    @Override
    public PagedResultVo<InvoiceDetailsBo> supplyDetail(Long eid, SupplyDetailCmd supplyDetailCmd) {
        //转换参数 调用dubbo
        List<SupplyDetailCmd.SupplyDetail> supplyDetailList = supplyDetailCmd.getSupplyDetailList();
        List<Pair<String, String>> pairList = Lists.newArrayList();
        for (SupplyDetailCmd.SupplyDetail supplyDetail : supplyDetailList) {
            Pair pair = new Pair(supplyDetail.getGoodsUniqueCode(), supplyDetail.getBatchNo());
            pairList.add(pair);
        }
        PagedResultVo<ReceiveBatchDto> pagedResult = deliveryHandler.invoiceDetails(supplyDetailCmd.getPageNum(), supplyDetailCmd.getPageSize(), eid, null, pairList);
        // 转换
        List<InvoiceDetailsBo> dateList = pagedResult.getRecords().stream().map(x -> {
            InvoiceDetailsBo bo = new InvoiceDetailsBo();
            bo.setReceiveEnterpriseId(x.getReceiveEnterpriseId());
            bo.setReceiveEnterpriseName(x.getReceiveEnterpriseName());
            bo.setReceiveNo(x.getReceiveNo());
            bo.setReceiveTime(DateUtil.localDateTimeToDate(x.getReceiveTime()));
            bo.setReceiver(x.getReceiveName());
            bo.setReceiverPhone(x.getReceivePhone());
            bo.setReceiveDetails(x.getReceiveDetails().stream().map(rd -> {
                InvoiceDetailsBo.ReceiveDetail detail = new InvoiceDetailsBo.ReceiveDetail();
                detail.setGoodsCode(rd.getPlatGoodsNo());
                detail.setGoodsName(rd.getPlatGoodsName());
                detail.setBatchNo(rd.getBatchNo());
                detail.setGoodsNum(rd.getGoodsNum());

                return detail;
            }).collect(Collectors.toList()));

            return bo;
        }).collect(Collectors.toList());
        // 返回
        return PageConverter.pagedResult(dateList, pagedResult.getTotal(), pagedResult.getPageNum(), pagedResult.getPageSize());
    }

}
