package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.utils.DateUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.application.service.api.CheckFileAppService;
import cn.ygyg.quality.sleuth.common.enums.RedisKeyEnum;
import cn.ygyg.quality.sleuth.core.domain.utils.RedisLock;
import cn.ygyg.quality.sleuth.interfaces.core.AbstractController;
import cn.ygyg.quality.sleuth.interfaces.model.param.*;
import cn.ygyg.quality.sleuth.interfaces.model.vo.*;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.validation.Valid;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu 质量文件相关接口New
 */
@RestController
@RequestMapping("/checkfile")
public class CheckFileController extends AbstractController {

    @Autowired
    private CheckFileAppService checkFileAppService;
    @Autowired
    private RedisLock redisLock;

    @ApiOperation(value = "质量文件-列表（分页）")
    @PostMapping("/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<CheckFileSearchVo>> searchCheckFileList(@RequestBody @Valid CheckFileSearchParam checkFileQueryParam) {
        checkMinDay(checkFileQueryParam.getBeginCtime());
        CheckFileSearchCmd checkFileSearchCmd = BeanMapperUtils.copyProperties(checkFileQueryParam, CheckFileSearchCmd.class);
        PagedResultVo<CheckFileSearchBo> checkFileSearchBoPagedResult = checkFileAppService.searchCheckFileList(checkFileSearchCmd);
        List<CheckFileSearchVo> checkFileSearchVos = new ArrayList<>();
        if (!CollectionUtils.isEmpty(checkFileSearchBoPagedResult.getRecords())) {
            checkFileSearchVos = BeanMapperUtils.copyProperties(checkFileSearchBoPagedResult.getRecords(), CheckFileSearchVo.class);

        }
        return Resp.ok(PageConverter.pagedResult(checkFileSearchVos, checkFileSearchBoPagedResult.getTotal(), checkFileSearchBoPagedResult.getPageNum(), checkFileSearchBoPagedResult.getPageSize()));
    }

    @ApiOperation(value = "质量文件-类目查看列表（分页）")
    @PostMapping("/category/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<CheckFileCatetorySearchVo>> searchCheckFileByCategory(@RequestBody @Valid CheckFileCatetorySearchParam checkFileCatetorySearchParam) {
        CheckFileCatetorySearchCmd checkFileCatetorySearchCmd = BeanMapperUtils.copyProperties(checkFileCatetorySearchParam, CheckFileCatetorySearchCmd.class);
        PagedResultVo<CheckFileCatetorySearchBo> checkFileByCategoryList = checkFileAppService.searchCheckFileByCategory(checkFileCatetorySearchCmd);
        List<CheckFileCatetorySearchVo> checkFileCatetorySearchVos = new ArrayList<>();
        if (!CollectionUtils.isEmpty(checkFileByCategoryList.getRecords())) {
            checkFileCatetorySearchVos = BeanMapperUtils.copyProperties(checkFileByCategoryList.getRecords(), CheckFileCatetorySearchVo.class);
        }
        return Resp.ok(PageConverter.pagedResult(checkFileCatetorySearchVos, checkFileByCategoryList.getTotal(), checkFileByCategoryList.getPageNum(), checkFileByCategoryList.getPageSize()));
    }

    @ApiOperation(value = "质量文件-新增")
    @PostMapping("/create")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult createCheckFile(@RequestBody @Valid CheckFileCreateParam checkFileCreateParam) {
        CheckFileCreateCmd checkFileCreateCmd = BeanMapperUtils.copyProperties(checkFileCreateParam, CheckFileCreateCmd.class);
        checkFileAppService.createCheckFile(checkFileCreateCmd, getUserId());
        return Resp.ok();
    }

    @ApiOperation(value = "质量文件-查看类目名称")
    @PostMapping("/category/get")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<CheckFileCategoryNameVo> getCategoryName(@RequestBody @Valid CheckFileCategoryNameParam checkFileCategoryNameParam) {

        CheckFileCategoryNameBo checkFileCategoryNameBo = checkFileAppService.getCategoryName(checkFileCategoryNameParam.getCategoryUniqueCode());
        CheckFileCategoryNameVo checkFileCategoryNameVo = BeanMapperUtils.copyProperties(checkFileCategoryNameBo, CheckFileCategoryNameVo.class);
        return Resp.ok(checkFileCategoryNameVo);
    }

    @ApiOperation(value = "质量文件-编辑")
    @PostMapping("/update")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult updateCheckFile(@RequestBody @Valid CheckFileUpdateParam checkFileUpdateParam) {
        CheckFileUpdateCmd checkFileUpdateCmd = BeanMapperUtils.copyProperties(checkFileUpdateParam, CheckFileUpdateCmd.class);
        checkFileAppService.updateCheckFile(checkFileUpdateCmd, getUserId());
        return Resp.ok();
    }

    @ApiOperation(value = "质量文件-详情")
    @PostMapping("/get")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<CheckFileGetVo> getCheckFileDetail(@RequestBody @Valid CheckFileGetParam checkFileGetParam) {
        CheckFileGetBo checkFileGetBo = checkFileAppService.getCheckFileDetail(checkFileGetParam.getCheckFileId());
        CheckFileGetVo checkFileGetVo = BeanMapperUtils.copyProperties(checkFileGetBo, CheckFileGetVo.class);
        return Resp.ok(checkFileGetVo);
    }

    @ApiOperation(value = "QT2-5设置对应类目列表")
    @PostMapping("/query/filecategory")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<FileCategoryInfoVo>> queryFileCategory(@RequestBody @Valid CheckFileGetParam checkFileGetParam) {
        List<FileCategoryInfoBo> fileCategoryInfoBos = checkFileAppService.queryFileCategory(checkFileGetParam.getCheckFileId());
        List<FileCategoryInfoVo> fileCategoryInfoVos = BeanMapperUtils.copyProperties(fileCategoryInfoBos, FileCategoryInfoVo.class);
        return Resp.ok(fileCategoryInfoVos);
    }

    @ApiOperation(value = "QT2-5设置对应类目列表新增")
    @PostMapping("/add/filecategory")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult addFileCategory(@RequestBody @Valid CheckFileAddCategoryParam checkFileAddCategoryParam) {
        String key = String.format(RedisKeyEnum.CHECK_FILE_LINK_CATEGORY.getFuncPrefixKey(), checkFileAddCategoryParam.getCheckFileId());
        CheckFileAddCategoryCmd checkFileAddCategoryCmd = BeanMapperUtils.copyProperties(checkFileAddCategoryParam, CheckFileAddCategoryCmd.class);
        redisLock.syncWaitHandle(key,
                () -> checkFileAppService.addFileCategory(checkFileAddCategoryCmd), "同一时间只支持一人设置该文件");
        return Resp.ok();
    }

    @ApiOperation(value = "QT2-5设置对应类目删除")
    @PostMapping("/delete/filecategory")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<Boolean> deleteFileCategory(@RequestBody @Valid CheckFileDeleteCategoryParam deleteCategoryParam) {
        checkFileAppService.deleteFileCategory(deleteCategoryParam.getCheckFileId(), deleteCategoryParam.getCategoryUniqueCode());
        return Resp.ok();
    }

    @ApiOperation(value = "质量文件-质量标准文件列表（分页）")
    @PostMapping("/standard/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<CheckFileStandardSearchVo>> searchCheckFileStandardList(@RequestBody @Valid CheckFileStandardSearchParam checkFileStandardSearchParam) {
        checkMinDay(checkFileStandardSearchParam.getBeginCtime());
        CheckFileStandardSearchCmd checkFileStandardSearchCmd = BeanMapperUtils.copyProperties(checkFileStandardSearchParam, CheckFileStandardSearchCmd.class);
        PagedResultVo<CheckFileStandardSearchBo> checkFileStandardSearchBo = checkFileAppService.searchCheckFileStandardList(checkFileStandardSearchCmd);
        List<CheckFileStandardSearchVo> checkFileStandardSearchVos = new ArrayList<>();
        if (!CollectionUtils.isEmpty(checkFileStandardSearchBo.getRecords())) {
            checkFileStandardSearchVos = BeanMapperUtils.copyProperties(checkFileStandardSearchBo.getRecords(), CheckFileStandardSearchVo.class);
        }
        return Resp.ok(PageConverter.pagedResult(checkFileStandardSearchVos, checkFileStandardSearchBo.getTotal(), checkFileStandardSearchBo.getPageNum(), checkFileStandardSearchBo.getPageSize()));
    }

    @ApiOperation(value = "质量标准文件列表")
    @PostMapping("/standard/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<CheckFileStandardQueryVo>> queryCheckFileStandardList(@RequestBody @Valid SingleParam<String> param) {
        List<CheckFileStandardQueryBo> checkFileStandardQueryBos = checkFileAppService.queryCheckFileStandardList(param.get());
        List<CheckFileStandardQueryVo> checkFileStandardQueryVos = BeanMapperUtils.copyProperties(checkFileStandardQueryBos, CheckFileStandardQueryVo.class);
        return Resp.ok(checkFileStandardQueryVos);
    }

    private void checkMinDay(Date date) {
        if (null == date) return;
        try {
            if (DateUtils.daysBetween(date, DateUtils.parseToDate(DateUtils.MIN_DAY)) > 0) {
                throw new ServiceException("开始日期不能早于2000年1月1日");
            }
        } catch (ParseException e) {
            Resp.error("日期格式错误");
        }
    }

    @ApiOperation(value = "文件标准项详情")
    @PostMapping("/item/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<CheckFileItemSettingVo> fileItemSettingQuery(@RequestBody @Valid SingleParam<Long> itemId) {
        CheckFileItemSettingBo checkFileItemSettingBo = checkFileAppService.fileItemSettingQuery(itemId.get());
        CheckFileItemSettingVo checkFileItemSettingVo = BeanMapperUtils.copyProperties(checkFileItemSettingBo, CheckFileItemSettingVo.class);
        return Resp.ok(checkFileItemSettingVo);
    }
    @ApiOperation(value = "文件指标项列表")
    @PostMapping("/item/search")
    @Authorize(type = Authorize.Type.BILL_DETAIL)
    public RdfaResult<ArrayList<CheckFileItemVo>> fileItemSearch(@RequestBody @Valid FileStandardParam fileStandardParam) {
        FileStandardCmd fileStandardCmd = BeanMapperUtils.copyProperties(fileStandardParam, FileStandardCmd.class);
        List<CheckFileItemBo> checkFileItemSettingBos = checkFileAppService.fileItemSearch(fileStandardCmd);
        List<CheckFileItemVo> checkFileItemSettingVos = BeanMapperUtils.copyProperties(checkFileItemSettingBos, CheckFileItemVo.class);
        return Resp.ok(checkFileItemSettingVos);
    }
    @ApiOperation(value = "条件查询全量文件列表（分页）")
    @PostMapping("/all/file/search")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<PagedResultVo<CategoryFileSearchVo>> categoryFileSearch(@RequestBody @Valid CategoryFileParam categoryFileParam) {
        CategoryFileCmd categoryFileCmd = BeanMapperUtils.copyProperties(categoryFileParam, CategoryFileCmd.class);
        PagedResultVo<CategoryFileSearchBo> categoryFileSearchBo = checkFileAppService.categoryFileSearch(categoryFileCmd);
        List<CategoryFileSearchVo> categoryFileSearchVo = new ArrayList<>();
        if (!CollectionUtils.isEmpty(categoryFileSearchBo.getRecords())) {
            categoryFileSearchVo = BeanMapperUtils.copyProperties(categoryFileSearchBo.getRecords(), CategoryFileSearchVo.class);
        }
        return Resp.ok(PageConverter.pagedResult(categoryFileSearchVo, categoryFileSearchBo.getTotal(), categoryFileParam.getPageNum(), categoryFileParam.getPageSize()));
    }

    @ApiOperation(value = "类目下文件列表（不分页）")
    @PostMapping("/category/file/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<CategoryFileSearchVo>> categoryFileQuery(@RequestBody @Valid SingleParam<String> categoryUniqueCode) {
        List<CategoryFileSearchBo> categoryFileSearchBo = checkFileAppService.categoryFileQuery(categoryUniqueCode.get());
        List<CategoryFileSearchVo> categoryFileSearchVos = BeanMapperUtils.copyProperties(categoryFileSearchBo, CategoryFileSearchVo.class);
        return Resp.ok(categoryFileSearchVos);
    }
    @ApiOperation(value = "文件下项分组-下拉列表）")
    @PostMapping("/item/group")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<String>> fileItemGroupQuery(@RequestBody @Valid SingleParam<Long> fileId) {
        List<String> fileItemGroupList = checkFileAppService.fileItemGroupQuery(fileId.get());
        return Resp.ok(fileItemGroupList);
    }

}
