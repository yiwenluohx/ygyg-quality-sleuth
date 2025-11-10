package cn.ygyg.quality.sleuth.interfaces.model.param;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/3/29 13:54
 */
public class SceneParam implements Serializable {

    /**
     * 生产端物联采集 ：PROD_IOT ,施工运营安装 ：OPERATION_IOT
     */
    @NotNull(message = "场景类型必传")
    private String sceneType;

    @NotNull(message = "类目必传")
    private String categoryUniqueCode;

    public String getSceneType() {
        return sceneType;
    }

    public void setSceneType(String sceneType) {
        this.sceneType = sceneType;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }
}
