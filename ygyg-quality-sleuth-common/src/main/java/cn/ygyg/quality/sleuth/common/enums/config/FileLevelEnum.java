package cn.ygyg.quality.sleuth.common.enums.config;

/**文件级别枚举
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
public enum FileLevelEnum {
    COUNTRY(1, "国家级"),
    ENTERPRISE(2, "企业级"),
    ;

    /**
     * 类型
     */
    private int type;

    /**
     * 描述
     */
    private String desc;

    /**
     * 构造器
     *
     * @param type
     * @param desc
     */
    FileLevelEnum(int type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    /**
     * get
     *
     * @return
     */
    public int getType() {
        return type;
    }

    /**
     * set
     *
     * @return
     */
    public String getDesc() {
        return desc;
    }

    /**
     * 通过code获取enum
     *
     * @param type
     * @return
     */
    public static String getByType(Integer type) {
        for (FileLevelEnum typeEnum : values()) {
            if (typeEnum.getType() == type) {
                return typeEnum.desc;
            }
        }
        return null;
    }
}
