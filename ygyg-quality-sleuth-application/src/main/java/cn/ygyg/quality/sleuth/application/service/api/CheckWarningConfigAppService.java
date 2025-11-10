package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.CheckWarningConfigBo;
import cn.ygyg.quality.sleuth.application.model.bo.PlanCheckItemModel;
import cn.ygyg.quality.sleuth.application.model.bo.WarningConfigDetailBo;
import cn.ygyg.quality.sleuth.application.model.cmd.WarningConfigCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.WarningListCmd;

import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/30 10:11
 * @menu 告警规则
 */
public interface CheckWarningConfigAppService {
    /**
     * 警告设置删除
     *
     * @param warningConfigId
     * @return
     */
    Boolean deleteWarning(Long warningConfigId);

    /**
     * 查询方案下未设置报警规则的质控项
     *
     * @param planUniqueCode
     * @return
     */
    List<PlanCheckItemModel> getNotSettingCheckItem(String planUniqueCode);

    PagedResultVo<CheckWarningConfigBo> selectWarningList(WarningListCmd param);

    /**
     * 获取单个警告规则配置
     *
     * @param warningConfigId
     * @return
     */
    WarningConfigDetailBo getWarnInfo(Long warningConfigId);

    /**
     * 保存告警规则
     *
     * @param cmd
     * @return
     */
    Long saveWarnInfo(WarningConfigCmd cmd);
}
