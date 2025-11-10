package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.QasleuthCheckFile;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandard;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckPlanBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlatformStandardQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckFileCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformStandardQueryCmd;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * sleuth_platform_standard
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
public interface SleuthPlatformStandardMapper extends Mapper<SleuthPlatformStandard> {


    /**
     * 平台标准列表分页查询
     *
     * @param cmd
     * @return
     */
    Page<PlatformStandardQueryBo> queryWithPage(PlatformStandardQueryCmd cmd);


    /**
     * 查询最大版本
     *
     * @param platformStandardUniqueCode
     * @return
     */
    SleuthPlatformStandard findMaxVersion(@Param("platformStandardUniqueCode") String platformStandardUniqueCode);

    /**
     * 查询待生效可以变成已生效的数据
     *
     * @return
     */
    List<SleuthPlatformStandard> findToValidData();

    /**
     * 获取反馈页面标准名称列表
     *
     * @param eid
     * @param categoryUniqueCode
     * @return
     */
    List<SleuthPlatformStandard> selectStandardList(@Param("eid") Long eid, @Param("categoryUniqueCode") String categoryUniqueCode);

    /**
     * 回退
     * @param platformStandardId
     */
    void undo(@Param("platformStandardId") Long platformStandardId);

    List<String> fileItemGroupQuery(@Param("standardIds") List<Long> standardIds);

    List<CheckPlanBo> planItemCount(@Param("standardUniqueCodeList")List<String> standardUniqueCodeList);
}