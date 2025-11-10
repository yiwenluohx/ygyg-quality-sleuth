package cn.ygyg.quality.sleuth.interfaces.model.param;

import javax.persistence.Column;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/18 11:32
 * @menu
 */
public class FileStandardParam {
    @NotNull(message = "文件id为空")
    private Long checkFileId;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    @NotBlank(message = "类目编码")
    private String categoryUniqueCode;

    public Long getCheckFileId() {
        return checkFileId;
    }

    public void setCheckFileId(Long checkFileId) {
        this.checkFileId = checkFileId;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }
}
