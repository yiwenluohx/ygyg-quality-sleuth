package cn.ygyg.quality.sleuth.application.handler.excel;

import com.alibaba.excel.write.handler.SheetWriteHandler;
import com.alibaba.excel.write.metadata.holder.WriteSheetHolder;
import com.alibaba.excel.write.metadata.holder.WriteWorkbookHolder;
import com.google.common.collect.Maps;
import org.apache.poi.ss.usermodel.DataValidation;
import org.apache.poi.ss.usermodel.DataValidationConstraint;
import org.apache.poi.ss.usermodel.DataValidationHelper;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddressList;

import java.util.List;
import java.util.Map;

/**
 * excel表格
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/8/5 17:20
 */
public class ExcelHandler implements SheetWriteHandler {

    private Map<Integer, List<String>> dataMap = Maps.newHashMap();

    private Integer startRow;

    private static final Integer rowNum = 10000;


    public ExcelHandler(Map<Integer, List<String>> dataMap, int startRow) {
        this.dataMap = dataMap;
        this.startRow = startRow;
    }


    @Override
    public void afterSheetCreate(WriteWorkbookHolder writeWorkbookHolder, WriteSheetHolder writeSheetHolder) {
        Sheet sheet = writeSheetHolder.getSheet();
        DataValidationHelper helper = sheet.getDataValidationHelper();
        if (dataMap != null && !dataMap.isEmpty()) {
            dataMap.entrySet().forEach(itemEntry -> {
                // 区间设置
                CellRangeAddressList cellRangeAddressList = new CellRangeAddressList(startRow, rowNum, itemEntry.getKey(), itemEntry.getKey());
                // 下拉内容
                DataValidationConstraint constraint = helper.createExplicitListConstraint(itemEntry.getValue().toArray(new String[0]));
                DataValidation dataValidation = helper.createValidation(constraint, cellRangeAddressList);
                sheet.addValidationData(dataValidation);
            });
        }
    }

}
