package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import org.springframework.data.mongodb.core.mapping.Field;

import javax.persistence.Id;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 运营阶段详情信息
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/3/29 13:57
 * @menu 运营阶段详情信息
 */
public class OperationDetailVo implements Serializable {

    /**
     * 类目名称
     * Code generator automatic generation
     */
    private String categoryName;
    /**
     * 商品名称
     * Code generator automatic generation
     */
    private String goodsName;
    /**
     * 企业名称
     * Code generator automatic generation
     */
    private String enterpriseName;
    /**
     * 批次号
     * Code generator automatic generation
     */
    private String batchNo;
    /**
     * 生产时间
     * Code generator automatic generation
     */
    private String productionDate;
    /**
     * 新奥追溯码
     * Code generator automatic generation
     */
    private String ennCode;
    /**
     * 列表
     */
    private List<OperationItemTaskListVo> operationItemTasks;


    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getProductionDate() {
        return productionDate;
    }

    public void setProductionDate(String productionDate) {
        this.productionDate = productionDate;
    }

    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }

    public List<OperationItemTaskListVo> getOperationItemTasks() {
        return operationItemTasks;
    }

    public void setOperationItemTasks(List<OperationItemTaskListVo> operationItemTasks) {
        this.operationItemTasks = operationItemTasks;
    }
}
