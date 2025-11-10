package cn.ygyg.quality.sleuth.common.enums;

/**
 * redis枚举
 *
 * @author J·K
 * @version 1.0.0
 * @date: 2022/05/23 12:36
 */
public enum RedisKeyEnum {
    DICT_CACHE("quality-sleuth", "dict:%s:%s", "数据字典缓存,格式：ygyg:quality-sleuth:dict:dictCode:childrenDictCode"),
    DICT_ONE_CACHE("quality-sleuth", "dict:one:%s:%s", "单个数据字典数据缓存,格式：ygyg:quality-sleuth:dict:one:dictCode:childrenDictCode"),
    CHECK_FILE_LINK_CATEGORY("quality-check-sleuth", "file:category:lock:%s", "质检文件关联类目锁"),
    PLAN_SAVE("quality-sleuth", "plan:%s", "方案保存"),
    FLOW_NO("quality-sleuth", "flow_no:from:no:cache:%s", "获取编号生成器的redis存储key"),
    TEMPLATE_DELETE_OPERATOR("quality-sleuth", "template:operator:template_id:%s", "质控模板删除操作"),
    ENTERPRISE_STANDARD_APPLY_SUBMIT("quality-sleuth", "enterprise:standard:apply:submit:%s", "企业标准申请提交lock的key"),
    ENTERPRISE_STANDARD_APPLY_ACCEPT("quality-sleuth", "enterprise:standard:apply:accept:%s", "企业标准申请批量审核lock的key"),
    ENTERPRISE_STANDARD_APPLY_FEEDBACK("quality-sleuth", "enterprise:standard:apply:feedback:%s", "企业标准申请反馈lock的key"),
    SC_TEMPLATE_SAVE_OR_PUSH("quality-sleuth", "sc:template:save-or-push:%s", "质检模板保存或发布lock的key"),
    EQUIPMENT_INSERT("quality-sleuth", "lock:equipment:%s", "设备信息操作的key"),
    PLAN_NODE_MODEL_SETTING("quality-sleuth", "model:setting:%s", "方案模版信息"),
    PLAN_NODE_ITEM_SETTING("quality-sleuth", "item:setting:%s", "方案模版信息"),
    PLAN_WARN_CONFIG("quality-sleuth", "plan:warn:config:%s", "保存警告规则信息"),
    PLAN_EDIT_SAVE_OR_COMMIT("quality-sleuth", "plan:edit:save-or-commit:%s", "方案编辑保存或提交"),
    PLAN_CREATE_SAVE_OR_COMMIT("quality-sleuth", "plan:create:save-or-commit:%s", "方案创建保存或提交"),
    PROJECT_PUBLISH("quality-sleuth", "project:publish:%s", "实例发布"),
    SC_SUPPLIER_SCHEDULE_REL_CREATE("quality-sleuth", "sc:schedule:rel-create:%s", "排产计划维护质控实例lock的key"),
    ENT_AUTH_CONTRACT_SIGN("quality-sleuth","auth:contract:%s","企业合同签署"),
    WARNING_CHECK("quality-sleuth", "warn:%s:%s","告警重复校验"),
    WARNING_CHECK_LOCK("quality-sleuth", "lock:warn:%s:%s","告警重复校验"),
    PROCESSED_TASK_IDS("quality-sleuth","task_ids","已处理完的taskId集合"),

    OVER_OFF_SET_TOPICS("quality-sleuth","over_offset_iot_topics","kafka队列堆积")
    ;


    private String funcPrefix;
    private String key;
    private String desc;

    RedisKeyEnum(String funcPrefix, String key, String desc) {
        this.funcPrefix = funcPrefix;
        this.key = key;
        this.desc = desc;
    }

    public String getFuncPrefixKey() {
        return "ygyg:" + funcPrefix + ":" + key;
    }
}
