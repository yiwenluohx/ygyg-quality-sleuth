package cn.ygyg.quality.sleuth.application.model;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.common.enums.SampleNumTypeRuleEnum;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.LadderNum;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 质控规则配置参数
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/5 10:05
 */
public class ProjectItemConfigModel implements Serializable {

    /**
     * 规则类型 SampleNumTypeRuleEnum.class
     * GDS(0,"固定数"),
     * BL(1,"比例"),
     * JT(2,"阶梯"),
     */
    private int ruleType;

    /**
     * 单个
     */
    private BigDecimal value;

    /**
     * 固定数
     */
    private String constantValue;

    /**
     * 阶梯
     */
    private List<LadderConfigInfo> ladderNums;

    /**
     * 质控项s
     */
    List<ItemNodeInfo> itemNodes;

    public String getConstantValue() {
        return constantValue;
    }

    public void setConstantValue(String constantValue) {
        this.constantValue = constantValue;
    }

    public int getRuleType() {
        return ruleType;
    }

    public void setRuleType(int ruleType) {
        this.ruleType = ruleType;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    public List<LadderConfigInfo> getLadderNums() {
        return ladderNums;
    }

    public void setLadderNums(List<LadderConfigInfo> ladderNums) {
        this.ladderNums = ladderNums;
    }

    public List<ItemNodeInfo> getItemNodes() {
        return itemNodes;
    }

    public void setItemNodes(List<ItemNodeInfo> itemNodes) {
        this.itemNodes = itemNodes;
    }


    private void resetParam(){
        if(ruleType==SampleNumTypeRuleEnum.GDS.getType()){
            ladderNums = null;
            value = null;
        }
        if(ruleType == SampleNumTypeRuleEnum.BL.getType()){
            value = value.setScale(2,BigDecimal.ROUND_DOWN);
            ladderNums = null;
            constantValue = null;
        }
        if(ruleType == SampleNumTypeRuleEnum.JT.getType()){
            value = null;
            constantValue = null;
        }
    }


    public void check(){
        if(!SampleNumTypeRuleEnum.typeValid(ruleType)){
            throw new ServiceException("规则类型错误");
        }
        if(CollectionUtils.isEmpty(itemNodes)){
            throw new ServiceException("规则使用的质控项必填");
        }else{
            boolean flag = itemNodes.stream().anyMatch(x-> StringUtils.isEmpty(x.getNodeName())||x.getNodeId()==null);
            if(flag){
                throw new ServiceException("质控项id或名称为空");
            }
        }

        if(ruleType == SampleNumTypeRuleEnum.GDS.getType()){
            String match = "^\\+?[1-9][0-9]*$";
            if(StringUtils.isEmpty(constantValue)){
                throw new ServiceException("固定数值不能为空");
            }
            if (!constantValue.matches(match)){
                throw new ServiceException("固定数值只支持非0正整数");
            }
        }
        if(ruleType==SampleNumTypeRuleEnum.BL.getType()){
            //String match = "([1-9]\\d*\\.?\\d*)|(0\\.\\d*[0-9])";
            boolean flag = value==null || value.compareTo(BigDecimal.ZERO)<=0||value.compareTo(BigDecimal.valueOf(100))>0;
            if(flag){
                throw new ServiceException("抽检比例设置错误");
            }
        }
        if(ruleType==SampleNumTypeRuleEnum.JT.getType()){
            if(CollectionUtils.isEmpty(ladderNums)){
                throw new ServiceException("抽检阶梯配置不能为空");
            }
            if(ladderNums.stream().anyMatch(x->!x.check())){
                throw new ServiceException("阶梯规则设置错误");
            }

            //校验阶梯规则
            ladderNums.forEach(item->checkLadderConfig(item,ladderNums));
        }
        //
        resetParam();
    }


    private void checkLadderConfig(LadderConfigInfo configInfo,List<LadderConfigInfo> infoList){
        int index = infoList.indexOf(configInfo);
        if(index<infoList.size()-1){
            LadderConfigInfo nextInfo = infoList.get(index+1);
            if(configInfo.getRight().compareTo(nextInfo.getLeft())!=0){
                throw new ServiceException("阶梯规则设置错误");
            }
        }
    }



    public static class ItemNodeInfo implements Serializable{
        /**
         * 质控项id
         */
        private Long nodeId;
        /**
         * 质控项名称
         */
        private String nodeName;

        public Long getNodeId() {
            return nodeId;
        }

        public void setNodeId(Long nodeId) {
            this.nodeId = nodeId;
        }

        public String getNodeName() {
            return nodeName;
        }

        public void setNodeName(String nodeName) {
            this.nodeName = nodeName;
        }
    }


    public static class LadderConfigInfo implements Serializable{

        private BigDecimal left;

        private BigDecimal right;

        private BigDecimal num;

        public BigDecimal getLeft() {
            return left;
        }

        public void setLeft(BigDecimal left) {
            this.left = left;
        }

        public BigDecimal getRight() {
            return right;
        }

        public void setRight(BigDecimal right) {
            this.right = right;
        }

        public BigDecimal getNum() {
            return num;
        }

        public void setNum(BigDecimal num) {
            this.num = num;
        }


        public boolean check(){
            String match = "^\\+?[1-9][0-9]*$";
            if(!(left!=null&&right!=null&&num!=null)){
                return false;
            }
            if(num.compareTo(BigDecimal.ZERO)<=0){
                return false;
            }
            if(left.compareTo(right)>=0){
                return false;
            }
            if(!num.toString().matches(match)){
                return false;
            }
            if(!right.toString().matches(match)){
                return false;
            }
            if(num.compareTo(right)>=0){
                return false;
            }
            return true;
        }
    }
}
