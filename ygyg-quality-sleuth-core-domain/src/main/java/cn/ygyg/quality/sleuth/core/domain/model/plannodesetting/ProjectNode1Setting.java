package cn.ygyg.quality.sleuth.core.domain.model.plannodesetting;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午4:00
 * @menu
 */
public class ProjectNode1Setting {

    /**
     * 实施方
     */
    private String achieveParty;

    private List<SampleNumRule> sampleNumRules;

    public List<SampleNumRule> getSampleNumRules() {
        return sampleNumRules;
    }

    public void setSampleNumRules(List<SampleNumRule> sampleNumRules) {
        this.sampleNumRules = sampleNumRules;
    }

    public String getAchieveParty() {
        return achieveParty;
    }

    public void setAchieveParty(String achieveParty) {
        this.achieveParty = achieveParty;
    }

    public ProjectNode1Setting() {
    }

    public ProjectNode1Setting(String achieveParty) {
        this.achieveParty = achieveParty;
    }




}
