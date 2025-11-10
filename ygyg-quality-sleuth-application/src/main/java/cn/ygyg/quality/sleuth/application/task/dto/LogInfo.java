package cn.ygyg.quality.sleuth.application.task.dto;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/12 下午2:41
 * @menu
 */
public class LogInfo {

    private List<Long> successTaskId;


    private List<ErrorInfo> errorInfo;

    @JSONField(serialize = false)
    private IntoDbDto intoDbDto;


    public static class ErrorInfo {

        private Long projectId;

        private Long productionBatchId;

        private Long projectNodeSettingId;

        private String error;

        public Long getProjectId() {
            return projectId;
        }

        public void setProjectId(Long projectId) {
            this.projectId = projectId;
        }

        public Long getProductionBatchId() {
            return productionBatchId;
        }

        public void setProductionBatchId(Long productionBatchId) {
            this.productionBatchId = productionBatchId;
        }

        public Long getProjectNodeSettingId() {
            return projectNodeSettingId;
        }

        public void setProjectNodeSettingId(Long projectNodeSettingId) {
            this.projectNodeSettingId = projectNodeSettingId;
        }

        public String getError() {
            return error;
        }

        public void setError(String error) {
            this.error = error;
        }
    }

    public List<Long> getSuccessTaskId() {
        return successTaskId;
    }

    public void setSuccessTaskId(List<Long> successTaskId) {
        this.successTaskId = successTaskId;
    }

    public List<ErrorInfo> getErrorInfo() {
        return errorInfo;
    }

    public void setErrorInfo(List<ErrorInfo> errorInfo) {
        this.errorInfo = errorInfo;
    }

    public IntoDbDto getIntoDbDto() {
        return intoDbDto;
    }

    public void setIntoDbDto(IntoDbDto intoDbDto) {
        this.intoDbDto = intoDbDto;
    }
}
