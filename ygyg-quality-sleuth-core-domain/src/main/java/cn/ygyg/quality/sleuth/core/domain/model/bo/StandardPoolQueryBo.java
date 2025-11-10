package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;
import java.util.List;

/**
 * 平台标准池分页列表查询返回Bo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/12 上午11:23
 * @menu 平台标准池分页列表查询返回Bo
 */
public class StandardPoolQueryBo extends StandardQueryBo implements Serializable {

    /**
     * 使用标准企业数量
     */
    private Integer usedEnterpriseNum;

    /**
     * 质检文件ids
     */
    private String checkFileIds;

    /**
     * 涉及标准文件明细列表
     */
    private List<String> concernFileItems;

    /**
     * 涉及标准文件数量
     */
    private Integer concernFileNum;

    /**
     * 状态文案
     */
    private String stateText;

    /**
     * Gets the value of usedEnterpriseNum.
     *
     * @return the value of usedEnterpriseNum
     */
    public Integer getUsedEnterpriseNum() {
        return usedEnterpriseNum;
    }

    /**
     * Sets the usedEnterpriseNum. *
     * <p>You can use getUsedEnterpriseNum() to get the value of usedEnterpriseNum</p>
     * * @param usedEnterpriseNum usedEnterpriseNum
     */
    public void setUsedEnterpriseNum(Integer usedEnterpriseNum) {
        this.usedEnterpriseNum = usedEnterpriseNum;
    }

    /**
     * Gets the value of checkFileIds.
     *
     * @return the value of checkFileIds
     */
    public String getCheckFileIds() {
        return checkFileIds;
    }

    /**
     * Sets the checkFileIds. *
     * <p>You can use getCheckFileIds() to get the value of checkFileIds</p>
     * * @param checkFileIds checkFileIds
     */
    public void setCheckFileIds(String checkFileIds) {
        this.checkFileIds = checkFileIds;
    }

    /**
     * Gets the value of concernFileItems.
     *
     * @return the value of concernFileItems
     */
    public List<String> getConcernFileItems() {
        return concernFileItems;
    }

    /**
     * Sets the concernFileItems. *
     * <p>You can use getConcernFileItems() to get the value of concernFileItems</p>
     * * @param concernFileItems concernFileItems
     */
    public void setConcernFileItems(List<String> concernFileItems) {
        this.concernFileItems = concernFileItems;
    }

    /**
     * Gets the value of concernFileNum.
     *
     * @return the value of concernFileNum
     */
    public Integer getConcernFileNum() {
        return concernFileNum;
    }

    /**
     * Sets the concernFileNum. *
     * <p>You can use getConcernFileNum() to get the value of concernFileNum</p>
     * * @param concernFileNum concernFileNum
     */
    public void setConcernFileNum(Integer concernFileNum) {
        this.concernFileNum = concernFileNum;
    }

    /**
     * Gets the value of stateText.
     *
     * @return the value of stateText
     */
    public String getStateText() {
        return stateText;
    }

    /**
     * Sets the stateText. *
     * <p>You can use getStateText() to get the value of stateText</p>
     * * @param stateText stateText
     */
    public void setStateText(String stateText) {
        this.stateText = stateText;
    }
}
