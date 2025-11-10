package cn.ygyg.quality.sleuth.interfaces.model.vo;

import cn.ygyg.quality.sleuth.application.model.bo.CategoryDetailBo;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.StaticStandardSetting;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.List;

/**
 * 平台质量标准项配置 Vo
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/13 14:10
 * @menu 平台质量标准项配置 Vo
 */
public class PlatformStandardSettingVo extends StaticStandardSetting implements Serializable {
    /**
     * 平台控制标准项配置主键
     */
    @ApiModelProperty(value = "平台控制标准项配置主键")
    private Long PlatformStandardItemSettingId;
    /**
     * 平台控制标准项主键
     */
    @ApiModelProperty(value = "平台控制标准项主键")
    private Long PlatformStandardItemId;
    /**
     * 唯一类目编码
     */
    @ApiModelProperty(value = "唯一类目编码")
    private String categoryUniqueCode;
    /**
     * 类目名称路径
     */
    @ApiModelProperty(value = "类目名称路径")
    private String categoryNamePath;
    /**
     * 类目属性
     */
    @ApiModelProperty(value = "类目属性")
    private List<CategoryDetailBo> categoryDetailList;


    public Long getPlatformStandardItemSettingId() {
        return PlatformStandardItemSettingId;
    }

    public void setPlatformStandardItemSettingId(Long platformStandardItemSettingId) {
        PlatformStandardItemSettingId = platformStandardItemSettingId;
    }

    public Long getPlatformStandardItemId() {
        return PlatformStandardItemId;
    }

    public void setPlatformStandardItemId(Long platformStandardItemId) {
        PlatformStandardItemId = platformStandardItemId;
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
