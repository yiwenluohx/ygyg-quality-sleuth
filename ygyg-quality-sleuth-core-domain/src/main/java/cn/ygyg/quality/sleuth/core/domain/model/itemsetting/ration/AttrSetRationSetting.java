package cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.model.CategoryAttr;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.Setting;
import com.google.common.collect.Lists;
import io.swagger.models.auth.In;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/7/21 下午2:00
 * @menu
 */
public class AttrSetRationSetting extends RationSetting implements Setting {

    private final static Logger logger = LoggerFactory.getLogger(AttrSetRationSetting.class);

    /**
     * 类目属性
     */
    private List<String> attrItem;

    /**
     * 属性组合与配置
     */
    private List<AttrRationSetting> rationRuleSetting;


    public List<String> getAttrItem() {
        return attrItem;
    }

    public void setAttrItem(List<String> attrItem) {
        this.attrItem = attrItem;
    }

    public List<AttrRationSetting> getRationRuleSetting() {
        return rationRuleSetting;
    }

    public void setRationRuleSetting(List<AttrRationSetting> rationRuleSetting) {
        this.rationRuleSetting = rationRuleSetting;
    }

    public String express(Integer checkNumRule) {
        ArrayList<AttrRuleQlExpress> ruleQlExpressArrayList = Lists.newArrayList();
        for (AttrRationSetting attrRationSetting : this.rationRuleSetting) {
            AttrRuleQlExpress attrRuleQlExpress = new AttrRuleQlExpress();
            attrRuleQlExpress.setAttrSetUUID(attrRationSetting.getAttrSetUUID());
            attrRuleQlExpress.setQlExpress(attrRationSetting.getSetting().qlExpress(checkNumRule));
            ruleQlExpressArrayList.add(attrRuleQlExpress);
        }
        return JsonUtil.toJsonFilterNull(ruleQlExpressArrayList);

    }


    public void filterAttr(List<CategoryAttr> categoryAttrs) {
        List<String> goodsAttrUUIds = categoryAttrs.stream().map(it -> it.getAttrItem() + "_" + it.getAttrItemValue()).collect(Collectors.toList());
        AttrRationSetting goodsAttrUUIdSetting = null;

        for (AttrRationSetting attrRationSetting : this.rationRuleSetting) {
            //配置
            String attrSetUUID = attrRationSetting.getAttrSetUUID();
            String[] split = StringUtils.split(attrSetUUID, "@");
            //商品属性 配置里面都有才算匹配上
            if (Stream.of(split).anyMatch(it -> !goodsAttrUUIds.contains(it))) {
                continue;
            }
            goodsAttrUUIdSetting = attrRationSetting;
        }
        if (goodsAttrUUIdSetting == null) {
            //todo
            //goodsAttrUUIdSetting = rationRuleSetting.get(0);
            logger.error("商品属性值={},数据库属性值={}", goodsAttrUUIds, JsonUtil.toJson(rationRuleSetting));
            throw new ServiceException("没有找到匹配规则");
        }

        this.rationRuleSetting = Lists.newArrayList(goodsAttrUUIdSetting);

    }


    public void check() {
        if (StringUtils.isBlank(getDataUnit()) || StringUtils.isBlank(getDataUnitName())) {
            throw new ServiceException("属性值配置单位必填");
        }
        if (CollectionUtils.isEmpty(attrItem)) {
            throw new ServiceException("类目属性必填");
        }
        if (CollectionUtils.isEmpty(rationRuleSetting)) {
            throw new ServiceException("属性值组合配置必填");
        }
        Boolean flag = rationRuleSetting.stream().collect(Collectors.groupingBy(x -> x.getAttrSetUUID(), Collectors.counting()))
                .entrySet().stream().anyMatch(entry -> entry.getValue() > 1L);
        if (flag) {
            throw new ServiceException("属性值组合不能重复");
        }
        rationRuleSetting.forEach(x -> x.check());
    }

}
