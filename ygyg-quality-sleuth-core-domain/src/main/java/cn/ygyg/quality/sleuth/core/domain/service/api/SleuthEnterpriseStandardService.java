package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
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
public interface SleuthEnterpriseStandardService extends IBaseService<SleuthEnterpriseStandard> {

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
     * 根据企业标准id和企业id查询对应的企业标准
     *
     * @param enterpriseStandardId
     * @param eid
     * @return
     */
    SleuthEnterpriseStandard selectOne(Long enterpriseStandardId, Long eid);

    /**
     * 获取此标准使用企业的数量
     *
     * @param platformStandardUniqueCode
     * @return
     */
    Integer selectUsedEnterpriseNum(String platformStandardUniqueCode);

    /**
     * 根据平台标准唯一code和企业id查询对应的企业标准
     *
     * @param platformStandardUniqueCode
     * @param eid
     * @return
     */
    SleuthEnterpriseStandard selectOneByCodeAndEid(String platformStandardUniqueCode, Long eid);
}