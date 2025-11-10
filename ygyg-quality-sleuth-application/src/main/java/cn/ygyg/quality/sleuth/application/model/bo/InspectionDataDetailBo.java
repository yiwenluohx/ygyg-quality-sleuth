package cn.ygyg.quality.sleuth.application.model.bo;

import cn.ygyg.data.yard.trace.client.dto.vo.CheckItemRecordVo;
import cn.ygyg.data.yard.trace.client.dto.vo.InStorageItemRecordVo;

import java.io.Serializable;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/7/25 17:31
 * @menu
 */
public class InspectionDataDetailBo implements Serializable {
    /**
     * 生产质控数据
     */
    private List<CheckItemRecordVo> checkItemRecordVoList;
    /**
     * 仓质检数据
     */
    private List<InStorageItemRecordVo>inStorageItemRecordList;
    /**
     * 质控平均值
     */
    private Double avgProd;
    /**
     *质控上限
     */
    private Double maxProd;
    /**
     *质控下限
     */
    private Double minProd;

    public Double getMaxProd() {
        return maxProd;
    }

    public void setMaxProd(Double maxProd) {
        this.maxProd = maxProd;
    }

    public Double getMinProd() {
        return minProd;
    }

    public void setMinProd(Double minProd) {
        this.minProd = minProd;
    }

    public List<CheckItemRecordVo> getCheckItemRecordVoList() {
        return checkItemRecordVoList;
    }

    public void setCheckItemRecordVoList(List<CheckItemRecordVo> checkItemRecordVoList) {
        this.checkItemRecordVoList = checkItemRecordVoList;
    }

    public List<InStorageItemRecordVo> getInStorageItemRecordList() {
        return inStorageItemRecordList;
    }

    public void setInStorageItemRecordList(List<InStorageItemRecordVo> inStorageItemRecordList) {
        this.inStorageItemRecordList = inStorageItemRecordList;
    }

    public Double getAvgProd() {
        return avgProd;
    }

    public void setAvgProd(Double avgProd) {
        this.avgProd = avgProd;
    }
}
