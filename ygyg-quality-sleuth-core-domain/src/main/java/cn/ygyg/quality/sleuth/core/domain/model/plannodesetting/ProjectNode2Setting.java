package cn.ygyg.quality.sleuth.core.domain.model.plannodesetting;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/3/13 下午4:24
 * @menu
 */
public class ProjectNode2Setting extends PlanNode2Setting{

    //是否选择
    private int selected;

    public int getSelected() {
        return selected;
    }

    public void setSelected(int selected) {
        this.selected = selected;
    }
}
