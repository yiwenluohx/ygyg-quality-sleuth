package cn.ygyg.quality.sleuth.interfaces.model.param;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Date;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/11 下午1:50
 * @menu
 */
public class StandardCreateParam {

    /**
     * 类目
     */
    @ApiModelProperty(value = "类目")
    @NotNull
    private String categoryUniqueCode ;


    /**
     * 标准名称
     */
    @ApiModelProperty(value = "标准名称")
    @NotNull
    @Size(max = 30, message = "标准名称最长30个字")
    private String standardName;


    /**
     * 复制标准ID
     */
    @ApiModelProperty(value = "复制标准ID")
    private Long copyStandardId;

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getStandardName() {
        return standardName;
    }

    public void setStandardName(String standardName) {
        this.standardName = standardName;
    }

    public Long getCopyStandardId() {
        return copyStandardId;
    }

    public void setCopyStandardId(Long copyStandardId) {
        this.copyStandardId = copyStandardId;
    }
}
