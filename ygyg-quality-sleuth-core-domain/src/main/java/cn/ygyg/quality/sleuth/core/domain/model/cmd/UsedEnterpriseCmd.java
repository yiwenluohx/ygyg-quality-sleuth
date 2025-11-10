package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.quality.framework.core.pager.PagerModel;

import java.io.Serializable;

/**
 * 已使用标准企业分页查询cmd
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/12 下午7:05
 * @menu 已使用标准企业分页查询cmd
 */
public class UsedEnterpriseCmd extends PagerModel implements Serializable {

    /**
     * 标准唯一code
     */
    private String standardUniqueCode;

    /**
     * Gets the value of standardUniqueCode.
     *
     * @return the value of standardUniqueCode
     */
    public String getStandardUniqueCode() {
        return standardUniqueCode;
    }

    /**
     * Sets the standardUniqueCode. *
     * <p>You can use getStandardUniqueCode() to get the value of standardUniqueCode</p>
     * * @param standardUniqueCode standardUniqueCode
     */
    public void setStandardUniqueCode(String standardUniqueCode) {
        this.standardUniqueCode = standardUniqueCode;
    }
}
