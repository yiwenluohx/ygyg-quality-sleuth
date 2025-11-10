package cn.ygyg.quality.sleuth.interfaces.model.vo;

import cn.ygyg.quality.sleuth.core.domain.model.bo.ScreenSearchBo;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;

import java.io.Serializable;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/6/11 4:12 PM
 * @menu
 */
public class ScreenSearchVo implements Serializable {

    /**
     * 企业
     */
    private List<EnterpriseInfo> enterpriseInfos = Lists.newArrayList();


    static public class EnterpriseInfo {
        /**
         * 企业
         */
        private Long enterpriseId;

        /**
         * 企业名称
         */
        private String enterpriseName;

        public Long getEnterpriseId() {
            return enterpriseId;
        }

        public void setEnterpriseId(Long enterpriseId) {
            this.enterpriseId = enterpriseId;
        }

        public String getEnterpriseName() {
            return enterpriseName;
        }

        public void setEnterpriseName(String enterpriseName) {
            this.enterpriseName = enterpriseName;
        }
    }

    /**
     * 生产日期
     */
    private Map<String, List<String>> productionDict;


    /**
     * 数据信息
     */
    private Map<String, List<ScreenSearchBo>> infoDict;

    public List<EnterpriseInfo> getEnterpriseInfos() {
        return enterpriseInfos;
    }

    public void setEnterpriseInfos(List<EnterpriseInfo> enterpriseInfos) {
        this.enterpriseInfos = enterpriseInfos;
    }

    public Map<String, List<String>> getProductionDict() {
        return productionDict;
    }

    public void setProductionDict(Map<String, List<String>> productionDict) {
        this.productionDict = productionDict;
    }

    public Map<String, List<ScreenSearchBo>> getInfoDict() {
        return infoDict;
    }

    public void setInfoDict(Map<String, List<ScreenSearchBo>> infoDict) {
        this.infoDict = infoDict;
    }

    static class EnterpriseDict {
        private Long enterpriseId;

        private String enterpriseName;

        public Long getEnterpriseId() {
            return enterpriseId;
        }

        public void setEnterpriseId(Long enterpriseId) {
            this.enterpriseId = enterpriseId;
        }

        public String getEnterpriseName() {
            return enterpriseName;
        }

        public void setEnterpriseName(String enterpriseName) {
            this.enterpriseName = enterpriseName;
        }
    }


    public static ScreenSearchVo build(List<ScreenSearchBo> screenSearchBos) {
        ScreenSearchVo result = new ScreenSearchVo();

        Map<Long, String> enterpriseDict = screenSearchBos.stream().collect(Collectors.toMap(it -> it.getEnterpriseId(), it -> it.getEnterpriseName(), (o1, o2) -> o1));
        enterpriseDict.forEach((k, v) -> {
            EnterpriseInfo enterpriseInfo = new EnterpriseInfo();
            enterpriseInfo.setEnterpriseId(k);
            enterpriseInfo.setEnterpriseName(v);
            result.getEnterpriseInfos().add(enterpriseInfo);
        });

        Map<String, List<String>> productionDict = screenSearchBos.stream().collect(Collectors.groupingBy(it -> it.getEnterpriseId() + "", Collectors.mapping(it -> it.getProductionDate(), Collectors.toList())));

        for (String eid: productionDict.keySet()){
            productionDict.put(eid,productionDict.get(eid).stream().distinct().sorted(Comparator.reverseOrder()).collect(Collectors.toList()));
        }

        result.setProductionDict(productionDict);

        Map<String, List<ScreenSearchBo>> infoDict = screenSearchBos.stream().collect(Collectors.groupingBy(it -> it.getEnterpriseId() + "|" + it.getProductionDate()));
        result.setInfoDict(infoDict);

        return result;
    }


}
