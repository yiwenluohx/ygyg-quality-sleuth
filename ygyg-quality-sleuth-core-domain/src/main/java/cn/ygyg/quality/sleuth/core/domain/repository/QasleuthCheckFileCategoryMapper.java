package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.QasleuthCheckFileCategory;
import cn.ygyg.quality.sleuth.core.domain.model.bo.FileCategoryCountBo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * qasleuth_check_file_category
 *
 * @author chenzhongyu
 * @version 1.0.0
 * @date 2022/07/19 10:40
 */
public interface QasleuthCheckFileCategoryMapper extends Mapper<QasleuthCheckFileCategory> {

    /**
     * 统计文件关联的类目数量
     * @param fileIds
     * @return
     */
    List<FileCategoryCountBo> countCategoryByFileIds(@Param("fileIds") List<Long> fileIds);
    /**
     * 逻辑删除
     * @param fileId
     */
    void updateForDeleted(@Param("fileId") Long fileId, @Param("categoryUniqueCodes") List<String> categoryUniqueCodes);

    /**
     * 根据条件逻辑删除
     * @param fileId
     * @param categoryUniqueCodes
     */
    void updateForDeletedWithOutCategoryId(@Param("fileId") Long fileId,@Param("categoryUniqueCodes") List<String> categoryUniqueCodes);

    /**
     * 查询制定类目下文件关系
     * @param qualityCheckFileId
     * @param categoryUniqueCodes
     * @return
     */
    List<QasleuthCheckFileCategory> selectByFileIdAndCategoryIds(@Param("fileId") Long qualityCheckFileId, @Param("categoryUniqueCodes")List<String> categoryUniqueCodes);
    /**
     * 已主键判断添加还是删除
     *
     * @param saveOrUpdateDb
     */
    void saveOrUpdateList(@Param("fileCategories") List<QasleuthCheckFileCategory> saveOrUpdateDb);

    /**
     * 查询当前类目下和类目为空的数据
     * @param categoryUniqueCode
     * @return
     */
    List<QasleuthCheckFileCategory> selectStandardFileQuery(String categoryUniqueCode);
}