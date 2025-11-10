package cn.ygyg.quality.sleuth.application.model.bo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/2 10:55
 * @menu 方案变更记录
 */
public class ChangeRecordBo {
    /**
     * 变更类型
     */
    private String typeName;
    /**
     * 更新时间
     */
    private String updateTime;
    /**
     * 操作人
     */
    private String updateByUserName;

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getUpdateByUserName() {
        return updateByUserName;
    }

    public void setUpdateByUserName(String updateByUserName) {
        this.updateByUserName = updateByUserName;
    }
}
