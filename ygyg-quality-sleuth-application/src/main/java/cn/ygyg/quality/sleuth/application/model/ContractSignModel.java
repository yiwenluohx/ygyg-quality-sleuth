package cn.ygyg.quality.sleuth.application.model;

import java.io.Serializable;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/4/18 10:14
 */
public class ContractSignModel implements Serializable {
    /**
     * 模板id
     */
    private Long templateId;
    /**
     * 合同名称
     */
    private String contractName;
    /**
     * 平台企业id
     */
    private Long enterpriseId;
    /**
     * 平台企业名称
     */
    private String enterpriseName;
    /**
     * 有效期
     */
    private String startDate;
    /**
     * 结束时间
     */
    private String endDate;

    /**
     * 特定模板
     */
    private ContractSignModel specialInfo;


    public ContractSignModel getSpecialInfo() {
        return specialInfo;
    }

    public void setSpecialInfo(ContractSignModel specialInfo) {
        this.specialInfo = specialInfo;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public Long getTemplateId() {
        return templateId;
    }

    public void setTemplateId(Long templateId) {
        this.templateId = templateId;
    }

    public String getContractName() {
        return contractName;
    }

    public void setContractName(String contractName) {
        this.contractName = contractName;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }
}
