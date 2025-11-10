package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;
import java.util.Objects;
/**
 * 项名称展示名称枚举
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/6/13 15:17
 */
public enum ItemNameAliasEnum {
//    成品赋码("成品赋码",0,),
//    单品完成赋码("单品完成赋码",0,),
    探测器老化工序("老化工序",0,0),
    探测器报警动作值("报警动作值检测",0,0),
    联动功能监测("联动控制检测",0,0),
    通讯功能状态检测("通讯功能检测",0,0),
    抗乙酸干扰抽检("抗乙酸实验",0,1),
    抗乙酸干扰实验("抗乙酸实验",0,1),
    抗乙醇干扰抽检("抗乙醇实验",0,1),
    抗乙醇干扰实验("抗乙醇实验",0,1),
    抗中毒性能抽检("抗中毒实验",0,1),
    抗中毒性能实验("抗中毒实验",0,1),
    传感器故障率("传感器故障率",0,0),
    供电异常率("供电异常率",0,0),
    误报率("误报率",0,0),
    漏报率("漏报率",0,0),
    掉线率("掉线率",0,0),





    成品赋码("成品赋码",2,0),
    平均外径检测("平均外径检测",2,0),
    不圆度检测("不圆度检测",2,0),
    壁厚检测("壁厚检测",2,0),
    米重检测("米重检测",2,0),
    静液压强度检测("静液压强度检测",2,1),
    断裂伸长率检测("断裂伸长率检测",2,1),
    氧化诱导时间检测("氧化诱导时间检测",2,1),
    溶体质量流动速率检测("溶体质量流动速率检测",2,1)

    ;

    private String aliasName;

    private int classType;

    private int scopeType;

    public int getClassType() {
        return classType;
    }

    public int getScopeType() {
        return scopeType;
    }

    public String getAliasName() {
        return aliasName;
    }

    ItemNameAliasEnum(String aliasName,int classType,int scopeType){
        this.aliasName = aliasName;
        this.classType = classType;
        this.scopeType = scopeType;
    }

    public static String covertAliasName(String itemName){
        ItemNameAliasEnum itemNameAliasEnum = Arrays.stream(values()).filter(item-> Objects.equals(item.name(),itemName))
                .findAny().orElse(null);
        return Objects.isNull(itemNameAliasEnum) ? itemName : itemNameAliasEnum.getAliasName();
    }


    public static ItemNameAliasEnum getScopeType(String aliasName,int classType){
        return Arrays.stream(values()).filter(item->Objects.equals(aliasName,item.getAliasName()))
                .filter(item->item.getClassType()==classType).findFirst().orElse(null);
    }

}
