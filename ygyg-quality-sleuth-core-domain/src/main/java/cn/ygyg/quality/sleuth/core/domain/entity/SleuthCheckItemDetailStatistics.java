package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.util.Date;


/**
 * sleuth_check_item_detail_statistics - SleuthCheckItemDetailStatistics
 *
 * @author songdi
 * @version 1.0.0
 * @date 2023/07/24 11:23
 */
@Table(name = "sleuth_check_item_detail_statistics")
public class SleuthCheckItemDetailStatistics extends BasePo {

    public static final String TABLE_ALIAS = "SleuthCheckItemDetailStatistics";

    /**
     * 主键
     * Code generator automatic generation
     */
    @Id
    @Column(name = "item_detail_statistics_id")
    private Long itemDetailStatisticsId;
    /**
     * 项名称
     * Code generator automatic generation
     */
    @Column(name = "item_name")
    private String itemName;
    /**
     * 项名称
     * Code generator automatic generation
     */
    @Column(name = "item_detail_name")
    private String itemDetailName;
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
     * 商品名称
     * Code generator automatic generation
     */
    @Column(name = "goods_name")
    private String goodsName;
    /**
     * 企业ID
     * Code generator automatic generation
     */
    @Column(name = "enterprise_id")
    private Long enterpriseId;
    /**
     * 场景类型 -1未知 0成品 1半成品 2运营 
     * Code generator automatic generation
     */
    @Column(name = "scene_type")
    private Integer sceneType;
    /**
     * 上四位值
     * Code generator automatic generation
     */
    @Column(name = "up_four_bit")
    private BigDecimal upFourBit;
    /**
     * 下四位值
     * Code generator automatic generation
     */
    @Column(name = "down_four_bit")
    private BigDecimal downFourBit;
    /**
     * 最大值
     * Code generator automatic generation
     */
    @Column(name = "max_value")
    private BigDecimal maxValue;
    /**
     * 中位数
     * Code generator automatic generation
     */
    @Column(name = "mid_four_bit")
    private BigDecimal midFourBit;
    /**
     * 最小值
     * Code generator automatic generation
     */
    @Column(name = "min_value")
    private BigDecimal minValue;
    /**
     * 总数合
     * Code generator automatic generation
     */
    @Column(name = "sum_value")
    private BigDecimal sumValue;
    /**
     * 总次数
     * Code generator automatic generation
     */
    @Column(name = "total_count")
    private Long totalCount;
    /**
     * 配置详情
     * Code generator automatic generation
     */
    @Column(name = "setting_detail")
    private String settingDetail;
    /**
     * 统计时间
     * Code generator automatic generation
     */
    @Column(name = "statistics_time")
    private String statisticsTime;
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
     * Gets the value of itemDetailStatisticsId.
     *
     * @return the value of itemDetailStatisticsId.
     */
    public Long getItemDetailStatisticsId() {
        return itemDetailStatisticsId;
    }

    /**
     * Sets the value of itemDetailStatisticsId.
     *
     * @param itemDetailStatisticsId itemDetailStatisticsId
     */
    public void setItemDetailStatisticsId(Long itemDetailStatisticsId) {
        this.itemDetailStatisticsId = itemDetailStatisticsId;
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
     * Gets the value of itemDetailName.
     *
     * @return the value of itemDetailName.
     */
    public String getItemDetailName() {
        return itemDetailName;
    }

    /**
     * Sets the value of itemDetailName.
     *
     * @param itemDetailName itemDetailName
     */
    public void setItemDetailName(String itemDetailName) {
        this.itemDetailName = itemDetailName;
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
     * Gets the value of goodsName.
     *
     * @return the value of goodsName.
     */
    public String getGoodsName() {
        return goodsName;
    }

    /**
     * Sets the value of goodsName.
     *
     * @param goodsName goodsName
     */
    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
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
     * Gets the value of upFourBit.
     *
     * @return the value of upFourBit.
     */
    public BigDecimal getUpFourBit() {
        return upFourBit;
    }

    /**
     * Sets the value of upFourBit.
     *
     * @param upFourBit upFourBit
     */
    public void setUpFourBit(BigDecimal upFourBit) {
        this.upFourBit = upFourBit;
    }

    /**
     * Gets the value of downFourBit.
     *
     * @return the value of downFourBit.
     */
    public BigDecimal getDownFourBit() {
        return downFourBit;
    }

    /**
     * Sets the value of downFourBit.
     *
     * @param downFourBit downFourBit
     */
    public void setDownFourBit(BigDecimal downFourBit) {
        this.downFourBit = downFourBit;
    }

    /**
     * Gets the value of maxValue.
     *
     * @return the value of maxValue.
     */
    public BigDecimal getMaxValue() {
        return maxValue;
    }

    /**
     * Sets the value of maxValue.
     *
     * @param maxValue maxValue
     */
    public void setMaxValue(BigDecimal maxValue) {
        this.maxValue = maxValue;
    }

    /**
     * Gets the value of midFourBit.
     *
     * @return the value of midFourBit.
     */
    public BigDecimal getMidFourBit() {
        return midFourBit;
    }

    /**
     * Sets the value of midFourBit.
     *
     * @param midFourBit midFourBit
     */
    public void setMidFourBit(BigDecimal midFourBit) {
        this.midFourBit = midFourBit;
    }

    /**
     * Gets the value of minValue.
     *
     * @return the value of minValue.
     */
    public BigDecimal getMinValue() {
        return minValue;
    }

    /**
     * Sets the value of minValue.
     *
     * @param minValue minValue
     */
    public void setMinValue(BigDecimal minValue) {
        this.minValue = minValue;
    }

    /**
     * Gets the value of sumValue.
     *
     * @return the value of sumValue.
     */
    public BigDecimal getSumValue() {
        return sumValue;
    }

    /**
     * Sets the value of sumValue.
     *
     * @param sumValue sumValue
     */
    public void setSumValue(BigDecimal sumValue) {
        this.sumValue = sumValue;
    }

    /**
     * Gets the value of totalCount.
     *
     * @return the value of totalCount.
     */
    public Long getTotalCount() {
        return totalCount;
    }

    /**
     * Sets the value of totalCount.
     *
     * @param totalCount totalCount
     */
    public void setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
    }

    /**
     * Gets the value of settingDetail.
     *
     * @return the value of settingDetail.
     */
    public String getSettingDetail() {
        return settingDetail;
    }

    /**
     * Sets the value of settingDetail.
     *
     * @param settingDetail settingDetail
     */
    public void setSettingDetail(String settingDetail) {
        this.settingDetail = settingDetail;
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