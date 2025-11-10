package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.EnterpriseInfoModel;
import cn.ygyg.quality.sleuth.application.model.bo.StandardDetailBo;
import cn.ygyg.quality.sleuth.application.model.cmd.StandardDetailCmd;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseStandardQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.StandardPoolQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EnterpriseStandardQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.UsedEnterpriseCmd;
import com.github.pagehelper.Page;

/**
 * 采购方企业标准
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/12 下午1:58
 * @menu 采购方企业标准
 */
public interface EnterpriseStandardAppService {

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
    PagedResultVo<StandardPoolQueryBo> queryStandardPool(EnterpriseStandardQueryCmd cmd);

    /**
     * 获取使用此标准企业
     *
     * @param cmd
     * @return
     */
    PagedResultVo<EnterpriseInfoModel> queryUsedEnterprise(UsedEnterpriseCmd cmd);

    /**
     * 通过企业标准id删除我的质量标准
     *
     * @param enterpriseStandardId
     */
    void delete(Long enterpriseStandardId);

    /**
     * 平台标准池标准添加到我的标准
     *
     * @param platformStandardUniqueCode
     * @return
     */
    Long add(String platformStandardUniqueCode);

    /**
     * 企业标准详情
     * @param standardDetailCmd
     * @return
     */
    StandardDetailBo standardDetailQuery(StandardDetailCmd standardDetailCmd);
}
