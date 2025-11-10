package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 异常原因分析结果
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/16 15:11
 */
public class ErrorReasonCountBo implements Serializable {
    /**
     * 原因类型
     */
    private Integer disposeResultType;
    /**
     * 原因数量统计
     */
    private Integer countNum;
    /**
     * 原因描述
     */
    private String disposeResultDesc;


    public Integer getDisposeResultType() {
        return disposeResultType;
    }

    public void setDisposeResultType(Integer disposeResultType) {
        this.disposeResultType = disposeResultType;
    }

    public Integer getCountNum() {
        return countNum;
    }

    public void setCountNum(Integer countNum) {
        this.countNum = countNum;
    }

    public String getDisposeResultDesc() {
        return disposeResultDesc;
    }

    public void setDisposeResultDesc(String disposeResultDesc) {
        this.disposeResultDesc = disposeResultDesc;
    }
}
