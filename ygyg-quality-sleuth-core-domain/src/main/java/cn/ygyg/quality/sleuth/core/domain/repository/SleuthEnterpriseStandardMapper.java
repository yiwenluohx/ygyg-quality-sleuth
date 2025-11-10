package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthEnterpriseStandard;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseStandardQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.StandardPoolQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EnterpriseStandardQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.UsedEnterpriseCmd;
import com.github.pagehelper.Page;

/**
 * sleuth_enterprise_standard
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
public interface SleuthEnterpriseStandardMapper extends Mapper<SleuthEnterpriseStandard> {

    /**
     * 我的标准分页列表查询
     *
     * @param cmd
     * @return
     */
    Page<EnterpriseStandardQueryBo> queryMyStandard(EnterpriseStandardQueryCmd cmd);

    /**
     * 平台标准池分页列表查询
     *
     * @param cmd
     * @return
     */
    Page<StandardPoolQueryBo> queryStandardPool(EnterpriseStandardQueryCmd cmd);

    /**
     * 根据标准唯一code获取所有的企业标准信息
     *
     * @param cmd
     * @return
     */
    Page<SleuthEnterpriseStandard> queryUsedEnterprise(UsedEnterpriseCmd cmd);

    /**
     * 获取此标准使用企业的数量
     * @param platformStandardUniqueCode
     * @return
     */
    Integer selectUsedEnterpriseNum(String platformStandardUniqueCode);
}