package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.EnterpriseEquipmentInfoBo;
import cn.ygyg.quality.sleuth.application.model.bo.EnterpriseEquipmentListBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EquipmentListCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.EquipmentManageCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EquipmentUpdateCmd;

/**
 * 设备管理
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/23 12:05
 * @menu 设备管理
 */
public interface EnterpriseEquipmentAppService {
    /**
     * 设备添加
     *
     * @param equipmentManageCmd
     * @return
     */
    Long insertInfo(EquipmentManageCmd equipmentManageCmd);

    /**
     * 设备详情
     *
     * @param enterpriseEquipmentId
     * @return
     */
    EnterpriseEquipmentInfoBo details(Long enterpriseEquipmentId);

    /**
     * 平台运营 企业设备管理列表
     *
     * @param equipmentListCmd
     * @return
     */
    PagedResultVo<EnterpriseEquipmentListBo> queryEquipmentList(EquipmentListCmd equipmentListCmd);

    /**
     * 设备信息详情列表 （带模糊查询）
     * @param equipmentListCmd
     * @return
     */
    PagedResultVo<EnterpriseEquipmentInfoBo> queryEnterpriseEquipment(EquipmentListCmd equipmentListCmd);
    /**
     * 更新设备信息
     * @param equipmentUpdateCmd
     * @return
     */
    Integer updateEquipmentInfo(EquipmentUpdateCmd equipmentUpdateCmd);
}
