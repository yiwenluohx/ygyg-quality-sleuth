package cn.ygyg.quality.sleuth.common.enums.config;

/**文件状态
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
public enum FileStateEnum {
    INVALID(0, "无效"),
    VALID(1, "有效"),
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
     * @param type
     * @param desc
     */
    FileStateEnum(int type, String desc) {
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
    public static FileStateEnum getByType(Integer type) {
        for (FileStateEnum typeEnum : values()) {
            if (typeEnum.getType() == type) {
                return typeEnum;
            }
        }
        return null;
    }
}
