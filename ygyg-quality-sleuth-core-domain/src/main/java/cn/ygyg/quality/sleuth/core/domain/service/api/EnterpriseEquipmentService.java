package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.core.pager.PagerModel;
import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.EnterpriseEquipment;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseListBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EquipmentListCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EquipmentUpdateCmd;
import com.github.pagehelper.Page;

import java.util.List;


/**
 * enterprise_equipment
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/23 09:56
 */
public interface EnterpriseEquipmentService extends IBaseService<EnterpriseEquipment> {
    /**
     * 添加新的设备信息
     *
     * @param enterpriseEquipment
     * @return
     */
    Integer insertEquipmentInfo(EnterpriseEquipment enterpriseEquipment);

    /**
     * 查询每个公司的设备量信息列表
     *
     * @return
     */
    Page<EnterpriseListBo> queryEnterpriseList(EquipmentListCmd equipmentListCmd);

    /**
     * 查询设备信息列表
     *
     * @param equipmentListCmd
     * @return
     */
    List<EnterpriseEquipment> queryEquipmentInfoList(EquipmentListCmd equipmentListCmd);

    /**
     * 查询设备信息列表(分页)
     *
     * @param equipmentListCmd
     * @return
     */
    Page<EnterpriseEquipment> queryEquipmentList(EquipmentListCmd equipmentListCmd);

    /**
     * 更新设备信息
     *
     * @param equipmentUpdateCmd
     * @return
     */
    Integer updateEquipment(EquipmentUpdateCmd equipmentUpdateCmd);

    /**
     * 根据企业idList查询所有设备信息
     *
     * @param eidList
     * @return
     */
    List<EnterpriseEquipment> selectEquipmentList(List<Long> eidList);

    /**
     * 根据企业id查询该企业设备信息（与上一个selectEquipmentList方法有区别）
     *
     * @param eid
     * @return
     */
    List<EnterpriseEquipment> selectEquipmentsByEid(Long eid);
}