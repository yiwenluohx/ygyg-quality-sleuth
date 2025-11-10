package cn.ygyg.quality.sleuth.application.model.bo;

/**文件下指标项下拉列表出参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/12 14:26
 * @menu
 */
public class FileStandardItemBo {
    /**
     * 文件控制标准项主键
     * Code generator automatic generation
     */
    private Long fileStandardItemId;
    /**
     * 指标项名称
     * Code generator automatic generation
     */
    private String itemName;

    public Long getFileStandardItemId() {
        return fileStandardItemId;
    }

    public void setFileStandardItemId(Long fileStandardItemId) {
        this.fileStandardItemId = fileStandardItemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }
}
