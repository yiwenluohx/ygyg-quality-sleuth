package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.BlockChain;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * block_chain
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2022/12/18 19:35
 */
public interface BlockChainMapper extends Mapper<BlockChain> {


    List<BlockChain> selectListByStatusList(@Param("list") List<Integer> statusList);
}