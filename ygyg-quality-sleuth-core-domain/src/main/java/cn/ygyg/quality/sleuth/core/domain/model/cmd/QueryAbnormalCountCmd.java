package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import java.util.List;

/**
 * 异常概述 Sql入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/25 11:11
 * @menu 异常概述 Sql入参
 */
public class QueryAbnormalCountCmd extends ProcessedListCmd{
    /**
     * 类目list
     */
    private List<String> categoryUniqueCodeList;
    /**
     * 批次列表
     */
    private List<String> batchNoList;

    public List<String> getCategoryUniqueCodeList() {
        return categoryUniqueCodeList;
    }

    public void setCategoryUniqueCodeList(List<String> categoryUniqueCodeList) {
        this.categoryUniqueCodeList = categoryUniqueCodeList;
    }

    public List<String> getBatchNoList() {
        return batchNoList;
    }

    public void setBatchNoList(List<String> batchNoList) {
        this.batchNoList = batchNoList;
    }
}
