package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.quality.sleuth.application.model.cmd.StandardItemCmd;
import cn.ygyg.quality.sleuth.core.domain.model.CategoryAttr;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.CheckAttrUUID;

import java.util.List;

public interface SleuthFileAppService {

    /**
     * 文件标准项保存
     * @param itemCmd
     * @return
     */
    Long save(StandardItemCmd itemCmd);


    /**
     * 文件标准项删除
     * @param itemId
     */
    void deleteItem(Long itemId);

    /**
     * 属性值处理
     * @param categoryAttrs
     * @return
     */
    CheckAttrUUID attrUUID(List<CategoryAttr> categoryAttrs);
}
