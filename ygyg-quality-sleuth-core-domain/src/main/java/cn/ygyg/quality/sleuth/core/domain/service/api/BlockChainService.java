package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.BlockChain;

import java.util.List;

/**
 * block_chain
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2022/12/18 19:35
 */
public interface BlockChainService extends IBaseService<BlockChain> {

    List<BlockChain> selectByStatus(List<Integer> statusList);
}