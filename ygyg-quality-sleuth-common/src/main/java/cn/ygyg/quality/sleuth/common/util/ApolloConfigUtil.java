package cn.ygyg.quality.sleuth.common.util;

import cn.ygyg.quality.sleuth.common.enums.ClassTypeEnum;
import com.google.common.collect.Lists;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * ClassName: ApolloConfigUtil
 * Description: apollo 热配信息
 * Author: songdi
 * Date: 2022/1/8 下午4:05
 * History:
 * <author>          <time>          <version>          <desc>
 * songdi            2022/1/8          1.0
 */

/*******  Component value才有效果 ***/
@Component
public class ApolloConfigUtil {

    @Value("${replace.enncode.host:}")
    public  String replaceHost;

    @Value("#{'${warning.phones:}'.split(',')}")
    public List<String> warningPhones;

    @Value("${ygyg.pc.address}")
    private String pcHostAddress;

    @Value("${contract.sign.info}")
    private String contractInfo;

    @Value("${exclude.eid:}")
    public String eid;

    @Value("#{'${gb.category.code:}'.split(',')}")
    private List<String> gbCategoryCode;
    @Value("#{'${jb.category.code:}'.split(',')}")
    private List<String> jbCategoryCode;
    @Value("#{'${pe.category.code:}'.split(',')}")
    private List<String> peCategoryCode;

    @Value("#{'${wbItemNameGroup:}'.split(',')}")
    //误报
    private List<String> wbItemNameGroup;

    @Value("#{'${lbItemNameGroup:}'.split(',')}")
    //漏报
    private List<String> lbItemNameGroup;

    @Value("#{'${dxItemNameGroup:}'.split(',')}")
    //掉线
    private List<String> dxItemNameGroup;

    @Value("#{'${ylItemNameGroup:}'.split(',')}")
    //原料
    private List<String> ylItemNameGroup;

    @Value("#{'${jyyItemNameGroup:}'.split(',')}")
    //静夜压
    private List<String> jyyItemNameGroup;

    @Value("#{'${zxcItemNameGroup:}'.split(',')}")
    //中心仓库
    private List<String> zxcItemNameGroup;

    @Value("#{'${jjyStaticItemNames:}'.split(',')}")
    //静夜压统计项集合
    private List<String> jjyStaticItemNames;

    @Value("#{'${ylStaticItemNames:}'.split(',')}")
    //原料统计项集合
    private List<String> ylStaticItemNames;

    public List<String> categoryCodesByClassType(Integer classType){
        List<String> codes = Lists.newArrayList();
        if(classType == ClassTypeEnum.pe.getType()){
            codes.addAll(peCategoryCode);
        }else{
            codes.addAll(gbCategoryCode);
            codes.addAll(jbCategoryCode);
        }
        return codes;
    }


    public List<String> getMonitorCategoryCodes(){
        List<String> codes = Lists.newArrayList();
        codes.addAll(gbCategoryCode);
        codes.addAll(jbCategoryCode);
        codes.addAll(peCategoryCode);
        return codes;
    }



    public String getContractInfo() {
        return contractInfo;
    }

    public String getPcHostAddress() {
        return pcHostAddress;
    }

    public String getReplaceHost() {
        return replaceHost;
    }

    public List<String> getWarningPhones() {
        return Lists.newArrayList(warningPhones);
    }

    public String getExcludeEid() {
        return eid;
    }

    public List<String> getGbCategoryCode() {
        return Lists.newArrayList(gbCategoryCode);
    }

    public List<String> getJbCategoryCode() {
        return Lists.newArrayList(jbCategoryCode);
    }

    public List<String> getPeCategoryCode() {
        return Lists.newArrayList(peCategoryCode);
    }

    public List<String> getWbItemNameGroup() {
        return Lists.newArrayList(wbItemNameGroup);
    }

    public List<String> getLbItemNameGroup() {
        return Lists.newArrayList(lbItemNameGroup);
    }

    public List<String> getDxItemNameGroup() {
        return Lists.newArrayList(dxItemNameGroup);
    }

    public List<String> getYlItemNameGroup() {
        return Lists.newArrayList(ylItemNameGroup);
    }

    public List<String> getJyyItemNameGroup() {
        return Lists.newArrayList(jyyItemNameGroup);
    }

    public List<String> getZxcItemNameGroup() {
        return Lists.newArrayList(zxcItemNameGroup);
    }

    public List<String> getJjyStaticItemNames() {
        return Lists.newArrayList(jjyStaticItemNames);
    }

    public List<String> getYlStaticItemNames() {
        return  Lists.newArrayList(ylStaticItemNames);
    }

}
