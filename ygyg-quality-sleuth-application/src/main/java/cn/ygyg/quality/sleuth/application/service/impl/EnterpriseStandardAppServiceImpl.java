package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.customer.client.dto.vo.EnterpriseVO;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.CustomerHandler;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.model.EnterpriseInfoModel;
import cn.ygyg.quality.sleuth.application.model.bo.CategoryBaseBo;
import cn.ygyg.quality.sleuth.application.model.bo.CheckFileBo;
import cn.ygyg.quality.sleuth.application.model.bo.StandardDetailBo;
import cn.ygyg.quality.sleuth.application.model.cmd.StandardDetailCmd;
import cn.ygyg.quality.sleuth.application.service.api.EnterpriseStandardAppService;
import cn.ygyg.quality.sleuth.common.enums.StandardSourceEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.enums.config.StandardStateEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.StringUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.QasleuthCheckFile;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthEnterpriseStandard;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandard;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseStandardQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.StandardPoolQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EnterpriseStandardQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.UsedEnterpriseCmd;
import cn.ygyg.quality.sleuth.core.domain.service.api.QasleuthCheckFileService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthEnterpriseStandardService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardService;
import com.github.pagehelper.Page;
import com.google.common.collect.Lists;
import javafx.util.Pair;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 采购方企业标准实现
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/12 下午2:04
 * @menu 采购方企业标准实现
 */
@Service
public class EnterpriseStandardAppServiceImpl implements EnterpriseStandardAppService {

    @Autowired
    private GoodsDataHandler goodsDataHandler;

    @Autowired
    private SleuthEnterpriseStandardService enterpriseStandardService;

    @Autowired
    private CustomerHandler customerHandler;

    @Autowired
    private SleuthPlatformStandardService platformStandardService;

    @Autowired
    private SnowflakeHandler snowflakeHandler;

    @Autowired
    private QasleuthCheckFileService checkFileService;

    @Override
    public Page<EnterpriseStandardQueryBo> queryMyStandard(EnterpriseStandardQueryCmd cmd) {
        Page<EnterpriseStandardQueryBo> queryBos = enterpriseStandardService.queryMyStandard(cmd);
        if (!queryBos.isEmpty()) {
            List<String> unionCodes = queryBos.getResult().stream().map(EnterpriseStandardQueryBo::getCategoryUniqueCode).collect(Collectors.toList());
            //通过类目codes获取类目名称全路径
            List<CategoryBaseBo> categoryBaseBos = goodsDataHandler.selectCategoryByUniqueCodes(unionCodes);
            queryBos.getResult().forEach(k -> {
                k.setSourceText(StandardSourceEnum.STANDAARDSOURCE_MAP.get(k.getSource()));
                List<String> fileItems = this.getFileItems(k.getCheckFileIds());
                k.setConcernFileNum(fileItems.size());
                k.setConcernFileItems(fileItems);
                k.setCategoryNamePath("--");
                Optional<CategoryBaseBo> optFirst = categoryBaseBos.stream().filter(j -> j.getCategoryUniqueCode().equals(k.getCategoryUniqueCode())).findFirst();
                if (optFirst.isPresent()) {
                    k.setCategoryNamePath(optFirst.get().getCategoryNamePath());
                }
            });
        }
        return queryBos;
    }

    @Override
    public PagedResultVo<StandardPoolQueryBo> queryStandardPool(EnterpriseStandardQueryCmd cmd) {
        Page<StandardPoolQueryBo> poolQueryBos = enterpriseStandardService.queryStandardPool(cmd);
        if (poolQueryBos.isEmpty())
            return PageConverter.pagedResult(Lists.newArrayList(), 0, cmd.getPageNum(), cmd.getPageSize(), new Pair<>(0, 0));
        List<String> unionCodes = poolQueryBos.getResult().stream().map(StandardPoolQueryBo::getCategoryUniqueCode).collect(Collectors.toList());
        //通过类目codes获取类目名称全路径
        List<CategoryBaseBo> categoryBaseBos = goodsDataHandler.selectCategoryByUniqueCodes(unionCodes);
        poolQueryBos.getResult().forEach(k -> {
            List<String> fileItems = this.getFileItems(k.getCheckFileIds());
            k.setConcernFileNum(fileItems.size());
            k.setConcernFileItems(fileItems);
            k.setCategoryNamePath("--");
            Optional<CategoryBaseBo> optFirst = categoryBaseBos.stream().filter(j -> j.getCategoryUniqueCode().equals(k.getCategoryUniqueCode())).findFirst();
            if (optFirst.isPresent()) {
                k.setCategoryNamePath(optFirst.get().getCategoryNamePath());
            }
        });
        Pair<Integer, Integer> pair = platformStandardService.getPoolStandardAndCategoryNum();
        return PageConverter.pagedResult(poolQueryBos.getResult(), poolQueryBos.getTotal(), cmd.getPageNum(), cmd.getPageSize(), pair);
    }

    @Override
    public PagedResultVo<EnterpriseInfoModel> queryUsedEnterprise(UsedEnterpriseCmd cmd) {
        Page<SleuthEnterpriseStandard> enterpriseStandards = enterpriseStandardService.queryUsedEnterprise(cmd);
        if (CollectionUtils.isEmpty(enterpriseStandards)) return new PagedResultVo<>();
        List<EnterpriseVO> enterpriseList = customerHandler.batchEntInfo(enterpriseStandards.stream().map(SleuthEnterpriseStandard::getEnterpriseId).collect(Collectors.toList()));
        if (CollectionUtils.isEmpty(enterpriseList)) return new PagedResultVo<>();
        List<EnterpriseInfoModel> entList = Lists.newArrayList();
        enterpriseList.forEach(k -> entList.add(new EnterpriseInfoModel(k.getEnterpriseId(), k.getEnterpriseName(), k.getEnterpriseCode())));
        return PageConverter.pagedResult(entList, enterpriseStandards.getTotal(), cmd.getPageNum(), cmd.getPageSize());
    }

    @Override
    public void delete(Long enterpriseStandardId) {
        SleuthEnterpriseStandard enterpriseStandard = enterpriseStandardService.selectOne(enterpriseStandardId, LocalContext.getEid());
        if (enterpriseStandard == null || enterpriseStandard.getSource() != StandardSourceEnum.POOLADD.getCode()) {
            throw new ServiceException("此标准不能删除");
        }
        enterpriseStandard.setDeleteFlag(YesOrNo._1.getCode());
        enterpriseStandardService.update(enterpriseStandard);
    }

    @Override
    public Long add(String platformStandardUniqueCode) {
        SleuthPlatformStandard platformStandard = platformStandardService.selectValidOne(platformStandardUniqueCode);
        if (platformStandard == null) throw new ServiceException("此标准不存在");
        SleuthEnterpriseStandard enterpriseStandard = enterpriseStandardService.selectOneByCodeAndEid(platformStandardUniqueCode, LocalContext.getEid());
        if (enterpriseStandard != null) throw new ServiceException("标准已添加，无需再添加，请至“我的质量标准”查看");
        SleuthEnterpriseStandard standard = new SleuthEnterpriseStandard();
        standard.setEnterpriseId(LocalContext.getEid());
        standard.setCategoryUniqueCode(platformStandard.getCategoryUniqueCode());
        standard.setPlatformStandardUniqueCode(platformStandardUniqueCode);
        standard.setSource(StandardSourceEnum.POOLADD.getCode());
        standard.setDeleteFlag(YesOrNo._0.getCode());
        standard.setEnterpriseStandardId(snowflakeHandler.nextId());
        standard.setCreateByEnterpriseId(LocalContext.getEid());
        standard.setCreateByUserId(LocalContext.getUserId());
        standard.setUpdateByEnterpriseId(LocalContext.getEid());
        standard.setUpdateByUserId(LocalContext.getUserId());
        enterpriseStandardService.insert(standard);
        return standard.getEnterpriseStandardId();
    }

    @Override
    public StandardDetailBo standardDetailQuery(StandardDetailCmd standardDetailCmd) {
        SleuthPlatformStandard param = new SleuthPlatformStandard();
        param.setPlatformStandardId(standardDetailCmd.getPlatformStandardId());
        param.setPlatformStandardUniqueCode(standardDetailCmd.getPlatformStandardUniqueCode());
        param.setState(StandardStateEnum.VALID.getCode());
        param.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthPlatformStandard> sleuthPlatformStandards = platformStandardService.selectList(param, "data_version desc");
        if (CollectionUtils.isEmpty(sleuthPlatformStandards)) {
            throw new ServiceException("此标准不存在");
        }
        StandardDetailBo standardDetailBo = BeanMapperUtils.copyProperties(sleuthPlatformStandards.get(0), StandardDetailBo.class);
        SleuthPlatformStandard sleuthPlatformStandard = sleuthPlatformStandards.get(0);
        standardDetailBo.setCreateTime(DateUtil.format(sleuthPlatformStandard.getCreateTime(), DateUtil.FMT_DEFAULT_DATA));
        standardDetailBo.setEffectiveDate(sleuthPlatformStandard.getEffectiveDate() == null ? "" : DateUtil.format(sleuthPlatformStandard.getEffectiveDate(), DateUtil.FMT_DEFAULT_DATA));
        standardDetailBo.setPublishDate(sleuthPlatformStandard.getPublishDate() == null ? "" : DateUtil.format(sleuthPlatformStandard.getPublishDate(), DateUtil.FMT_DEFAULT_DATA));
        CategoryBaseBo categoryBaseBo = goodsDataHandler.selectCategoryByUniqueCode(sleuthPlatformStandard.getCategoryUniqueCode());
        if (Objects.nonNull(categoryBaseBo)) {
            standardDetailBo.setCategoryNamePath(categoryBaseBo.getCategoryNamePath());
        }
        //获取此标准使用企业的数量
        Integer usedEnterpriseNum = enterpriseStandardService.selectUsedEnterpriseNum(sleuthPlatformStandard.getPlatformStandardUniqueCode());
        standardDetailBo.setUsedEnterpriseNum(usedEnterpriseNum);
        //查询该标准在我的标准是否存在
        SleuthEnterpriseStandard standard = new SleuthEnterpriseStandard();
        standard.setEnterpriseId(LocalContext.getEid());
        standard.setPlatformStandardUniqueCode(sleuthPlatformStandard.getPlatformStandardUniqueCode());
        standard.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthEnterpriseStandard> sleuthEnterpriseStandards = enterpriseStandardService.selectList(standard);
        if (CollectionUtils.isEmpty(sleuthEnterpriseStandards)) {
            standardDetailBo.setStatus(YesOrNo._1.getCode());
        } else {
            standardDetailBo.setStatus(YesOrNo._0.getCode());
        }
        //获取文件信息
        if (!StringUtils.isEmpty(sleuthPlatformStandard.getCheckFileIds())) {
            String[] fileIds = sleuthPlatformStandard.getCheckFileIds().split(",");
            Long[] longs = StringUtil.stringArray2LongArray(fileIds);
            List<QasleuthCheckFile> qasleuthCheckFiles = checkFileService.selectList(Arrays.asList(longs));
            List<CheckFileBo> checkFileBos = BeanMapperUtils.copyProperties(qasleuthCheckFiles, CheckFileBo.class);
            standardDetailBo.setFileVoList(checkFileBos);
        }
        return standardDetailBo;
    }

    /**
     * 通过用逗号分割的ids字符串获取标准文件明细
     *
     * @param ids
     * @return
     */
    private List<String> getFileItems(String ids) {
        List<String> files = Lists.newArrayList();
        if (StringUtils.isBlank(ids)) return files;
        List<Long> idList = Arrays.stream(StringUtil.stringArray2LongArray(ids.split(","))).collect(Collectors.toList());
        List<QasleuthCheckFile> checkFiles = checkFileService.selectFileLists(idList);
        if (CollectionUtils.isEmpty(checkFiles)) return files;
        checkFiles.forEach(k -> files.add(k.getFileNo().concat(" | ").concat(k.getFileLevelName()).concat(" | ").concat(k.getFileName())));
        return files;
    }
}
