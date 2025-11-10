package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.quality.framework.core.pager.PagerModel;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 未处理异常-数据明细入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/18 11:25
 * @menu 未处理异常-数据明细入参
 */
public class AnomalyDataBatchCmd extends PagerModel implements Serializable {
    /**
     * 企业id
     * Code generator automatic generation
     */
    private Long enterpriseId;

    /**
     * 批次号
     * Code generator automatic generation
     */
    private String batchNo;

    /**
     * 项名称
     */
    private String itemName;

    /**
     * 场景类型 -1未知 0成品 1半成品 2运营 3入库检测样品
     * Code generator automatic generation
     */
    private Integer sceneType;

    /**
     * 处理明细主键ID
     */
    private Long disposeInfoId;

    /**
     * 处理状态 1 已处理 2 未处理
     */
    private Integer disposeState;

    /**
     * 品类 0工业报警器 1家用报警器 2pe管
     * Code generator automatic generation
     */
    private Integer classType;


    /**
     * 类目code列表
     */
    private List<String> categoryUniqueCodes;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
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

    public Long getDisposeInfoId() {
        return disposeInfoId;
    }

    public void setDisposeInfoId(Long disposeInfoId) {
        this.disposeInfoId = disposeInfoId;
    }

    public Integer getDisposeState() {
        return disposeState;
    }

    public void setDisposeState(Integer disposeState) {
        this.disposeState = disposeState;
    }

    public Integer getClassType() {
        return classType;
    }

    public void setClassType(Integer classType) {
        this.classType = classType;
    }

    public List<String> getCategoryUniqueCodes() {
        return categoryUniqueCodes;
    }

    public void setCategoryUniqueCodes(List<String> categoryUniqueCodes) {
        this.categoryUniqueCodes = categoryUniqueCodes;
    }

}
