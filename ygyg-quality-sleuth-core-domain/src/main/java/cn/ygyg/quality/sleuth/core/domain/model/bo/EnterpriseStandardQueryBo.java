package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;
import java.util.List;

/**
 * 我的质量查询返回Bo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/12 上午11:20
 * @menu 我的质量查询返回Bo
 */
public class EnterpriseStandardQueryBo extends StandardQueryBo implements Serializable {

    /**
     * 企业标准Id
     */
    private Long enterpriseStandardId;

    /**
     * 是否仅自己可看 1：是 0：否
     */
    private Integer onlySelf;

    /**
     * 使用标准企业数量
     */
    private Integer usedEnterpriseNum;

    /**
     * 质检文件ids
     */
    private String checkFileIds;

    /**
     * 涉及标准文件数量
     */
    private Integer concernFileNum;

    /**
     * 涉及标准文件明细列表
     */
    private List<String> concernFileItems;

    /**
     * 来源
     */
    private Integer source;

    /**
     * 来源文案
     */
    private String sourceText;

    /**
     * Gets the value of enterpriseStandardId.
     *
     * @return the value of enterpriseStandardId
     */
    public Long getEnterpriseStandardId() {
        return enterpriseStandardId;
    }

    /**
     * Sets the enterpriseStandardId. *
     * <p>You can use getEnterpriseStandardId() to get the value of enterpriseStandardId</p>
     * * @param enterpriseStandardId enterpriseStandardId
     */
    public void setEnterpriseStandardId(Long enterpriseStandardId) {
        this.enterpriseStandardId = enterpriseStandardId;
    }

    /**
     * Gets the value of onlySelf.
     *
     * @return the value of onlySelf
     */
    public Integer getOnlySelf() {
        return onlySelf;
    }

    /**
     * Sets the onlySelf. *
     * <p>You can use getOnlySelf() to get the value of onlySelf</p>
     * * @param onlySelf onlySelf
     */
    public void setOnlySelf(Integer onlySelf) {
        this.onlySelf = onlySelf;
    }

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

    /**
     * Gets the value of sourceText.
     *
     * @return the value of sourceText
     */
    public String getSourceText() {
        return sourceText;
    }

    /**
     * Sets the sourceText. *
     * <p>You can use getSourceText() to get the value of sourceText</p>
     * * @param sourceText sourceText
     */
    public void setSourceText(String sourceText) {
        this.sourceText = sourceText;
    }
}
