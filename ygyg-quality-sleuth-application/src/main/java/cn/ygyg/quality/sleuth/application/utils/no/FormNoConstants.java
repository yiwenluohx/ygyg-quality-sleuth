package cn.ygyg.quality.sleuth.application.utils.no;

/**
 * ClassName: FormNoConstants
 * Description: 单号生成常量
 * Author: LiZhe lizhej@enn.cn
 * Date: 2019/3/14 10:50
 * History:
 * <author>          <time>          <version>          <desc>
 * 作者姓名           修改时间           版本号              描述
 */
public class FormNoConstants {

    private FormNoConstants(){}

    /**
     * 单号流水号缓存Key前缀
     */
    public static final String SERIAL_CACHE_PREFIX ="FORM_NO_CACHE_";

    /**
     * 单号流水号yyyyMMdd前缀
     */
    public static final String SERIAL_YYYY_MM_DD_PREFIX = "yyyyMMdd";
    /**
     * 获取日期格式YYMMdd
     */
    public static final String SERIAL_YY_MM_DD_PREFIX = "YYMMdd";
    /**
     * 只有DAY格式
     */
    public static final String DD_PREFIX = "dd";

    /**
     * 默认缓存天数 3
     */
    public static final int DEFAULT_CACHE_DAYS = 3*24*60*60;

    public static final int EXPIRE_ONE_MINUTE = 1*60;
}
