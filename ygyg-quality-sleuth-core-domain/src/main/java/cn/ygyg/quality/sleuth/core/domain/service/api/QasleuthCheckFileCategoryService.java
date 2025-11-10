package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.QasleuthCheckFileCategory;
import cn.ygyg.quality.sleuth.core.domain.model.bo.FileCategoryCountBo;

import java.util.List;

/**
 * qasleuth_check_file_category
 *
 * @author chenzhongyu
 * @version 1.0.0
 * @date 2022/07/19 10:40
 */
public interface QasleuthCheckFileCategoryService extends IBaseService<QasleuthCheckFileCategory> {

    /**
     * 统计文件关联的类目数量
     * @param fileIds
     * @return
     */
    List<FileCategoryCountBo> countCategoryByFileIds(List<Long> fileIds);
    /**
     * 逻辑删除文件关联的类目
     * @param fileId
     */
    void updateCategoryFileDeleted(Long fileId,List<String> categoryUniqueCodes);
    /**
     * 根据条件逻辑删除
     * @param fileId
     * @param categoryUniqueCodes
     */
    void updateForDeletedWithOutCategoryId(Long fileId, List<String> categoryUniqueCodes);
    /**
     * 根据文件id和类目查询
     * @param qualityCheckFileId
     * @param categoryUniqueCodes
     * @return
     */
    List<QasleuthCheckFileCategory> findByFileIdAndCategoryIds(Long qualityCheckFileId, List<String> categoryUniqueCodes);

    /**
     * 功能描述: 已主键判断添加还是删除
     *
     * @param:
     * @return:
     */
    void saveOrUpdateList(List<QasleuthCheckFileCategory> saveOrUpdateDb);

    List<QasleuthCheckFileCategory> queryByCategoryUniqueCode(String categoryUniqueCode);

    /**
     * 查询当前类目下和类目为空的数据
     * @param categoryUniqueCode
     * @return
     */
    List<QasleuthCheckFileCategory> selectStandardFileQuery(String categoryUniqueCode);
}