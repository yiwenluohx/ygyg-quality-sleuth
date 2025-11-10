package cn.ygyg.quality.sleuth.application.utils.no;


import cn.quality.framework.redis.utils.CacheUtils;
import cn.ygyg.quality.sleuth.common.enums.RedisKeyEnum;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeUnit;

/**
 * ClassName: FormNoSerialUtil
 * Description:单号生成工具类
 * Author: LiZhe lizhej@enn.cn
 * Date: 2019/3/14 10:57
 * History:
 * <author>          <time>          <version>          <desc>
 * 作者姓名           修改时间           版本号              描述
 */
public class FormNoSerialUtil {

    private FormNoSerialUtil() {
    }

    /**
     * 生成流水号
     *
     * @param formNoTypeEnum 类型
     * @return
     */
    public static String generateFormNo(FormNoTypeEnum formNoTypeEnum) {
        //获得单号前缀
        //格式 固定前缀 +时间前缀 示例 ：WL20190101
        String formNoPrefix = FormNoSerialUtil.getFormNoPrefix(formNoTypeEnum);
        //获得缓存key
        String cacheKey = FormNoSerialUtil.getCacheKey(formNoPrefix);
        //获得当日自增数
        Long incrementalSerial = CacheUtils.incr(cacheKey);
        //设置失效时间
        CacheUtils.set(cacheKey,incrementalSerial,FormNoConstants.DEFAULT_CACHE_DAYS, TimeUnit.SECONDS);
        //组合单号并补全流水号
        String serialWithPrefix = FormNoSerialUtil.completionSerial(formNoPrefix, incrementalSerial, formNoTypeEnum);
        //补全随机数
        return FormNoSerialUtil.completionRandom(serialWithPrefix, formNoTypeEnum);
    }

    /**
     * 生成单号前缀
     */
    private static String getFormNoPrefix(FormNoTypeEnum formNoTypeEnum) {
        //格式化时间
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(formNoTypeEnum.getDatePattern());
        StringBuilder sb = new StringBuilder();
        sb.append(formNoTypeEnum.getPrefix());
        sb.append(formatter.format(LocalDateTime.now()));
        return sb.toString();
    }

    /**
     * 构建流水号缓存Key
     *
     * @param serialPrefix 流水号前缀
     * @return 流水号缓存Key
     */
    private static String getCacheKey(String serialPrefix) {
        //return FormNoConstants.SERIAL_CACHE_PREFIX.concat(serialPrefix);
        // 修改为兼容新版本的redis规范
        return String.format(RedisKeyEnum.FLOW_NO.getFuncPrefixKey(), serialPrefix);
    }

    /**
     * 补全流水号
     *
     * @param serialPrefix      单号前缀
     * @param incrementalSerial 当天自增流水号
     */
    private static String completionSerial(String serialPrefix, Long incrementalSerial, FormNoTypeEnum formNoTypeEnum) {
        StringBuilder sb = new StringBuilder(serialPrefix);
        //需要补0的长度=流水号长度 -当日自增计数长度
        int length = formNoTypeEnum.getSerialLength() - String.valueOf(incrementalSerial).length();
        //补零
        for (int i = 0; i < length; i++) {
            sb.append("0");
        }
        //redis当日自增数
        sb.append(incrementalSerial);
        return sb.toString();
    }

    /**
     * 补全随机数
     *
     * @param serialWithPrefix 当前单号
     * @param formNoTypeEnum   单号生成枚举
     */
    private static String completionRandom(String serialWithPrefix, FormNoTypeEnum formNoTypeEnum) {
        StringBuilder sb = new StringBuilder(serialWithPrefix);
        //随机数长度
        int length = formNoTypeEnum.getRandomLength();
        if (length > 0) {
            SecureRandom random = new SecureRandom();
            for (int i = 0; i < length; i++) {
                //十以内随机数补全
                sb.append(random.nextInt(10));
            }
        }
        return sb.toString();
    }

}
