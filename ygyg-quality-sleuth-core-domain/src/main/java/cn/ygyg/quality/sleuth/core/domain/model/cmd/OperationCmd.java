package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/6/7 15:22
 * @menu
 */
public class OperationCmd {
    private Integer resultCode;
    private List<String> ennCodeList;
    private List<Long> enterpriseIds;
    /**
     * -1 未知 0质量问题 1非质量问题
     */
    private Integer disposeResult;

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }

    public List<String> getEnnCodeList() {
        return ennCodeList;
    }

    public void setEnnCodeList(List<String> ennCodeList) {
        this.ennCodeList = ennCodeList;
    }

    public List<Long> getEnterpriseIds() {
        return enterpriseIds;
    }

    public void setEnterpriseIds(List<Long> enterpriseIds) {
        this.enterpriseIds = enterpriseIds;
    }

    public Integer getDisposeResult() {
        return disposeResult;
    }

    public void setDisposeResult(Integer disposeResult) {
        this.disposeResult = disposeResult;
    }
}
