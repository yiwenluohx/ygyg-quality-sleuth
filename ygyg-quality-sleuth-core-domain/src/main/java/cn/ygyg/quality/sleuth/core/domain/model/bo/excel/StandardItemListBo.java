package cn.ygyg.quality.sleuth.core.domain.model.bo.excel;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;

import java.io.Serializable;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/1/3 18:20
 */
public class StandardItemListBo implements Serializable {

    @ExcelProperty(index = 0,value = "指标项名称")
    public String itemName;

    @ExcelProperty(index = 1,value = "指标项分组")
    public String itemGroup;

    @ExcelProperty(index = 2,value = "指标类型")
    public String standardClassify;

    @ExcelProperty(index = 3,value = "指标对象")
    public String targetObjectType;

    @ExcelProperty(index = 4,value = "检测内容")
    public String checkContentType;

    @ExcelProperty(index = 5,value = "标准数据类型")
    public String standardType;

    @ExcelProperty(index = 6,value = "是否区分商品规格")
    public String computeType;

    @ExcelIgnore
    public String standardItemDetail;

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemGroup() {
        return itemGroup;
    }

    public void setItemGroup(String itemGroup) {
        this.itemGroup = itemGroup;
    }

    public String getStandardClassify() {
        return standardClassify;
    }

    public void setStandardClassify(String standardClassify) {
        this.standardClassify = standardClassify;
    }

    public String getTargetObjectType() {
        return targetObjectType;
    }

    public void setTargetObjectType(String targetObjectType) {
        this.targetObjectType = targetObjectType;
    }

    public String getCheckContentType() {
        return checkContentType;
    }

    public void setCheckContentType(String checkContentType) {
        this.checkContentType = checkContentType;
    }

    public String getStandardType() {
        return standardType;
    }

    public void setStandardType(String standardType) {
        this.standardType = standardType;
    }

    public String getComputeType() {
        return computeType;
    }

    public void setComputeType(String computeType) {
        this.computeType = computeType;
    }

    public String getStandardItemDetail() {
        return standardItemDetail;
    }

    public void setStandardItemDetail(String standardItemDetail) {
        this.standardItemDetail = standardItemDetail;
    }
}
