package cn.ygyg.quality.sleuth.application.task.dto;

import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTaskDetail;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/3/15 上午11:26
 * @menu
 */
public class IntoDbDto {

    List<BrainCheckItemTask> intoTask;
    /**
     * key是 taskId;
     */
    Map<Long, Map<String,String>> taskExt  = Maps.newHashMap();;
    List<BrainCheckItemTaskDetail> intoTaskDetail;
    List<Long> deleteTask;
    Set<String> recheckCodeUpdateLatest;

    public List<BrainCheckItemTask> getIntoTask() {
        return intoTask;
    }

    public void setIntoTask(List<BrainCheckItemTask> intoTask) {
        this.intoTask = intoTask;
    }

    public List<BrainCheckItemTaskDetail> getIntoTaskDetail() {
        return intoTaskDetail;
    }

    public void setIntoTaskDetail(List<BrainCheckItemTaskDetail> intoTaskDetail) {
        this.intoTaskDetail = intoTaskDetail;
    }

    public List<Long> getDeleteTask() {
        return deleteTask;
    }

    public void setDeleteTask(List<Long> deleteTask) {
        this.deleteTask = deleteTask;
    }

    public Set<String> getRecheckCodeUpdateLatest() {
        return recheckCodeUpdateLatest;
    }

    public void setRecheckCodeUpdateLatest(Set<String> recheckCodeUpdateLatest) {
        this.recheckCodeUpdateLatest = recheckCodeUpdateLatest;
    }

    public Map<Long, Map<String, String>> getTaskExt() {
        return taskExt;
    }

    public void setTaskExt(Map<Long, Map<String, String>> taskExt) {
        this.taskExt = taskExt;
    }
}
