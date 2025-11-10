package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.handler.excel.ExcelHandler;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.AttrSettingExcelCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckFileIdCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.StandardItemCmd;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.CheckAttrUUID;
import cn.ygyg.quality.sleuth.application.service.api.FileStandardItemSettingService;
import cn.ygyg.quality.sleuth.application.service.api.SleuthFileAppService;
import cn.ygyg.quality.sleuth.common.constant.CommonConstant;
import cn.ygyg.quality.sleuth.interfaces.annotation.IgnoreWebLogAspect;
import cn.ygyg.quality.sleuth.interfaces.model.param.CategoryAttrParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.CheckFileIdParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.StandardItemParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.AttrRationSettingVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.CheckFileItemVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.CheckFileStandardItemVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.FileStandardItemVo;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import com.alibaba.excel.write.style.column.SimpleColumnWidthStyleStrategy;
import com.alibaba.excel.write.style.row.SimpleRowHeightStyleStrategy;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 文件标准项
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/11 10:26
 * @menu 标准文件管理New
 */
@RestController
@RequestMapping("/file")
public class SleuthFileItemController {

    private final static Logger logger = LoggerFactory.getLogger(SleuthFileItemController.class);

    public static final List<String> header = Collections.unmodifiableList(Lists.newArrayList("最大值", "是否包含最大值", "最小值", "是否包含最小值"));

    public static final List<String> headerCode = Collections.unmodifiableList(Lists.newArrayList("编号（必填）"));

    private static final List<String> fileType = Collections.unmodifiableList(Lists.newArrayList(".xls", ".xlsx", ".XLS", ".XLSX"));

    @Autowired
    SleuthFileAppService sleuthFileAppService;

    @Autowired
    FileStandardItemSettingService standardItemSettingService;

    @Autowired
    GoodsDataHandler goodsDataHandler;

    @ApiOperation(value = "指标项保存")
    @PostMapping("/standard/item/save")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<Long> saveOrUpdateItem(@Validated @RequestBody StandardItemParam itemParam) {
        Long itemId = sleuthFileAppService.save(BeanMapperUtils.copyProperties(itemParam, StandardItemCmd.class));
        return Resp.ok(itemId);
    }


    @ApiOperation("指标项删除")
    @PostMapping("/standard/item/delete")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<Long> deleteItem(@RequestBody @Valid SingleParam<Long> itemId) {
        sleuthFileAppService.deleteItem(itemId.get());
        return Resp.ok(itemId.get());
    }


    /**
     * 标准-属性组合uuID
     */
    @ApiOperation(value = "属性组合uuId", notes = "属性组合uuId")
    @PostMapping("/attr/uuId")
    @Authorize(type = Authorize.Type.ONCE_AUTH)
    public RdfaResult<CheckAttrUUID> attrUUID(@Valid @RequestBody CategoryAttrParam categoryAttrParam) {
        return RdfaResult.success(sleuthFileAppService.attrUUID(categoryAttrParam.getCategoryAttrs()));
    }

    @ApiOperation(value = "文件指标项列表")
    @PostMapping("/standard/itemlist")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<CheckFileStandardItemVo>> fileStandardListItem(@Valid @RequestBody CheckFileIdParam checkFileIdParam) {
        CheckFileIdCmd checkFileIdCmd = BeanMapperUtils.copyProperties(checkFileIdParam, CheckFileIdCmd.class);
        PagedResultVo<CheckFileStandardItemBo> pagedResultBo = standardItemSettingService.fileStandardItemService(checkFileIdCmd);
        List<CheckFileStandardItemVo> checkFileStandardItemVos = new ArrayList<>();
        if (!CollectionUtils.isEmpty(pagedResultBo.getRecords())) {
            checkFileStandardItemVos = BeanMapperUtils.copyProperties(pagedResultBo.getRecords(), CheckFileStandardItemVo.class);
        }
        return Resp.ok(PageConverter.pagedResult(checkFileStandardItemVos, pagedResultBo.getTotal(), pagedResultBo.getPageNum(), pagedResultBo.getPageSize()));
    }

    @ApiOperation(value = "指标项下拉列表")
    @PostMapping("/item/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<FileStandardItemVo>> fileItemListQuery(@RequestBody @Valid SingleParam<Long> fileId) {
        List<FileStandardItemBo> fileStandardItemBos = standardItemSettingService.fileItemListQuery(fileId.get());
        List<FileStandardItemVo> fileStandardItemVos = BeanMapperUtils.copyProperties(fileStandardItemBos, FileStandardItemVo.class);
        return Resp.ok(fileStandardItemVos);
    }

    @ApiOperation(value = "文件标准项详情")
    @PostMapping("/item/get")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<CheckFileItemVo> getFileStandardItem(@RequestBody @Valid SingleParam<Long> fileStandardItemId) {
        CheckFileItemBo checkFileItemBo = standardItemSettingService.getFileStandardItem(fileStandardItemId.get());
        CheckFileItemVo checkFileItemVo = BeanMapperUtils.copyProperties(checkFileItemBo, CheckFileItemVo.class);
        return Resp.ok(checkFileItemVo);
    }

    /**
     * 属性模版导出
     *
     * @param response  响应
     * @param attrNames attr名字
     * @throws IOException ioexception
     */
    @ApiOperation(value = "属性模版导出", notes = "属性模版导出")
    @GetMapping("/attr/excel/out")
    @IgnoreWebLogAspect
    public void attrExcelOut(HttpServletResponse response, String attrNames) throws IOException {
        logger.info("属性模版导出-入参:{}", attrNames);
        List<String> headerExcel = new ArrayList<>();
        //headerExcel.addAll(headerCode);
        List<String> headerList = Arrays.stream(attrNames.split(",")).map(it -> it + "（必填）").collect(Collectors.toList());
        headerExcel.addAll(headerList);
        headerExcel.addAll(header);
        logger.info("属性模版导出-组装表头:{}", headerExcel);
        String bigTitle = "填写规则： \n" +
                // "1、编号：必填，可输入数字，最长10位数，不可重复 \n" +
                "1、类目属性值必填，属性值必须在系统中存在，多个属性值组合不可重复 \n" +
                "2、最大值、最小值、是否包含最大值、最小值：最大、最小值范围从" + CommonConstant.min + "到" + CommonConstant.max +
                "，是否包含填写是、否，最大值、是否包含最大值和最小值、是否包含最小值至少填写一个";

        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("属性模版", "UTF-8");
        response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");

        WriteCellStyle headWriteCellStyle = new WriteCellStyle();
        WriteCellStyle contentWriteCellStyle = null;
        //设置表头左对齐
        headWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.LEFT);

        List<String> selectList = Lists.newArrayList("是", "否");

        Map<Integer, List<String>> dataMap = ImmutableMap.of(headerExcel.size() - 1, selectList, headerExcel.size() - 3, selectList);

        EasyExcel.write(response.getOutputStream()).head(head(headerExcel, bigTitle))
                .registerWriteHandler(new SimpleRowHeightStyleStrategy((short) 100, null))
                .registerWriteHandler(new SimpleColumnWidthStyleStrategy(30))
                .registerWriteHandler(new HorizontalCellStyleStrategy(headWriteCellStyle, contentWriteCellStyle))
                .registerWriteHandler(new ExcelHandler(dataMap, 2))
                .sheet("属性").doWrite(Lists.newArrayList());
    }

    /**
     * 属性导入
     *
     * @param file 文件
     * @return {@link RdfaResult}<{@link ArrayList}<{@link AttrRationSettingVo}>>
     * @throws IOException ioexception
     */
    @ApiOperation(value = "属性模版导入", notes = "属性模版导出")
    @PostMapping("/attr/excel/in")
    @IgnoreWebLogAspect
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<ArrayList<AttrRationSettingVo>> attrExcelIn(@RequestParam(value = "file") MultipartFile file, @RequestParam(value = "attrNames") String attrNames, HttpServletRequest request) throws IOException {
        String fileName = file.getOriginalFilename();
        String fileTypeString = fileName.substring(fileName.lastIndexOf("."));
        if (!fileType.contains(fileTypeString)) {
            throw new ServiceException("文件格式不支持", Level.INFO);
        }
        String categoryUniqueCode = request.getHeader("categoryUniqueCode");
        List<String> headerExcel = new ArrayList<>();
        //headerExcel.addAll(headerCode);
        List<String> headerEList = Arrays.stream(attrNames.split(",")).map(it -> it + "（必填）").collect(Collectors.toList());
        headerExcel.addAll(headerEList);
        headerExcel.addAll(header);

        if (StringUtils.isEmpty(categoryUniqueCode)) {
            throw new ServiceException("类目code不为空");
        }

        /******* 头  ***/
        Map<Integer, String> head = Maps.newHashMap();

        List<AttrSettingExcelCmd> cmds = Lists.newArrayList();

        /******* 属性值属性项 ***/
        List<CategoryAttrBo> categoryAttrBos = goodsDataHandler.selectMainAttrInfoByUniqueCodes(categoryUniqueCode);
        Map<String, List<String>> attrInfoDic = categoryAttrBos.stream().collect(Collectors.toMap(CategoryAttrBo::getAttrName, it -> it.getAttrValueList().stream().map(he -> he.getAttrValueName()).collect(Collectors.toList()), (o1, o2) -> o2));


        EasyExcel.read(file.getInputStream(), new AnalysisEventListener<Map<Integer, String>>() {
            /******* 忽略头 ***/
            @Override
            public void invokeHeadMap(Map headMap, AnalysisContext context) {
                super.invokeHeadMap(headMap, context);
            }

            @Override
            public void invoke(Map<Integer, String> data, AnalysisContext context) {
                /******* 记录头 ***/
                if (context.readRowHolder().getRowIndex() == 1) {
                    data.forEach((k, v) -> {
                        if (!headerExcel.contains(v)) {
                            throw new ServiceException("导入模板中属性项与选择的类目属性不一致，请重新下载模板");
                        }
                        head.put(k, v);
                    });
                    headerExcel.stream().forEach(x -> {
                        if (!data.containsValue(x)) {
                            throw new ServiceException("导入模板中属性项与选择的类目属性不一致，请重新下载模板");
                        }
                    });
                } else {
                    List<String> headerList = new ArrayList<>();
                    headerList.addAll(header);
                    //headerList.addAll(headerCode);
                    AttrSettingExcelCmd cmd = new AttrSettingExcelCmd();
                    try {
                        data.forEach((index, input) -> {
                            /******* head头 ***/
                            String headName = head.get(index);
                            if (!headerList.contains(headName)) {
                                headName = headName.replaceAll("（必填）", "");
                                List<String> strings = attrInfoDic.get(headName);
                                if (strings == null) {
                                    throw new ServiceException("属性项异常headName=" + headName);
                                }
                                if (!strings.contains(input)) {
                                    throw new ServiceException("属性值异常headName=" + input);
                                }
                                cmd.getAttrSet().put(headName, input);
                            } else if (StringUtils.equals(headName, "最大值")) {
                                cmd.setMax(input);
                            } else if (StringUtils.equals(headName, "是否包含最大值")) {
                                cmd.setMaxInclude(input);
                            } else if (StringUtils.equals(headName, "最小值")) {
                                cmd.setMin(input);
                            } else if (StringUtils.equals(headName, "是否包含最小值")) {
                                cmd.setMinInclude(input);
                            }
//                            else if (StringUtils.equals(headName, "编号（必填）")) {
//                                if (StringUtils.isEmpty(input)) {
//                                    throw new ServiceException("编号必填" + input);
//                                }
//                                cmd.setAttrSetCode(input);
//                            }
                        });
                        cmds.add(cmd);
                    } catch (Exception e) {
                        logger.error("attrExcelIn-error", e);
                    }
                }
            }

            @Override
            public void doAfterAllAnalysed(AnalysisContext context) {

            }
        }).sheet().doRead();
//        if (cmds.stream().map(it -> it.getAttrSetCode()).distinct().count() != cmds.size()) {
//            throw new ServiceException("属性组合编号不可重复");
//        }
        List<AttrRationSettingBo> attrRationSettingBos = standardItemSettingService.doAttrInfo(cmds, categoryUniqueCode);
        if (CollectionUtils.isEmpty(attrRationSettingBos)) {
            return Resp.error("导入失败，文件中存在数据格式错误，请检查并更改后重新上传。");
        }
        return RdfaResult.success(Lists.newArrayList(BeanMapperUtils.copyProperties(attrRationSettingBos, AttrRationSettingVo.class)));
    }

    /**
     * 动态头传入
     */
    private List<List<String>> head(List<String> header, String bigTitle) {
        List<String> head0 = null;
        List<List<String>> list = new LinkedList<List<String>>();
        for (String h : header) {
            head0 = new LinkedList<>();
            head0.add(bigTitle);
            head0.add(h);
            list.add(head0);
        }
        //   logger.info("属性模版导出-组装动态头数据:{}",list);
        return list;
    }

}
