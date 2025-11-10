package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandard;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckPlanBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlatformStandardQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformStandardQueryCmd;
import com.github.pagehelper.Page;
import javafx.util.Pair;

import java.util.List;

/**
 * sleuth_platform_standard
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
public interface SleuthPlatformStandardService extends IBaseService<SleuthPlatformStandard> {


    SleuthPlatformStandard selectOne(Long platformStandardId);

    SleuthPlatformStandard selectValidOne(String standardUniqueCode);

    SleuthPlatformStandard selectLatestOneByNameAndCategory(String categoryUniqueCode, String standardName);

    /**
     * 平台标准列表分页查询
     *
     * @param cmd
     * @return
     */
    Page<PlatformStandardQueryBo> queryWithPage(PlatformStandardQueryCmd cmd);

    SleuthPlatformStandard findMaxVersion(String platformStandardUniqueCode);


    //查询可以从待生效变成有效的数据
    List<SleuthPlatformStandard> findToValidData();

    /**
     * 逻辑删除
     *
     * @param platformStandardId
     */
    String deletePlatformStandard(Long platformStandardId);

    /**
     * 获取反馈页面标准名称列表
     *
     * @param eid
     * @param categoryUniqueCode
     * @return
     */
    List<SleuthPlatformStandard> selectStandardList(Long eid, String categoryUniqueCode);

    /**
     * 获取平台标准池标准数量和涉及类目数量
     *
     * @return
     */
    Pair<Integer, Integer> getPoolStandardAndCategoryNum();

    //回退
    void undo(SleuthPlatformStandard sleuthPlatformStandard);

    /**
     * 标准下项分组
     * @param standardIds
     * @return
     */
    List<String> fileItemGroupQuery(List<Long> standardIds);

    /**
     * 方案引用标准的所有标准项数量
     * @param standardUniqueCodeList
     * @return
     */
    List<CheckPlanBo> planItemCount(List<String> standardUniqueCodeList);
}