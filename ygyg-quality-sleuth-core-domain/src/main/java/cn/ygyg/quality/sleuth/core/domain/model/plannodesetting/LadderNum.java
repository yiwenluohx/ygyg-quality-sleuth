package cn.ygyg.quality.sleuth.core.domain.model.plannodesetting;

import java.math.BigDecimal;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 下午1:58
 * @menu
 */
public class LadderNum {

    private BigDecimal left;

    private BigDecimal right;

    private BigDecimal num;

    public BigDecimal getLeft() {
        return left;
    }

    public void setLeft(BigDecimal left) {
        this.left = left;
    }

    public BigDecimal getRight() {
        return right;
    }

    public void setRight(BigDecimal right) {
        this.right = right;
    }

    public BigDecimal getNum() {
        return num;
    }

    public void setNum(BigDecimal num) {
        this.num = num;
    }
}
