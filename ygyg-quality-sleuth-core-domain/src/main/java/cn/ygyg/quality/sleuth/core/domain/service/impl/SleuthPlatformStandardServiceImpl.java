package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.StandardApplyStateEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.enums.config.StandardScopeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardStateEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.EnterpriseStandardApply;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandard;
import cn.ygyg.quality.sleuth.core.domain.model.ApplyOptContent;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckPlanBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlatformStandardQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformStandardQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthPlatformStandardMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardItemService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardItemSettingService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import javafx.util.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;

/**
 * sleuth_platform_standard
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
@Service("sleuthPlatformStandardService")
public class SleuthPlatformStandardServiceImpl extends BaseService<SleuthPlatformStandard, SleuthPlatformStandardMapper> implements SleuthPlatformStandardService {

    @Autowired
    private SleuthPlatformStandardItemService platformStandardItemService;

    @Autowired
    private SleuthPlatformStandardItemSettingService platformStandardItemSettingService;



    @Override
    public SleuthPlatformStandard selectOne(Long platformStandardId) {
        SleuthPlatformStandard param = new SleuthPlatformStandard();
        param.setPlatformStandardId(platformStandardId);
        param.setDeleteFlag(YesOrNo._0.getCode());
        return this.getMapper().selectOne(param);
    }


    public SleuthPlatformStandard selectValidOne(String standardUniqueCode) {
        SleuthPlatformStandard platformStandardParam = new SleuthPlatformStandard();
        platformStandardParam.setLatestFlag(YesOrNo._1.getCode());
        platformStandardParam.setDeleteFlag(YesOrNo._0.getCode());
        platformStandardParam.setPlatformStandardUniqueCode(standardUniqueCode);
        platformStandardParam.setState(StandardStateEnum.VALID.getCode());
        return this.getMapper().selectOne(platformStandardParam);
    }

    @Override
    public SleuthPlatformStandard selectLatestOneByNameAndCategory(String categoryUniqueCode, String standardName) {
        SleuthPlatformStandard platformStandardParam = new SleuthPlatformStandard();
        platformStandardParam.setLatestFlag(YesOrNo._1.getCode());
        platformStandardParam.setDeleteFlag(YesOrNo._0.getCode());
        platformStandardParam.setStandardName(standardName);
        platformStandardParam.setCategoryUniqueCode(categoryUniqueCode);
        return this.getMapper().selectOne(platformStandardParam);
    }

    @Override
    public Page<PlatformStandardQueryBo> queryWithPage(PlatformStandardQueryCmd cmd) {
        PageHelper.startPage(cmd.getPageNum(), cmd.getPageSize());
        return this.getMapper().queryWithPage(cmd);
    }

    @Override
    public SleuthPlatformStandard findMaxVersion(String platformStandardUniqueCode) {
        return this.getMapper().findMaxVersion(platformStandardUniqueCode);
    }

    @Override
    public List<SleuthPlatformStandard> findToValidData() {
        return this.getMapper().findToValidData();
    }

    @Override
    @Transactional
    public String deletePlatformStandard(Long platformStandardId) {
        SleuthPlatformStandard sleuthPlatformStandard = this.selectOne(platformStandardId);
        if (sleuthPlatformStandard == null || sleuthPlatformStandard.getState() != StandardStateEnum.DRAFT.getCode()) {
            throw new ServiceException("状态已发生变化,请退出当前页面");
        }
        sleuthPlatformStandard.setDeleteFlag(YesOrNo._1.getCode());
        this.update(sleuthPlatformStandard);

        platformStandardItemService.deleteByStandardId(platformStandardId);
        platformStandardItemSettingService.deleteByStandardId(platformStandardId);
        return sleuthPlatformStandard.getPlatformStandardUniqueCode();
    }

    @Override
    public List<SleuthPlatformStandard> selectStandardList(Long eid, String categoryUniqueCode) {
        return this.getMapper().selectStandardList(eid, categoryUniqueCode);
    }

    @Override
    public Pair<Integer, Integer> getPoolStandardAndCategoryNum() {
        SleuthPlatformStandard platformStandard = new SleuthPlatformStandard();
        platformStandard.setState(StandardStateEnum.VALID.getCode());
        platformStandard.setScope(StandardScopeEnum.PLATFORM.getCode());
        platformStandard.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthPlatformStandard> standards = this.getMapper().selectList(platformStandard);
        int standardNum = standards.stream().collect(Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(SleuthPlatformStandard::getPlatformStandardUniqueCode)))).size();
        int categoryNum = standards.stream().collect(Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(SleuthPlatformStandard::getCategoryUniqueCode)))).size();
        return new Pair<>(standardNum, categoryNum);
    }

    @Override
    public void undo(SleuthPlatformStandard sleuthPlatformStandard) {
        this.getMapper().undo(sleuthPlatformStandard.getPlatformStandardId());
    }

    @Override
    public List<String> fileItemGroupQuery(List<Long> standardIds) {
        return this.getMapper().fileItemGroupQuery(standardIds);
    }

    @Override
    public List<CheckPlanBo> planItemCount(List<String> standardUniqueCodeList) {
        return this.getMapper().planItemCount(standardUniqueCodeList);
    }
}