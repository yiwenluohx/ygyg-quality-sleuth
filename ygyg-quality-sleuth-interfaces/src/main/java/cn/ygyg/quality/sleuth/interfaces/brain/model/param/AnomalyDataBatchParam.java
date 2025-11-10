package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.quality.framework.core.pager.PagerModel;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;

/**
 * 未处理异常-数据明细入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/18 11:25
 * @menu 未处理异常-数据明细入参
 */
public class AnomalyDataBatchParam extends PagerModel implements Serializable {
    /**
     * 企业id
     * Code generator automatic generation
     */
    @NotNull(message = "企业id不能为空")
    private Long enterpriseId;

    /**
     * 批次号
     * Code generator automatic generation
     */
    @NotBlank(message = "批次号不能为空")
    private String batchNo;

    /**
     * 项名称
     */
    @NotBlank(message = "项名称不能为空")
    private String itemName;

    /**
     * 场景类型 -1未知 0成品 1半成品 2运营 3入库检测样品
     * Code generator automatic generation
     */
    @NotNull(message = "场景类型不能为空")
    private Integer sceneType;


    /**
     * 处理明细主键ID
     */
    private Long disposeInfoId;

    /**
     * 品类 0工业报警器 1家用报警器 2pe管
     * Code generator automatic generation
     */
    @NotNull(message = "品类不能为空")
    private Integer classType;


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

    public Integer getClassType() {
        return classType;
    }

    public void setClassType(Integer classType) {
        this.classType = classType;
    }

}
