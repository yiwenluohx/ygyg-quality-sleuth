package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandard;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItem;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlatformStandardItemBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.StandardItemInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.excel.PlatformItemExportBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformItemExportCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformStandardInfo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformStandardItemCmd;
import com.github.pagehelper.Page;

import java.util.List;

/**
 * sleuth_platform_standard_item
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
public interface SleuthPlatformStandardItemService extends IBaseService<SleuthPlatformStandardItem> {


    PlatformStandardInfo queryStandardInfo(SleuthPlatformStandard sleuthPlatformStandard);

    /**
     * 质量标准项列表 平台
     * @param platformStandardItemCmd
     * @return
     */
    Page<SleuthPlatformStandardItem> selectList(PlatformStandardItemCmd platformStandardItemCmd);
    /**
     * 质量标准项列表 平台 支持模糊查询
     * @param platformStandardItemCmd
     * @return
     */
    Page<SleuthPlatformStandardItem> queryListByCondition(PlatformStandardItemCmd platformStandardItemCmd);

    List<SleuthPlatformStandardItem> selectByPlatformStandardIds(List<Long> standardIds);

    void deleteByStandardId(Long platformStandardId);

    void updateDeleteBatchByItemIds(List<Long> itemIds);

    /**
     * 获取标准-质检项列表
     * @param query
     * @return
     */
    List<StandardItemInfoBo> queryStandardItemList(SleuthPlatformStandardItem query);


    PlatformStandardItemBo queryStandardInfo(Long standardItemId);


    PlatformStandardItemBo queryStandardInfo(String itemUniqueCode);

    List<PlatformItemExportBo> selectItemExportList(PlatformItemExportCmd exportCmd);


    /**
     * 改变最后标志位通过标准ID
     *
     * @param standardId 标准id
     * @param latestFlag 最后标记
     * @param eid        开斋节
     * @param userId     用户id
     * @return {@link Integer}
     */
    Integer changeLatestFlagByStandardId(Long standardId, YesOrNo latestFlag, long eid, long userId);

    /**
     * 根据项code查询最新的项信息
     * @param standardItemUniqueCodeList
     * @return
     */
    List<SleuthPlatformStandardItem> selectNewItemList(List<String> standardItemUniqueCodeList);
}