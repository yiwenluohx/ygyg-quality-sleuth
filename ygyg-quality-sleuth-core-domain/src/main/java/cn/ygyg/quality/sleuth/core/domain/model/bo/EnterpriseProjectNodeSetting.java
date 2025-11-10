package cn.ygyg.quality.sleuth.core.domain.model.bo;

import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectNodeSetting;
import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_check_project_node_setting - SleuthCheckProjectNodeSetting
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/04 14:13
 */
public class EnterpriseProjectNodeSetting extends SleuthCheckProjectNodeSetting{

    private  Long enterpriseId;

    private String categoryUniqueCode;


    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }
}