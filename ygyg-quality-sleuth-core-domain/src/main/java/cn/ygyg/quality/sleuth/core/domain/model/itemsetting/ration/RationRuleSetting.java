package cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.common.constant.CommonConstant;
import cn.ygyg.quality.sleuth.common.constant.QlExpressConstant;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.Setting;

import java.math.BigDecimal;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/7/21 下午1:39
 * @menu
 */
public class RationRuleSetting implements Setting {


    /**
     * 最大值
     */
    private BigDecimal max;

    /**
     * 最小值
     */
    private BigDecimal min;

    /**
     * max值域边界 0开 1闭
     */
    private int maxBorder;


    /**
     * min值域边界 0开 1闭
     */
    private int minBorder;


    public BigDecimal getMax() {
        return max;
    }

    public void setMax(BigDecimal max) {
        this.max = max;
    }

    public BigDecimal getMin() {
        return min;
    }

    public void setMin(BigDecimal min) {
        this.min = min;
    }

    public int getMaxBorder() {
        return maxBorder;
    }

    public void setMaxBorder(int maxBorder) {
        this.maxBorder = maxBorder;
    }

    public int getMinBorder() {
        return minBorder;
    }

    public void setMinBorder(int minBorder) {
        this.minBorder = minBorder;
    }

    @Override
    public void check() {

        /******* 校验 ***/
        if (max == null && min == null) {
            logger.error("ComputeSetting-最大值最小值   max={}, min={}", max, min);
            throw new ServiceException("已添加质检项中有标准设置不完整");
        }

        /******* 校验 ***/
        if (max != null) {
            if (max.scale() > CommonConstant.decimal_place) {
                throw new ServiceException("最大值小数位最多为" + CommonConstant.decimal_place);
            }
            if (max.compareTo(CommonConstant.min) < 0) {
                throw new ServiceException("最大值不能小于-9999999.99999");
            }
            if (max.compareTo(CommonConstant.max) > 0) {
                throw new ServiceException("最大值不能大于9999999.99999");
            }
        }

        if (min != null) {
            if (min.scale() > CommonConstant.decimal_place) {
                throw new ServiceException("最小值小数位最多为" + CommonConstant.decimal_place);
            }
            if (min.compareTo(CommonConstant.min) < 0) {
                throw new ServiceException("最小值不能小于" + CommonConstant.min);
            }
            if (min.compareTo(CommonConstant.max) > 0) {
                throw new ServiceException("最小值不能大于" + CommonConstant.max);
            }
        }

        /******* 校验  ***/
        if (max != null && min != null) {
            if (min.compareTo(max) == 0) {
                //最大值和最小值相等，只能是闭区间
                boolean flag = maxBorder == minBorder && maxBorder == 1;
                if (!flag) {
                    throw new ServiceException("最大值和最小值开闭区间设置错误");
                }
            } else {
                if (min.compareTo(max) > 0) {
                    logger.error("最小值不能大于最大值   max={}, min={}", max, min);
                    throw new ServiceException("最小值不能大于最大值");
                }
            }

        }

        /******* 校验  ***/
        if (min != null) {
            if (min.compareTo(CommonConstant.min) < 0) {
                throw new ServiceException("最小值不能小于-9999999.99999");
            }
            if (min.compareTo(CommonConstant.max) > 0) {
                throw new ServiceException("最小值不能大于9999999.99999");
            }
        }


    }

    public String qlExpress(Integer checkNumRule) {
        String qlExpress = qlExpress();
        qlExpress = qlExpress.replaceAll(QlExpressConstant.Field.value.field, "ofBigDecimal(ii[i])");
        //任一
        if (checkNumRule == null ||checkNumRule == 0) {
            String express1 = "String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(%s) return true} return false";
            return String.format(express1, qlExpress);
        }else {
            //所有满足
            String express1 = "String[] ii = splitTool(context.value);for(i=0;i<ii.length;i++){ if(!(%s)) return false} return true";
            return String.format(express1, qlExpress);
        }
    }


    public String qlExpress() {
        int i = (maxBorder << 1) ^ minBorder;
        if (i == 0) { //()
            if (max != null && min != null) {
                return QlExpressConstant.Field.value.field + ">" + min + "&&" + QlExpressConstant.Field.value.field + "<" + max;
            /*    java.lang.String view = min + " ~ " + max;
                return new String(ql,view);*/
            } else if (max != null) {
                return QlExpressConstant.Field.value.field + "<" + max;
         /*       java.lang.String view = "< " + max;
                return new String(ql,view);*/
            } else if (min != null) {
                return QlExpressConstant.Field.value.field + ">" + min;
               /* java.lang.String view = "> " + min;
                return new String(ql,view);*/
            }
        } else if (i == 2) { //(]
            if (max != null && min != null) {
                return QlExpressConstant.Field.value.field + ">" + min + "&&" + QlExpressConstant.Field.value.field + "<=" + max;
         /*       java.lang.String view = min + " ~ " + max;
                return new String(ql,view);*/
            } else if (max != null) {
                return QlExpressConstant.Field.value.field + "<=" + max;
        /*        java.lang.String view = "<= " + max;
                return new String(ql, view);*/
            } else if (min != null) {
                return QlExpressConstant.Field.value.field + ">" + min;
           /*     java.lang.String view = "> " + min;
                return new String(ql, view);*/
            }
        } else if (i == 1) { // [)
            if (max != null && min != null) {
                return QlExpressConstant.Field.value.field + ">= " + min + "&&" + QlExpressConstant.Field.value.field + "<" + max;
           /*     java.lang.String view = min + " ~ " + max;
                return new String(ql, view);*/
            } else if (max != null) {
                return QlExpressConstant.Field.value.field + "<" + max;
           /*     java.lang.String view = "<= " + max;
                return new String(ql, view);*/
            } else if (min != null) {
                return QlExpressConstant.Field.value.field + ">=" + min;
             /*   java.lang.String view = ">= " + min;
                return new String(ql, view);*/
            }
        } else if (i == 3) { //[]
            if (max != null && min != null) {
                return QlExpressConstant.Field.value.field + ">=" + min + "&&" + QlExpressConstant.Field.value.field + "<=" + max;
             /*   returnmin + " ~ " + max;
                return new String(ql, view);*/
            } else if (max != null) {
                return QlExpressConstant.Field.value.field + "<=" + max;
              /*  java.lang.String view = "<= " + max;
                return new String(ql, view);*/
            } else if (min != null) {
                return QlExpressConstant.Field.value.field + ">=" + min;
              /*  java.lang.String view = ">= " + min;
                return new String(ql, view);*/
            }
        }


        throw new ServiceException("配置标准异常,max={},min={},maxBorder={},minBorder={}" + max + "|" + min + "|" + maxBorder + "|" + minBorder);
    }

    private java.lang.String minDefault() {
        if (min == null) {
            return Integer.MIN_VALUE + "";
        }
        return min.toString();
    }

    private java.lang.String maxDefault() {
        if (max == null) {
            return Integer.MAX_VALUE + "";
        }
        return max.toString();

    }


}
