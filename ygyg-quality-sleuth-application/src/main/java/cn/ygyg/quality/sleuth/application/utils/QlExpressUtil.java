package cn.ygyg.quality.sleuth.application.utils;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.common.constant.QlExpressConstant;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.common.util.StringUtil;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.RationRuleSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.RationSetting;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.ql.util.express.DefaultContext;
import com.ql.util.express.ExpressRunner;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import springfox.documentation.spring.web.json.Json;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 阿里开源表达式匹配
 *
 * @author
 * @date 2017-09-26 20:20
 **/
public class QlExpressUtil {

    private static final Logger logger = LoggerFactory.getLogger(QlExpressUtil.class);


    private static final String aClassName = "cn.ygyg.quality.sleuth.application.utils.QlExpressUtil";
    /**
     * 开启 精准算法
     */
    private static final ExpressRunner runner = new ExpressRunner(true, false);

    static {
        try {
            runner.addFunctionOfClassMethod("setIn", aClassName,
                    "setIn", new Class[]{Object.class, Object.class}, null);

            runner.addFunctionOfClassMethod("setAllIn", aClassName,
                    "setAllIn", new Class[]{Object.class, Object.class}, null);

            runner.addFunctionOfClassMethod("notSetIn", aClassName,
                    "notSetIn", new Class[]{Object.class, Object.class}, null);

            runner.addFunctionOfClassMethod("isEmpty", aClassName,
                    "isEmpty", new Class[]{Object.class}, null);

            runner.addFunctionOfClassMethod("isNotEmpty", aClassName,
                    "isNotEmpty", new Class[]{Object.class}, null);

            runner.addFunctionOfClassMethod("splitTool", aClassName,
                    "splitTool", new Class[]{Object.class}, null);

            runner.addFunctionOfClassMethod("ofBigDecimal", aClassName,
                    "ofBigDecimal", new Class[]{String.class}, null);
        } catch (Exception e) {
            logger.error("初始化表达式函数异常", e);
        }
    }


    /**
     * 有一个存在就是就算在集合中
     *
     * @param item
     * @param set
     * @return
     */
    public boolean setIn(Object item, Object set) {

        List<String> sets = Lists.newArrayList(StringUtils.split(set.toString(), ",|、"));

        List<String> items = Lists.newArrayList(StringUtils.split(item.toString(), ",|、"));

        if (sets.isEmpty() || items.isEmpty()) {
            return false;
        }

        //有一个不在就是 false
        if (items.stream().anyMatch(it -> sets.contains(it))) {
            return true;
        }
        return false;
    }

    public String[] splitTool(Object str) {
        return StringUtils.split(str.toString(), ",|、");
    }

    public BigDecimal ofBigDecimal(String str) {
        return new BigDecimal(str);
    }


    /**
     * 所有的都存在才算集合中
     *
     * @param item
     * @param set
     * @return
     */
    public boolean setAllIn(Object item, Object set) {

        List<String> sets = Lists.newArrayList(StringUtils.split(set.toString(), ",|、"));

        List<String> items = Lists.newArrayList(StringUtils.split(item.toString(), ",|、"));

        if (sets.isEmpty() || items.isEmpty()) {
            return false;
        }

        //有一个不在就是 false
        if (items.stream().anyMatch(it -> !sets.contains(it))) {
            return false;
        }
        return true;
    }

    public boolean notSetIn(Object item, Object set) {
        List<String> sets = Lists.newArrayList(StringUtils.split(set.toString(), ",|、"));

        List<String> items = Lists.newArrayList(StringUtils.split(item.toString(), ",|、"));

        if (sets.isEmpty() || items.isEmpty()) {
            return true;
        }
        //有一个在集合内就是false
        if (items.stream().anyMatch(it -> sets.contains(it))) {
            return false;
        }
        return true;
    }

    public boolean isEmpty(Object item) {
        if (item == null) {
            return true;
        }
        return StringUtils.isEmpty(item.toString());
    }

    public boolean isNotEmpty(Object item) {
        if (item == null) {
            return false;
        }
        return StringUtils.isNotEmpty(item.toString());
    }


    /**
     * 功能描述: 判断是否满足条件
     *
     * @param:
     * @return:
     * @auther: songdi
     * @date: 2022/1/6 下午1:49
     */
    public static Boolean hitBoolean(String express, Object info, String traceInfo) {
        return (Boolean) executeExpress(express, info, traceInfo);
    }


    /**
     * 功能描述: 规则引擎
     *
     * @param:
     * @return:
     * @auther: songdi
     * @date: 2022/1/6 下午1:49
     */
    public static Object executeExpress(String express, Object info, String traceInfo) {
        DefaultContext<String, Object> context = new DefaultContext<>();
        context.put("context", info);
        try {
            Object result = runner.execute(express, context, null, true, false);
            logger.info("--rule--执行表达式,express={},info={},result={},traceInfo={}", express, JsonUtil.toJson(info), result, traceInfo);
            return result;
        } catch (Throwable e) {
            logger.error("--rule--执行表达式异常,express={},info={},traceInfo={}", express, JsonUtil.toJson(info), traceInfo, e);
            throw new ServiceException(String.format("ql表达式异常express=%s,info=%s", express, JsonUtil.toJson(info)));
        }
    }


}
