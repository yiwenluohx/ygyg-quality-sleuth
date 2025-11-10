package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.ygyg.quality.sleuth.application.model.AttachmentModel;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/12 11:10
 */
public class HandleSampleItemCmd implements Serializable {
    /**
     * 检测任务项id
     */
    private Long itemTaskId;
    /**
     * 项名称
     */
    private String itemName;
    /**
     * 备注
     */
    private String remark;
    /**
     * 附件
     */
    private AttachmentModel fileModel;
    /**
     * 是否是质量问题，1--是，0--否
     */
    private Integer checkFlag;

    public Long getItemTaskId() {
        return itemTaskId;
    }

    public void setItemTaskId(Long itemTaskId) {
        this.itemTaskId = itemTaskId;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public AttachmentModel getFileModel() {
        return fileModel;
    }

    public void setFileModel(AttachmentModel fileModel) {
        this.fileModel = fileModel;
    }

    public Integer getCheckFlag() {
        return checkFlag;
    }

    public void setCheckFlag(Integer checkFlag) {
        this.checkFlag = checkFlag;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }
}
