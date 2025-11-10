package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 质量监督-数据明细查看标准值信息
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/6/6 18:01
 * @menu 质量监督-数据明细查看标准值信息
 */
public class QueryStandardInfoParam implements Serializable {
    /**
     * 场景类型 -1未知 0成品 1半成品 2运营 3入库检测样品
     */
    @NotNull(message = "场景类型不能为空")
    private Integer sceneType;

    /**
     * 质检要项事件主键
     */
    @NotNull(message = "详情主键不能为空")
    private Long itemTaskDetailId;


    public Integer getSceneType() {
        return sceneType;
    }

    public void setSceneType(Integer sceneType) {
        this.sceneType = sceneType;
    }

    public Long getItemTaskDetailId() {
        return itemTaskDetailId;
    }

    public void setItemTaskDetailId(Long itemTaskDetailId) {
        this.itemTaskDetailId = itemTaskDetailId;
    }
}
