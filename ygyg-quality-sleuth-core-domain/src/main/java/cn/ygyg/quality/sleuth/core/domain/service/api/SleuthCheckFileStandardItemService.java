package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckFileStandardItem;
import cn.ygyg.quality.sleuth.core.domain.model.bo.excel.StandardItemListBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckFileStandardItemCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.FileItemExportCmd;
import com.github.pagehelper.Page;

import java.util.List;

/**
 * sleuth_check_file_standard_item
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
public interface SleuthCheckFileStandardItemService extends IBaseService<SleuthCheckFileStandardItem> {
    /**
     * 按照条件查询 质量文件控制标准项
     * @return
     */
    Page<SleuthCheckFileStandardItem> selectList(CheckFileStandardItemCmd checkFileStandardItemCmd);


    List<SleuthCheckFileStandardItem> selectByFileIds(List<Long> fileIds);

    List<SleuthCheckFileStandardItem> selectByItemIds(List<Long> itemIds);

    /**
     * 查询文件下的项分组
     * @param checkFileId
     * @return
     */
    List<String> fileItemGroupQuery(Long checkFileId);

    List<StandardItemListBo> itemListExport(FileItemExportCmd exportCmd);
}