package cn.ygyg.quality.sleuth.interfaces.model.param;

import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 平台运营设备修改入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/25 14:22
 * @menu 平台运营设备修改入参
 */
public class EquipmentPlatformUpdateparam extends EquipmentUpdateParam implements Serializable {
    @ApiModelProperty(value = "企业ID")
    private Long enterpriseId;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }
}
