package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import java.io.Serializable;

/**
 * 企业（采购商）标准/标准池分页列表查询入参Cmd
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/12 上午11:36
 * @menu 企业（采购商）标准/标准池分页列表查询入参Cmd
 */
public class EnterpriseStandardQueryCmd extends StandardQueryCmd implements Serializable {

    /**
     * 企业id
     */
    private Long eid;

    /**
     * 来源 0:全部  1：平台分享  2: 标准池添加
     */
    private Integer source;

    /**
     * Gets the value of eid.
     *
     * @return the value of eid
     */
    public Long getEid() {
        return eid;
    }

    /**
     * Sets the eid. *
     * <p>You can use getEid() to get the value of eid</p>
     * * @param eid eid
     */
    public void setEid(Long eid) {
        this.eid = eid;
    }

    /**
     * Gets the value of source.
     *
     * @return the value of source
     */
    public Integer getSource() {
        return source;
    }

    /**
     * Sets the source. *
     * <p>You can use getSource() to get the value of source</p>
     * * @param source source
     */
    public void setSource(Integer source) {
        this.source = source;
    }
}
