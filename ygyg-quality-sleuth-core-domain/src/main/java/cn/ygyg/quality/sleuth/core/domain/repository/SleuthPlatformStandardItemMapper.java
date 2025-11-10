package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckFileStandardItem;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItem;
import cn.ygyg.quality.sleuth.core.domain.model.bo.StandardItemInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.excel.PlatformItemExportBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformItemExportCmd;
import org.apache.ibatis.annotations.Param;

import java.util.List;

import com.github.pagehelper.Page;

/**
 * sleuth_platform_standard_item
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
public interface SleuthPlatformStandardItemMapper extends Mapper<SleuthPlatformStandardItem> {


    List<SleuthPlatformStandardItem> selectListByPlatformStandardIds(@Param("list") List<Long> standardIds);

    /**
     * 按照条件查询 质量标准项列表
     *
     * @return
     */
    Page<SleuthPlatformStandardItem> selectList(SleuthPlatformStandardItem sleuthPlatformStandardItem);

    /**
     * 按照条件查询 质量标准项列表 （模糊查询）
     * @param sleuthPlatformStandardItem
     * @return
     */
    Page<SleuthPlatformStandardItem> queryListByCondition(SleuthPlatformStandardItem sleuthPlatformStandardItem);

    /**
     * 逻辑删除
     * @param platformStandardId
     */
    void deleteByStandardId(@Param("platformStandardId") Long platformStandardId);



    void updateDeleteBatchByItemIds(@Param("list") List<Long> itemIds);

    /**
     * 获取标准-质检项列表
     * @param query
     * @return
     */
    List<StandardItemInfoBo> queryStandardItemList(SleuthPlatformStandardItem query);


    List<PlatformItemExportBo> selectPlatformItemListExport(PlatformItemExportCmd exportCmd);


    /**
     * 更新最新标志
     *
     * @param standardId 标准id
     * @param latestFlag 最新标志
     * @param eid        开斋节
     * @param userId     用户id
     * @return {@link Integer}
     */
    Integer updateLatestFlag(@Param("standardId") long standardId, @Param("latestFlag") int latestFlag, @Param("eid") long eid, @Param("userId") long userId);

    List<SleuthPlatformStandardItem> selectNewItemList(@Param("standardItemUniqueCodeList")List<String> standardItemUniqueCodeList);
}