package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.AuthHandler;
import cn.ygyg.quality.sleuth.application.model.bo.StandardDetailBo;
import cn.ygyg.quality.sleuth.application.model.bo.StandardItemDetailBo;
import cn.ygyg.quality.sleuth.application.model.bo.StandardNameBo;
import cn.ygyg.quality.sleuth.application.model.bo.StandardScopeBo;
import cn.ygyg.quality.sleuth.application.model.cmd.FileRemoveCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.PlatformItemCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.StandardDetailCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.StandardFileCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.StandardScopeCmd;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.application.service.api.PlatformStandardAppService;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandard;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlatformStandardQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformStandardQueryCmd;
import cn.ygyg.quality.sleuth.interfaces.model.param.*;
import cn.ygyg.quality.sleuth.interfaces.model.vo.*;
import cn.ygyg.quality.sleuth.interfaces.model.param.PlatformStandardQueryParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.StandardFileParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.StandardPublishParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.StandardScopeParam;
import com.github.pagehelper.Page;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;
import top.rdfa.framework.biz.ro.RdfaResult;
import top.rdfa.framework.utils.collection.Lists;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 * 平台标准New
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/11 10:26
 * @menu 设备管理New
 */
@RestController
@RequestMapping("/platform/standard")
public class PlatformStandardController {

    @Autowired
    private PlatformStandardAppService platformStandardAppService;
    @Autowired
    private AuthHandler authHandler;


    /**
     * 平台标准删除标准
     *
     * @return
     */
    @ApiOperation(value = "平台标准删除标准")
    @PostMapping("/delete")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<String> delete(@Valid @RequestBody SingleParam<Long> platformStandardId) {
        return Resp.ok(platformStandardAppService.delete(platformStandardId.get()));
    }


    /**
     * 平台标准撤销标准
     *
     * @return
     */
    @ApiOperation(value = "平台标准撤销标准")
    @PostMapping("/undo")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<String> undo(@Valid @RequestBody SingleParam<Long> platformStandardId) {
        return Resp.ok(platformStandardAppService.undo(platformStandardId.get()));
    }


    /**
     * 平台标准发布
     *
     * @return
     */
    @ApiOperation(value = "平台标准发布")
    @PostMapping("/publish")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<String> publish(@Valid @RequestBody StandardPublishParam standardPublishParam) {
        return Resp.ok(platformStandardAppService.publish(standardPublishParam.getPlatformStandardId(), standardPublishParam.getEffectiveDate()));
    }

    /**
     * 平台标准创建
     *
     * @return
     */
    @ApiOperation(value = "平台标准创建")
    @PostMapping("/create")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<SleuthPlatformStandard> create(@Valid @RequestBody StandardCreateParam standardCreateParam) {
        SleuthPlatformStandard sleuthPlatformStandard = platformStandardAppService.create(standardCreateParam.getCategoryUniqueCode(), standardCreateParam.getStandardName(), standardCreateParam.getCopyStandardId());
        // 添加单据主理人，如果没有主理人，自动将当前用户设置为主理人
        authHandler.addUserRoleOnDataByNonDirector(Long.valueOf(sleuthPlatformStandard.getPlatformStandardUniqueCode()), LocalContext.getUserId(), LocalContext.getFunctionCode(), LocalContext.getUserId(), LocalContext.getEid());
        return Resp.ok(sleuthPlatformStandard);

    }

    /**
     * 平台标准新增版本或修改
     *
     * @param platformStandardUniqueCode
     * @return
     */
    @ApiOperation(value = "平台标准新增或修改")
    @PostMapping("/version/add")
    @Authorize(type = Authorize.Type.BILL_ACTION, dataId = "#param")
    public RdfaResult<SleuthPlatformStandard> versionAdd(@Valid @RequestBody SingleParam<String> platformStandardUniqueCode) {
        SleuthPlatformStandard sleuthPlatformStandard = platformStandardAppService.versionAdd(platformStandardUniqueCode.get());
        // 添加单据主理人，如果没有主理人，自动将当前用户设置为主理人
        authHandler.addUserRoleOnDataByNonDirector(Long.valueOf(sleuthPlatformStandard.getPlatformStandardUniqueCode()), LocalContext.getUserId(), LocalContext.getFunctionCode(), LocalContext.getUserId(), LocalContext.getEid());
        return Resp.ok(sleuthPlatformStandard);
    }

    /*
     *//**
     * 平台标准日志
     *
     * @return
     *//*
    @ApiOperation(value = "平台标准日志")
    @PostMapping("/diff/log")
    public RdfaResult diffLog(@Valid @RequestBody StandardPublishParam standardPublishParam) {
        return Resp.ok();
    }*/

    /**
     * 平台标准列表分页查询
     *
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "平台标准列表分页查询")
    @PostMapping("/list/query")
    public RdfaResult<PagedResultVo<PlatformStandardQueryVo>> queryWithPage(@Valid @RequestBody PlatformStandardQueryParam param) {
        Page<PlatformStandardQueryBo> pageBoList = platformStandardAppService.queryWithPage(BeanMapperUtils.copyProperties(param, PlatformStandardQueryCmd.class));
        List<PlatformStandardQueryVo> queryVos = Lists.newArrayList();
        if (!CollectionUtils.isEmpty(pageBoList.getResult()))
            queryVos = BeanMapperUtils.copyProperties(pageBoList.getResult(), PlatformStandardQueryVo.class);
        return Resp.ok(PageConverter.pagedResult(queryVos, pageBoList.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    /**
     * 设置适用范围
     *
     * @return
     */
    @ApiOperation(value = "设置适用范围")
    @PostMapping("/scope/setting")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult setScope(@Valid @RequestBody StandardScopeParam scopeParam) {
        StandardScopeCmd scopeCmd = BeanMapperUtils.copyProperties(scopeParam, StandardScopeCmd.class);
        platformStandardAppService.setScope(scopeCmd);
        return Resp.ok();
    }

    /**
     * 详情设置适用范围信息回显
     *
     * @return
     */
    @ApiOperation(value = "设置适用范围信息回显")
    @PostMapping("/scope/query")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<StandardScopeVo> queryScope(@Valid @RequestBody SingleParam<String> platformStandardUniqueCode) {
        StandardScopeBo standardScopeBo = platformStandardAppService.queryScope(platformStandardUniqueCode.get());
        return Resp.ok(BeanMapperUtils.copyProperties(standardScopeBo, StandardScopeVo.class));
    }
    /**
     * 列表设置适用范围信息回显
     *
     * @return
     */
    @ApiOperation(value = "列表设置适用范围信息回显")
    @PostMapping("/scope/get")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<StandardScopeVo> queryScopeDetail(@Valid @RequestBody SingleParam<String> platformStandardUniqueCode) {
        StandardScopeBo standardScopeBo = platformStandardAppService.queryScope(platformStandardUniqueCode.get());
        return Resp.ok(BeanMapperUtils.copyProperties(standardScopeBo, StandardScopeVo.class));
    }
    @ApiOperation(value = "根据类目查询标准名")
    @PostMapping("/name/query")
    @Authorize(type = Authorize.Type.BILL_DETAIL)
    public RdfaResult<ArrayList<StandardNameVo>> standardNameQuery(@RequestBody @Valid SingleParam<String> categoryUniqueCode) {
        List<StandardNameBo> standardNameBo = platformStandardAppService.standardNameQuery(categoryUniqueCode.get());
        List<StandardNameVo> standardNameVos = BeanMapperUtils.copyProperties(standardNameBo, StandardNameVo.class);
        return Resp.ok(standardNameVos);
    }

    @ApiOperation(value = "标准详情（带版本）")
    @PostMapping("/query")
    @Authorize(type = Authorize.Type.BILL_DETAIL)
    public RdfaResult<StandardDetailVo> standardDetailQuery(@RequestBody StandardDetailParam standardDetailParam) {
        StandardDetailCmd standardDetailCmd = BeanMapperUtils.copyProperties(standardDetailParam, StandardDetailCmd.class);
        StandardDetailBo standardNameBo = platformStandardAppService.standardDetailQuery(standardDetailCmd);
        StandardDetailVo standardNameVos = BeanMapperUtils.copyProperties(standardNameBo, StandardDetailVo.class);
        return Resp.ok(standardNameVos);
    }


    @ApiOperation(value = "加载文件指标项")
    @PostMapping("/file/item/load")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<ArrayList<String>> loadFileItems(@Valid @RequestBody StandardFileParam fileParam) {
        List<String> expireList = platformStandardAppService.loadFileItems(BeanMapperUtils.copyProperties(fileParam, StandardFileCmd.class));
        return Resp.ok(expireList);
    }


    @ApiOperation(value = "移除文件指标项")
    @PostMapping("/file/item/remove")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<Long> removeFileItems(@Valid @RequestBody StandardFileParam fileParam) {
        platformStandardAppService.removeFileItem(BeanMapperUtils.copyProperties(fileParam, StandardFileCmd.class));
        return Resp.ok(fileParam.getPlatformStandardId());
    }


    @ApiOperation(value = "平台标准项移除")
    @PostMapping("/item/remove")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<Long> removePlatformItem(@RequestBody @Valid SingleParam<Long> itemId) {
        List<String> checkResult = platformStandardAppService.removePlatformItem(itemId.get());
        if (org.apache.commons.collections4.CollectionUtils.isNotEmpty(checkResult)) {
            return Resp.ok("50001", "", checkResult);
        }
        return Resp.ok(itemId.get());
    }

    @ApiOperation(value = "删除文件")
    @PostMapping("/file/remove")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<Boolean> removeFile(@Valid @RequestBody FileRemoveParam fileParam) {

        return Resp.ok(platformStandardAppService.removeFile(BeanMapperUtils.copyProperties(fileParam, FileRemoveCmd.class)));
    }

    @ApiOperation(value = "平台标准项保存")
    @PostMapping("/item/save")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<Long> saveOrUpdatePlatformItem(@RequestBody @Valid PlatformItemParam param) {
        platformStandardAppService.saveOrUpdate(BeanMapperUtils.copyProperties(param, PlatformItemCmd.class));
        return Resp.ok(param.getPlatformStandardItemId());
    }


    @ApiOperation(value = "平台指标项列表")
    @PostMapping("/item/list")
    @Authorize(type = Authorize.Type.BILL_DETAIL)
    public RdfaResult<PagedResultVo<PlatformStandardItemVo>> fileStandardListItem(@Valid @RequestBody PlatformListParam platformListParam) {
        StandardItemQueryCmd standardItemQueryCmd = BeanMapperUtils.copyProperties(platformListParam, StandardItemQueryCmd.class);
        PagedResultVo<PlatformStandardItemBo> pagedResultBo = platformStandardAppService.platformStandardItemService(standardItemQueryCmd);
        List<PlatformStandardItemVo> platformStandardItemVos = new ArrayList<>();
        if (null != pagedResultBo.getRecords()) {
            platformStandardItemVos = BeanMapperUtils.copyProperties(pagedResultBo.getRecords(), PlatformStandardItemVo.class);
        }
        return Resp.ok(PageConverter.pagedResult(platformStandardItemVos, pagedResultBo.getTotal(), pagedResultBo.getPageNum(), pagedResultBo.getPageSize()));
    }


    @ApiOperation(value = "标准项详情")
    @PostMapping("/item/query")
    @Authorize(type = Authorize.Type.BILL_DETAIL)
    public RdfaResult<StandardItemDetailVo> standardItemDetailQuery(@RequestBody @Valid SingleParam<Long> itemId) {
        StandardItemDetailBo standardItemDetailBo = platformStandardAppService.standardItemDetailQuery(itemId.get());
        StandardItemDetailVo standardItemDetailVo = BeanMapperUtils.copyProperties(standardItemDetailBo, StandardItemDetailVo.class);
        return Resp.ok(standardItemDetailVo);
    }

    @ApiOperation(value = "文件添加")
    @PostMapping("/add")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<Boolean> StandardFileAdd(@RequestBody @Valid StandardFileParam standardFileParam) {
        StandardFileCmd standardFileCmd = BeanMapperUtils.copyProperties(standardFileParam, StandardFileCmd.class);
        Boolean aBoolean = platformStandardAppService.StandardFileAdd(standardFileCmd);
        return Resp.ok(aBoolean);
    }

    @ApiOperation(value = "标准下文件列表")
    @PostMapping("/file/query")
    @Authorize(type = Authorize.Type.BILL_ACTION)
    public RdfaResult<ArrayList<CategoryFileSearchVo>> standardFileQuery(@RequestBody @Valid SingleParam<Long> platformStandardId) {
        List<CategoryFileSearchBo> categoryFileSearchBo = platformStandardAppService.standardFileQuery(platformStandardId.get());
        List<CategoryFileSearchVo> categoryFileSearchVos = BeanMapperUtils.copyProperties(categoryFileSearchBo, CategoryFileSearchVo.class);
        return Resp.ok(categoryFileSearchVos);
    }

    @ApiOperation(value = "标准（类目）下项分组-下拉列表")
    @PostMapping("/item/group")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<ArrayList<String>> fileItemGroupQuery(@RequestBody @Valid SingleParam<Long> platformStandardId) {
        List<String> fileItemGroupList = platformStandardAppService.fileItemGroupQuery(platformStandardId.get());
        return Resp.ok(fileItemGroupList);
    }

    @ApiOperation(value = "查看标准值-zjy")
    @PostMapping("/item/info")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<PlatformStandardSettingVo> queryStandardItemInfo(@RequestBody @Valid ItemInfoParam itemInfoParam) {
        ItemInfoCmd itemInfoCmd = BeanMapperUtils.copyProperties(itemInfoParam, ItemInfoCmd.class);
        PlatformStandardSettingBo platformStandardSettingBo = platformStandardAppService.queryStandardItemInfo(itemInfoCmd);
        PlatformStandardSettingVo platformStandardSettingVo = BeanMapperUtils.copyProperties(platformStandardSettingBo, PlatformStandardSettingVo.class);
        return Resp.ok(platformStandardSettingVo);
    }

}
