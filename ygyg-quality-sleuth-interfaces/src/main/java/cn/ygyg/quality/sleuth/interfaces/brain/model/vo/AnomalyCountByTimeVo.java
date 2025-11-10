package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;
import java.util.Date;

/**
 * 根据时间显示异常发生在那天
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/17 16:33
 * @menu 根据时间显示异常发生在那天
 */
public class AnomalyCountByTimeVo implements Serializable {
    private Long count;
    private String dateTime;

    public Long getCount() {
        return count;
    }

    public void setCount(Long count) {
        this.count = count;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }
}
