package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.CategoryBaseBo;
import cn.ygyg.quality.sleuth.application.model.bo.GoodsBatchProjectItemBo;
import cn.ygyg.quality.sleuth.application.model.cmd.HandleSampleItemCmd;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.GoodsBatchInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ItemSampleSearchBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ItemSampleSearchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ProBatchSearchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.TaskItemQueryCmd;

import java.util.List;

public interface QualityCenterAppService {
    List<CategoryBaseBo> projectCategoryList(Long enterpriseId);

    PagedResultVo<GoodsBatchInfoBo> search(ProBatchSearchCmd searchCmd);

    List<GoodsBatchProjectItemBo> projectItem(TaskItemQueryCmd queryCmd);

    PagedResultVo<ItemSampleSearchBo> searchSampleList(ItemSampleSearchCmd searchCmd);

    void handle(HandleSampleItemCmd sampleItemCmd);

    List<EnterpriseInfoBo> selectAllEnterprise(String categoryUniqueCode);

    List<EnterpriseInfoBo> selectAllProjectEnterprise();
}
