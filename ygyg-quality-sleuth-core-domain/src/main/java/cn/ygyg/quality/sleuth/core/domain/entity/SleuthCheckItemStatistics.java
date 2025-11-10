package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_check_item_statistics - SleuthCheckItemStatistics
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/06/09 13:33
 */
@Table(name = "sleuth_check_item_statistics")
public class SleuthCheckItemStatistics extends BasePo {

    public static final String TABLE_ALIAS = "SleuthCheckItemStatistics";

    /**
     * 主键
     * Code generator automatic generation
     */
    @Id
    @Column(name = "item_statistics_id")
    private Long itemStatisticsId;
    /**
     * 项名称
     * Code generator automatic generation
     */
    @Column(name = "item_name")
    private String itemName;
    /**
     * 类目Code
     * Code generator automatic generation
     */
    @Column(name = "category_unique_code")
    private String categoryUniqueCode;
    /**
     * 品类 0工业报警器 1家用报警器 2pe管
     * Code generator automatic generation
     */
    @Column(name = "class_type")
    private Integer classType;
    /**
     * 商品code
     * Code generator automatic generation
     */
    @Column(name = "goods_code")
    private String goodsCode;
    /**
     * 企业ID
     * Code generator automatic generation
     */
    @Column(name = "enterprise_id")
    private Long enterpriseId;
    /**
     * 企业ID
     * Code generator automatic generation
     */
    @Column(name = "enterprise_name")
    private String enterpriseName;
    /**
     * 节点范围 -1 未知 0单品 1批次
     * Code generator automatic generation
     */
    @Column(name = "node_scope")
    private Integer nodeScope;
    /**
     * 场景类型 -1未知 0成品 1半成品 2运营 3入库检测样品
     * Code generator automatic generation
     */
    @Column(name = "scene_type")
    private Integer sceneType;
    /**
     * 总数量
     * Code generator automatic generation
     */
    @Column(name = "total_num")
    private Long totalNum;
    /**
     * 合格数
     * Code generator automatic generation
     */
    @Column(name = "true_num")
    private Long trueNum;
    /**
     * 不合格数
     * Code generator automatic generation
     */
    @Column(name = "false_num")
    private Long falseNum;
    /**
     * 
     * Code generator automatic generation
     */
    @Column(name = "batch_no")
    private String batchNo;
    /**
     * 扩展信息
     * Code generator automatic generation
     */
    @Column(name = "ext_info")
    private String extInfo;
    /**
     * 0天 1月
     * Code generator automatic generation
     */
    @Column(name = "statistics_type")
    private Integer statisticsType;
    /**
     * 统计时间
     * Code generator automatic generation
     */
    @Column(name = "statistics_time")
    private String statisticsTime;
    /**
     * 处理状态 0无需处理 2未处理 1已处理
     * Code generator automatic generation
     */
    @Column(name = "dispose_status")
    private Integer disposeStatus;
    /**
     * 处理明细表主键
     * Code generator automatic generation
     */
    @Column(name = "dispose_info_id")
    private Long disposeInfoId;
    /**
     * 已处理结果类型 原材料问题他 生产设备问题
     * Code generator automatic generation
     */
    @Column(name = "dispose_result_type")
    private Integer disposeResultType;
    /**
     * -1 未知 0质量问题 1非质量问题
     * Code generator automatic generation
     */
    @Column(name = "dispose_result")
    private Integer disposeResult;
    /**
     * 删除标志：0：未删除，1：已删除
     * Code generator automatic generation
     */
    @Column(name = "delete_flag")
    private Integer deleteFlag;
    /**
     * 创建时间
     * Code generator automatic generation
     */
    @Column(name = "create_time")
    private Date createTime;
    /**
     * 更新时间
     * Code generator automatic generation
     */
    @Column(name = "update_time")
    private Date updateTime;
    /**
     * 创建人用户ID
     * Code generator automatic generation
     */
    @Column(name = "create_by_user_id")
    private Long createByUserId;
    /**
     * 创建人企业ID
     * Code generator automatic generation
     */
    @Column(name = "create_by_enterprise_id")
    private Long createByEnterpriseId;
    /**
     * 更新人用户ID
     * Code generator automatic generation
     */
    @Column(name = "update_by_user_id")
    private Long updateByUserId;
    /**
     * 更新人企业ID
     * Code generator automatic generation
     */
    @Column(name = "update_by_enterprise_id")
    private Long updateByEnterpriseId;

    /**
     * Gets the value of itemStatisticsId.
     *
     * @return the value of itemStatisticsId.
     */
    public Long getItemStatisticsId() {
        return itemStatisticsId;
    }

    /**
     * Sets the value of itemStatisticsId.
     *
     * @param itemStatisticsId itemStatisticsId
     */
    public void setItemStatisticsId(Long itemStatisticsId) {
        this.itemStatisticsId = itemStatisticsId;
    }

    /**
     * Gets the value of itemName.
     *
     * @return the value of itemName.
     */
    public String getItemName() {
        return itemName;
    }

    /**
     * Sets the value of itemName.
     *
     * @param itemName itemName
     */
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    /**
     * Gets the value of categoryUniqueCode.
     *
     * @return the value of categoryUniqueCode.
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the value of categoryUniqueCode.
     *
     * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * Gets the value of classType.
     *
     * @return the value of classType.
     */
    public Integer getClassType() {
        return classType;
    }

    /**
     * Sets the value of classType.
     *
     * @param classType classType
     */
    public void setClassType(Integer classType) {
        this.classType = classType;
    }

    /**
     * Gets the value of goodsCode.
     *
     * @return the value of goodsCode.
     */
    public String getGoodsCode() {
        return goodsCode;
    }

    /**
     * Sets the value of goodsCode.
     *
     * @param goodsCode goodsCode
     */
    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    /**
     * Gets the value of enterpriseId.
     *
     * @return the value of enterpriseId.
     */
    public Long getEnterpriseId() {
        return enterpriseId;
    }

    /**
     * Sets the value of enterpriseId.
     *
     * @param enterpriseId enterpriseId
     */
    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    /**
     * Gets the value of enterpriseName.
     *
     * @return the value of enterpriseName.
     */
    public String getEnterpriseName() {
        return enterpriseName;
    }

    /**
     * Sets the value of enterpriseName.
     *
     * @param enterpriseName enterpriseName
     */
    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    /**
     * Gets the value of nodeScope.
     *
     * @return the value of nodeScope.
     */
    public Integer getNodeScope() {
        return nodeScope;
    }

    /**
     * Sets the value of nodeScope.
     *
     * @param nodeScope nodeScope
     */
    public void setNodeScope(Integer nodeScope) {
        this.nodeScope = nodeScope;
    }

    /**
     * Gets the value of sceneType.
     *
     * @return the value of sceneType.
     */
    public Integer getSceneType() {
        return sceneType;
    }

    /**
     * Sets the value of sceneType.
     *
     * @param sceneType sceneType
     */
    public void setSceneType(Integer sceneType) {
        this.sceneType = sceneType;
    }

    /**
     * Gets the value of totalNum.
     *
     * @return the value of totalNum.
     */
    public Long getTotalNum() {
        return totalNum;
    }

    /**
     * Sets the value of totalNum.
     *
     * @param totalNum totalNum
     */
    public void setTotalNum(Long totalNum) {
        this.totalNum = totalNum;
    }

    /**
     * Gets the value of trueNum.
     *
     * @return the value of trueNum.
     */
    public Long getTrueNum() {
        return trueNum;
    }

    /**
     * Sets the value of trueNum.
     *
     * @param trueNum trueNum
     */
    public void setTrueNum(Long trueNum) {
        this.trueNum = trueNum;
    }

    /**
     * Gets the value of falseNum.
     *
     * @return the value of falseNum.
     */
    public Long getFalseNum() {
        return falseNum;
    }

    /**
     * Sets the value of falseNum.
     *
     * @param falseNum falseNum
     */
    public void setFalseNum(Long falseNum) {
        this.falseNum = falseNum;
    }

    /**
     * Gets the value of batchNo.
     *
     * @return the value of batchNo.
     */
    public String getBatchNo() {
        return batchNo;
    }

    /**
     * Sets the value of batchNo.
     *
     * @param batchNo batchNo
     */
    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    /**
     * Gets the value of extInfo.
     *
     * @return the value of extInfo.
     */
    public String getExtInfo() {
        return extInfo;
    }

    /**
     * Sets the value of extInfo.
     *
     * @param extInfo extInfo
     */
    public void setExtInfo(String extInfo) {
        this.extInfo = extInfo;
    }

    /**
     * Gets the value of statisticsType.
     *
     * @return the value of statisticsType.
     */
    public Integer getStatisticsType() {
        return statisticsType;
    }

    /**
     * Sets the value of statisticsType.
     *
     * @param statisticsType statisticsType
     */
    public void setStatisticsType(Integer statisticsType) {
        this.statisticsType = statisticsType;
    }

    /**
     * Gets the value of statisticsTime.
     *
     * @return the value of statisticsTime.
     */
    public String getStatisticsTime() {
        return statisticsTime;
    }

    /**
     * Sets the value of statisticsTime.
     *
     * @param statisticsTime statisticsTime
     */
    public void setStatisticsTime(String statisticsTime) {
        this.statisticsTime = statisticsTime;
    }

    /**
     * Gets the value of disposeStatus.
     *
     * @return the value of disposeStatus.
     */
    public Integer getDisposeStatus() {
        return disposeStatus;
    }

    /**
     * Sets the value of disposeStatus.
     *
     * @param disposeStatus disposeStatus
     */
    public void setDisposeStatus(Integer disposeStatus) {
        this.disposeStatus = disposeStatus;
    }

    /**
     * Gets the value of disposeInfoId.
     *
     * @return the value of disposeInfoId.
     */
    public Long getDisposeInfoId() {
        return disposeInfoId;
    }

    /**
     * Sets the value of disposeInfoId.
     *
     * @param disposeInfoId disposeInfoId
     */
    public void setDisposeInfoId(Long disposeInfoId) {
        this.disposeInfoId = disposeInfoId;
    }

    /**
     * Gets the value of disposeResultType.
     *
     * @return the value of disposeResultType.
     */
    public Integer getDisposeResultType() {
        return disposeResultType;
    }

    /**
     * Sets the value of disposeResultType.
     *
     * @param disposeResultType disposeResultType
     */
    public void setDisposeResultType(Integer disposeResultType) {
        this.disposeResultType = disposeResultType;
    }

    /**
     * Gets the value of disposeResult.
     *
     * @return the value of disposeResult.
     */
    public Integer getDisposeResult() {
        return disposeResult;
    }

    /**
     * Sets the value of disposeResult.
     *
     * @param disposeResult disposeResult
     */
    public void setDisposeResult(Integer disposeResult) {
        this.disposeResult = disposeResult;
    }

    /**
     * Gets the value of deleteFlag.
     *
     * @return the value of deleteFlag.
     */
    public Integer getDeleteFlag() {
        return deleteFlag;
    }

    /**
     * Sets the value of deleteFlag.
     *
     * @param deleteFlag deleteFlag
     */
    public void setDeleteFlag(Integer deleteFlag) {
        this.deleteFlag = deleteFlag;
    }

    /**
     * Gets the value of createTime.
     *
     * @return the value of createTime.
     */
    public Date getCreateTime() {
        return createTime;
    }

    /**
     * Sets the value of createTime.
     *
     * @param createTime createTime
     */
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    /**
     * Gets the value of updateTime.
     *
     * @return the value of updateTime.
     */
    public Date getUpdateTime() {
        return updateTime;
    }

    /**
     * Sets the value of updateTime.
     *
     * @param updateTime updateTime
     */
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    /**
     * Gets the value of createByUserId.
     *
     * @return the value of createByUserId.
     */
    public Long getCreateByUserId() {
        return createByUserId;
    }

    /**
     * Sets the value of createByUserId.
     *
     * @param createByUserId createByUserId
     */
    public void setCreateByUserId(Long createByUserId) {
        this.createByUserId = createByUserId;
    }

    /**
     * Gets the value of createByEnterpriseId.
     *
     * @return the value of createByEnterpriseId.
     */
    public Long getCreateByEnterpriseId() {
        return createByEnterpriseId;
    }

    /**
     * Sets the value of createByEnterpriseId.
     *
     * @param createByEnterpriseId createByEnterpriseId
     */
    public void setCreateByEnterpriseId(Long createByEnterpriseId) {
        this.createByEnterpriseId = createByEnterpriseId;
    }

    /**
     * Gets the value of updateByUserId.
     *
     * @return the value of updateByUserId.
     */
    public Long getUpdateByUserId() {
        return updateByUserId;
    }

    /**
     * Sets the value of updateByUserId.
     *
     * @param updateByUserId updateByUserId
     */
    public void setUpdateByUserId(Long updateByUserId) {
        this.updateByUserId = updateByUserId;
    }

    /**
     * Gets the value of updateByEnterpriseId.
     *
     * @return the value of updateByEnterpriseId.
     */
    public Long getUpdateByEnterpriseId() {
        return updateByEnterpriseId;
    }

    /**
     * Sets the value of updateByEnterpriseId.
     *
     * @param updateByEnterpriseId updateByEnterpriseId
     */
    public void setUpdateByEnterpriseId(Long updateByEnterpriseId) {
        this.updateByEnterpriseId = updateByEnterpriseId;
    }


    /**
     * Code generator automatic generation
     */
	@Override
    public String toString()
    {
        return JSON.toJSONString(this);
    }

    /**
     * Code generator automatic generation
     */
    @Override
    public String toLog() {
        return JSON.toJSONString(this);
    }
}