package cn.ygyg.quality.sleuth.common.enums;

import com.google.common.collect.Lists;

import java.util.Arrays;
import java.util.List;

/**
 * 品类检测项
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/6/11 16:17
 */
public enum SleuthClassItemEnum {


    PE(ClassTypeEnum.pe.getType(),
            Lists.newArrayList("不圆度检测","壁厚检测","平均外径检测","成品赋码","米重检测",
                    "静液压强度检测","断裂伸长率检测","氧化诱导时间检测","溶体质量流动速率检测"),
            Lists.newArrayList("成品赋码","平均外径检测","不圆度检测","壁厚检测","米重检测",
                    "静液压强度检测","断裂伸长率检测","氧化诱导时间检测","溶体质量流动速率检测")
            ),
    GB(ClassTypeEnum.gb.getType(),
            Lists.newArrayList("成品赋码","单品完成赋码","通讯功能状态检测","探测器报警动作值","探测器老化工序","联动功能监测",
            "抗乙酸干扰抽检","抗乙醇干扰抽检","抗中毒性能抽检","抗中毒性能实验","抗乙酸干扰实验","抗乙醇干扰实验"),
            Lists.newArrayList("老化工序","报警动作值检测","联动控制检测","通讯功能检测","抗乙醇实验","抗乙酸实验",
                    "抗中毒实验","传感器故障率","供电异常率","误报率","漏报率","掉线率")
            )
    ;

    private int classType;

    private List<String> itemNames;


    private List<String> presentNames;


    public List<String> getPresentNames() {
        return presentNames;
    }

    public int getClassType() {
        return classType;
    }

    public List<String> getItemNames() {
        return itemNames;
    }


    SleuthClassItemEnum(Integer classType,List<String> itemNames,List<String> presentNames){
        this.classType = classType;
        this.itemNames = itemNames;
        this.presentNames = presentNames;
    }


    public static SleuthClassItemEnum parseType(int classType){
        return Arrays.stream(values()).filter(item->item.getClassType()==classType).findFirst().orElse(null);
    }


    public static List<String> getNameListByType(int classType){
        SleuthClassItemEnum sleuthClassItemEnum = parseType(classType);
        return sleuthClassItemEnum==null ? Lists.newArrayList() : sleuthClassItemEnum.getItemNames();
    }


    public static List<String> getPresentNamesByType(int classType){
        SleuthClassItemEnum sleuthClassItemEnum = parseType(classType);
        return sleuthClassItemEnum==null ? Lists.newArrayList() : sleuthClassItemEnum.getPresentNames();
    }
}
