package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.QasleuthCheckFile;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CategoryFileBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckFileCatetorySearchResultBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CategoryFileSearchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckFileCatetoryCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckFileCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckFileStandardCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.QasleuthCheckFileMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.QasleuthCheckFileService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.google.common.collect.Lists;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * qasleuth_check_file
 *
 * @author chenzhongyu
 * @version 1.0.0
 * @date 2022/07/19 10:36
 */
@Service("qasleuthCheckFileService")
public class QasleuthCheckFileServiceImpl extends BaseService<QasleuthCheckFile, QasleuthCheckFileMapper> implements QasleuthCheckFileService {
    @Autowired
    private QasleuthCheckFileMapper qasleuthCheckFileMapper;

    @Override
    public Page<QasleuthCheckFile> searchCheckFileList(CheckFileCmd query) {
        PageHelper.startPage(query.getPageNum(), query.getPageSize());

        return qasleuthCheckFileMapper.selectCheckFileList(query);

    }

    @Override
    public Page<CheckFileCatetorySearchResultBo> searchCheckFileByCategory(CheckFileCatetoryCmd query) {
        // 分页查询
        return PageHelper.startPage(query.getPageNum(), query.getPageSize()).doSelectPage(() -> {
            //  类目方式搜索存在统计文件列表
            qasleuthCheckFileMapper.getFileCountByCategory(query);
        });
    }

    @Override
    public Page<QasleuthCheckFile> searchCheckFileStandardList(CheckFileStandardCmd query) {
        return PageHelper.startPage(query.getPageNum(), query.getPageSize()).doSelectPage(() -> {
            //  查询某个类目下的质检文件
            qasleuthCheckFileMapper.selectCategoryfileList(query);
        });
    }

    @Override
    public List<QasleuthCheckFile> selectValidList(List<Long> fileIds) {
        return qasleuthCheckFileMapper.selectValidList(fileIds);
    }


    @Override
    public List<QasleuthCheckFile> selectFileLists(List<Long> fileIds) {
        return CollectionUtils.isEmpty(fileIds) ? Lists.newArrayList() : this.getMapper().findFileList(fileIds);
    }


    @Override
    public Page<CategoryFileBo> categoryFileSearch(CategoryFileSearchCmd categoryFileSearchCmd) {
        // 分页查询
        return PageHelper.startPage(categoryFileSearchCmd.getPageNum(), categoryFileSearchCmd.getPageSize()).doSelectPage(() -> {
            //  类目方式搜索存在统计文件列表
            this.getMapper().categoryFileSearch(categoryFileSearchCmd);
        });
    }

    @Override
    public List<CategoryFileBo> categoryFileQuery(CategoryFileSearchCmd categoryFileSearchCmd) {
        return this.getMapper().fileSearchByCategory(categoryFileSearchCmd);
    }

    @Override
    public List<QasleuthCheckFile> selectStaleDatedList(List<Long> fileIds) {
        return this.getMapper().selectStaleDatedList(fileIds);
    }
}