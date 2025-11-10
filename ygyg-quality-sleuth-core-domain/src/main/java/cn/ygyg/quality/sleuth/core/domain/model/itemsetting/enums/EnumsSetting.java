package cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums;


import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.common.constant.QlExpressConstant;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.Setting;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * 枚举值
 *
 * @author
 * @version 1.0.0
 * @date:
 * @menu
 */
public class EnumsSetting implements Setting {

    private List<java.lang.String> enums;

    /**
     * 检测次数规则 0任一  1全部  2都不
     */
    private Integer checkNumRule;

    public List<java.lang.String> getEnums() {
        return enums;
    }

    public void setEnums(List<java.lang.String> enums) {
        this.enums = enums;
    }


    public void check() {
        if (CollectionUtils.isEmpty(enums)) {
            throw new ServiceException("枚举类型标准配置必填");
        }
    }

    public String qlExpress() {
        java.lang.String join = StringUtils.join(enums, ",");
        String ql = "";
        if (checkNumRule == 0) {
            ql = java.lang.String.format(QlExpressConstant.Method.setIn.name() + "(%s,'%s')", QlExpressConstant.Field.value.field, join);
        } else if(checkNumRule == 1){
            ql = java.lang.String.format(QlExpressConstant.Method.setAllIn.name() + "(%s,'%s')", QlExpressConstant.Field.value.field, join);
        }else {
            ql = java.lang.String.format(QlExpressConstant.Method.notSetIn.name() + "(%s,'%s')", QlExpressConstant.Field.value.field, join);
        }
        return ql;
    }


    public Integer getCheckNumRule() {
        return checkNumRule;
    }

    public void setCheckNumRule(Integer checkNumRule) {
        this.checkNumRule = checkNumRule;
    }
}
