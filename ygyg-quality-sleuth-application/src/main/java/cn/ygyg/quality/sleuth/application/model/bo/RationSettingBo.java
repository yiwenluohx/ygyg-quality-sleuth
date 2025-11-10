package cn.ygyg.quality.sleuth.application.model.bo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/21 下午1:39
 * @menu
 */
public class RationSettingBo {


    /**
     * 数据单位
     */
    private String dataUnit;

    /**
     * 单位
     */
    private String dataUnitName;


    /**
     * 小数点几位
     */
    private Integer decimalPlace;



    /**
     * 测试数量值
     */
    private Integer computeNumber;

    /**
     * 计算方法
     *
     * @See ComputeWayEnum.class
     */
    private Integer computeWay;


    public String getDataUnit() {
        return dataUnit;
    }

    public void setDataUnit(String dataUnit) {
        this.dataUnit = dataUnit;
    }

    public String getDataUnitName() {
        return dataUnitName;
    }

    public void setDataUnitName(String dataUnitName) {
        this.dataUnitName = dataUnitName;
    }

    public Integer getDecimalPlace() {
        return decimalPlace;
    }

    public void setDecimalPlace(Integer decimalPlace) {
        this.decimalPlace = decimalPlace;
    }

    public Integer getComputeNumber() {
        return computeNumber;
    }

    public void setComputeNumber(Integer computeNumber) {
        this.computeNumber = computeNumber;
    }

    public Integer getComputeWay() {
        return computeWay;
    }

    public void setComputeWay(Integer computeWay) {
        this.computeWay = computeWay;
    }
}
