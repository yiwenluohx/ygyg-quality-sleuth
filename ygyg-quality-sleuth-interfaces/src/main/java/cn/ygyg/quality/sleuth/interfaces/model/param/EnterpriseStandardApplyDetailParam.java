package cn.ygyg.quality.sleuth.interfaces.model.param;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 企业标准详情入参
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/12 13:58
 * @menu 企业标准详情入参
 */
public class EnterpriseStandardApplyDetailParam implements Serializable {
    /**
     * 申请单ID
     */
    @NotNull(message = "申请单ID为空")
    private Long applyId;
    /**
     * 企业ID
     */
    @NotNull(message = "企业ID为空")
    private Long eid;

    /**
     * Gets the value of applyId. *
     *
     * @return the value of applyId
     */
    public Long getApplyId() {
        return applyId;
    }

    /**
     * Sets the applyId.
     *
     * <p>You can use getApplyId() to get the value of applyId</p>
     *
     * @param applyId applyId
     */
    public void setApplyId(Long applyId) {
        this.applyId = applyId;
    }

    /**
     * Gets the value of eid. *
     *
     * @return the value of eid
     */
    public Long getEid() {
        return eid;
    }

    /**
     * Sets the eid.
     *
     * <p>You can use getEid() to get the value of eid</p>
     *
     * @param eid eid
     */
    public void setEid(Long eid) {
        this.eid = eid;
    }
}

