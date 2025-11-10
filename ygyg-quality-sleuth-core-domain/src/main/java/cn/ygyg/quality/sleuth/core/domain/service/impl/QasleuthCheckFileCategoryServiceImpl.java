package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.QasleuthCheckFileCategory;
import cn.ygyg.quality.sleuth.core.domain.model.bo.FileCategoryCountBo;
import cn.ygyg.quality.sleuth.core.domain.repository.QasleuthCheckFileCategoryMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.QasleuthCheckFileCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import top.rdfa.framework.utils.collection.Lists;

import java.util.List;

/**
 * qasleuth_check_file_category
 *
 * @author chenzhongyu
 * @version 1.0.0
 * @date 2022/07/19 10:40
 */
@Service("qasleuthCheckFileCategoryService")
public class QasleuthCheckFileCategoryServiceImpl extends BaseService<QasleuthCheckFileCategory,QasleuthCheckFileCategoryMapper> implements QasleuthCheckFileCategoryService {

    @Override
    public List<FileCategoryCountBo> countCategoryByFileIds(List<Long> fileIds) {
        if(CollectionUtils.isEmpty(fileIds)){
            return Lists.newArrayList();
        }
        return this.getMapper().countCategoryByFileIds(fileIds);
    }

    @Override
    public void updateCategoryFileDeleted(Long fileId, List<String> categoryUniqueCodes) {
        if(fileId ==null || fileId<=0L){
            return;
        }
        this.getMapper().updateForDeleted(fileId,categoryUniqueCodes);
    }

    @Override
    public void updateForDeletedWithOutCategoryId(Long fileId, List<String> categoryUniqueCodes) {
        if(fileId ==null || fileId<=0L){
            return;
        }
        this.getMapper().updateForDeletedWithOutCategoryId(fileId,categoryUniqueCodes);

    }

    @Override
    public List<QasleuthCheckFileCategory> findByFileIdAndCategoryIds(Long qualityCheckFileId, List<String> categoryUniqueCodes) {
        if(CollectionUtils.isEmpty(categoryUniqueCodes) || qualityCheckFileId == null){
            return Lists.newArrayList();
        }
        return this.getMapper().selectByFileIdAndCategoryIds(qualityCheckFileId,categoryUniqueCodes);

    }

    @Override
    public void saveOrUpdateList(List<QasleuthCheckFileCategory> saveOrUpdateDb) {
        this.getMapper().saveOrUpdateList(saveOrUpdateDb);
    }

    @Override
    public List<QasleuthCheckFileCategory> queryByCategoryUniqueCode(String categoryUniqueCode) {
        QasleuthCheckFileCategory param = new QasleuthCheckFileCategory();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setCategoryUniqueCode(categoryUniqueCode);
       return this.getMapper().selectList(param);
    }

    @Override
    public List<QasleuthCheckFileCategory> selectStandardFileQuery(String categoryUniqueCode) {
        return this.getMapper().selectStandardFileQuery(categoryUniqueCode);
    }

}