package cn.ygyg.quality.sleuth.common.util;

import cn.quality.framework.core.exception.ServiceException;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import org.apache.commons.collections4.ListUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * excel 导入解析
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/14 15:58
 */
public class ExcelReadUtils<T> {


    private static Logger logger = LoggerFactory.getLogger(ExcelReadUtils.class);

    public static ExcelReadUtils getInstance() {
        return new ExcelReadUtils();
    }


    public static List<String> getTemplateHead(Class tClass) {
        return Arrays.stream(tClass.getDeclaredFields()).filter(x -> x.isAnnotationPresent(ExcelProperty.class))
                .map(x -> x.getAnnotation(ExcelProperty.class))
                .filter(x -> x.value() != null)
                .map(x -> x.value()[0]).collect(Collectors.toList());
    }

    public List<T> getExcelDataList(InputStream stream, Class<T> tClass, Boolean verifyTemplate) {
        List<String> headSetList = getTemplateHead(tClass);
        ExcelListener excelListener = new ExcelListener<T>().read(stream, tClass);
        if (verifyTemplate) {
            List<String> importHeadList = (List<String>) excelListener.getExcelHeadMap().values().stream().collect(Collectors.toList());
            String templateHeadString = StringUtils.join(headSetList, ",");
            String importHeadString = StringUtils.join(importHeadList, ",");
            logger.info("excel import template head:{},importHead:{}", templateHeadString, importHeadString);
            if (!Objects.equals(templateHeadString, importHeadString)) {
                throw new ServiceException("导入模板不对，请下载模板导入");
            }
        }
        return excelListener.getDataLists();
    }

    public static class ExcelListener<T> extends AnalysisEventListener<T> {

        List<T> dataLists = Lists.newArrayList();

        Map<Integer, String> excelHeadMap = Maps.newHashMap();

        public Map<Integer, String> getExcelHeadMap() {
            return excelHeadMap;
        }

        public void invokeHeadMap(Map<Integer, String> headMap, AnalysisContext context) {
            excelHeadMap = headMap;
        }

        @Override
        public void invoke(T data, AnalysisContext context) {
            dataLists.add(data);
        }

        @Override
        public void doAfterAllAnalysed(AnalysisContext context) {
            // noting need to doing
        }

        public List<T> getDataLists() {
            return dataLists;
        }

        public ExcelListener read(InputStream stream, Class head) {
            EasyExcel.read(stream, head, this).sheet().doRead();
            return this;
        }
    }
}
