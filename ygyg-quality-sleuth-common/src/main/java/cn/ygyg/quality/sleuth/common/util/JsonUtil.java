package cn.ygyg.quality.sleuth.common.util;

import cn.ygyg.framework.core.jackson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.fasterxml.jackson.databind.JsonNode;
import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.Map;


/**
 * json转换类
 *
 * @author S·D
 * @version 1.0.0
 * @date: 2022/05/23 12:38
 */
public class JsonUtil {

    /**
     * 转换json
     *
     * @param value
     * @return
     */
    public static String toJsonFilterNull(Object value) {

        return com.alibaba.fastjson.JSON.toJSONString(value);
    }

    /**
     * 过滤null指 转化对象
     *
     * @param value
     * @return
     */
    public static String toJson(Object value) {
        if (value == null) {
            return "";
        }
        return com.alibaba.fastjson.JSON.toJSONString(value, SerializerFeature.WriteMapNullValue);
    }



    /**
     * 转换实体
     *
     * @param json
     * @param clazz
     * @param <T>
     * @return
     */
    public static <T> T toBean(String json, Class<T> clazz) {
        return JSON.parseObject(json, clazz);
    }


    /**
     * 转换集合
     *
     * @param value
     * @param tClass
     * @param <T>
     * @return
     */
    public static <T> List<T> toList(String value, Class<T> tClass) {
        return JSON.parseArray(value, tClass);
    }

   /* public static JSONArray toJSONArray(String value) {
        return JSON.parseObject(value,JSONArray.class);
    }
*/

    public static JsonNode toJsonNode(String value) {
        try {
            return JSON.objectMapper.readTree(value);
        }catch (Exception e){
            return null;
        }
    }


    public static void main(String[] args) {

     /*   A a = new A();
        a.setName("sd1");

        A b= new A();
        b.setName("sd2");

        ArrayList<Object> objects = Lists.newArrayList();
        objects.add(a);
        objects.add(b);

        JSONArray jsonArray = toJSONArray(toJson(objects));

        System.out.println(jsonArray.stream().count());


       System.out.println(toJsonNode(toJson(a)).get("name").asText());*/
        System.out.println(isJson("[{\"a\":\"b\"}]"));


    }

    public static class  A{
        private  String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }



    /**
     * 功能描述:  [{}] {{}} 这种空不支持 想支持后面补 只支持{}  []
     *
     * @param:
     * @return:
     * @auther:
     * @date: 2021/11/30 上午10:41
     */
    public static boolean isJson(String content) {
        if (StringUtils.isBlank(content)) {
            return false;
        }
        if (!isJsonText(content, false) && !isJsonArrayText(content, false)) {
            return false;
        }
        return true;
    }

    /**
     * 功能描述: 是否是json
     *
     * @param: checkEmpty 是否需要判断为空   开启判断json 空json  不是json
     * @return:
     * @auther: songdi
     * @date: 2022/1/12 下午1:59
     */
    public static boolean isJson(String content, boolean checkEmpty) {
        if (StringUtils.isBlank(content)) {
            return false;
        }
        if (!isJsonText(content, checkEmpty) && !isJsonArrayText(content, checkEmpty)) {
            return false;
        }
        return true;
    }

    /**
     * 功能描述: 对象是否是json   开启判断json 空json  不是json
     *
     * @param:
     * @return:
     * @auther: songdi
     * @date: 2022/1/12 下午2:03
     */
    private static boolean isJsonText(String content, boolean checkEmpty) {
        boolean isJsonObject = true;
        try {
            JsonNode jsonNode = toJsonNode(content);
            isJsonObject = null != jsonNode;
            if (checkEmpty) {
                /*******  空返回 false ***/
                return !jsonNode.isEmpty();
            }
        } catch (Exception e) {
            isJsonObject = false;
        }

        return isJsonObject;
    }

    /**
     * 功能描述: 对象是否是json   开启判断json  空json 不是json
     *
     * @param:
     * @return:
     * @auther: songdi
     * @date: 2022/1/12 下午2:03
     */
    private static boolean isJsonArrayText(String content, boolean checkEmpty) {
        boolean isJsonArray = true;
        List<Map> maps = null;
        try {
            maps = toList(content, Map.class);
            isJsonArray = null != maps;
            if (checkEmpty) {
                return !maps.isEmpty();
            }
        } catch (Exception e) {
            isJsonArray = false;
        }

        return isJsonArray;
    }

}
