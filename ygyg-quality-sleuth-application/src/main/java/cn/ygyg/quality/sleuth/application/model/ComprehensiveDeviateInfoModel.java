package cn.ygyg.quality.sleuth.application.model;

import com.google.common.collect.Lists;

import java.io.Serializable;
import java.util.List;

/**
 * ClassName: ComprehensiveDeviateInfo
 * Description:
 * Author: songdi
 * Date: 2023/7/26 下午2:05
 * History:
 * <author>          <time>          <version>          <desc>
 * 作者姓名           修改时间           版本号              描述
 */
public class ComprehensiveDeviateInfoModel implements Serializable {

    private List<String> valueInfo = Lists.newArrayList();

    private List<String> avgInfo = Lists.newArrayList();

    public List<String> getValueInfo() {
        return valueInfo;
    }

    public void setValueInfo(List<String> valueInfo) {
        this.valueInfo = valueInfo;
    }

    public List<String> getAvgInfo() {
        return avgInfo;
    }

    public void setAvgInfo(List<String> avgInfo) {
        this.avgInfo = avgInfo;
    }
}
