package cn.ygyg.quality.sleuth.interfaces.model.vo;

import cn.ygyg.quality.sleuth.application.model.bo.EnterpriseEquipmentInfoBo;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.List;

/**
 * 平台运营 设备列表
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/23 15:14
 * @menu 平台运营 设备列表出参
 */
public class EnterpriseEquipmentListVo implements Serializable {
    /**
     * 企业ID
     */
    @ApiModelProperty(value = "企业ID")
    private Long enterpriseId;
    /**
     * 企业名称
     */
    @ApiModelProperty(value = "企业名称")
    private String enterpriseName;
    /**
     * 设备量
     */
    @ApiModelProperty(value = "企业名称")
    private Integer equipmentCount;
    /**
     * 设备列表
     */
    @ApiModelProperty(value = "设备列表")
    private List<EnterpriseEquipmentInfoVo> enterpriseEquipmentList;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    public Integer getEquipmentCount() {
        return equipmentCount;
    }

    public void setEquipmentCount(Integer equipmentCount) {
        this.equipmentCount = equipmentCount;
    }

    public List<EnterpriseEquipmentInfoVo> getEnterpriseEquipmentList() {
        return enterpriseEquipmentList;
    }

    public void setEnterpriseEquipmentList(List<EnterpriseEquipmentInfoVo> enterpriseEquipmentList) {
        this.enterpriseEquipmentList = enterpriseEquipmentList;
    }
}
