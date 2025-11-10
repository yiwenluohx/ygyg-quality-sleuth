package cn.ygyg.quality.sleuth.common.util;


import cn.ygyg.quality.sleuth.common.constant.LogDiffField;
import org.apache.commons.compress.utils.Lists;
import org.json.JSONException;
import org.skyscreamer.jsonassert.JSONCompare;
import org.skyscreamer.jsonassert.JSONCompareMode;
import org.skyscreamer.jsonassert.JSONCompareResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/3/2 上午10:41
 * @menu
 */
public class JsonDiffUtil {

    private final static Logger log = LoggerFactory.getLogger(JsonDiffUtil.class);

    public static JSONCompareResult compareJson(String source, String target) {
        try {
            return JSONCompare.compareJSON(source, target, JSONCompareMode.LENIENT);
        } catch (Exception e) {
            log.error("",e);
            return null;
        }
    }


    public static List<String> compareJson(LogDiffField source, LogDiffField target) {
        ArrayList<String> file = Lists.newArrayList();
        log.info("source:" + JsonUtil.toJson(source));
        log.info("target:" + JsonUtil.toJson(target));
        String sourceDetail = source.getStandardItemDetail();
        String targetDetail = target.getStandardItemDetail();
        source.setStandardItemDetail(null);
        target.setStandardItemDetail(null);
        JSONCompareResult jsonCompareResult = compareJson(JsonUtil.toJson(source), JsonUtil.toJson(target));
        if (jsonCompareResult != null) {
            file.addAll(jsonCompareResult.getFieldFailures().stream().map(it -> it.getField()).collect(Collectors.toList()));
        }
        JSONCompareResult jsonCompareResult1 = compareJson(sourceDetail, targetDetail);
        if (jsonCompareResult1 != null && jsonCompareResult1.failed()) {
            file.add("standardItemDetail");
        }

        source.setStandardItemDetail(sourceDetail);
        target.setStandardItemDetail(targetDetail);
        return file;
    }


    public static void main(String[] args) {
        String a = "{\"checkContentType\":null,\"fileNo\":null,\"itemGroup\":null,\"itemName\":null,\"standardClassify\":null,\"standardItemDetail\":\"{\\\"attrItem\\\": [\\\"公称外径\\\"], \\\"dataUnit\\\": \\\"U02\\\", \\\"dataUnitName\\\": \\\"吨\\\", \\\"decimalPlace\\\": null, \\\"rationRuleSetting\\\": [{\\\"setting\\\": {\\\"max\\\": 50, \\\"min\\\": 10, \\\"maxBorder\\\": 0, \\\"minBorder\\\": 0}, \\\"attrSetName\\\": \\\"dn20\\\", \\\"attrSetUUID\\\": \\\"公称外径_dn20\\\"}, {\\\"setting\\\": {\\\"max\\\": 50, \\\"min\\\": 10, \\\"maxBorder\\\": 0, \\\"minBorder\\\": 0}, \\\"attrSetName\\\": \\\"dn25\\\", \\\"attrSetUUID\\\": \\\"公称外径_dn25\\\"}, {\\\"setting\\\": {\\\"max\\\": 50, \\\"min\\\": 10, \\\"maxBorder\\\": 0, \\\"minBorder\\\": 0}, \\\"attrSetName\\\": \\\"dn32\\\", \\\"attrSetUUID\\\": \\\"公称外径_dn32\\\"}, {\\\"setting\\\": {\\\"max\\\": 50, \\\"min\\\": 10, \\\"maxBorder\\\": 0, \\\"minBorder\\\": 0}, \\\"attrSetName\\\": \\\"dn40\\\", \\\"attrSetUUID\\\": \\\"公称外径_dn40\\\"}, {\\\"setting\\\": {\\\"max\\\": 50, \\\"min\\\": 10, \\\"maxBorder\\\": 0, \\\"minBorder\\\": 0}, \\\"attrSetName\\\": \\\"dn50\\\", \\\"attrSetUUID\\\": \\\"公称外径_dn50\\\"}]}\",\"targetObjectType\":null,\"valueSourceType\":123}";
        String b = "{\"checkContentType\":null,\"fileNo\":null,\"itemGroup\":null,\"itemName\":null,\"standardClassify\":null,\"standardItemDetail\":\"{\\\"attrItem\\\": [\\\"公称外径\\\"], \\\"dataUnit\\\": \\\"U02\\\", \\\"dataUnitName\\\": \\\"吨\\\", \\\"decimalPlace\\\": null, \\\"rationRuleSetting\\\": [{\\\"setting\\\": {\\\"max\\\": 50, \\\"min\\\": 10, \\\"maxBorder\\\": 0, \\\"minBorder\\\": 0}, \\\"attrSetName\\\": \\\"dn25\\\", \\\"attrSetUUID\\\": \\\"公称外径_dn25\\\"}, {\\\"setting\\\": {\\\"max\\\": 50, \\\"min\\\": 10, \\\"maxBorder\\\": 0, \\\"minBorder\\\": 0}, \\\"attrSetName\\\": \\\"dn32\\\", \\\"attrSetUUID\\\": \\\"公称外径_dn32\\\"}, {\\\"setting\\\": {\\\"max\\\": 50, \\\"min\\\": 10, \\\"maxBorder\\\": 0, \\\"minBorder\\\": 0}, \\\"attrSetName\\\": \\\"dn40\\\", \\\"attrSetUUID\\\": \\\"公称外径_dn40\\\"}, {\\\"setting\\\": {\\\"max\\\": 50, \\\"min\\\": 10, \\\"maxBorder\\\": 0, \\\"minBorder\\\": 0}, \\\"attrSetName\\\": \\\"dn50\\\", \\\"attrSetUUID\\\": \\\"公称外径_dn50\\\"}, {\\\"setting\\\": {\\\"max\\\": 50, \\\"min\\\": 10, \\\"maxBorder\\\": 0, \\\"minBorder\\\": 0}, \\\"attrSetName\\\": \\\"dn20\\\", \\\"attrSetUUID\\\": \\\"公称外径_dn20\\\"}]}\",\"targetObjectType\":null,\"valueSourceType\":123}";
        compareJson(a, b);
    }
}
