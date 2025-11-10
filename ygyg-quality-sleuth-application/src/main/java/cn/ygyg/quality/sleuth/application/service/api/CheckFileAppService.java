package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;

import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:57
 * @menu
 */
public interface CheckFileAppService {
    /**
     * 质量文件-列表（分页
     * @param checkFileSearchCmd
     * @return
     */
    PagedResultVo<CheckFileSearchBo> searchCheckFileList(CheckFileSearchCmd checkFileSearchCmd);

    /**
     * 质量文件按类目查询列表
     * @param checkFileCatetorySearchCmd
     * @return
     */
    PagedResultVo<CheckFileCatetorySearchBo> searchCheckFileByCategory(CheckFileCatetorySearchCmd checkFileCatetorySearchCmd);

    /**
     * 新增质量文件
     * @param checkFileCreateCmd
     * @param userId
     */
    void createCheckFile(CheckFileCreateCmd checkFileCreateCmd, Long userId);

    /**
     * 查看类目名称
     * @param categoryUniqueCode
     * @return
     */
    CheckFileCategoryNameBo getCategoryName(String categoryUniqueCode);

    /**
     * 编辑质量文件
     * @param checkFileUpdateCmd
     * @param userId
     */
    void updateCheckFile(CheckFileUpdateCmd checkFileUpdateCmd, Long userId);

    /**
     * 质量文件详情
     * @param qualityCheckFileId
     * @return
     */
    CheckFileGetBo getCheckFileDetail(Long qualityCheckFileId);

    /**
     * 类目设置列表查询
     * @param qualityCheckFileId
     * @return
     */
    List<FileCategoryInfoBo> queryFileCategory(Long qualityCheckFileId);

    /**
     * 添加质量文件类目
     * @param checkFileAddCategoryCmd
     * @return
     */
    Long addFileCategory(CheckFileAddCategoryCmd checkFileAddCategoryCmd);

    /**
     * 删除文件类目
     * @param qualityCheckFileId
     */
    void deleteFileCategory( Long qualityCheckFileId,String categoryUniqueCode);

    /**
     * 质量标准文件列表
     * @param checkFileStandardSearchCmd
     * @return
     */
    PagedResultVo<CheckFileStandardSearchBo> searchCheckFileStandardList(CheckFileStandardSearchCmd checkFileStandardSearchCmd);

    /**
     * 标准中的质量文件列表
     * @param s
     * @return
     */
    List<CheckFileStandardQueryBo> queryCheckFileStandardList(String s);

    /**
     * 文件标准项详情
     * @param itemId
     * @return
     */
    CheckFileItemSettingBo fileItemSettingQuery(Long itemId);

    /**
     * 条件查询类目下文件列表
     * @param categoryFileCmd
     * @return
     */
    PagedResultVo<CategoryFileSearchBo> categoryFileSearch(CategoryFileCmd categoryFileCmd);
    /**
     * 条件查询类目下文件列表 不分页
     * @param categoryUniqueCode
     * @return
     */
    List<CategoryFileSearchBo> categoryFileQuery(String categoryUniqueCode);

    /**
     * 文件指标项列表
     * @param fileStandardCmd
     * @return
     */
    List<CheckFileItemBo> fileItemSearch(FileStandardCmd fileStandardCmd);

    /**
     * 查询文件下的项分组
     * @param aLong
     * @return
     */
    List<String> fileItemGroupQuery(Long aLong);
}
