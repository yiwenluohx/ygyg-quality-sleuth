package cn.ygyg.quality.sleuth.common.constant;

import cn.ygyg.quality.sleuth.common.util.JsonUtil;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/11 下午3:13
 * @menu
 */
public class LogDiffField {
    /**
     * 项名称
     */
    private String itemName;
    /**
     * 文件编号
     */
    private String fileNo;
    /**
     * 指标项组
     */
    private String itemGroup;
    /**
     * 质检标准信息
     */
    private String standardItemDetail;
    /**
     * '指标类型：0：技术质量标准 1检测环境标准',
     */
    private Integer standardClassify;
    /**
     * 指标对象
     */
    private Integer targetObjectType;
    /**
     * 检测内容
     */
    private Integer checkContentType;
    /**
     * 值依据类型 0引用 1参考 2自定义
     */
    private Integer valueSourceType;


    private Integer standardType;


    private Integer computeType ;


    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getFileNo() {
        return fileNo;
    }

    public void setFileNo(String fileNo) {
        this.fileNo = fileNo;
    }

    public String getStandardItemDetail() {
        return standardItemDetail;
    }

    public void setStandardItemDetail(String standardItemDetail) {
        this.standardItemDetail = standardItemDetail;
    }

    public String getItemGroup() {
        return itemGroup;
    }

    public void setItemGroup(String itemGroup) {
        this.itemGroup = itemGroup;
    }

    public Integer getStandardClassify() {
        return standardClassify;
    }

    public void setStandardClassify(Integer standardClassify) {
        this.standardClassify = standardClassify;
    }

    public Integer getTargetObjectType() {
        return targetObjectType;
    }

    public void setTargetObjectType(Integer targetObjectType) {
        this.targetObjectType = targetObjectType;
    }

    public Integer getCheckContentType() {
        return checkContentType;
    }

    public void setCheckContentType(Integer checkContentType) {
        this.checkContentType = checkContentType;
    }

    public Integer getValueSourceType() {
        return valueSourceType;
    }

    public void setValueSourceType(Integer valueSourceType) {
        this.valueSourceType = valueSourceType;
    }


    public static void main(String[] args) {

//        LogDiffField f
        LogDiffField f = new LogDiffField();
        f.setValueSourceType(123);
        f.setStandardItemDetail("{\"attrItem\": [\"公称外径\"], \"dataUnit\": \"U02\", \"dataUnitName\": \"吨\", \"decimalPlace\": null, \"rationRuleSetting\": [{\"setting\": {\"max\": 50, \"min\": 10, \"maxBorder\": 0, \"minBorder\": 0}, \"attrSetName\": \"dn20\", \"attrSetUUID\": \"公称外径_dn20\"}, {\"setting\": {\"max\": 50, \"min\": 10, \"maxBorder\": 0, \"minBorder\": 0}, \"attrSetName\": \"dn25\", \"attrSetUUID\": \"公称外径_dn25\"}, {\"setting\": {\"max\": 50, \"min\": 10, \"maxBorder\": 0, \"minBorder\": 0}, \"attrSetName\": \"dn32\", \"attrSetUUID\": \"公称外径_dn32\"}, {\"setting\": {\"max\": 50, \"min\": 10, \"maxBorder\": 0, \"minBorder\": 0}, \"attrSetName\": \"dn40\", \"attrSetUUID\": \"公称外径_dn40\"}, {\"setting\": {\"max\": 50, \"min\": 10, \"maxBorder\": 0, \"minBorder\": 0}, \"attrSetName\": \"dn50\", \"attrSetUUID\": \"公称外径_dn50\"}]}");
        String s = JsonUtil.toJson(f);
        System.out.println(s);

    }

    public Integer getStandardType() {
        return standardType;
    }

    public void setStandardType(Integer standardType) {
        this.standardType = standardType;
    }

    public Integer getComputeType() {
        return computeType;
    }

    public void setComputeType(Integer computeType) {
        this.computeType = computeType;
    }
}
