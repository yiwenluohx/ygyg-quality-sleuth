package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.starter.config.Authorize;
import cn.ygyg.quality.sleuth.application.handler.PlatformItemImportHandler;
import cn.ygyg.quality.sleuth.application.handler.excel.ExcelHandler;
import cn.ygyg.quality.sleuth.application.model.bo.PlatItemImportBo;
import cn.ygyg.quality.sleuth.application.model.cmd.PlatStandardItemExcelError;
import cn.ygyg.quality.sleuth.application.model.cmd.PlatformStandItemExcelCmd;
import cn.ygyg.quality.sleuth.common.util.ExcelReadUtils;
import cn.ygyg.quality.sleuth.core.domain.model.bo.excel.FileItemExportBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.excel.PlatformItemExportBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformItemExportCmd;
import cn.ygyg.quality.sleuth.interfaces.annotation.IgnoreWebLogAspect;
import cn.ygyg.quality.sleuth.interfaces.model.param.PlatformListParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.PlatItemImportVo;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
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
import javax.validation.Valid;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * 平台标准excel
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/15 18:22
 * @menu 平台指标项导入导出New
 */
@RestController
@RequestMapping("/platform/standard/excel")
public class PlatformStandardExcelController {


    @Autowired
    private PlatformItemImportHandler platformItemImportHandler;


    private static final List<String> fileType = Collections.unmodifiableList(com.google.common.collect.Lists.newArrayList(".xls", ".xlsx", ".XLS", ".XLSX"));


    @ApiOperation(value = "平台指标项模板下载")
    @GetMapping("/item/template")
    public void platformItemTemplate(HttpServletResponse response) throws IOException {
        Map<Integer, List<String>> headValueMap = platformItemImportHandler.initExcelHead();
        WriteCellStyle headWriteCellStyle = new WriteCellStyle();
        WriteCellStyle contentWriteCellStyle = null;
        //设置表头左对齐
        headWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.LEFT);
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("平台指标项模板", "UTF-8");
        response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
        EasyExcel.write(response.getOutputStream(), PlatformStandItemExcelCmd.class)
                .registerWriteHandler(new HorizontalCellStyleStrategy(headWriteCellStyle, contentWriteCellStyle))
                .registerWriteHandler(new ExcelHandler(headValueMap, 1))
                .sheet().doWrite(Lists.newArrayList());
    }

    @ApiOperation(value = "平台指标项批量导入")
    @PostMapping("/item/batch/upload")
    @IgnoreWebLogAspect
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<PlatItemImportVo> platformItemUpload(@RequestParam("platformStandardId") Long platformStandardId, @RequestParam("file") MultipartFile file, HttpServletRequest request) throws IOException {
        String fileName = file.getOriginalFilename();
        String fileTypeString = fileName.substring(fileName.lastIndexOf("."));
        if (!fileType.contains(fileTypeString)) {
            throw new ServiceException("文件格式不支持", Level.INFO);
        }
        List<PlatformStandItemExcelCmd> dataList = ExcelReadUtils.getInstance().getExcelDataList(file.getInputStream(), PlatformStandItemExcelCmd.class,Boolean.TRUE);
        PlatItemImportBo platItemImportBo = platformItemImportHandler.handle(dataList, platformStandardId);
        return Resp.ok(BeanMapperUtils.copyProperties(platItemImportBo, PlatItemImportVo.class));
    }


    @ApiOperation("平台指标项异常导出")
    @GetMapping("/item/error/export")
    @IgnoreWebLogAspect
    public void platformItemErrorExport(HttpServletResponse response, @RequestParam("key") String key) throws IOException {
        List<PlatStandardItemExcelError> dataList = platformItemImportHandler.getErrorData(key);
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("校验失败平台指标项", "UTF-8");
        response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
        EasyExcel.write(response.getOutputStream(), PlatStandardItemExcelError.class)
                .sheet().doWrite(dataList);
    }


    @ApiOperation("平台标准指标项导出")
    @PostMapping("/item/list/export")
    @IgnoreWebLogAspect
    public void itemListExport(@Valid @RequestBody PlatformItemExportCmd exportCmd,HttpServletResponse response) throws IOException {
        List<PlatformItemExportBo> exportBos = platformItemImportHandler.handlePlatformItemExport(exportCmd);
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("平台标准指标项", "UTF-8");
        response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
        EasyExcel.write(response.getOutputStream(), PlatformItemExportBo.class)
                .sheet().doWrite(exportBos);
    }
}
