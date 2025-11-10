package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.OperationItemBo;
import cn.ygyg.quality.sleuth.application.model.bo.OperationDetailBo;
import cn.ygyg.quality.sleuth.application.model.bo.OperationSearchBo;
import cn.ygyg.quality.sleuth.application.model.bo.ProjectItemBo;
import cn.ygyg.quality.sleuth.application.model.cmd.OperationDetailCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.OperationSearchCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.ProjectItemQueryCmd;

import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/28 9:54
 * @menu
 */
public interface OperationAppService {
    /**
     * 运营阶段一级列表
     * @param operationSearchCmd
     * @return
     */
    PagedResultVo<OperationSearchBo> operationSearch(OperationSearchCmd operationSearchCmd);

    /**
     * 运营阶段二级列表
     * @param projectItemQueryCmd
     * @return
     */
    List<ProjectItemBo> projectItemQuery(ProjectItemQueryCmd projectItemQueryCmd);

    /**
     * 运营阶段三级列表
     * @param projectItemQueryCmd
     * @return
     */
    PagedResultVo<OperationItemBo> projectItemInfoSearch(ProjectItemQueryCmd projectItemQueryCmd);

    /**
     * 详情基本信息
     * @param operationDetailCmd
     * @return
     */
    OperationDetailBo queryOperationDetail(OperationDetailCmd operationDetailCmd);

    /**
     * 运营阶段详情三级列表
     * @param projectItemQueryCmd
     * @return
     */
    PagedResultVo<OperationItemBo> detailItemInfoSearch(ProjectItemQueryCmd projectItemQueryCmd);
}
