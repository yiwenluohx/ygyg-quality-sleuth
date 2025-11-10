package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.QasleuthCheckFile;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CategoryFileBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckFileCatetorySearchResultBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CategoryFileSearchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckFileCatetoryCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckFileCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckFileStandardCmd;
import com.github.pagehelper.Page;

import java.util.List;

/**
 * qasleuth_check_file
 *
 * @author chenzhongyu
 * @version 1.0.0
 * @date 2022/07/19 10:36
 */
public interface QasleuthCheckFileService extends IBaseService<QasleuthCheckFile> {
    /**
     * 条件查询质量文件列表
     * @param checkFileSearchResultCmd
     * @return
     */
    Page<QasleuthCheckFile> searchCheckFileList(CheckFileCmd checkFileSearchResultCmd);

    /**
     * 类目方式搜索质检文件
     * @param checkFileCatetoryCmd
     * @return
     */
    Page<CheckFileCatetorySearchResultBo> searchCheckFileByCategory(CheckFileCatetoryCmd checkFileCatetoryCmd);
    /**
     * 质量标准文件列表
     * @param query
     * @return
     */
    Page<QasleuthCheckFile> searchCheckFileStandardList(CheckFileStandardCmd query);

    /**
     * 查询有效的质量文件列表
     * @param fileIds
     * @return
     */
    List<QasleuthCheckFile> selectValidList(List<Long> fileIds);

    List<QasleuthCheckFile> selectFileLists(List<Long> fileIds);

    /**
     * 条件查询类目下的文件列表分页
     * @param categoryFileSearchCmd
     * @return
     */
    Page<CategoryFileBo> categoryFileSearch(CategoryFileSearchCmd categoryFileSearchCmd);
    /**
     * 条件查询类目下的文件列表不分页
     * @param categoryFileSearchCmd
     * @return
     */
    List<CategoryFileBo> categoryFileQuery(CategoryFileSearchCmd categoryFileSearchCmd);
    /**
     * 查询过期的质量文件列表
     * @param fileIds
     * @return
     */
    List<QasleuthCheckFile> selectStaleDatedList(List<Long> fileIds);

}