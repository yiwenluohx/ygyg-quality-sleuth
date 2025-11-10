package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.QasleuthCheckFile;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CategoryFileBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckFileCatetorySearchResultBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CategoryFileSearchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckFileCatetoryCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckFileCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckFileStandardCmd;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * qasleuth_check_file
 *
 * @author chenzhongyu
 * @version 1.0.0
 * @date 2022/07/19 10:36
 */
public interface QasleuthCheckFileMapper extends Mapper<QasleuthCheckFile> {
    /**
     * 质检文件列表查询
     * @param query
     * @return
     */
    Page<QasleuthCheckFile> selectCheckFileList(CheckFileCmd query);

    /**
     *类目方式搜索存在统计文件列表
     * @param query
     * @return
     */
    List<CheckFileCatetorySearchResultBo>  getFileCountByCategory(CheckFileCatetoryCmd query);
    /**
     * 某类目下的质检文件列表查询
     *
     * @param query
     * @return
     * @version 1.0.0
     * @author chenzhongyu
     * @since 2021/12/2
     */
    List<QasleuthCheckFile> selectCategoryfileList(CheckFileStandardCmd query);

    /**
     * 查询有效的质量文件列表
     * @param fileIds
     * @return
     */
    List<QasleuthCheckFile> selectValidList(@Param("fileIds") List<Long> fileIds);


    List<QasleuthCheckFile> findFileList(@Param("fileIds") List<Long> fileIds);
    /**
     * 条件查询类目下的文件列表
     * @param categoryFileSearchCmd
     * @return
     */
    List<CategoryFileBo> categoryFileSearch(CategoryFileSearchCmd categoryFileSearchCmd);
    /**
     * 查询过期的质量文件列表
     * @param fileIds
     * @return
     */
    List<QasleuthCheckFile> selectStaleDatedList(@Param("fileIds") List<Long> fileIds);

    /**
     * 类目下有效文件集合
     * @param categoryFileSearchCmd
     * @return
     */
    List<CategoryFileBo> fileSearchByCategory(CategoryFileSearchCmd categoryFileSearchCmd);
}