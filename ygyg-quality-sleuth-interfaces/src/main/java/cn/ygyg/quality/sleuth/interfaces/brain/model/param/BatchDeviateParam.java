package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.ygyg.framework.core.bo.PageQueryBo;
import com.fasterxml.jackson.annotation.JsonFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;

/**
 * 批次维度 数据对比列表入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/7/25 19:00
 * @menu 批次维度 数据对比列表入参
 */
public class BatchDeviateParam extends PageQueryBo implements Serializable {
    /**
     * 企业ID
     */
    @NotNull(message = "企业ID不能为空")
    private Long enterpriseId;
    /**
     * 类目
     */
    @NotBlank(message = "类目CODE不能为空")
    private String categoryUniqueCode;
    /**
     * 商品Code
     */
    @NotBlank(message = "商品CODE不能为空")
    private String goodsCode;
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 产线
     */
    private String productLine;
    /**
     * 排序规则
     */
    private Integer orderType;
    /**
     * 开始时间
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startTime;
    /**
     * 结束时间
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endTime;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public String getProductLine() {
        return productLine;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public void setProductLine(String productLine) {
        this.productLine = productLine;
    }

    public Integer getOrderType() {
        return orderType;
    }

    public void setOrderType(Integer orderType) {
        this.orderType = orderType;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }
}
