package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.ygyg.quality.sleuth.common.util.DateUtil;
import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Date;

/**
 * 企业设备信息入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/23 10:46
 * @menu 设备管理入参
 */
@ApiOperation(value = "平台设备管理入参")
public class EquipmentManageParam extends EquipmentInsertParam{
    @ApiModelProperty(value = "企业ID")
    @NotNull(message = "企业ID不能为空")
    private Long enterpriseId;



    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

}
