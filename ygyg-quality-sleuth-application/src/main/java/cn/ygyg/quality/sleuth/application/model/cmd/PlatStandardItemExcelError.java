package cn.ygyg.quality.sleuth.application.model.cmd;

import com.alibaba.excel.annotation.ExcelProperty;

/**
 * 失败原因
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/15 11:26
 */
public class PlatStandardItemExcelError extends PlatformStandItemExcelCmd {

    @ExcelProperty("失败原因")
    private String errorDesc;

    public String getErrorDesc() {
        return errorDesc;
    }

    public void setErrorDesc(String errorDesc) {
        this.errorDesc = errorDesc;
    }

}
