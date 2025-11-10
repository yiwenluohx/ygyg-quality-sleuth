package cn.ygyg.quality.sleuth.interfaces.model.param;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/17 10:44
 * @menu
 */
public class QualityIndexParam {

    /**
     * 品类 0工业报警器 1家用报警器 2pe管
     */
    private Integer classType;

    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 类目list
     */
    private List<String> categoryUniqueCodeList;

    public Integer getClassType() {
        return classType;
    }

    public void setClassType(Integer classType) {
        this.classType = classType;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public List<String> getCategoryUniqueCodeList() {
        return categoryUniqueCodeList;
    }

    public void setCategoryUniqueCodeList(List<String> categoryUniqueCodeList) {
        this.categoryUniqueCodeList = categoryUniqueCodeList;
    }
}
