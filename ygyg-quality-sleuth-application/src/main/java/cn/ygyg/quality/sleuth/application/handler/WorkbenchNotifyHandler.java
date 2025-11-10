package cn.ygyg.quality.sleuth.application.handler;

import cn.ygyg.quality.sleuth.application.model.cmd.WorkbenchNotifyCmd;
import cn.ygyg.quality.sleuth.common.ApplicationContext;
import cn.ygyg.quality.sleuth.common.enums.WorkbenchNotifyEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Maps;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import top.rdfa.framework.mq.RdfaMqClient;
import top.rdfa.framework.mq.message.RdfaMqResult;
import org.springframework.stereotype.Component;
import top.rdfa.framework.utils.collection.Lists;

import javax.validation.ConstraintViolation;
import javax.validation.Validator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 发送工作台通知处理类
 * wiki文档地址：http://wiki.ygego.prod/pages/viewpage.action?pageId=22961178
 *
 * @author G.X
 * @version 1.0.0
 * @date: 2022/8/2 11:16
 * @menu 发送工作台通知处理类
 */
@Component
public class WorkbenchNotifyHandler {

    private final static Logger logger = LoggerFactory.getLogger(WorkbenchNotifyHandler.class);

    @Value("${rocketmq.workbench.notify.topic}")
    private String topic;
    @Value("${rocketmq.workbench.notify.tag}")
    private String tag;

    // 主控台通知内容模板变量正则
    private static final Pattern PARAM_PATTERN = Pattern.compile("#\\{(.*?)\\}");
    // 工作台通知枚举
    private WorkbenchNotifyEnum workbenchNotifyEnum;
    // 工作台通知请求参数
    private WorkbenchNotifyCmd notifyCmd;
    // 模板参数
    private Map<String, String> paramsMap = Maps.newHashMap();
    // 通知用户id集合
    private List<Long> userIds = Lists.newArrayList();
    // 单据ID
    private Long bizDataId;
    // 单据上的角色类型: 2：单据主理人，3：单据协同主理人，4：工作组成员，5：决策组成员，6：最终决策人
    private Integer roleTypeId;
    private String notifyContent;

    /**
     * 选择使用的工作台通知模板
     *
     * @param workbenchNotifyEnum 工作台通知枚举
     * @return {@link WorkbenchNotifyHandler}
     */
    public WorkbenchNotifyHandler useTemplate(WorkbenchNotifyEnum workbenchNotifyEnum, Long bizDataId) {
        WorkbenchNotifyHandler handler = new WorkbenchNotifyHandler();
        handler.workbenchNotifyEnum = workbenchNotifyEnum;
        handler.notifyCmd = new WorkbenchNotifyCmd();
        handler.bizDataId = bizDataId;
        handler.topic = topic;
        handler.tag = tag;
        return handler;
    }

    /**
     * 添加通知用户id集合
     *
     * @param userIds 用户id
     * @return {@link WorkbenchNotifyHandler}
     */
    public WorkbenchNotifyHandler addNotifyUserIds(List<Long> userIds) {
        this.userIds.addAll(userIds);
        return this;
    }

    /**
     * 添加通知用户id集合
     *
     * @param userIds 用户id
     * @return {@link WorkbenchNotifyHandler}
     */
    public WorkbenchNotifyHandler addNotifyUserIdsAndRoleType(List<Long> userIds, Integer roleTypeId) {
        this.userIds.addAll(userIds);
        this.roleTypeId = roleTypeId;
        return this;
    }

    /**
     * 添加操作用户ID和企业ID
     *
     * @param opUserId 操作用户用户id
     * @param entId    操作企业id
     * @return {@link WorkbenchNotifyHandler}
     */
    public WorkbenchNotifyHandler addOpUserInfo(Long opUserId, Long entId) {
        this.paramsMap.put("default_opUserId", opUserId + "");
        this.paramsMap.put("default_entId", entId + "");
        return this;
    }

    /**
     * 添加模板参数
     *
     * @param paramName  参数名称
     * @param paramValue 参数值
     * @return {@link WorkbenchNotifyHandler}
     */
    public WorkbenchNotifyHandler addParams(String paramName, String paramValue) {
        this.paramsMap.put(paramName, paramValue);
        return this;
    }

    public WorkbenchNotifyHandler addNotifyContent(String notifyContent) {
        this.notifyContent = notifyContent;
        return this;
    }

    /**
     * 添加业务数据ID的标签
     *
     * @param paramValue 参数值
     * @return {@link WorkbenchNotifyHandler}
     */
    public WorkbenchNotifyHandler addBizDataIdTag(String paramValue) {
        this.paramsMap.put("default_bizDataIdTag", paramValue);
        return this;
    }

    /**
     * 发送工作台MQ通知
     */
    public void sendWorkbenchNotifyMq() {
        if (this.bizDataId == null || CollectionUtils.isEmpty(this.userIds)) {
            logger.error("sendWorkbenchNotifyMq_发送工作台MQ通知单据ID或者通知用户ID集合为空，直接返回");
            return;
        }
        // 组装需要的参数
        WorkbenchNotifyCmd notifyCmd = buildNotifyCmd();
        logger.info("sendWorkbenchNotifyMq_发送工作台MQ通知，请求参数：{}", JSON.toJSONString(notifyCmd));
        // 校验请求参数
        Validator validator = ApplicationContext.getBean(Validator.class);
        Set<ConstraintViolation<WorkbenchNotifyCmd>> validateDtos = validator.validate(notifyCmd);
        Iterator<ConstraintViolation<WorkbenchNotifyCmd>> iterator = validateDtos.iterator();
        if (iterator.hasNext()) {
            ConstraintViolation<WorkbenchNotifyCmd> next = iterator.next();
            logger.error("[sendWorkbenchNotifyinfoMq]发送工作台MQ通知，参数异常，请检查参数");
            return;
        }
        // 参数序列化
        String msg = JSON.toJSONString(notifyCmd);
        logger.info("sendWorkbenchNotifyinfoMq_发送工作台MQ通知，待发送数据：{}", msg);
        // 发送mq
        RdfaMqClient rdfaMqClient = ApplicationContext.getBean(RdfaMqClient.class);
        RdfaMqResult result = rdfaMqClient.send(topic, tag, msg);
        logger.info("sendWorkbenchNotifyinfoMq_发送工作台MQ通知，返回结果：{}", JSON.toJSONString(result));
        // 判断是否发送成功
        if (!YesOrNo._0.getCode().toString().equals(result.getCode())) {
            logger.error("sendWorkbenchNotifyinfoMq_发送工作台MQ通知异常，异常原因：{}", result.getMsg());
            return;
        }
        logger.info("sendWorkbenchNotifyinfoMq_发送工作台MQ通知成功");
    }

    /**
     * 构建工作台通知参数对象
     *
     * @return {@link WorkbenchNotifyCmd}
     */
    public WorkbenchNotifyCmd buildNotifyCmd() {
        logger.info("构造工作台请求参数开始...");
        // 操作人用户ID，不传的话从 LocalContext 获取
        Long opUserId = StringUtils.isNotBlank(paramsMap.get("default_opUserId")) ? Long.valueOf(paramsMap.get("default_opUserId")) : LocalContext.getUserId();
        // 操作企业ID，不传的话从 LocalContext 获取
        Long entId = StringUtils.isNotBlank(paramsMap.get("default_entId")) ? Long.valueOf(paramsMap.get("default_entId")) : LocalContext.getEid();
        // bizDataId下的业务区分标签，最大36字符    bizCode、bizDataId、roleTypeId、bizDataIdTag四字段唯一，用来区分一条通知。
        String bizDataIdTag = StringUtils.isNotBlank(paramsMap.get("default_bizDataIdTag")) ? paramsMap.get("default_bizDataIdTag") : workbenchNotifyEnum.getBizDataIdTag();
        // 企业名称
        EnterpriseHandler enterpriseHandler = ApplicationContext.getBean(EnterpriseHandler.class);
        String entName = enterpriseHandler.getEntName(entId);
        // 角色类型ID 可以通过 RoleTypeEnum 获取
        Integer roleTypeId = this.roleTypeId != null ? this.roleTypeId : YesOrNo._0.getCode();
        // 通知内容
        String notifyContent = StringUtils.isNotBlank(this.notifyContent) ? this.notifyContent : parseTemplate(workbenchNotifyEnum.getNotifyContent(), paramsMap);

        // 通知名称
        notifyCmd.setNotifyName(workbenchNotifyEnum.getNotifyName());
        // 通知内容
        notifyCmd.setNotifyContent(notifyContent);
        // PC待办URL
        notifyCmd.setPcTodoUrl(parseTemplate(workbenchNotifyEnum.getPcTodoUrl(), paramsMap));
        // APP待办URL
        notifyCmd.setAppTodoUrl(parseTemplate(workbenchNotifyEnum.getAppTodoUrl(), paramsMap));
        notifyCmd.setEnterpriseName(entName);
        // 业务编码（组件编码或系统功能编码）
        notifyCmd.setBizCode(workbenchNotifyEnum.getFunctionCode());
        // 业务数据ID
        notifyCmd.setBizDataId(bizDataId);
        // 角色类型ID 可以通过 RoleTypeEnum 获取
        // 0：默认角色；1：场景owner；2：单据主理人；3：单据协同主理人；4：单据协同组成员；5：单据决策组成员；
        // 6：单据最终决策人；7：场景集授权确认人；8：企业管理员；9：专家；10：监督人；11：单据创建人；
        notifyCmd.setRoleTypeId(roleTypeId);
        notifyCmd.setBizDataIdTag(bizDataIdTag);
        // 业务类型（1-组件 2-系统功能）（必填）
        notifyCmd.setBizType(1);
        // 操作企业ID
        notifyCmd.setOperationEnterpriseId(entId);
        // 操作人用户ID
        notifyCmd.setOperationUserId(opUserId);
        // 通知用户信息集合
        notifyCmd.setUserIdList(userIds);
        logger.info("构造工作台请求参数结束，请求参数：{}", JsonUtil.toJson(notifyCmd));
        return notifyCmd;
    }

    /**
     * 解析工作台通知内容模板，替换变量
     * 可以处理的：
     * 1、#{categoryName}：参数直接替换
     * 2、<level>质量问题等级#{level}</level>：参数直接替换，当level为空时，level标签包裹的内容 质量问题等级#{level} 整体就不显示
     *
     * @param templateStr 通知内容模板
     * @param paramsMap   参数值map
     * @return {@link String}
     */
    private static String parseTemplate(String templateStr, Map<String, String> paramsMap) {
        if (StringUtils.isBlank(templateStr) || paramsMap.isEmpty()) {
            return templateStr;
        }
        // 为空的Key列表 模板中的 <key></key>
        List<String> emptyKeyList = org.apache.commons.compress.utils.Lists.newArrayList();
        // 所有的条件Key列表 模板中的 <key></key>
        List<String> allConditionKeyList = org.apache.commons.compress.utils.Lists.newArrayList();
        String result = templateStr;
        Matcher matcher = PARAM_PATTERN.matcher(templateStr);
        while (matcher.find()) {
            // 匹配变量 key
            String mapKey = matcher.group(1);
            if (paramsMap.containsKey(mapKey)) {
                // 从参数中获取 key 对应的值
                String value = paramsMap.get(mapKey);
                // 替换模板中的变量
                result = result.replaceAll("#\\{" + mapKey + "}", paramsMap.get(mapKey));
                // 记录 值 为空的 key
                if (StringUtils.isBlank(value)) {
                    emptyKeyList.add(mapKey);
                }
                if (result.contains(mapKey)) {
                    allConditionKeyList.add(mapKey);
                }
            }
        }
        // 为空的key，删除标签包裹的内容
        for (String s : emptyKeyList) {
            Pattern p = Pattern.compile("(<" + s + ">.*?<\\/" + s + ">)");
            Matcher m = p.matcher(result);
            while (m.find()) {
                result = result.replaceAll(m.group(1), "");
            }
        }
        // 去除掉所有的条件， <key></key>
        for (String s : allConditionKeyList) {
            result = result.replaceAll("<" + s + ">", "").replaceAll("</" + s + ">", "");
        }
        return result;
    }

}
