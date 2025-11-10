package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.goods.data.client.dto.*;
import cn.ygyg.goods.data.client.param.CategoryDubboParam;
import cn.ygyg.goods.data.client.param.EntGoodsCompanyParam;
import cn.ygyg.goods.data.client.param.EnterpriseGoodsDubboParam;
import cn.ygyg.goods.data.client.param.GoodsQueryDubboParam;
import cn.ygyg.goods.data.client.service.CategoryDubboService;
import cn.ygyg.goods.data.client.service.EntGoodsDubboService;
import cn.ygyg.goods.data.client.service.GoodsDubboService;
import cn.ygyg.quality.sleuth.application.model.AttrDTO;
import cn.ygyg.quality.sleuth.application.model.GoodsDetailDto;
import cn.ygyg.quality.sleuth.application.model.SupplierGoodsPageDto;
import cn.ygyg.quality.sleuth.application.model.SupplierGoodsResDto;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.CategorySearchCmd;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.model.CategoryAttr;
import cn.ygyg.quality.sleuth.core.domain.model.GoodsAttr;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Lists;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/11 10:47
 * @menu 商品主数据相关接口
 */
@Component
public class GoodsDataHandler {

    private final static Logger logger = LoggerFactory.getLogger(GoodsDataHandler.class);

    @DubboReference
    private CategoryDubboService categoryDubboService;

    @DubboReference
    private GoodsDubboService goodsDubboService;

    @DubboReference
    private EntGoodsDubboService entGoodsDubboService;

    private final static int ENTERPRISE_SUPPLIER_TYPE = 2;

    /**
     * 根据类目唯一编码批量获取类目信息
     *
     * @param codeList
     * @return
     */
    public List<CategoryBaseBo> selectCategoryByUniqueCodes(List<String> codeList) {
        if (CollectionUtils.isEmpty(codeList)) {
            return Lists.newArrayList();
        }
        logger.debug("根据类目ID批量获取平台类目列表，入参：{}", JSON.toJSONString(codeList));
        try {
            RdfaResult<ArrayList<CategoryDubboDto>> categoryResult = categoryDubboService.selectCategoryByUniqueCodes(codeList);
            logger.debug("根据类目ID批量获取平台类目列表，返回结果：{}", JSON.toJSONString(categoryResult));
            if (categoryResult.isSuccess() && !CollectionUtils.isEmpty(categoryResult.getData())) {
                return BeanMapperUtils.copyProperties(categoryResult.getData(), CategoryBaseBo.class);
            }
        } catch (Exception e) {
            logger.error("根据类目ID批量获取平台类目列表error param:{}", JSON.toJSONString(codeList), e);
        }
        return Lists.newArrayList();
    }

    /**
     * 查询平台末级类目
     *
     * @param pageNum
     * @param pageSize
     * @return
     */
    public PagedResultVo<CategoryBaseBo> queryCategory(int pageNum, int pageSize) {
        try {
            RdfaResult<PagedResultVo<CategoryDubboDto>> rdfaResult = categoryDubboService.selectLastLevelCategory(new CategoryDubboParam());
            if (rdfaResult.isSuccess() && !CollectionUtils.isEmpty(rdfaResult.getData().getRecords())) {
                List<CategoryBaseBo> categoryBaseBos = BeanMapperUtils.copyProperties(rdfaResult.getData().getRecords(), CategoryBaseBo.class);
                return PageConverter.pagedResult(categoryBaseBos, rdfaResult.getData().getTotal(), pageNum, pageSize);
            }
        } catch (Exception e) {
            logger.error("查询平台末级类目error");
        }
        return PageConverter.pagedResult(pageNum, pageSize);
    }

    /**
     * 批量获取类目名称路径
     *
     * @param codeList 代码列表
     * @return {@link Map}<{@link String},{@link String}>
     */
    public Map<String, String> batchCategoryNamePath(List<String> codeList) {
        return this.selectCategoryByUniqueCodes(codeList).stream().collect(Collectors.toMap(CategoryBaseBo::getCategoryUniqueCode, CategoryBaseBo::getCategoryNamePath, (k1, k2) -> k1));
    }

    /**
     * 类别名称路径
     *
     * @param code 代码
     * @return {@link String}
     */
    public String categoryNamePath(String code) {
        Optional<CategoryBaseBo> first = selectCategoryByUniqueCodes(Lists.newArrayList(code)).stream().findFirst();
        return first.isPresent() ? first.get().getCategoryNamePath() : "";
    }

    /**
     * 根据类目唯一编码集合查询类目详细信息（包含属性项和属性值信息）
     *
     * @param categoryUniqueCodes 类目唯一编码集合
     * @return {@link List}<{@link CategoryDetailBo}>
     */
    public List<CategoryDetailBo> selectCategoryAttrInfoByUniqueCodes(List<String> categoryUniqueCodes) {
        if (CollectionUtils.isEmpty(categoryUniqueCodes)) {
            return Lists.newArrayList();
        }
        logger.debug("根据类目唯一编码集合查询类目的属性项、属性值，请求入参：{}", JsonUtil.toJson(categoryUniqueCodes));
        RdfaResult<ArrayList<CategoryDetailDubboDto>> rdfaResult = categoryDubboService.selectDictAttrByUniqueCodes(categoryUniqueCodes);
        logger.debug("根据类目唯一编码集合查询类目的属性项、属性值，返回结果：{}", JsonUtil.toJson(rdfaResult));
        if (!rdfaResult.isSuccess()) {
            logger.error("根据类目唯一编码集合查询类目的属性项、属性值，出现异常，异常原因：{}", rdfaResult.getMessage());
            return Lists.newArrayList();
        }
        if (rdfaResult.getData() == null) {
            logger.info("根据类目唯一编码集合查询类目的属性项、属性值，查询数据为空");
            return Lists.newArrayList();
        }
        List<CategoryDetailBo> result = Lists.newArrayList();
        rdfaResult.getData().forEach(detail -> {
            CategoryDetailBo categoryDetailBo = BeanMapperUtils.copyProperties(detail, CategoryDetailBo.class);
            // 属性项列表
            List<CategoryAttrBo> attrBoList = Lists.newArrayList();
            detail.getDictAttrDtoList().forEach(attr -> {
                CategoryAttrBo categoryAttrBo = BeanMapperUtils.copyProperties(attr, CategoryAttrBo.class);
                // 属性值列表
                List<CategoryAttrValueBo> attrValueBoList = BeanMapperUtils.copyProperties(attr.getDictAttrValueDtoList(), CategoryAttrValueBo.class);
                categoryAttrBo.setAttrValueList(attrValueBoList);
                attrBoList.add(categoryAttrBo);
            });
            categoryDetailBo.setAttrList(attrBoList);
            result.add(categoryDetailBo);
        });
        return result;
    }

    /**
     * 根据类目唯一编码查询类目信息
     *
     * @param categoryUniqueCode 一类独特代码
     * @return {@link CategoryBaseBo}
     */
    public CategoryBaseBo selectCategoryByUniqueCode(String categoryUniqueCode) {
        List<CategoryBaseBo> categoryBaseBoList = this.selectCategoryByUniqueCodes(Collections.singletonList(categoryUniqueCode));
        if (CollectionUtils.isEmpty(categoryBaseBoList)) {
            return null;
        }
        return categoryBaseBoList.get(0);
    }

    public PagedResultVo<CategoryBaseBo> categorySearchNew(CategorySearchCmd categorySearchParam) {
        String jsonString = JSON.toJSONString(categorySearchParam);
        logger.debug("获取末级类目列表，入参：{}", jsonString);
        CategoryDubboParam dubboParam = new CategoryDubboParam();
        dubboParam.setNameOrUniqueCode(categorySearchParam.getCategoryCodeOrName());
        dubboParam.setPageNum(categorySearchParam.getPageNum());
        dubboParam.setPageSize(categorySearchParam.getPageSize());
        RdfaResult<PagedResultVo<CategoryDubboDto>> rdfaResult = categoryDubboService.selectLastLevelCategory(dubboParam);
        logger.debug("rdfaResult:{}", JSON.toJSONString(rdfaResult));
        if (rdfaResult.isSuccess() && rdfaResult.getData() != null && !CollectionUtils.isEmpty(rdfaResult.getData().getRecords())) {
            PagedResultVo<CategoryDubboDto> resultData = rdfaResult.getData();
            List<CategoryDubboDto> records = resultData.getRecords();
            List<CategoryBaseBo> resDtoList = BeanMapperUtils.copyProperties(records, CategoryBaseBo.class);
            return PageConverter.pagedResult(resDtoList, resultData.getTotal(),
                    resultData.getPageNum(), resultData.getPageSize(), null);
        }
        logger.info("获取末级类目列表失败,返回码和返回信息为:", rdfaResult.getCode() + rdfaResult.getMessage());
        return PageConverter.pagedResult(categorySearchParam.getPageNum(), categorySearchParam.getPageSize(), null);
    }

    /**
     * 查询类目树
     *
     * @return {@link List}<{@link CategoryTreeBo}>
     */
    public List<CategoryTreeBo> selectCategoryTree() {
        logger.info("查询类目树查询开始...");
        RdfaResult<ArrayList<CategoryTreeDubboDto>> rdfaResult = categoryDubboService.selectCategoryTree(1, null, null);
        //logger.debug("查询类目树查询结束，返回结果：{}", JsonUtil.toJson(rdfaResult));
        if (!rdfaResult.isSuccess()) {
            logger.error("查询类目树查询结束，出现异常，异常原因：{}", rdfaResult.getMessage());
            return Lists.newArrayList();
        }
        if (rdfaResult.getData() == null) {
            logger.info("查询类目树查询结束，返回数据为空");
            return Lists.newArrayList();
        }
        return BeanMapperUtils.copyProperties(rdfaResult.getData(), CategoryTreeBo.class);
    }

    /**
     * 查询主属性
     *
     * @param categoryUniqueCode
     * @return {@link List}<{@link CategoryAttrBo}>
     */
    public List<CategoryAttrBo> selectMainAttrInfoByUniqueCodes(String categoryUniqueCode) {
        List<CategoryDetailBo> categoryDetailBos = selectCategoryAttrInfoByUniqueCodes(Collections.singletonList(categoryUniqueCode));
        if (CollectionUtils.isEmpty(categoryDetailBos)) {
            return Lists.newArrayList();
        }
        CategoryDetailBo categoryDetailBo = categoryDetailBos.get(0);
        if (categoryDetailBo == null || CollectionUtils.isEmpty(categoryDetailBo.getAttrList())) {
            return top.rdfa.framework.utils.collection.Lists.newArrayList();
        }
        // 类目属性项列表
        List<CategoryAttrBo> attrList = categoryDetailBo.getAttrList();
        // 过滤出类目的主属性项
        return attrList.stream().filter(attr -> YesOrNo._1.getCode().equals(attr.getAttrType())).collect(Collectors.toList());
    }

    public List<CategoryBaseBo> queryPath(String categoryUniqueCode) {
        CategoryBaseBo categoryBaseBo = this.selectCategoryByUniqueCode(categoryUniqueCode);
        if (Objects.isNull(categoryBaseBo)) {
            return Lists.newArrayList();
        }
        List<Long> categoryIds = Arrays.stream(categoryBaseBo.getCategoryIdPath().split("<|>"))
                .map(Long::valueOf).collect(Collectors.toList());
        RdfaResult<ArrayList<CategoryDubboDto>> rdfaResult = categoryDubboService.selectCategoryByIds(categoryIds);
        if (!rdfaResult.isSuccess() || CollectionUtils.isEmpty(rdfaResult.getData())) {
            logger.error("查询类目信息失败或返回空，param:{},result:{}", JsonUtil.toJson(categoryIds), JsonUtil.toJson(rdfaResult));
            return Lists.newArrayList();
        }
        return BeanMapperUtils.copyProperties(rdfaResult.getData(), CategoryBaseBo.class);
    }


    public GoodsAttr selectMainAttrList(String code) {

        List<CategoryAttr> result = Lists.newArrayList();
        List<GoodsDetailDto> goodsDetailDtos = selectGoodsInfoByCodes(Lists.newArrayList(code));
        if (CollectionUtils.isEmpty(goodsDetailDtos)) {
            return null;
        }
        GoodsDetailDto goodsDetailDto = goodsDetailDtos.get(0);
        List<GoodsDetailDto.AttrInfo> dictAttrDtoList = goodsDetailDtos.get(0).getDictAttrDtoList();
        dictAttrDtoList.forEach(it -> {
            if ("1".equals(it.getAttrType())) {
                CategoryAttr attr = new CategoryAttr();
                attr.setAttrItem(it.getAttrName() + "");
                attr.setAttrItemValue(it.getDictAttrValueDtoList().get(0).getAttrValueName());
                result.add(attr);
            }
        });
        GoodsAttr goodsAttr = new GoodsAttr();
        goodsAttr.setAttrs(result);
        goodsAttr.setGoodsCode(goodsDetailDto.getGoodsCode());
        goodsAttr.setGoodsName(goodsDetailDto.getGoodsName());

        return goodsAttr;
    }

    /**
     * 通过unqCode查询商品属性
     *
     * @param codes
     * @return
     */
    public List<GoodsDetailDto> selectGoodsInfoByCodes(List<String> codes) {
        if (CollectionUtils.isEmpty(codes)) {
            return top.rdfa.framework.utils.collection.Lists.newArrayList();
        }
        try {
            RdfaResult<ArrayList<GoodsDetailDubboDto>> rdfaResult = goodsDubboService.selectGoodsDetailByGoodsIdOrCode(null, codes, null);
            logger.info("goodsDubboService.selectGoodsDetailByGoodsIdOrCode param:{},result:{}", JSON.toJSONString(codes), JSON.toJSONString(rdfaResult));
            if (Objects.nonNull(rdfaResult) && rdfaResult.isSuccess() && !CollectionUtils.isEmpty(rdfaResult.getData())) {
                List<GoodsDetailDubboDto> dubboDtos = rdfaResult.getData();
                List<GoodsDetailDto> detailDtos = BeanMapperUtils.copyProperties(dubboDtos, GoodsDetailDto.class);
                return detailDtos;
            }
        } catch (Exception e) {
            logger.info("goodsDubboService.selectGoodsDetailByGoodsIdOrCode param:{}", JSON.toJSONString(codes), e);
        }
        return com.google.common.collect.Lists.newArrayList();
    }

    /**
     * 获取供应商认证商品目录
     *
     * @param dto
     * @return
     */
    public PagedResultVo<SupplierGoodsResDto> supplierGoodsPageList(SupplierGoodsPageDto dto) {
        // 组装参数
        EnterpriseGoodsDubboParam param = builderParam(dto.getName(), dto.getCode(), dto.getCodeOrName(), dto.getCategoryUniqueCode(),
                dto.getStartTime(), dto.getEndTime(), dto.getStatus(), dto.getPageNum(), dto.getPageSize(), dto.getEnterpriseId());
        logger.info("[goods-selectEntGoodsDetailByCondition]@获取供应商商品分页列表，入参：{}", JSON.toJSONString(param));
        RdfaResult<PagedResultVo<EnterpriseGoodsDetailDubboDto>> pageResult = this.entGoodsDubboService.selectEntGoodsDetailByCondition(param);
        logger.info("[goods-selectEntGoodsDetailByCondition]@获取供应商商品分页列表，出参：{}", JSON.toJSONString(pageResult));
        PagedResultVo<EnterpriseGoodsDetailDubboDto> page;
        if (pageResult.isSuccess() && (page = pageResult.getData()) != null && !CollectionUtils.isEmpty(page.getRecords())) {
            List<SupplierGoodsResDto> list = page.getRecords().stream().map(x -> {
                List<AttrDTO> mainAttr = Lists.newArrayList();
                List<AttrDTO> secondaryAttr = Lists.newArrayList();
                this.handlerAttr(x.getGoodsAttrInfoList(), mainAttr, secondaryAttr);
                return new SupplierGoodsResDto(x.getEnterpriseGoodsName(), x.getEnterpriseGoodsCode(), x.getUnitName(), mainAttr, secondaryAttr, x.getCategoryUniqueCode(), x.getCategoryName(), x.getCategoryCode(), x.getCategoryId());
            }).collect(Collectors.toList());
            logger.info("获取供应商商品分页列表，列表内容" + JSON.toJSONString(list));
            return PageConverter.pagedResult(list, page.getTotal(), page.getPageNum(), page.getPageSize(), null);
        }
        return PageConverter.pagedResult(dto.getPageNum(), dto.getPageSize(), null);
    }

    /**
     * 根据企业id和类目唯一编码获取企业商品
     *
     * @param categoryUniqueCode
     * @param eid
     * @return
     */
    public List<EnterpriseGoodsBaseDubboDto> selectEntGoodsList(String categoryUniqueCode, Long eid) {
        //组装入参
        EntGoodsCompanyParam param = new EntGoodsCompanyParam();
        param.setEnterpriseMemberId(eid);
        logger.info("selectEntGoodsList根据企业id和类目唯一编码获取企业商品, 入参param={}, categoryUniqueCode={}", JsonUtil.toJson(param), categoryUniqueCode);
        RdfaResult<ArrayList<EnterpriseGoodsBaseDubboDto>> rdfaRes = this.entGoodsDubboService.selectCompanyEntGoodsList(Lists.newArrayList(param), categoryUniqueCode);
        logger.info("selectEntGoodsList根据企业id和类目唯一编码获取企业商品, 返回信息rdfaRes={}", JsonUtil.toJson(rdfaRes));
        if (rdfaRes.isSuccess()) return rdfaRes.getData();
        return Lists.newArrayList();
    }


    /**
     * 构建器参数
     * 组装请求参数
     *
     * @param name               名字
     * @param code               代码
     * @param codeOrName         代码或名称
     * @param categoryUniqueCode 类别唯一code
     * @param startTime          开始时间
     * @param endTime            结束时间
     * @param status             状态列表
     * @param pageNum            页面num
     * @param pageSize           页面大小
     * @param entId              ent id
     * @return {@link EnterpriseGoodsDubboParam}
     */
    private EnterpriseGoodsDubboParam builderParam(String name, String code, String codeOrName, String categoryUniqueCode, Date startTime, Date endTime, Integer status,
                                                   Integer pageNum, Integer pageSize, Long entId) {
        EnterpriseGoodsDubboParam param = new EnterpriseGoodsDubboParam();
        param.setEnterpriseMemberId(entId);
        param.setGoodsCode(code);
        param.setGoodsName(name);
        param.setGoodsNameOrCode(codeOrName);
        if (null != startTime) {
            param.setCreateTimeStart(startTime);
        }
        if (null != endTime) {
            param.setCreateTimeEnd(endTime);
        }
        param.setCategoryUniqueCode(categoryUniqueCode);
        param.setEnterpriseType(ENTERPRISE_SUPPLIER_TYPE);
        param.setEnterpriseGoodsStatus(status);
        param.setPageNum(pageNum);
        param.setPageSize(pageSize);
        return param;
    }

    /**
     * 处理主属性和副属性
     *
     * @param attrs
     * @param mainAttr
     * @param secondaryAttr
     * @return
     */
    public void handlerAttr(List<GoodsAttrInfoDto> attrs, final List<AttrDTO> mainAttr, final List<AttrDTO> secondaryAttr) {
        if (CollectionUtils.isEmpty(attrs)) return;
        // 循环计算
        attrs.forEach(x -> {
            // 主属性
            if ("1".equals(x.getAttrType())) {
                mainAttr.add(new AttrDTO(x.getAttrName(), x.getAttrValueName()));
            }
            // 副属性
            if ("2".equals(x.getAttrType())) {
                secondaryAttr.add(new AttrDTO(x.getAttrName(), x.getAttrValueName()));
            }
        });
    }


    /**
     * 通过商品编码获获取商品信息
     *
     * @param goodsUniqueCodes 产品独特代码
     * @return {@link List}<{@link GoodsDetailDubboDto}>
     */
    public List<GoodsDetailDubboDto> findGoodsDetailByUniqueCodes(List<String> goodsUniqueCodes) {
        GoodsQueryDubboParam param = new GoodsQueryDubboParam();
        param.setGoodsUniqueCodes(goodsUniqueCodes);
        logger.debug("#Dubbo#调用商品主数据服务-[selectGoodsDetailByGoodsIdOrCode],获取商品信息，入参：{}", JsonUtil.toJsonFilterNull(param));
        RdfaResult<ArrayList<GoodsDetailDubboDto>> result = this.goodsDubboService.selectGoodsDetailByGoodsIdOrCode(param);
        logger.debug("#Dubbo#调用商品主数据服务-[selectGoodsDetailByGoodsIdOrCode],获取商品信息，出参：{}", JsonUtil.toJsonFilterNull(result));
        if (result.isSuccess()) {
            return result.getData();
        }
        return Lists.newArrayList();
    }

    /**
     * 获取商品信息
     *
     * @param goodsUniqueCode 商品唯一编码
     * @return {@link SupplierGoodsResDto}
     */
    public GoodsDetailDubboDto getGoodsInfo(String goodsUniqueCode) {
        List<GoodsDetailDubboDto> gis = this.findGoodsDetailByUniqueCodes(Lists.newArrayList(goodsUniqueCode));
        if (!CollectionUtils.isEmpty(gis)) {
            return gis.get(0);
        }
        return null;
    }
}

