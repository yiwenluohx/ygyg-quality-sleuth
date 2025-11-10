package cn.ygyg.quality.sleuth.common.enums;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/23 14:02
 * @menu 企业身份
 */
public enum EnterpriseIdentityEnum {

    PRODUCER(101, "生产商"),
    IMPORT_BRAND_AGENT(102, "进口品牌代理商"),
    TRAFFICKER(103, "贸易商"),
    INTEGRATOR(104, "集成商"),
    SERVICER(105, "服务商"),
    AGENT(107, "代理商");

    private Integer code;

    private String desc;

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    EnterpriseIdentityEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }


    public static String getDescByCode(String code) {
        for (EnterpriseIdentityEnum enterpriseIdentityTypeEnum : EnterpriseIdentityEnum.values()) {
            if (code.equals(String.valueOf(enterpriseIdentityTypeEnum.getCode()))) {
                return enterpriseIdentityTypeEnum.getDesc();
            }
        }
        return null;
    }

}
