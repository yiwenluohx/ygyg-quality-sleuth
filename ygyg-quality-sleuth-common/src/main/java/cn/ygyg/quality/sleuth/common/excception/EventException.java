package cn.ygyg.quality.sleuth.common.excception;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.framework.core.enums.ErrorType;
import org.slf4j.event.Level;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/9/16 上午10:11
 * @menu
 */
public class EventException extends ServiceException {

    public static final String code_not_setting = "11";

    public static final String not_enn_code = "12";

    public EventException(String message) {
        super("-1", message);
    }


    public EventException(String code, String message) {
        super(code, message);
    }
}
