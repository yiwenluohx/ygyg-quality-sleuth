package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.quality.framework.core.pager.PagerModel;
import io.swagger.annotations.ApiModelProperty;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**类目下文件列表入参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/12 10:14
 * @menu
 */
public class CategoryFileParam extends PagerModel implements Serializable {
    /**
     * 类目唯一编码
     */
//    @ApiModelProperty(value = "类目唯一编码")
//    private String categoryUniqueCode;
    @ApiModelProperty(value = "标准id")
    private Long platformStandardId;

    /**
     * 文件编号
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "文件编号")
    private String fileNo;
    /**
     * 文件名称
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "文件名称")
    private String fileName;

    public Long getPlatformStandardId() {
        return platformStandardId;
    }

    public void setPlatformStandardId(Long platformStandardId) {
        this.platformStandardId = platformStandardId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileNo() {
        return fileNo;
    }

    public void setFileNo(String fileNo) {
        this.fileNo = fileNo;
    }
}
