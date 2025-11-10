package cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative;


import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.common.constant.QlExpressConstant;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.Setting;
import org.apache.commons.lang3.StringUtils;

/**
 * 定性标准
 *
 * @author suqingbo
 * @version 1.0.0
 * @date:
 * @menu
 */
public class QualitativeSetting implements Setting {

    private java.lang.String desc;

    public java.lang.String getDesc() {
        return desc;
    }

    public void setDesc(java.lang.String desc) {
        this.desc = desc;
    }


    public void check() {
        if (StringUtils.isBlank(desc)) {
            throw new ServiceException("定性标准描述必填");
        }
    }

    @Override
    public String qlExpress() {
        return "'" + desc + "'" + "== " + QlExpressConstant.Field.value.field;
    /*    java.lang.String view = JsonUtil.toJson(this);
        return new String(ql, view);*/
    }
}
