package cn.ygyg.quality.sleuth.core.domain.model.itemsetting;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/7/26 上午10:19
 * @menu
 */
public interface Setting {

    /**
     * 功能描述: 日志打印
     *
     * @param:
     * @return:
     * @auther: songdi
     * @date: 2021/12/31 上午10:57
     */
    Logger logger = LoggerFactory.getLogger(Setting.class);


    /**
     * 功能描述: 强制检验
     *
     * @param:
     * @return:
     * @auther: songdi
     * @date: 2021/12/21 下午5:05
     */
    default void check() {

    }

    default String qlExpress() {
        return null;
    }


/*    default String express() {
        if (qlExpress() == null) {
            return null;
        }
        return JsonUtil.toJson(qlExpress());
    }*/
}
