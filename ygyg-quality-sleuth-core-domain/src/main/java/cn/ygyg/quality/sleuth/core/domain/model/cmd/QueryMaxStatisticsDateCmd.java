package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import java.io.Serializable;
import java.util.List;

/**
 * 查询最大统计日期
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/21 11:27
 * @menu 查询最大统计日期
 */
public class QueryMaxStatisticsDateCmd implements Serializable {
    /**
     * 项名称
     * Code generator automatic generation
     */
    private String itemName;
    /**
     * 企业ID
     * Code generator automatic generation
     */
    private Long enterpriseId;
    /**
     * 场景类型 -1未知 0成品 1半成品 2运营 3入库检测样品
     * Code generator automatic generation
     */
    private Integer sceneType;
    /**
     * 批次号
     */

    private List<String> batchNoList;

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Integer getSceneType() {
        return sceneType;
    }

    public void setSceneType(Integer sceneType) {
        this.sceneType = sceneType;
    }

    public List<String> getBatchNoList() {
        return batchNoList;
    }

    public void setBatchNoList(List<String> batchNoList) {
        this.batchNoList = batchNoList;
    }
}
