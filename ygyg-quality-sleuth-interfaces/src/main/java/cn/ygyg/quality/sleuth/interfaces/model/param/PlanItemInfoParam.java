package cn.ygyg.quality.sleuth.interfaces.model.param;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 方案二级节点项详情参数
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/3/27 10:51
 */
public class PlanItemInfoParam implements Serializable {
    /**
     * 模块节点id
     */
    @NotNull(message = "一级节点详情id必传")
    private Long modelNodeSettingId;
    /**
     * 项节点id
     */
    private Long itemNodeSettingId;

    public Long getModelNodeSettingId() {
        return modelNodeSettingId;
    }

    public void setModelNodeSettingId(Long modelNodeSettingId) {
        this.modelNodeSettingId = modelNodeSettingId;
    }

    public Long getItemNodeSettingId() {
        return itemNodeSettingId;
    }

    public void setItemNodeSettingId(Long itemNodeSettingId) {
        this.itemNodeSettingId = itemNodeSettingId;
    }
}
