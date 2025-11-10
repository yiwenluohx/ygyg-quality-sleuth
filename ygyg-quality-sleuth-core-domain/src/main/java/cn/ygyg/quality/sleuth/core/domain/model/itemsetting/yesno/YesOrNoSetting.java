package cn.ygyg.quality.sleuth.core.domain.model.itemsetting.yesno;



/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/7/25 下午2:10
 * @menu
 */
public class YesOrNoSetting{


    /**
     * 0否 1是 2不为空 3为空
     */
    private Integer judgeValue;

    public Integer getJudgeValue() {
        return judgeValue;
    }

    public void setJudgeValue(Integer judgeValue) {
        this.judgeValue = judgeValue;
    }
}
