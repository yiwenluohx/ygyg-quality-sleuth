package cn.ygyg.quality.sleuth.application.statistics.api;

import cn.ygyg.quality.sleuth.application.model.bo.InStorageBatchStatisticsBo;
import cn.ygyg.quality.sleuth.application.model.bo.ItemDetailValuesBo;
import cn.ygyg.quality.sleuth.application.model.cmd.InStorageBatchCmd;
import cn.ygyg.quality.sleuth.common.enums.SceneTypeEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemDetailStatistics;
import cn.ygyg.quality.sleuth.core.domain.model.bo.GoodsInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ItemAnalysisGoodsCmd;
import io.swagger.models.auth.In;

import java.util.Date;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/5/16 2:21 PM
 * @menu
 */
public interface ItemDetailStatisticsAppService {


    /**
     * 定时拉取统计指标数据
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     */
    void pullProdItemDetailStatistics(Date startTime, Date endTime);

    /**
     * 查询项目细节值
     *
     * @param startTime      开始时间
     * @param endTime        结束时间
     * @param itemDetailName 项目细节名字
     * @param classType      类类型
     * @param enterpriseId   企业标识
     * @param sceneTypeEnum  现场枚举类型
     * @return {@link ItemDetailValuesBo}
     */
    ItemDetailValuesBo queryItemDetailValues(Date startTime,Date endTime,String itemDetailName, Integer classType, Long enterpriseId, SceneTypeEnum sceneTypeEnum,String goodsCode);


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
     * 插图项目细节集权
     *
     * @param startTimeStr 开始时间str
     * @param data         数据
     */
    void insetItemDetailStatist(String startTimeStr, List<SleuthCheckItemDetailStatistics> data, Integer goodsFlag);

    /**
     * 查询稳定性商品信息
     * @param goodsCmd
     * @return
     */
    List<GoodsInfoBo> goodsInfo(ItemAnalysisGoodsCmd goodsCmd);

    /**
     * 查询各个仓的检测数据
     * @param batchCmd
     * @return
     */
    InStorageBatchStatisticsBo queryWarehouseStatistics(InStorageBatchCmd batchCmd);
}
