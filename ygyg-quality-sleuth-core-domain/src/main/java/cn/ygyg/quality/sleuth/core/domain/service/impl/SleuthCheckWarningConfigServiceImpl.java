package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.core.pager.PagerModel;
import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckWarningConfig;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.WarningListCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckWarningConfigMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckWarningConfigService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Objects;

/**
 * sleuth_check_warning_config
 *
 * @author admin
 * @version 1.0.0
 * @date 2022/11/30 10:02
 */
@Service("sleuthCheckWarningConfigService")
public class SleuthCheckWarningConfigServiceImpl extends BaseService<SleuthCheckWarningConfig, SleuthCheckWarningConfigMapper> implements SleuthCheckWarningConfigService {

    @Override
    public List<SleuthCheckWarningConfig> queryByPlanUniqueCodeOrId(String planUniqueCode, Long planId) {
        SleuthCheckWarningConfig param = new SleuthCheckWarningConfig();
        param.setPlanUniqueCode(planUniqueCode);
        param.setPlanId(planId);
        param.setDeleteFlag(YesOrNo._0.getCode());
        return this.selectList(param);
    }

    @Override
    public Page<SleuthCheckWarningConfig> selectWarningConfigList(WarningListCmd warningListCmd) {
        PageHelper.startPage(warningListCmd.getPageNum(), warningListCmd.getPageSize());
        return this.getMapper().selectAllOrderByLevel(warningListCmd.getPlanUniqueCode());
    }


    @Override
    public void removeByPlanNo(String planNo){
        if(StringUtils.isEmpty(planNo)){
            return;
        }
        this.getMapper().updateByPlanNo(planNo);
    }

}
