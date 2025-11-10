package cn.ygyg.quality.sleuth.common.util;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.common.ApplicationContext;
import cn.ygyg.quality.sleuth.common.enums.ClassTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.ItemGroupEnum;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/9/16 下午3:45
 * @menu
 */
public class StringUtil {
    protected static final Logger logger = LoggerFactory.getLogger(StringUtil.class);

    static ApolloConfigUtil apolloConfigUtil = ApplicationContext.getBean(ApolloConfigUtil.class);


    //追溯码截取
    public static String replaceEnnCode(String ennCode) {
        if (StringUtils.isNotBlank(ennCode)) {
            return ennCode.replaceAll(apolloConfigUtil.getReplaceHost(), "");
        }
        return ennCode;
    }


    public static List<String> getWarningPhones() {
        ApolloConfigUtil apolloConfigUtil = ApplicationContext.getBean(ApolloConfigUtil.class);
        return apolloConfigUtil.getWarningPhones();
    }


    public static Long[] stringArray2LongArray(String[] stringArray) {
        if (stringArray == null || stringArray.length <= 0) {
            return new Long[0];
        }
        List<Long> list = new ArrayList<>();
        for (String str : stringArray) {
            try {
                list.add(Long.parseLong(str));
            } catch (NumberFormatException e) {
                logger.error("", e);
            }
        }
        Long[] longArray = list.toArray(new Long[list.size()]);
        return longArray;
    }


    public static List<String> getCategoryCodesByClassType(ClassTypeEnum classTypeEnum) {
        if (classTypeEnum == ClassTypeEnum.gb) {
            return apolloConfigUtil.getGbCategoryCode();
        } else if (classTypeEnum == ClassTypeEnum.jb) {
            return apolloConfigUtil.getJbCategoryCode();
        } else if (classTypeEnum == ClassTypeEnum.pe) {
            return apolloConfigUtil.getPeCategoryCode();
        }
        return null;
    }

    public static ClassTypeEnum getClassTypeEnumCodeByCategoryUniqueCode(String categoryUniqueCode) {
        if (apolloConfigUtil.getGbCategoryCode().contains(categoryUniqueCode)) {
            return ClassTypeEnum.gb;
        } else if (apolloConfigUtil.getJbCategoryCode().contains(categoryUniqueCode)) {
            return ClassTypeEnum.jb;
        } else if (apolloConfigUtil.getPeCategoryCode().contains(categoryUniqueCode)) {
            return ClassTypeEnum.pe;
        }
        logger.error("类目={}没有对应的品类", categoryUniqueCode);
        return ClassTypeEnum.none;
      /*  throw new ServiceException("类目={" + categoryUniqueCode + "}没有对应的品类");*/
    }

    public static List<String> getItemNameByGroup(ClassTypeEnum classTypeEnum,ItemGroupEnum itemGroupEnum) {

        if(classTypeEnum == ClassTypeEnum.pe){
            if(itemGroupEnum == itemGroupEnum.yl){
                return apolloConfigUtil.getYlItemNameGroup();
            }else if(itemGroupEnum == itemGroupEnum.jyy){
                return apolloConfigUtil.getJyyItemNameGroup();
            }else if(itemGroupEnum == itemGroupEnum.zxc){
                return apolloConfigUtil.getZxcItemNameGroup();
            }
        }else {
            if (itemGroupEnum == ItemGroupEnum.dx) {
                return apolloConfigUtil.getDxItemNameGroup();
            } else if (itemGroupEnum == ItemGroupEnum.lb) {
                return apolloConfigUtil.getLbItemNameGroup();
            } else if (itemGroupEnum == ItemGroupEnum.wb) {
                return apolloConfigUtil.getWbItemNameGroup();
            }
        }
        throw new ServiceException("其他不能查询具体项名称");
    }

    public static ItemGroupEnum getItemGroupByName(String itemName) {
        ApolloConfigUtil apolloConfigUtil = ApplicationContext.getBean(ApolloConfigUtil.class);
        if (apolloConfigUtil.getDxItemNameGroup().contains(itemName)) {
            return ItemGroupEnum.dx;
        } else if (apolloConfigUtil.getWbItemNameGroup().contains(itemName)) {
            return ItemGroupEnum.wb;
        } else if (apolloConfigUtil.getLbItemNameGroup().contains(itemName)) {
            return ItemGroupEnum.lb;
        } else {
            return ItemGroupEnum.other;
        }
    }


}
