package cn.ygyg.quality.sleuth.application.model;

import cn.ygyg.quality.sleuth.application.model.bo.InfluenceRangeBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ExceptionSurveyBo;

import java.io.Serializable;
import java.util.List;

/**
 * 质量异常信息处理扩展信息保存
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/16 10:58
 * @menu 质量异常信息处理扩展信息保存
 */
public class QualityExceptionInfoModel implements Serializable {

    /**
     * 异常概述描述
     */
    private List<ExceptionSurveyBo> exceptionSurveyList;

    /**
     * 影响范围
     */
    private InfluenceRangeBo exceptionInfluence;

    public List<ExceptionSurveyBo> getExceptionSurveyList() {
        return exceptionSurveyList;
    }

    public void setExceptionSurveyList(List<ExceptionSurveyBo> exceptionSurveyList) {
        this.exceptionSurveyList = exceptionSurveyList;
    }

    public InfluenceRangeBo getExceptionInfluence() {
        return exceptionInfluence;
    }

    public void setExceptionInfluence(InfluenceRangeBo exceptionInfluence) {
        this.exceptionInfluence = exceptionInfluence;
    }
}
