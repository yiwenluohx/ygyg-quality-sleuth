package cn.ygyg.quality.sleuth.core.domain.model.bo;

import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckDisposeInfo;

import javax.persistence.Column;
import java.io.Serializable;

/**
 * 异常处理信息扩展类
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/6/12 15:36
 * @menu 异常处理信息扩展类
 */
public class CheckDisposeInfoExtBo implements Serializable {

    /**
     * 修改记录条数
     */
    private Integer updateLogCount;

    /**
     * 理明细表主键
     */
    private Long disposeInfoId;

    public Integer getUpdateLogCount() {
        return updateLogCount;
    }

    public void setUpdateLogCount(Integer updateLogCount) {
        this.updateLogCount = updateLogCount;
    }

    public Long getDisposeInfoId() {
        return disposeInfoId;
    }

    public void setDisposeInfoId(Long disposeInfoId) {
        this.disposeInfoId = disposeInfoId;
    }
}
