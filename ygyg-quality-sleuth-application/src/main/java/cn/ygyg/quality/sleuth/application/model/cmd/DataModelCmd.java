package cn.ygyg.quality.sleuth.application.model.cmd;

import java.io.Serializable;

/**
 * 数据处理模型入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/12/16 13:29
 * @menu 数据处理模型入参
 */
public class DataModelCmd implements Serializable {
    private String categoryCode;
    private String checkCode;

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

    public String getCheckCode() {
        return checkCode;
    }

    public void setCheckCode(String checkCode) {
        this.checkCode = checkCode;
    }
}
