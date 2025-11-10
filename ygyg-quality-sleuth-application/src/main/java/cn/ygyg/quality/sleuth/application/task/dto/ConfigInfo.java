package cn.ygyg.quality.sleuth.application.task.dto;

import cn.ygyg.quality.sleuth.application.model.IotCheckResult;
import cn.ygyg.quality.sleuth.application.model.bo.TraceCodeInfoBo;
import cn.ygyg.quality.sleuth.application.task.dto.msg.DataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.msg.IotCheckDataMsg;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProductionProjectItemRuleBo;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemExtInfo;
import com.google.common.collect.Maps;

import java.util.List;
import java.util.Map;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/11 下午7:15
 * @menu
 */
public class ConfigInfo {

    DataMsg iotCheckDataMsg;

    /**
     * 实例对应的规则质检项数据
     */
    Map<Long, List<ProductionProjectItemRuleBo>> projectGroup;


    /**
     * 所以实测值数据
     */
    Map<String, List<IotCheckResult>> checkCodeValueDic;

    /**
     * 追溯信息
     */
    TraceCodeInfoBo traceCodeInfo = new TraceCodeInfoBo();


    /**
     * 附加信息
     */
    Map<Long, List<ItemExtInfo>> extDic = Maps.newHashMap();

    /**
     * 附加信息实测值数据
     */
    Map<String, List<IotCheckResult>> checkCodeExtValueDic = Maps.newHashMap();


    public Map<Long, List<ProductionProjectItemRuleBo>> getProjectGroup() {
        return projectGroup;
    }

    public void setProjectGroup(Map<Long, List<ProductionProjectItemRuleBo>> projectGroup) {
        this.projectGroup = projectGroup;
    }

    public Map<String, List<IotCheckResult>> getCheckCodeValueDic() {
        return checkCodeValueDic;
    }

    public void setCheckCodeValueDic(Map<String, List<IotCheckResult>> checkCodeValueDic) {
        this.checkCodeValueDic = checkCodeValueDic;
    }

    public TraceCodeInfoBo getTraceCodeInfo() {
        return traceCodeInfo;
    }

    public void setTraceCodeInfo(TraceCodeInfoBo traceCodeInfo) {
        this.traceCodeInfo = traceCodeInfo;
    }


    public DataMsg getIotCheckDataMsg() {
        return iotCheckDataMsg;
    }

    public void setIotCheckDataMsg(DataMsg iotCheckDataMsg) {
        this.iotCheckDataMsg = iotCheckDataMsg;
    }

    public Map<Long, List<ItemExtInfo>> getExtDic() {
        return extDic;
    }

    public void setExtDic(Map<Long, List<ItemExtInfo>> extDic) {
        this.extDic = extDic;
    }

    public Map<String, List<IotCheckResult>> getCheckCodeExtValueDic() {
        return checkCodeExtValueDic;
    }

    public void setCheckCodeExtValueDic(Map<String, List<IotCheckResult>> checkCodeExtValueDic) {
        this.checkCodeExtValueDic = checkCodeExtValueDic;
    }
}
