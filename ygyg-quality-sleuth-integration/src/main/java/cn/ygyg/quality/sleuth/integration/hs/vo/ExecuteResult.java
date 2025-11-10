package cn.ygyg.quality.sleuth.integration.hs.vo;

import cn.ygyg.quality.sleuth.common.util.JsonUtil;

import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/9/6 下午3:54
 * @menu
 */
public class ExecuteResult {

    private List<Data> data;

    public List<Data> getData() {
        return data;
    }

    public void setData(List<Data> data) {
        this.data = data;
    }

    private static class Data {

        private List<Result> result;

        private String flow_instance_key;

        private String state;

        private String err_msg;

        private String param;

        private String client_serial_no;

        public List<Result> getResult() {
            return result;
        }

        public void setResult(List<Result> result) {
            this.result = result;
        }

        public String getFlow_instance_key() {
            return flow_instance_key;
        }

        public void setFlow_instance_key(String flow_instance_key) {
            this.flow_instance_key = flow_instance_key;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getErr_msg() {
            return err_msg;
        }

        public void setErr_msg(String err_msg) {
            this.err_msg = err_msg;
        }

        public String getParam() {
            return param;
        }

        public void setParam(String param) {
            this.param = param;
        }

        public String getClient_serial_no() {
            return client_serial_no;
        }

        public void setClient_serial_no(String client_serial_no) {
            this.client_serial_no = client_serial_no;
        }
    }


    private static class Result {

        private String act_decision_check_result;

        public String getAct_decision_check_result() {
            return act_decision_check_result;
        }

        public void setAct_decision_check_result(String act_decision_check_result) {
            this.act_decision_check_result = act_decision_check_result;
        }
    }

    private static class ActDecisionCheckResult {
        private String act_check_result;
        private String ruleDesc;
        private Boolean ruleResult;
        private String rulePer;

        public String getAct_check_result() {
            return act_check_result;
        }

        public void setAct_check_result(String act_check_result) {
            this.act_check_result = act_check_result;
        }

        public String getRuleDesc() {
            return ruleDesc;
        }

        public void setRuleDesc(String ruleDesc) {
            this.ruleDesc = ruleDesc;
        }

        public Boolean getRuleResult() {
            return ruleResult;
        }

        public void setRuleResult(Boolean ruleResult) {
            this.ruleResult = ruleResult;
        }

        public String getRulePer() {
            return rulePer;
        }

        public void setRulePer(String rulePer) {
            this.rulePer = rulePer;
        }
    }


    public boolean getRuleResult() {
        String act_decision_check_result = this.getData().get(0).getResult().get(0).getAct_decision_check_result();
        ActDecisionCheckResult result = JsonUtil.toBean(act_decision_check_result,ActDecisionCheckResult.class);
        return result.getRuleResult();
    }


    public boolean isSuccess() {
        return "COMPLETED".equals(this.getData().get(0).getState());
    }

}
