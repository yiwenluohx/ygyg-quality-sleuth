package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/17 12:18
 * @menu
 */
public class QualityIndexQueryCmd {
    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 类目list
     */
    private List<String> categoryUniqueCodeList;
    /**
     * 质检项List
     */
    private List<String> itemNameByGroup;

    /**
     * 处理状态 2未处理 1已处理
     * @return
     */
    private Integer disposeStatus;
    /**
     * 场景类型 -1未知(代码逻辑查询异常总量过滤入库检) 0成品 1半成品 2运营 3入库检测样品
     */
    private Integer sceneType;

    /**
     * 项名称
     * @return
     */
    private String itemName;

    /**
     * pe管其他质量控制项专用参数
     * @return
     */
    private Integer status;

    /**
     * 品类 0工业报警器 1家用报警器 2pe管
     */
    private Integer classType;
    /**
     * 项名称集合
     * @return
     */
    private List<String> itemNameGroup;
    private List<Long>enterpriseIds;

    private Integer resultCode;
    /**
     * 项名称集合
     * @return
     */
    private List<String> jyyItemNameGroup;
    /**
     * 项名称集合
     * @return
     */
    private List<String> rawItemNameGroup;
    private List<String> batchList;

    public List<String> getBatchList() {
        return batchList;
    }

    public void setBatchList(List<String> batchList) {
        this.batchList = batchList;
    }

    public List<String> getJyyItemNameGroup() {
        return jyyItemNameGroup;
    }

    public void setJyyItemNameGroup(List<String> jyyItemNameGroup) {
        this.jyyItemNameGroup = jyyItemNameGroup;
    }

    public List<String> getRawItemNameGroup() {
        return rawItemNameGroup;
    }

    public void setRawItemNameGroup(List<String> rawItemNameGroup) {
        this.rawItemNameGroup = rawItemNameGroup;
    }

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }
    public List<Long> getEnterpriseIds() {
        return enterpriseIds;
    }

    public void setEnterpriseIds(List<Long> enterpriseIds) {
        this.enterpriseIds = enterpriseIds;
    }

    public List<String> getItemNameGroup() {
        return itemNameGroup;
    }

    public void setItemNameGroup(List<String> itemNameGroup) {
        this.itemNameGroup = itemNameGroup;
    }

    public Integer getClassType() {
        return classType;
    }

    public void setClassType(Integer classType) {
        this.classType = classType;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Integer getSceneType() {
        return sceneType;
    }

    public void setSceneType(Integer sceneType) {
        this.sceneType = sceneType;
    }

    public Integer getDisposeStatus() {
        return disposeStatus;
    }

    public void setDisposeStatus(Integer disposeStatus) {
        this.disposeStatus = disposeStatus;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public List<String> getCategoryUniqueCodeList() {
        return categoryUniqueCodeList;
    }

    public void setCategoryUniqueCodeList(List<String> categoryUniqueCodeList) {
        this.categoryUniqueCodeList = categoryUniqueCodeList;
    }

    public List<String> getItemNameByGroup() {
        return itemNameByGroup;
    }

    public void setItemNameByGroup(List<String> itemNameByGroup) {
        this.itemNameByGroup = itemNameByGroup;
    }
}
