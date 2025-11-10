package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.ygyg.data.yard.trace.client.dto.vo.IotQualityDataProcessVo;
import cn.ygyg.quality.sleuth.application.handler.IotDataProcessHandler;
import cn.ygyg.quality.sleuth.application.model.bo.IotDataModelBo;
import cn.ygyg.quality.sleuth.application.model.bo.IotNodeInfoBo;
import cn.ygyg.quality.sleuth.application.model.cmd.DataModelCmd;
import cn.ygyg.quality.sleuth.application.service.api.SupplierMonitorAppService;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeLevelEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainProjectProductionBatchRel;
import cn.ygyg.quality.sleuth.core.domain.entity.EnterpriseEquipment;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectIotNode;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ItemRelDataBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProjectBatchBo;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckItemTaskService;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainProjectProductionBatchRelService;
import cn.ygyg.quality.sleuth.core.domain.service.api.EnterpriseEquipmentService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectIotNodeService;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/12/15 16:40
 * @menu
 */
@Service
public class SupplierMonitorAppServiceImpl implements SupplierMonitorAppService {

    @Autowired
    private SleuthCheckProjectIotNodeService projectIotNodeService;

    @Autowired
    private EnterpriseEquipmentService enterpriseEquipmentService;

    @Autowired
    private IotDataProcessHandler dataProcessHandler;

    @Autowired
    private BrainProjectProductionBatchRelService batchRelService;

    @Autowired
    private BrainCheckItemTaskService taskService;

    @Value("#{${iot.class.image.url:{}}}")
    private Map<String, String> imageUrlMap;

    @Override
    public List<IotNodeInfoBo> queryIotInfo(Long projectId) {
        //询物联设备节点
        List<SleuthCheckProjectIotNode> iotNodeList = projectIotNodeService.queryIotNodeByProjectId(projectId);
        //先封装场景
        List<IotNodeInfoBo> nodeInfoBoList = BeanMapperUtils.copyProperties(iotNodeList.stream().filter(x ->
                PlanNodeLevelEnum.LEVEL_0.getLevel() == x.getIotNodeLevel()).collect(Collectors.toList()), IotNodeInfoBo.class);
        //再查询设备信息
        List<SleuthCheckProjectIotNode> iotCods = iotNodeList.stream().filter(x ->
                PlanNodeLevelEnum.LEVEL_1.getLevel() == x.getIotNodeLevel()).collect(Collectors.toList());

        //设备有那些实测值
        List<SleuthCheckProjectIotNode> qCodes = iotNodeList.stream().filter(x ->
                PlanNodeLevelEnum.LEVEL_2.getLevel() == x.getIotNodeLevel()).collect(Collectors.toList());


        Map<Long, String> map = Maps.newHashMap();
        iotCods.stream().forEach(it -> {
            SleuthCheckProjectIotNode sleuthCheckProjectIotNode = qCodes.stream().filter(s ->
                    it.getIotNodeId().equals(s.getParentNodeId())).findFirst().orElse(null);
            if (sleuthCheckProjectIotNode != null) {
                map.put(Long.parseLong(it.getBizCode()), sleuthCheckProjectIotNode.getBizCode());
            }
        });

        List<Long> equipmentIdList = iotCods.stream().map(x ->
                Long.parseLong(x.getBizCode())).distinct().collect(Collectors.toList());


        List<EnterpriseEquipment> enterpriseEquipments = CollectionUtils.isEmpty(equipmentIdList) ? Lists.newArrayList()
                : enterpriseEquipmentService.selectList(equipmentIdList);

        Map<Long, EnterpriseEquipment> equipmentMap = enterpriseEquipments.stream().collect(Collectors.toMap(x ->
                x.getEnterpriseEquipmentId(), x -> x));
        //再封装设备
        nodeInfoBoList.forEach(x -> {
            List<SleuthCheckProjectIotNode> iotNodes = iotNodeList.stream().filter(s ->
                    x.getIotNodeId().equals(s.getParentNodeId())).collect(Collectors.toList());
            if (CollectionUtils.isNotEmpty(iotNodes)) {
                x.setIotInfoList(BeanMapperUtils.copyProperties(iotNodes, IotNodeInfoBo.IotInfo.class));
            }

            x.getIotInfoList().forEach(z -> {
                EnterpriseEquipment enterpriseEquipment = equipmentMap.get(Long.parseLong(z.getBizCode()));
                if (enterpriseEquipment != null) {
                    z.setEquipmentName(enterpriseEquipment.getEquipmentName());
                    z.setIpAddress(enterpriseEquipment.getIpAddress());
                    z.setMacCode(enterpriseEquipment.getMacCode());
                    z.setConditionCode(enterpriseEquipment.getMacCode());
                    if (imageUrlMap != null) {
                        z.setImageUrl(imageUrlMap.get(enterpriseEquipment.getEquipmentClassifyCode()));
                    }
                }
            });
        });
        return nodeInfoBoList;
    }

    @Override
    public List<IotDataModelBo> queryDataModel(DataModelCmd param) {
        List<IotQualityDataProcessVo> iotQualityDataProcessVos = dataProcessHandler.getIotQualityDataProcessDubboService(param.getCategoryCode(), param.getCheckCode());
        List<IotDataModelBo> iotDataModelBos = BeanMapperUtils.copyProperties(iotQualityDataProcessVos, IotDataModelBo.class);
        return iotDataModelBos;
    }

    @Override
    public List<ProjectBatchBo> queryProjectBatch(Long projectId) {
        List<BrainProjectProductionBatchRel> batchRels = batchRelService.queryByProjectIdList(Lists.newArrayList(projectId));
        if (CollectionUtils.isEmpty(batchRels)) return Lists.newArrayList();
        List<ProjectBatchBo> batchBos = Lists.newArrayList();
        batchRels.stream().forEach(k -> batchBos.add(new ProjectBatchBo(k.getProjectId(), k.getProductionBatchId(), k.getBatchNo())));
        return batchBos;
    }

    @Override
    public ItemRelDataBo relData(Long projectId, List<Long> productionBatchIds, Long eId) {
        return taskService.relData(projectId, productionBatchIds, eId);
    }

}
