package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.CustomerHandler;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.model.bo.CategoryAttrBo;
import cn.ygyg.quality.sleuth.application.model.bo.CategoryBaseBo;
import cn.ygyg.quality.sleuth.application.model.bo.CategoryDetailBo;
import cn.ygyg.quality.sleuth.application.model.bo.CategoryTreeBo;
import cn.ygyg.quality.sleuth.application.model.cmd.CategorySearchCmd;
import cn.ygyg.quality.sleuth.common.constant.PageConstant;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.interfaces.annotation.IgnoreWebLogAspect;
import cn.ygyg.quality.sleuth.interfaces.core.AbstractController;
import cn.ygyg.quality.sleuth.interfaces.model.param.CategorySearchParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.CategoryAttrVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.CategoryBaseVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.CategoryResVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.CategoryTreeVo;
import com.alibaba.fastjson.JSON;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;
import top.rdfa.framework.utils.collection.Lists;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 类目相关接口
 *
 * @author G.X
 * @version 1.0.0
 * @date: 2022/7/20 10:43
 * @menu 类目相关接口New
 */
@RestController
@RequestMapping("/category")
public class CategoryController extends AbstractController {

    @Autowired
    private GoodsDataHandler goodsDataHandler;

    @Autowired
    private CustomerHandler customerHandler;

    /**
     * 获取平台类目树
     *
     * @return {@link RdfaResult}<{@link ArrayList}<{@link CategoryTreeVo}>>
     */
    @ApiOperation(value = "获取平台类目树")
    @PostMapping("/query")
    @IgnoreWebLogAspect
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<ArrayList<CategoryTreeVo>> categoryTree() {
        List<CategoryTreeBo> treeBos = goodsDataHandler.selectCategoryTree();
        if (CollectionUtils.isEmpty(treeBos)) {
            return Resp.ok(Lists.newArrayList());
        }
        List<CategoryTreeVo> treeVoList = BeanMapperUtils.copyProperties(treeBos, CategoryTreeVo.class);
        return Resp.ok(treeVoList);
    }

    /**
     * 获取类目属性项和属性值信息
     *
     * @param categoryUniqueCode 类目唯一编码
     * @return {@link RdfaResult}<{@link ArrayList}<{@link CategoryAttrVo}>>
     */
    @ApiOperation(value = "获取类目属性项和属性值信息")
    @PostMapping("/attr/info")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<ArrayList<CategoryAttrVo>> selectCategoryDetail(@Validated @RequestBody SingleParam<String> categoryUniqueCode) {
        List<CategoryDetailBo> categoryDetailBos = goodsDataHandler.selectCategoryAttrInfoByUniqueCodes(Collections.singletonList(categoryUniqueCode.get()));
        if (CollectionUtils.isEmpty(categoryDetailBos) || CollectionUtils.isEmpty(categoryDetailBos.get(0).getAttrList())) {
            return Resp.ok(Lists.newArrayList());
        }
        // 类目属性项列表
        List<CategoryAttrBo> attrList = categoryDetailBos.get(0).getAttrList();
        // 过滤出类目的主属性项
        attrList = attrList.stream().filter(attr -> YesOrNo._1.getCode().equals(attr.getAttrType())).collect(Collectors.toList());
        List<CategoryAttrVo> attrVoList = BeanMapperUtils.copyProperties(attrList, CategoryAttrVo.class);
        return Resp.ok(attrVoList);
    }

//    /**
//     * 根据类目唯一编码查询类目信息
//     *
//     * @param categoryUniqueCode 类目唯一编码
//     * @return {@link RdfaResult}<{@link ArrayList}<{@link CategoryAttrVo}>>
//     */
//    @ApiOperation(value = "根据类目唯一编码查询类目信息")
//    @PostMapping("/info")
//    public RdfaResult<CategoryBaseVo> selectCategoryByUniqueCode(@Validated @RequestBody SingleParam<String> categoryUniqueCode) {
//        List<CategoryBaseBo> categoryBaseBos = goodsDataHandler.selectCategoryByUniqueCodes(Arrays.asList(categoryUniqueCode.get()));
//        if (CollectionUtils.isEmpty(categoryBaseBos)) {
//            return Resp.ok(new CategoryBaseVo());
//        }
//        return Resp.ok(BeanMapperUtils.copyProperties(categoryBaseBos.get(0), CategoryBaseVo.class));
//    }


    @ApiOperation(value = "查询类目列表")
    @PostMapping("/search")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<PagedResultVo<CategoryResVo>> search(@RequestBody CategorySearchParam param) {
        logger.info("查询类目列表Param：{}", JSON.toJSONString(param));
        CategorySearchCmd categorySearchCmd = BeanMapperUtils.copyProperties(param, CategorySearchCmd.class);
        PagedResultVo<CategoryBaseBo> categoryBaseBoPagedResultVo = goodsDataHandler.categorySearchNew(categorySearchCmd);
        List<CategoryResVo> categoryResVos = BeanMapperUtils.copyProperties(categoryBaseBoPagedResultVo.getRecords(), CategoryResVo.class);
        return Resp.ok(PageConverter.pagedResult(categoryResVos, categoryBaseBoPagedResultVo.getTotal(), categoryBaseBoPagedResultVo.getPageNum(), categoryBaseBoPagedResultVo.getPageSize()));
    }

    /**
     * 查询末级类目列表不分页
     *
     * @param param 类目名称或者类目编码
     * @return
     */
    @ApiOperation(value = "查询末级类目列表不分页")
    @PostMapping("/last/query")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<ArrayList<CategoryResVo>> query(@RequestBody SingleParam<String> param) {
        CategorySearchCmd searchCmd = new CategorySearchCmd();
        if (StringUtils.isNotBlank(param.get())) {
            searchCmd.setCategoryCodeOrName(param.get());
        }
        searchCmd.setPageNum(1);
        searchCmd.setPageSize(PageConstant.ONCE_PAGE_SIZE);
        PagedResultVo<CategoryBaseBo> categoryBaseBoPagedResultVo = goodsDataHandler.categorySearchNew(searchCmd);
        return Resp.ok(BeanMapperUtils.copyProperties(categoryBaseBoPagedResultVo.getRecords(), CategoryResVo.class));
    }

    /**
     * 查询供应商认证类目
     *
     * @param eid 企业id
     * @return
     */
    @ApiOperation(value = "查询供应商认证类目")
    @PostMapping("/auth/query")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<ArrayList<CategoryBaseVo>> querySupplierCategory(@Valid @RequestBody SingleParam<Long> eid) {
        List<CategoryBaseBo> categoryBaseBos = customerHandler.querySupplierCategory(eid.get());
        return Resp.ok(BeanMapperUtils.copyProperties(categoryBaseBos, CategoryBaseVo.class));
    }

}
