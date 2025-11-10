package cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge;


import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.common.constant.QlExpressConstant;
import cn.ygyg.quality.sleuth.common.enums.config.JudgeTypeEnum;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.Setting;

/**
 * 结果判定
 *
 * @author suqingbo
 * @version 1.0.0
 * @date:
 * @menu
 */
public class JudgeSetting implements Setting {


    /**
     * 1--是，0--否，2--不为空，3--为空
     */
    private Integer judgeValue;

    public Integer getJudgeValue() {
        return judgeValue;
    }

    public void setJudgeValue(Integer judgeValue) {
        this.judgeValue = judgeValue;
    }


    public void check() {
        if (judgeValue == null || JudgeTypeEnum.parse(judgeValue) == null) {
            throw new ServiceException("结果判定标准设置错误");
        }
    }

    @Override
    public String qlExpress() {
        if (judgeValue == 1) {
            return QlExpressConstant.Field.value.field + "==1";
            // java.lang.String view = JsonUtil.toJson(this);
        } else if (judgeValue == 0) {
            return QlExpressConstant.Field.value.field + "==0";
           /* java.lang.String view = JsonUtil.toJson(this);
            return  new String(ql,view);*/
        } else if (judgeValue == 3) {
            return java.lang.String.format("%s(%s)", QlExpressConstant.Method.isEmpty.name(), QlExpressConstant.Field.value.field);
     /*       java.lang.String view = JsonUtil.toJson(this);
            return  new String(ql,view);*/
        } else if (judgeValue == 2) {
            return java.lang.String.format("%s(%s)", QlExpressConstant.Method.isNotEmpty.name(), QlExpressConstant.Field.value.field);
         /*   java.lang.String view = JsonUtil.toJson(this);
            return  new String(ql,view);*/
        }
        throw new ServiceException("judgeValue不对");
    }


}
