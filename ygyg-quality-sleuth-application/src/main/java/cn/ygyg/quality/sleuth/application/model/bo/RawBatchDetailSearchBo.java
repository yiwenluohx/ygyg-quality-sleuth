package cn.ygyg.quality.sleuth.application.model.bo;


/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/15 13:35
 * @menu
 */
public class RawBatchDetailSearchBo extends RawSnProjectItemBo{
    /**
     * 同样品第几次数
     * Code generator automatic generation
     */
    private Integer recheckCount;
    /**
     * 复检唯一code
     * Code generator automatic generation
     */
    private String recheckCode;

    public String getRecheckCode() {
        return recheckCode;
    }

    public void setRecheckCode(String recheckCode) {
        this.recheckCode = recheckCode;
    }

    public Integer getRecheckCount() {
        return recheckCount;
    }

    public void setRecheckCount(Integer recheckCount) {
        this.recheckCount = recheckCount;
    }
}
