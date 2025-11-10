package cn.ygyg.quality.sleuth.application.utils.no;

/**
 * ClassName: FormNoTypeEnum
 * Description:单号生成类型枚举
 * 注：随机号位于流水号之后,流水号使用redis计数据，每天都是一个新的key,长度不足时则自动补0
 * <p>
 * 生成规则 =固定前缀+当天日期串+流水号(redis自增，不足长度则补0)+随机数
 * Author: LiZhe lizhej@enn.cn
 * Date: 2019/3/14 10:51
 * History:
 * <author>          <time>          <version>          <desc>
 * 作者姓名           修改时间           版本号              描述
 */
public enum FormNoTypeEnum {
    /**
     * 物流单编号
     * 固定格式：T - 1
     * 时间格式：YYMMdd - 6
     * 流水号长度：4(当单日单据较多时可根据业务适当增加流水号长度)
     * 随机数长度：1
     * 总长度：14
     */
    DEMO("T", FormNoConstants.SERIAL_YYYY_MM_DD_PREFIX, 4, 1, 14),
    ENTERPRISE_STANDARD_APPLY_CODE("SA", FormNoConstants.SERIAL_YY_MM_DD_PREFIX, 5, 1, 10),
    ;

    /**
     * 单号前缀
     * 为空时填""
     */
    private String prefix;

    /**
     * 时间格式表达式
     * 例如：yyyyMMdd
     */
    private String datePattern;

    /**
     * 流水号长度
     */
    private Integer serialLength;
    /**
     * 随机数长度
     */
    private Integer randomLength;

    /**
     * 总长度
     */
    private Integer totalLength;


    FormNoTypeEnum(String prefix, String datePattern, Integer serialLength, Integer randomLength, Integer totalLength) {
        this.prefix = prefix;
        this.datePattern = datePattern;
        this.serialLength = serialLength;
        this.randomLength = randomLength;
        this.totalLength = totalLength;
    }

    /**
     * 生成单号前缀
     */
    public String getPrefix() {
        return prefix;
    }

    /**
     * 格式化时间
     *
     * @return
     */
    public String getDatePattern() {
        return datePattern;
    }

    /**
     * 需要补0的长度=流水号长度 -当日自增计数长度
     *
     * @return
     */
    public Integer getSerialLength() {
        return serialLength;
    }

    /**
     * 随机数长度
     *
     * @return
     */
    public Integer getRandomLength() {
        return randomLength;
    }

    /**
     * 得到总的长度
     *
     * @return
     */
    public Integer getTotalLength() {
        return totalLength;
    }
}
