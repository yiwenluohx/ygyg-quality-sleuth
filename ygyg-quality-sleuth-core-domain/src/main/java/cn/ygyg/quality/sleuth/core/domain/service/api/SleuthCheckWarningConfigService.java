package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.core.pager.PagerModel;
import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckWarningConfig;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.WarningListCmd;
import com.github.pagehelper.Page;

import java.util.List;

/**
 * sleuth_check_warning_config
 *
 * @author admin
 * @version 1.0.0
 * @date 2022/11/30 10:02
 */
public interface SleuthCheckWarningConfigService extends IBaseService<SleuthCheckWarningConfig> {

    /**
     * 根据方案code查询告警规则
     *
     * @param planUniqueCode
     * @return
     */
    List<SleuthCheckWarningConfig> queryByPlanUniqueCodeOrId(String planUniqueCode, Long planId);

    Page<SleuthCheckWarningConfig> selectWarningConfigList(WarningListCmd warningListCmd);

    void removeByPlanNo(String planNo);
}
