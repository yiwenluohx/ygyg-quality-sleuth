package cn.ygyg.quality.sleuth.common.util;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.common.excception.EventException;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.ss.formula.functions.T;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/12 下午2:56
 * @menu
 */
public class MessageErrorUtil {


    /**
     * 截取堆信息
     */
    public static String cutStackInfo(Throwable e, int length) {
        String error = "";
        if (e != null) {
            if (e instanceof EventException || e instanceof ServiceException) {
                error = e.getMessage();
            } else {
                error = ExceptionUtils.getStackTrace(e).replaceAll("\\$", "").replaceAll("[\r\n\t]", "");
            }
        }

        if (length == 0) {
            return error;
        }
        return error.length() < length ? error : error.substring(0, length - 1);
    }
}
