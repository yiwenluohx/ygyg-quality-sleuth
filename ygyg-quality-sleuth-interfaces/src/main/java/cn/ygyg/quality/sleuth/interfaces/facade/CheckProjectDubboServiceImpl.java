package cn.ygyg.quality.sleuth.interfaces.facade;

import cn.quality.framework.core.utils.Resp;
import cn.ygyg.quality.sleuth.client.dto.CheckProjectItemCountDto;
import cn.ygyg.quality.sleuth.client.service.CheckProjectDubboService;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeLevelEnum;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeSettingScopeEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectNodeSetting;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectNodeSettingService;
import com.google.common.collect.Lists;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.dubbo.config.annotation.DubboService;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 实例dubbo实现类
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/14 21:17
 * @menu 实例dubbo实现类
 */
@DubboService
public class CheckProjectDubboServiceImpl implements CheckProjectDubboService {


    @Resource
    private SleuthCheckProjectNodeSettingService nodeSettingService;

    @Override
    public RdfaResult<ArrayList<CheckProjectItemCountDto>> querySingleProdItemCount(List<Long> projectIds) {
        if (CollectionUtils.isEmpty(projectIds)) return Resp.ok(Lists.newArrayList());
        // 查询所有
        List<SleuthCheckProjectNodeSetting> nodes = this.nodeSettingService.listByProjectIds(projectIds);
        if (CollectionUtils.isEmpty(nodes)) {
            return Resp.ok(projectIds.stream().map(x -> new CheckProjectItemCountDto(x, 0L)).collect(Collectors.toList()));
        }
        // 过滤只使用质控项、范围是单品的
        Map<Long, Long> countGroup = nodes.stream()
                .filter(f -> f.getNodeLevel().equals(PlanNodeLevelEnum.LEVEL_2.getLevel()))
                .filter(f -> f.getNodeScope().equals(PlanNodeSettingScopeEnum.ENN_CODE.getCode()))
                .collect(Collectors.groupingBy(g -> g.getProjectId(), Collectors.counting()));
        // 进行计算
        return Resp.ok(projectIds.stream().map(x -> new CheckProjectItemCountDto(x, countGroup.get(x))).collect(Collectors.toList()));
    }
}
