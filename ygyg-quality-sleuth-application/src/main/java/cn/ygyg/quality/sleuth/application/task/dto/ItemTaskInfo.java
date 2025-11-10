package cn.ygyg.quality.sleuth.application.task.dto;

import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTaskDetail;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/11 下午3:35
 * @menu
 */
public class ItemTaskInfo {

    private BrainCheckItemTask task;
    private Map<String,String> taskExt;
    private List<BrainCheckItemTaskDetail> taskDetails;
    private Throwable throwable;
    private List<Long> deleteTaskIds;
    private Set<String> recheckCodeUpdateLatest = Sets.newHashSet();

    public BrainCheckItemTask getTask() {
        return task;
    }

    public void setTask(BrainCheckItemTask task) {
        this.task = task;
    }

    public List<BrainCheckItemTaskDetail> getTaskDetails() {
        return taskDetails;
    }

    public void setTaskDetails(List<BrainCheckItemTaskDetail> taskDetails) {
        this.taskDetails = taskDetails;
    }

    public Throwable getThrowable() {
        return throwable;
    }

    public void setThrowable(Throwable throwable) {
        this.throwable = throwable;
    }

    public List<Long> getDeleteTaskIds() {
        return deleteTaskIds;
    }

    public void setDeleteTaskIds(List<Long> deleteTaskIds) {
        this.deleteTaskIds = deleteTaskIds;
    }

    public Set<String> getRecheckCodeUpdateLatest() {
        return recheckCodeUpdateLatest;
    }

    public void setRecheckCodeUpdateLatest(Set<String> recheckCodeUpdateLatest) {
        this.recheckCodeUpdateLatest = recheckCodeUpdateLatest;
    }

    public Map<String, String> getTaskExt() {
        return taskExt;
    }

    public void setTaskExt(Map<String, String> taskExt) {
        this.taskExt = taskExt;
    }
}


