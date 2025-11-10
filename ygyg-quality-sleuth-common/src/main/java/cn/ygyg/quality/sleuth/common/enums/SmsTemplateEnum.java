package cn.ygyg.quality.sleuth.common.enums;

/**
 * 短信模板枚举
 *
 * @author G.X
 * @version 1.0.0
 * @date: 2022/11/30 11:37
 * @menu 短信模板枚举
 */
public enum SmsTemplateEnum {
    SEND_COMMON_MESSAGE("000000","SMS_1604427918598082560", "${content}"),
    /**
     * 告警通知运营人员 - 单品、批次
     * 【全链质控】经检测，“供应商名称”在“类目名称”的生产中（生产批次：“生产批次号”，），因为“质控项”不合格被系统判定为“一级事件”。
     * 经检测，“${supplierName}”在“${categoryName}”的生产中（生产批次：“${batchNo}”，），因为“${itemName}”不合格被系统判定为“${resultMessage}”
     */
    WARNING_NOTICE_OPERATING("380004", "SMS_1604807968996593664", "经检测，“${supplierName}”在“${categoryName}”的生产中（生产批次：“${batchNo}”，），因为“${itemName}”不合格被系统判定为“${resultMessage}”。"),
    /**
     * 告警通知运营人员 - 原材料
     * 【全链质控】经检测，“供应商名称”在“类目名称”的产前管理中（原材料批次号：“原材料批次号”，），因为“质控项”不合格被系统判定为“一级事件”。
     * 经检测，“${supplierName}”在“${categoryName}”的产前管理中（原材料批次号：“${batchNo}”，），因为“${itemName}”不合格被系统判定为“${resultMessage}”。
     */
    WARNING_NOTICE_OPERATING_MATERIALS("380004", "SMS_1604808181127712768", "经检测，“${supplierName}”在“${categoryName}”的产前管理中（原材料批次号：“${batchNo}”，），因为“${itemName}”不合格被系统判定为“${resultMessage}”。"),
    /**
     * 告警通知供应商 - 单品、批次
     * 【全链质控】经检测，在“类目名称”的生产中（批次：“生产批次号”）发现影响“检测对象”的质控项“质控项”不合格，请相关人员尽快核实并处理。
     * 经检测，在“${categoryName}”的生产中（批次：“${batchNo}”）发现影响“${checkObj}”的质控项“${itemName}”不合格，请相关人员尽快核实并处理。
     */
    WARNING_NOTICE_SUPPLIERS("380004", "SMS_1603008909319213056", "经检测，在“${categoryName}”的生产中（批次：“${batchNo}”）发现影响“${checkObj}”的质控项“${itemName}”不合格，请相关人员尽快核实并处理。"),
    /**
     * 告警通知供应商 - 原材料
     * 【全链质控】经检测，在“类目名称”的产前管理中（原材料批次号：“原材料批次号”）发现“质控项”不合格，请相关人员尽快核实并处理。
     * 经检测，在“${categoryName}”的产前管理中（原材料批次号：“${batchNo}”）发现“${itemName}”不合格，请相关人员尽快核实并处理。
     */
    WARNING_NOTICE_SUPPLIERS_MATERIALS("380004", "SMS_1603009069436768256", "经检测，在“${categoryName}”的产前管理中（原材料批次号：“${batchNo}”）发现“${itemName}”不合格，请相关人员尽快核实并处理。"),
    ;

    SmsTemplateEnum(String busiCode, String templateCode, String templateContent) {
        this.busiCode = busiCode;
        this.templateCode = templateCode;
        this.templateContent = templateContent;
    }

    /**
     * 业务编码（即“组件编码”）
     */
    private String busiCode;
    /**
     * 模板平台配置的模板编码
     */
    private String templateCode;
    /**
     * 模板内容
     */
    private String templateContent;

    /**
     * Gets the value of busiCode. *
     *
     * @return the value of busiCode
     */
    public String getBusiCode() {
        return busiCode;
    }

    /**
     * Gets the value of templateCode. *
     *
     * @return the value of templateCode
     */
    public String getTemplateCode() {
        return templateCode;
    }

    /**
     * Gets the value of templateContent. *
     *
     * @return the value of templateContent
     */
    public String getTemplateContent() {
        return templateContent;
    }
}
