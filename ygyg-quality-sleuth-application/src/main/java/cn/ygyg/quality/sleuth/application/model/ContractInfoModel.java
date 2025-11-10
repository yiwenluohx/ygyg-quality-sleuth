package cn.ygyg.quality.sleuth.application.model;

import java.io.Serializable;

/**
 * 合同信息
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/4/12 16:40
 */
public class ContractInfoModel implements Serializable {

    private Long enterpriseId;

    private Long contractId;

    private String contractCode;

    private String contractName;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Long getContractId() {
        return contractId;
    }

    public void setContractId(Long contractId) {
        this.contractId = contractId;
    }

    public String getContractCode() {
        return contractCode;
    }

    public void setContractCode(String contractCode) {
        this.contractCode = contractCode;
    }

    public String getContractName() {
        return contractName;
    }

    public void setContractName(String contractName) {
        this.contractName = contractName;
    }
}
