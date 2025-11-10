package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 质控异常统计
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/16 11:01
 */
public class CheckItemErrorCountBo implements Serializable {

    /**
     * 质控项
     */
    private String itemName;
    /**
     * 不合格数量
     */
    private Long falseNum;
    /**
     * 总数量
     */
    private Long totalNum;
    /**
     * 合格数量
     */
    private Long trueNum;
    /**
     * 异常率
     */
    private String errorRate;

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Long getFalseNum() {
        return falseNum;
    }

    public void setFalseNum(Long falseNum) {
        this.falseNum = falseNum;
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

    public String getErrorRate() {
        return errorRate;
    }

    public void setErrorRate(String errorRate) {
        this.errorRate = errorRate;
    }
}
