package cn.ygyg.quality.sleuth.interfaces.model.vo;

import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.StaticStandardSetting;

import java.io.Serializable;
import java.util.List;

/**
 * 文件相关 质检项标准信息
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/11 19:05
 * @menu 文件相关 质检项标准信息
 */
public class StandardSettingVo extends StaticStandardSetting implements Serializable {
    /**
     * 质量文件控制标准项配置主键
     */
    private Long fileStandardItemSettingId;
    /**
     * 文件控制标准项主键
     */
    private Long fileStandardItemId;
    /**
     * 唯一类目编码
     */
    private String categoryUniqueCode;
    /**
     * 类目名称路径
     */
    private String categoryNamePath;
    /**
     * 类目属性
     */
    private List<CategoryDetailBo> categoryDetailList;


    public Long getFileStandardItemSettingId() {
        return fileStandardItemSettingId;
    }

    public void setFileStandardItemSettingId(Long fileStandardItemSettingId) {
        this.fileStandardItemSettingId = fileStandardItemSettingId;
    }

    public Long getFileStandardItemId() {
        return fileStandardItemId;
    }

    public void setFileStandardItemId(Long fileStandardItemId) {
        this.fileStandardItemId = fileStandardItemId;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getCategoryNamePath() {
        return categoryNamePath;
    }

    public void setCategoryNamePath(String categoryNamePath) {
        this.categoryNamePath = categoryNamePath;
    }

    public List<CategoryDetailBo> getCategoryDetailList() {
        return categoryDetailList;
    }

    public void setCategoryDetailList(List<CategoryDetailBo> categoryDetailList) {
        this.categoryDetailList = categoryDetailList;
    }
}
