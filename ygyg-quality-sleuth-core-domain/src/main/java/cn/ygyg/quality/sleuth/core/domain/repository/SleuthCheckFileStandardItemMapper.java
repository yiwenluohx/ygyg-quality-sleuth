package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckFileStandardItem;

import cn.ygyg.quality.sleuth.core.domain.model.bo.excel.StandardItemListBo;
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
public interface SleuthCheckFileStandardItemMapper extends Mapper<SleuthCheckFileStandardItem> {
    /**
     * 按照条件查询 质量文件控制标准项
     * @return
     */
    Page<SleuthCheckFileStandardItem> queryItemListByFileId(SleuthCheckFileStandardItem sleuthCheckFileStandardItem);

    /**
     * 根据文件id查询
     * @param fileIds
     * @return
     */
    List<SleuthCheckFileStandardItem> selectListByFileIds(List<Long> fileIds);

    /**
     * 查询文件下的项分组
     * @param checkFileId
     * @return
     */
    List<String> fileItemGroupQuery(Long checkFileId);

    /**
     * 文件指标项导出
     * @param fileItemExportCmd
     * @return
     */
    List<StandardItemListBo> selectItemListExport(FileItemExportCmd fileItemExportCmd);
}