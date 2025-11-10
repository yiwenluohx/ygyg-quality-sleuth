package cn.ygyg.quality.sleuth.core.domain.model;

import cn.ygyg.quality.sleuth.common.constant.LogDiffField;

import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/11 下午3:36
 * @menu
 */
public class ModifyLogInfo {
    /**
     * 修改前数据
     */
    private LogDiffField source ;
    /**
     * 修改后的最新数据
     */
    private LogDiffField target;


    /**
     * 修改的字段
     */
    private List<String> modifyField;


    public LogDiffField getSource() {
        return source;
    }

    public void setSource(LogDiffField source) {
        this.source = source;
    }

    public LogDiffField getTarget() {
        return target;
    }

    public void setTarget(LogDiffField target) {
        this.target = target;
    }

    public List<String> getModifyField() {
        return modifyField;
    }

    public void setModifyField(List<String> modifyField) {
        this.modifyField = modifyField;
    }
}
