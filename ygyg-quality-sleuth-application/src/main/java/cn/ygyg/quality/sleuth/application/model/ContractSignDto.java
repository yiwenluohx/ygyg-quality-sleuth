package cn.ygyg.quality.sleuth.application.model;

import java.io.Serializable;
import java.util.List;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/4/6 11:29
 */
public class ContractSignDto implements Serializable {
    /**
     * 合同id
     */
    private Long contractId;
    /**
     * 合同编号
     */
    private String contractCode;
    /**
     * 合同名称
     */
    private String contractName;
    /**
     * 合同分类
     */
    private Integer contractCategory;
    /**
     * 签署完成时间
     */
    private String signFinishTime;
    /**
     * 合同签约方
     */
    private List<ContractEntInfo> contractPartyDtos;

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

    public Integer getContractCategory() {
        return contractCategory;
    }

    public void setContractCategory(Integer contractCategory) {
        this.contractCategory = contractCategory;
    }

    public String getSignFinishTime() {
        return signFinishTime;
    }

    public void setSignFinishTime(String signFinishTime) {
        this.signFinishTime = signFinishTime;
    }

    public List<ContractEntInfo> getContractPartyDtos() {
        return contractPartyDtos;
    }

    public void setContractPartyDtos(List<ContractEntInfo> contractPartyDtos) {
        this.contractPartyDtos = contractPartyDtos;
    }

    public static class ContractEntInfo implements Serializable{
        /**
         * 企业id
         */
        private Long enterpriseId;
        /**
         * 企业身份类
         */
        private Long identityCategory;

        public Long getEnterpriseId() {
            return enterpriseId;
        }

        public void setEnterpriseId(Long enterpriseId) {
            this.enterpriseId = enterpriseId;
        }

        public Long getIdentityCategory() {
            return identityCategory;
        }

        public void setIdentityCategory(Long identityCategory) {
            this.identityCategory = identityCategory;
        }
    }
}
