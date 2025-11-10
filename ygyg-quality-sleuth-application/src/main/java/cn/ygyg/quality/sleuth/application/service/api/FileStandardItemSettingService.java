package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.AttrRationSettingBo;
import cn.ygyg.quality.sleuth.application.model.bo.CheckFileItemBo;
import cn.ygyg.quality.sleuth.application.model.bo.CheckFileStandardItemBo;
import cn.ygyg.quality.sleuth.application.model.bo.FileStandardItemBo;
import cn.ygyg.quality.sleuth.application.model.cmd.AttrSettingExcelCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckFileIdCmd;
import cn.ygyg.quality.sleuth.core.domain.model.CategoryAttr;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.CheckAttrUUID;

import java.util.List;

/**
 * 标准文件控制标准项 接口
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/11 11:00
 * @menu 标准文件控制标准项 接口
 */
public interface FileStandardItemSettingService {
    /**
     * 文件控制标准项 列表
     * @param checkFileId
     * @return
     */
    PagedResultVo<CheckFileStandardItemBo> fileStandardItemService(CheckFileIdCmd checkFileId);

    /**
     * 文件下指标项下拉列表
     * @param aLong
     * @return
     */
    List<FileStandardItemBo> fileItemListQuery(Long aLong);

    CheckFileItemBo getFileStandardItem(Long aLong);

    List<AttrRationSettingBo> doAttrInfo(List<AttrSettingExcelCmd> cmds, String categoryUniqueCode);

    CheckAttrUUID attrUUID(List<CategoryAttr> categoryAttrs);
}
