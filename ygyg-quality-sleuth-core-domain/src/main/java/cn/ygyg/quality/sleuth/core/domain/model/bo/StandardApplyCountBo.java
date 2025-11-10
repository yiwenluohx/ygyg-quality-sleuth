package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**
 * 标准申请bo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/14 下午4:14
 * @menu 标准申请bo
 */
public class StandardApplyCountBo implements Serializable {
    /**
     * 待受理需求量
     */
    private Integer toBeAcceptedNum;

    /**
     * 待反馈需求量
     */
    private Integer toBeFedBackNum;

    public StandardApplyCountBo(){}

    public StandardApplyCountBo(Integer toBeAcceptedNum, Integer toBeFedBackNum){}

    /**
     * Gets the value of toBeAcceptedNum.
     *
     * @return the value of toBeAcceptedNum
     */
    public Integer getToBeAcceptedNum() {
        return toBeAcceptedNum;
    }

    /**
     * Sets the toBeAcceptedNum. *
     * <p>You can use getToBeAcceptedNum() to get the value of toBeAcceptedNum</p>
     * * @param toBeAcceptedNum toBeAcceptedNum
     */
    public void setToBeAcceptedNum(Integer toBeAcceptedNum) {
        this.toBeAcceptedNum = toBeAcceptedNum;
    }

    /**
     * Gets the value of toBeFedBackNum.
     *
     * @return the value of toBeFedBackNum
     */
    public Integer getToBeFedBackNum() {
        return toBeFedBackNum;
    }

    /**
     * Sets the toBeFedBackNum. *
     * <p>You can use getToBeFedBackNum() to get the value of toBeFedBackNum</p>
     * * @param toBeFedBackNum toBeFedBackNum
     */
    public void setToBeFedBackNum(Integer toBeFedBackNum) {
        this.toBeFedBackNum = toBeFedBackNum;
    }
}
