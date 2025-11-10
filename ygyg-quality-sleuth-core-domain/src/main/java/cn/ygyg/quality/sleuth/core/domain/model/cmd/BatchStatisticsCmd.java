package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/24 14:11
 * @menu
 */
public class BatchStatisticsCmd {
    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 质控项名称
     */
    private String itemName;
    /**
     * 类目list
     */
    private List<String> categoryUniqueCodeList;
    /**
     * 处理状态 2未处理 1已处理
     * @return
     */
    private Integer disposeStatus;
    /**
     * 场景类型 -1未知 0成品 1半成品 2运营 3入库检测样品
     * Code generator automatic generation
     */
    private Integer sceneType;

    public Integer getSceneType() {
        return sceneType;
    }

    public void setSceneType(Integer sceneType) {
        this.sceneType = sceneType;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public List<String> getCategoryUniqueCodeList() {
        return categoryUniqueCodeList;
    }

    public void setCategoryUniqueCodeList(List<String> categoryUniqueCodeList) {
        this.categoryUniqueCodeList = categoryUniqueCodeList;
    }

    public Integer getDisposeStatus() {
        return disposeStatus;
    }

    public void setDisposeStatus(Integer disposeStatus) {
        this.disposeStatus = disposeStatus;
    }
}
