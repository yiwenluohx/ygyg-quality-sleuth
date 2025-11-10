package cn.ygyg.quality.sleuth.interfaces.model.vo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/30 10:40
 * @menu
 */
public class CommonVo {
    private Integer achieveType;
    private String opt;
    private String desc;
    private Integer code;

    public Integer getAchieveType() {
        return achieveType;
    }

    public void setAchieveType(Integer achieveType) {
        this.achieveType = achieveType;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getOpt() {
        return opt;
    }

    public void setOpt(String opt) {
        this.opt = opt;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}
