package cn.ygyg.quality.sleuth.application.model.bo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/16 17:29
 * @menu
 */
public class SampleStatisticsBo {
    /**
     * 企业ID
     * Code generator automatic generation
     */
    private Long enterpriseId;

    /**
     * 总数量
     * Code generator automatic generation
     */
    private Long totalNum;
    /**
     * 合格数
     * Code generator automatic generation
     */
    private Long trueNum;
    /**
     * 不合格数
     * Code generator automatic generation
     */
    private Long falseNum;

    public Long getFalseNum() {
        return falseNum;
    }

    public void setFalseNum(Long falseNum) {
        this.falseNum = falseNum;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Long getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(Long totalNum) {
        this.totalNum = totalNum;
    }

    public Long getTrueNum() {
        return trueNum;
    }

    public void setTrueNum(Long trueNum) {
        this.trueNum = trueNum;
    }
}
