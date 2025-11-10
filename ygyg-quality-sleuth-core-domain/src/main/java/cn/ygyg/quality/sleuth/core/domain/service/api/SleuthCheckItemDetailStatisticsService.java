package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.common.enums.SceneTypeEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemDetailStatistics;
import cn.ygyg.quality.sleuth.core.domain.model.bo.GoodsInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ItemAnalysisGoodsCmd;

import java.util.Date;
import java.util.List;

/**
 * sleuth_check_item_detail_statistics
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/06/07 14:01
 */
public interface SleuthCheckItemDetailStatisticsService extends IBaseService<SleuthCheckItemDetailStatistics> {

    /**
     * 查询项目细节值
     *
     * @param startTime      开始时间
     * @param endTime        结束时间
     * @param itemDetailName 项目细节名字
     * @param classType      类类型
     * @param enterpriseId   企业标识
     * @param sceneTypeEnum  现场枚举类型
     * @return {@link List}<{@link SleuthCheckItemDetailStatistics}>
     */
    List<SleuthCheckItemDetailStatistics> queryItemDetailValues(Date startTime,Date endTime,String itemDetailName, Integer classType, Long enterpriseId, SceneTypeEnum sceneTypeEnum,String goodsCode);

    /**
     * 查询项目细节名字
     *
     * @param startTime     开始时间
     * @param endTime       结束时间
     * @param itemNames     项目名称
     * @param classType     类类型
     * @param enterpriseId  企业标识
     * @param sceneTypeEnum 现场枚举类型
     * @return {@link List}<{@link String}>
     */
    List<String> queryItemDetailName(Date startTime,Date endTime,List<String> itemNames, Integer classType, Long enterpriseId, SceneTypeEnum sceneTypeEnum,String goodsCode);

    /**
     * 删除统计通过时间
     *
     * @param startTime 开始时间
     */
    void deleteByStatisticsTime(String startTime,Integer goodsFlag);

    /**
     * 查询商品信息
     * @param goodsCmd
     * @return
     */
    List<GoodsInfoBo> selectGoodsInfo(ItemAnalysisGoodsCmd goodsCmd);

    /**
     * 删除时间段内的统计数据
     * @param startTime
     * @param endTime
     */
    void updateForDeletedByTime(String startTime, String endTime,Integer classType);
}