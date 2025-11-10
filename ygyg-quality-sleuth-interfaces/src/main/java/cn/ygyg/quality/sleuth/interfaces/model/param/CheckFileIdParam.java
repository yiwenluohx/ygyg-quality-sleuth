package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.quality.framework.core.pager.PagerModel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 标准文件质控标准项 前端入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/11 19:14
 * @menu 标准文件质控标准项 前端入参
 */
@ApiModel(value = "标准文件质控标准项 ")
public class CheckFileIdParam extends PagerModel implements Serializable {
    /**
     * 依据文件主键ID
     */
    @ApiModelProperty(value = "依据文件主键ID")
    @NotNull(message = "依据文件主键ID不能为空")
    private Long checkFileId;

    /**
     * 质检项名称
     */
    @ApiModelProperty(value = "质检项名称")
    private String itemName;

    /**
     * 指控项组
     */
    @ApiModelProperty(value = "质控项组")
    private String itemGroup;

    /**
     * 标准分类
     */
    @ApiModelProperty(value = "标准分类")
    private Integer standardClassify;

    /**
     * 指标对象
     */
    @ApiModelProperty(value = "指标对象")
    private Integer targetObjectType;

    public Long getCheckFileId() {
        return checkFileId;
    }

    public void setCheckFileId(Long checkFileId) {
        this.checkFileId = checkFileId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemGroup() {
        return itemGroup;
    }

    public void setItemGroup(String itemGroup) {
        this.itemGroup = itemGroup;
    }

    public Integer getStandardClassify() {
        return standardClassify;
    }

    public void setStandardClassify(Integer standardClassify) {
        this.standardClassify = standardClassify;
    }

    public Integer getTargetObjectType() {
        return targetObjectType;
    }

    public void setTargetObjectType(Integer targetObjectType) {
        this.targetObjectType = targetObjectType;
    }
}
