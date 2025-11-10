package cn.ygyg.quality.sleuth.core.domain.model;

import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemStatistics;
import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_check_item_statistics - SleuthCheckItemStatistics
 *
 * @author songdi
 * @version 1.0.0
 * @date 2023/05/19 11:03
 */
public class SleuthCheckItemStatisticsBo extends SleuthCheckItemStatistics{

    private Long disposeNum;

    public Long getDisposeNum() {
        return disposeNum;
    }

    public void setDisposeNum(Long disposeNum) {
        this.disposeNum = disposeNum;
    }
}