package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.utils.Resp;
import cn.ygyg.quality.sleuth.application.handler.EnterpriseEquipmentImportHandler;
import cn.ygyg.quality.sleuth.application.handler.excel.ExcelHandler;
import cn.ygyg.quality.sleuth.application.model.bo.EquipmentImportBo;
import cn.ygyg.quality.sleuth.application.model.cmd.EnterpriseEquipmentExcelCmd;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.ExcelReadUtils;
import cn.ygyg.quality.sleuth.interfaces.annotation.IgnoreWebLogAspect;
import cn.ygyg.quality.sleuth.interfaces.model.param.EnterpriseEquipmentExcelParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.SupplierEquipmentExcelParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.EquipmentImportVo;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.metadata.data.DataFormatData;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import com.alibaba.excel.write.style.column.SimpleColumnWidthStyleStrategy;
import com.alibaba.excel.write.style.row.SimpleRowHeightStyleStrategy;
import io.swagger.annotations.ApiOperation;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import top.rdfa.framework.biz.ro.RdfaResult;
import top.rdfa.framework.utils.collection.Lists;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/23 11:07
 * @menu 企业设备导入导出相关接口New
 */
@RestController
@RequestMapping("/enterprise/equipment/excel")
public class EnterpriseEquipmentExcelController {

    @Autowired
    private EnterpriseEquipmentImportHandler equipmentImportHandler;
    private static final List<String> fileType = Collections.unmodifiableList(com.google.common.collect.Lists.newArrayList(".xls", ".xlsx", ".XLS", ".XLSX"));


    @ApiOperation(value = "平台设备模板下载")
    @GetMapping("/platform/template")
    public void platEnterpriseEquipmentTemplate(HttpServletResponse response) throws IOException {
        Map<Integer, List<String>> headValueMap = equipmentImportHandler.initExcelHead(YesOrNo._0.getCode());
        WriteCellStyle headWriteCellStyle = new WriteCellStyle();
        WriteCellStyle contentWriteCellStyle = new WriteCellStyle();
        DataFormatData dataFormatData =new DataFormatData();
//
        //设置表头左对齐
        headWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.LEFT);
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("平台设备模板", "UTF-8");
        response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
        EasyExcel.write(response.getOutputStream(), EnterpriseEquipmentExcelParam.class)
                .registerWriteHandler(new SimpleRowHeightStyleStrategy((short) 40, null))
                .registerWriteHandler(new SimpleColumnWidthStyleStrategy(20))
                .registerWriteHandler(new HorizontalCellStyleStrategy(headWriteCellStyle, contentWriteCellStyle))
                .registerWriteHandler(new ExcelHandler(headValueMap, 1))
                .sheet().doWrite(Lists.newArrayList());
    }

    @ApiOperation(value = "平台设备批量导入")
    @PostMapping("/platform/batch/upload")
    @IgnoreWebLogAspect
    public RdfaResult<EquipmentImportVo> platformEquipmentUpload(@RequestParam("file") MultipartFile file, HttpServletRequest request) throws IOException {
        String fileName = file.getOriginalFilename();
        String fileTypeString = fileName.substring(fileName.lastIndexOf("."));
        if (!fileType.contains(fileTypeString)) {
            throw new ServiceException("非模板文件无法导入", Level.INFO);
        }
        List<EnterpriseEquipmentExcelParam> dataList = ExcelReadUtils.getInstance().getExcelDataList(file.getInputStream(), EnterpriseEquipmentExcelParam.class, Boolean.TRUE);
        List<EnterpriseEquipmentExcelCmd> equipmentExcelCmdList = BeanMapperUtils.copyProperties(dataList, EnterpriseEquipmentExcelCmd.class);
        EquipmentImportBo equipmentImportBo = equipmentImportHandler.equipmentHandle(equipmentExcelCmdList, YesOrNo._0.getCode());
        return Resp.ok(BeanMapperUtils.copyProperties(equipmentImportBo, EquipmentImportVo.class));
    }

    @ApiOperation(value = "供应商设备模板下载")
    @GetMapping("/supplier/template")
    public void supplierEnterpriseEquipmentTemplate(HttpServletResponse response) throws IOException {
        Map<Integer, List<String>> headValueMap = equipmentImportHandler.initExcelHead(YesOrNo._1.getCode());
        WriteCellStyle headWriteCellStyle = new WriteCellStyle();
        WriteCellStyle contentWriteCellStyle = new WriteCellStyle();
//
        //设置表头左对齐
        headWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.LEFT);
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("供应商设备模板", "UTF-8");
        response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
        EasyExcel.write(response.getOutputStream(), SupplierEquipmentExcelParam.class)
                .registerWriteHandler(new SimpleRowHeightStyleStrategy((short) 40, null))
                .registerWriteHandler(new SimpleColumnWidthStyleStrategy(20))
                .registerWriteHandler(new HorizontalCellStyleStrategy(headWriteCellStyle, contentWriteCellStyle))
                .registerWriteHandler(new ExcelHandler(headValueMap, 1))
                .sheet().doWrite(Lists.newArrayList());
    }

    @ApiOperation(value = "供应商设备批量导入")
    @PostMapping("/supplier/batch/upload")
    @IgnoreWebLogAspect
    public RdfaResult<EquipmentImportVo> supplierEquipmentUpload(@RequestParam("file") MultipartFile file, HttpServletRequest request) throws IOException {
        String fileName = file.getOriginalFilename();
        String fileTypeString = fileName.substring(fileName.lastIndexOf("."));
        if (!fileType.contains(fileTypeString)) {
            throw new ServiceException("非模板文件无法导入", Level.INFO);
        }
        List<SupplierEquipmentExcelParam> dataList = ExcelReadUtils.getInstance().getExcelDataList(file.getInputStream(), SupplierEquipmentExcelParam.class, Boolean.TRUE);
        List<EnterpriseEquipmentExcelCmd> equipmentExcelCmdList = BeanMapperUtils.copyProperties(dataList, EnterpriseEquipmentExcelCmd.class);
        EquipmentImportBo equipmentImportBo = equipmentImportHandler.equipmentHandle(equipmentExcelCmdList, YesOrNo._1.getCode());
        return Resp.ok(BeanMapperUtils.copyProperties(equipmentImportBo, EquipmentImportVo.class));
    }

}
