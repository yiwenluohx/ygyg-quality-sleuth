package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.starter.config.Authorize;
import cn.ygyg.quality.sleuth.application.handler.FileItemImportHandler;
import cn.ygyg.quality.sleuth.application.handler.excel.ExcelHandler;
import cn.ygyg.quality.sleuth.application.model.bo.PlatItemImportBo;
import cn.ygyg.quality.sleuth.application.model.cmd.FileStandItemExcelCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.FileStandardItemExcelError;
import cn.ygyg.quality.sleuth.common.util.ExcelReadUtils;
import cn.ygyg.quality.sleuth.core.domain.model.bo.excel.FileItemExportBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.FileItemExportCmd;
import cn.ygyg.quality.sleuth.interfaces.annotation.IgnoreWebLogAspect;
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
 * 数字文件指标项上传New
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/18 10:15
 */
@RestController
@RequestMapping("/file/standard/excel")
public class SleuthFileItemExcelController {

    @Autowired
    private FileItemImportHandler fileItemImportHandler;


    private static final List<String> fileType = Collections.unmodifiableList(com.google.common.collect.Lists.newArrayList(".xls", ".xlsx", ".XLS", ".XLSX"));


    @ApiOperation(value = "数字文件指标项模板下载")
    @GetMapping("/item/template")
    public void platformItemTemplate(HttpServletResponse response) throws IOException {
        Map<Integer, List<String>> headValueMap = fileItemImportHandler.initExcelHead();
        WriteCellStyle headWriteCellStyle = new WriteCellStyle();
        WriteCellStyle contentWriteCellStyle = null;
        //设置表头左对齐
        headWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.LEFT);
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("数字文件指标项模板", "UTF-8");
        response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
        EasyExcel.write(response.getOutputStream(), FileStandItemExcelCmd.class)
                .registerWriteHandler(new HorizontalCellStyleStrategy(headWriteCellStyle, contentWriteCellStyle))
                .registerWriteHandler(new ExcelHandler(headValueMap, 1))
                .sheet().doWrite(Lists.newArrayList());
    }

    @ApiOperation(value = "数字文件指标项批量导入")
    @PostMapping("/item/batch/upload")
    @IgnoreWebLogAspect
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<PlatItemImportVo> platformItemUpload(@RequestParam("checkFileId") Long checkFileId, @RequestParam("file") MultipartFile file, HttpServletRequest request) throws IOException {
        String fileName = file.getOriginalFilename();
        String fileTypeString = fileName.substring(fileName.lastIndexOf("."));
        if (!fileType.contains(fileTypeString)) {
            throw new ServiceException("文件格式不支持", Level.INFO);
        }
        List<FileStandItemExcelCmd> dataList = ExcelReadUtils.getInstance().getExcelDataList(file.getInputStream(), FileStandItemExcelCmd.class,Boolean.TRUE);
        PlatItemImportBo platItemImportBo = fileItemImportHandler.handle(dataList, checkFileId);
        return Resp.ok(BeanMapperUtils.copyProperties(platItemImportBo, PlatItemImportVo.class));
    }


    @ApiOperation("数字文件指标项异常导出")
    @GetMapping("/item/error/export")
    @IgnoreWebLogAspect
    public void platformItemErrorExport(HttpServletResponse response, @RequestParam("key") String key) throws IOException {
        List<FileStandardItemExcelError> dataList = fileItemImportHandler.getErrorData(key);
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("校验失败平台指标项", "UTF-8");
        response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
        EasyExcel.write(response.getOutputStream(), FileStandardItemExcelError.class)
                .sheet().doWrite(dataList);
    }


    @ApiOperation("数字文件指标项导出")
    @PostMapping("/item/list/export")
    @IgnoreWebLogAspect
    public void itemListExport(@Valid @RequestBody FileItemExportCmd fileItemExportCmd,HttpServletResponse response) throws IOException {
        List<FileItemExportBo> exportBos = fileItemImportHandler.handleItemListExport(fileItemExportCmd);
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("数字文件指标项", "UTF-8");
        response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
        EasyExcel.write(response.getOutputStream(), FileItemExportBo.class)
                .sheet().doWrite(exportBos);
    }

}
