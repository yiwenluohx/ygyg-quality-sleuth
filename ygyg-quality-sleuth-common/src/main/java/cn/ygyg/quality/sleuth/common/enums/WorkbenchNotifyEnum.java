package cn.ygyg.quality.sleuth.common.enums;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * 工作台通知枚举对象
 *
 * @author G.X
 * @version 1.0.0
 * @date: 2022/6/22 15:11
 * @menu 工作台通知枚举对象
 */
public enum WorkbenchNotifyEnum implements Serializable {
    STANDARD_USER_ROLE_CHANGE("380002", "产品质量标准", "您有一个产品质量标准需要参与处理，请您及时参与，去处理",
            "/qasleuth/standard/detail?eid=#{eid}&icate=64&bid=#{dataId}&dataId=#{dataId}&sourceType=1",
            "", "1"),
    PLAN_USER_ROLE_CHANGE("380004", "质控方案", "您有一个质控方案需要参与处理，请您及时参与，去处理",
            "/qasleuth/scheme/detail?standardId=#{standardId}&bid=#{dataId}&planId=#{planId}&eid=#{eid}&icate=64&sourceType=1",
            "", "2"),
    SLEUTH_PROJECT_AUTHORIZATION("380016","合作备忘录","平台向您发起了一份“质控中心合作备忘录”，请及时签署",
            "/smartcontract/contractcenter/list?eid=#{eid}&icate=1","","3")
    ;

    /**
     * 功能编码
     */
    private String functionCode;
    /**
     * 通知名称（必填，暂定最大50字符）
     */
    private String notifyName;
    /**
     * 通知内容（暂定最大200字符）
     */
    private String notifyContent;
    /**
     * PC待办URL（不包含域名的相对地址，暂定最大300字符）
     */
    private String pcTodoUrl;
    /**
     * APP待办URL（不包含域名的相对地址，暂定最大300字符）
     */
    private String appTodoUrl;
    /**
     * 业务数据标签，用来区分不同通知，不同的模板该值不要重复，最大36字符
     */
    private String bizDataIdTag;

    /**
     * 工作台通知枚举
     *
     * @param functionCode  功能编码
     * @param notifyName    通知名称（必填，暂定最大50字符）
     * @param notifyContent 通知内容（暂定最大200字符）
     * @param pcTodoUrl     PC待办URL（不包含域名的相对地址，暂定最大300字符）
     * @param appTodoUrl    APP待办URL
     * @param bizDataIdTag  业务数据标签，用来区分不同通知
     */
    WorkbenchNotifyEnum(String functionCode, String notifyName, String notifyContent, String pcTodoUrl, String appTodoUrl, String bizDataIdTag) {
        this.functionCode = functionCode;
        this.notifyName = notifyName;
        this.notifyContent = notifyContent;
        this.pcTodoUrl = pcTodoUrl;
        this.appTodoUrl = appTodoUrl;
        this.bizDataIdTag = bizDataIdTag;
    }

    /**
     * Gets the value of functionCode. *
     *
     * @return the value of functionCode
     */
    public String getFunctionCode() {
        return functionCode;
    }

    /**
     * Gets the value of notifyName. *
     *
     * @return the value of notifyName
     */
    public String getNotifyName() {
        return notifyName;
    }

    /**
     * Gets the value of notifyContent. *
     *
     * @return the value of notifyContent
     */
    public String getNotifyContent() {
        return notifyContent;
    }

    /**
     * Gets the value of pcTodoUrl. *
     *
     * @return the value of pcTodoUrl
     */
    public String getPcTodoUrl() {
        return pcTodoUrl;
    }

    /**
     * Gets the value of appTodoUrl. *
     *
     * @return the value of appTodoUrl
     */
    public String getAppTodoUrl() {
        return appTodoUrl;
    }

    /**
     * Gets the value of bizDataIdTag. *
     *
     * @return the value of bizDataIdTag
     */
    public String getBizDataIdTag() {
        return bizDataIdTag;
    }

    private static Map<String, WorkbenchNotifyEnum> notifyEnumMap = new HashMap<>();

    static {
        for (WorkbenchNotifyEnum notifyEnum : WorkbenchNotifyEnum.values()) {
            notifyEnumMap.put(notifyEnum.getFunctionCode(), notifyEnum);
        }
    }

    public static WorkbenchNotifyEnum getNotifyEnum(String functionCode) {
        return notifyEnumMap.get(functionCode);
    }

}
