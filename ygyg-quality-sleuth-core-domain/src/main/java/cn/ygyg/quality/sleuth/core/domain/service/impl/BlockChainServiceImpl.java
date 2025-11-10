package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.BlockChainStatusEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.BlockChain;
import cn.ygyg.quality.sleuth.core.domain.repository.BlockChainMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.BlockChainService;
import com.google.common.collect.Lists;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * block_chain
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2022/12/18 19:35
 */
@Service("blockChainService")
public class BlockChainServiceImpl extends BaseService<BlockChain,BlockChainMapper> implements BlockChainService {




    @Override
    public List<BlockChain> selectByStatus(List<Integer> statusList){
        if(CollectionUtils.isEmpty(statusList)){
            return Lists.newArrayList();
        }
        return this.getMapper().selectListByStatusList(statusList);
    }
}