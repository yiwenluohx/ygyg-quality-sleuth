package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckFileStandardItem;
import cn.ygyg.quality.sleuth.core.domain.model.bo.excel.StandardItemListBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckFileStandardItemCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.FileItemExportCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckFileStandardItemMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckFileStandardItemService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.google.common.collect.Lists;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * sleuth_check_file_standard_item
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
@Service("sleuthCheckFileStandardItemService")
public class SleuthCheckFileStandardItemServiceImpl extends BaseService<SleuthCheckFileStandardItem,SleuthCheckFileStandardItemMapper> implements SleuthCheckFileStandardItemService {

    @Override
    public Page<SleuthCheckFileStandardItem> selectList(CheckFileStandardItemCmd checkFileStandardItemCmd){
        PageHelper.startPage(checkFileStandardItemCmd.getPageNum(),checkFileStandardItemCmd.getPageSize());
        return this.getMapper().queryItemListByFileId(checkFileStandardItemCmd.getSleuthCheckFileStandardItem());
    };



    @Override
    public List<SleuthCheckFileStandardItem> selectByFileIds(List<Long> fileIds){
        if(CollectionUtils.isEmpty(fileIds)){
            return Lists.newArrayList();
        }
        return this.getMapper().selectListByFileIds(fileIds);
    }



    @Override
    public List<SleuthCheckFileStandardItem> selectByItemIds(List<Long> itemIds){
        if(CollectionUtils.isEmpty(itemIds)){
            return Lists.newArrayList();
        }
        return this.getMapper().selectListByIds(itemIds).stream().filter(x->x.getDeleteFlag()== YesOrNo._0.getCode()).collect(Collectors.toList());
    }

    @Override
    public List<String> fileItemGroupQuery(Long checkFileId) {
        return this.getMapper().fileItemGroupQuery(checkFileId);
    }

    @Override
    public List<StandardItemListBo> itemListExport(FileItemExportCmd exportCmd){
        return this.getMapper().selectItemListExport(exportCmd);
    }
}