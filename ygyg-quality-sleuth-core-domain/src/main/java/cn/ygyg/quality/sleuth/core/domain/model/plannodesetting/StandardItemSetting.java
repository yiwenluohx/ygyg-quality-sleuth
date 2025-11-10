package cn.ygyg.quality.sleuth.core.domain.model.plannodesetting;



/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 下午2:06
 * @menu
 */
public class StandardItemSetting {

    private Long platformStandardItemSettingId;
    /**
     * 平台标准项ID
     * Code generator automatic generation
     */
    private Long platformStandardItemId;


    /**
     * 平台标准项Code
     * Code generator automatic generation
     */
    private String itemUniqueCode;

    /**
     * 标准值名称
     */
    private String standardItemName;
    /**
     * 平台b标准ID
     * Code generator automatic generation
     */
    private Long platformStandardId;
    /**
     * 标准值类型:0定量,1定性,2枚举,3判断
     * Code generator automatic generation
     */
    private Integer standardType;
    /**
     * 值域类型 0未知 1通用标准 2属性
     * Code generator automatic generation
     */
    private Integer computeType;
    /**
     * 质检标准信息
     * Code generator automatic generation
     */
    private String standardItemDetail;

    public Long getPlatformStandardItemSettingId() {
        return platformStandardItemSettingId;
    }

    public void setPlatformStandardItemSettingId(Long platformStandardItemSettingId) {
        this.platformStandardItemSettingId = platformStandardItemSettingId;
    }

    public Long getPlatformStandardItemId() {
        return platformStandardItemId;
    }

    public void setPlatformStandardItemId(Long platformStandardItemId) {
        this.platformStandardItemId = platformStandardItemId;
    }

    public Long getPlatformStandardId() {
        return platformStandardId;
    }

    public void setPlatformStandardId(Long platformStandardId) {
        this.platformStandardId = platformStandardId;
    }

    public Integer getStandardType() {
        return standardType;
    }

    public void setStandardType(Integer standardType) {
        this.standardType = standardType;
    }

    public Integer getComputeType() {
        return computeType;
    }

    public void setComputeType(Integer computeType) {
        this.computeType = computeType;
    }

    public String getStandardItemDetail() {
        return standardItemDetail;
    }

    public void setStandardItemDetail(String standardItemDetail) {
        this.standardItemDetail = standardItemDetail;
    }

    public String getStandardItemName() {
        return standardItemName;
    }

    public void setStandardItemName(String standardItemName) {
        this.standardItemName = standardItemName;
    }

    public String getItemUniqueCode() {
        return itemUniqueCode;
    }

    public void setItemUniqueCode(String itemUniqueCode) {
        this.itemUniqueCode = itemUniqueCode;
    }
}
