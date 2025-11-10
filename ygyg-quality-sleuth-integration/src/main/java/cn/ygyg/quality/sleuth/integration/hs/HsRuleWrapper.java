package cn.ygyg.quality.sleuth.integration.hs;

import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.common.util.RetryUtil;
import cn.ygyg.quality.sleuth.integration.hs.param.ExecuteParam;
import cn.ygyg.quality.sleuth.integration.hs.vo.ExecuteResult;
import com.google.common.collect.Maps;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/9/8 下午2:31
 * @menu
 */
@Component
public class HsRuleWrapper {

    private final static Logger logger = LoggerFactory.getLogger(HsRuleWrapper.class);

    private final String EQUALITY_RULE_CODE = "acteqstandard";

    private final String INSET_RULE_CODE = "actinstandardset";

    private final String SERVER_CODE = "quanlianzhikong";


    @Autowired
    private HsRuleClient ruleClient;

    //相等
    public boolean equality(String value, String standard) {
        ExecuteParam executeParam = new ExecuteParam();
        HashMap param = Maps.newHashMap();
        param.put("act_value", value);
        param.put("standard_value", standard);
        executeParam.setIn_param(JsonUtil.toJson(param));
        executeParam.setScene_code(EQUALITY_RULE_CODE);
        executeParam.setServer_code(SERVER_CODE);
        ExecuteResult executeResult = this.doRule(executeParam);
        if (executeResult.isSuccess()) {
            return executeResult.getRuleResult();
        }
        return false;
    }

    //集合范围内
    public boolean inSet(String value, List<String> standards) {

        ExecuteParam executeParam = new ExecuteParam();
        HashMap param = Maps.newHashMap();
        param.put("act_value", value);
        param.put("standard_set", JsonUtil.toJson(standards));
        executeParam.setIn_param(JsonUtil.toJson(param));
        executeParam.setScene_code(INSET_RULE_CODE);
        executeParam.setServer_code(SERVER_CODE);
        ExecuteResult executeResult = this.doRule(executeParam);
        if (executeResult.isSuccess()) {
            return executeResult.getRuleResult();
        }
        return false;

    }

    private final String BETWEEN_RULE_CODE = "betweenrulecode";

    // ()
    public boolean between(String value, String minStandard, String maxStandard) {
        ExecuteParam executeParam = new ExecuteParam();
        HashMap param = Maps.newHashMap();
        param.put("act_number_value", value);
        param.put("min_standard_value", minStandard);
        param.put("max_standard_value", maxStandard);
        executeParam.setIn_param(JsonUtil.toJson(param));
        executeParam.setScene_code(BETWEEN_RULE_CODE);
        executeParam.setServer_code(SERVER_CODE);
        ExecuteResult executeResult = this.doRule(executeParam);
        if (executeResult.isSuccess()) {
            return executeResult.getRuleResult();
        }
        return false;
    }


    private final String LEFT_BETWEEN_RULE_CODE = "leftBetween";

    //[)
    public boolean leftBetween(String value, String minStandard, String maxStandard) {
        ExecuteParam executeParam = new ExecuteParam();
        HashMap param = Maps.newHashMap();
        param.put("act_number_value", value);
        param.put("min_standard_value", minStandard);
        param.put("max_standard_value", maxStandard);
        executeParam.setIn_param(JsonUtil.toJson(param));
        executeParam.setScene_code(LEFT_BETWEEN_RULE_CODE);
        executeParam.setServer_code(SERVER_CODE);
        ExecuteResult executeResult = this.doRule(executeParam);
        if (executeResult.isSuccess()) {
            return executeResult.getRuleResult();
        }
        return false;
    }


    //(]
    private final String RIGHT_BETWEEN_RULE_CODE = "rightBetween";

    public boolean rightBetween(String value, String minStandard, String maxStandard) {

        ExecuteParam executeParam = new ExecuteParam();
        HashMap param = Maps.newHashMap();
        param.put("act_number_value", value);
        param.put("min_standard_value", minStandard);
        param.put("max_standard_value", maxStandard);
        executeParam.setIn_param(JsonUtil.toJson(param));
        executeParam.setScene_code(RIGHT_BETWEEN_RULE_CODE);
        executeParam.setServer_code(SERVER_CODE);
        ExecuteResult executeResult = this.doRule(executeParam);
        if (executeResult.isSuccess()) {
            return executeResult.getRuleResult();
        }
        return false;

    }

    //[]
    private final String EQUAL_BETWEEN_RULE_CODE = "ctvaluebetween";

    public boolean equalBetween(String value, String minStandard, String maxStandard) {
        ExecuteParam executeParam = new ExecuteParam();
        HashMap param = Maps.newHashMap();
        param.put("act_number_value", value);
        param.put("min_standard_value", minStandard);
        param.put("max_standard_value", maxStandard);
        executeParam.setIn_param(JsonUtil.toJson(param));
        executeParam.setScene_code(EQUAL_BETWEEN_RULE_CODE);
        executeParam.setServer_code(SERVER_CODE);
        ExecuteResult executeResult = this.doRule(executeParam);
        if (executeResult.isSuccess()) {
            return executeResult.getRuleResult();
        }
        return false;
    }

    public ExecuteResult doRule(ExecuteParam executeParam) {
        logger.info("createEvent_doRule_executeParam={}", JsonUtil.toJson(executeParam));
        String executeResult = RetryUtil.rpcRetryer(() -> {
                    try {
                        return ruleClient.doRule(executeParam);
                    } catch (Throwable e) {
                        logger.error("hs_rpc_error", e);
                        throw e;
                    }
                }
        );
        logger.info("createEvent_doRule_executeResult={}", executeResult);
        ExecuteResult result = JsonUtil.toBean(executeResult, ExecuteResult.class);
        logger.info("createEvent_doRule_executeResult_after={}", JsonUtil.toJson(result));
        return result;
    }


}
