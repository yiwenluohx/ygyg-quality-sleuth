package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemDetailStatistics;
import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.model.bo.GoodsInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ItemAnalysisGoodsCmd;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * sleuth_check_item_detail_statistics
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/06/07 14:01
 */
public interface SleuthCheckItemDetailStatisticsMapper extends Mapper<SleuthCheckItemDetailStatistics> {

    List<String> queryItemDetailName(@Param("startTime")Date startTime,@Param("endTime") Date endTime,@Param("itemNames") List<String> itemNames, @Param("classType") Integer classType, @Param("enterpriseId") Long enterpriseId, @Param("sceneType") int sceneType,@Param("goodsCode") String goodsCode);

    void deleteByStatisticsTime(@Param("statisticsTime") String statisticsTime,@Param("goodsFlag") Integer goodsFlag);

    List<SleuthCheckItemDetailStatistics> queryItemDetailValues(@Param("param")SleuthCheckItemDetailStatistics param,@Param("startTime") Date startTime,@Param("endTime")Date endTime);

    /**
     * 查询商品信息
     * @param goodsCmd
     * @return
     */
    List<GoodsInfoBo> selectGoodsInfo(ItemAnalysisGoodsCmd goodsCmd);

    /**
     * 删除指定时间区间的数据
     * @param startTime
     * @param endTime
     */
    void updateForDeletedByTime(@Param("startTime") String startTime,@Param("endTime") String endTime,@Param("classType") Integer classType);
}