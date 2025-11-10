package cn.ygyg.quality.sleuth.job;

import cn.ygyg.quality.sleuth.common.enums.BlockChainStatusEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.BlockChain;
import cn.ygyg.quality.sleuth.core.domain.service.api.BlockChainService;
import cn.ygyg.quality.sleuth.integration.hs.HsBlockchainService;
import com.google.common.collect.Lists;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import top.rdfa.timer.client.annotation.RdfaJob;
import top.rdfa.timer.client.handler.RdfaJobHandler;

import java.util.List;

/**
 *
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/19 9:56
 */
@Component
@RdfaJob("blockChainHandlerJob")
public class BlockChainHandleJob extends RdfaJobHandler {

    private static Logger logger = LoggerFactory.getLogger(BlockChainHandleJob.class);

    @Autowired
    BlockChainService blockChainService;

    @Autowired
    HsBlockchainService hsBlockchainService;


    @Override
    protected boolean doExecute(String s) {
        List<Integer> statusList = Lists.newArrayList(BlockChainStatusEnum.CHAIN_NOT_LINKED.getCode());
        List<BlockChain> blockChains =  blockChainService.selectByStatus(statusList);
        if(CollectionUtils.isEmpty(blockChains)){
            logger.info("BlockChainHandleJob no data need to handle!");
        }

        blockChains.forEach(itemChain->handleItemChain(itemChain));

        return true;
    }

    private void handleItemChain(BlockChain blockChain){
        try {
            String chainTxId = hsBlockchainService.upChain(blockChain.getBizUuid(), blockChain.getBizType() + "", blockChain.getBlockChainContent(), blockChain.getBlockChainHash(), blockChain.getRemark());

            BlockChain updateChain = new BlockChain();
            updateChain.setBlockChainId(blockChain.getBlockChainId());
            updateChain.setTxId(chainTxId);
            updateChain.setBlockChainStatus(BlockChainStatusEnum.CHAIN_LINKED.getCode());
            blockChainService.update(updateChain);
        }catch (Exception e){
            logger.info("BlockChainHandleJob request hs result error :{}",e);
        }
    }
}
