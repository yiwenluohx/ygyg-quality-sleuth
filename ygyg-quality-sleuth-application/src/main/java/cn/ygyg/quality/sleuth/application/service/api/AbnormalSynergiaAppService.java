package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.InvoiceDetailsBo;
import cn.ygyg.quality.sleuth.application.model.cmd.SupplyDetailCmd;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2023/5/17 17:10
 * @menu
 */
public interface AbnormalSynergiaAppService {

    /**
     * 供货明细
     * @param eid
     * @param supplyDetailCmd
     * @return
     */
    PagedResultVo<InvoiceDetailsBo> supplyDetail(Long eid, SupplyDetailCmd supplyDetailCmd);
}
