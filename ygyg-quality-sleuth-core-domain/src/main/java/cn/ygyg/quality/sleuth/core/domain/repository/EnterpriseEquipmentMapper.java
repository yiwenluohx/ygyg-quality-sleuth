package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.EnterpriseEquipment;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseListBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EquipmentListCmd;
import com.github.pagehelper.Page;

import java.util.List;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * enterprise_equipment
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/23 09:56
 */
public interface EnterpriseEquipmentMapper extends Mapper<EnterpriseEquipment> {
    /**
     * 查询企业下设备量信息
     * @return
     */
    Page<EnterpriseListBo> queryEquipmentList(EquipmentListCmd equipmentListCmd);

    /**
     * 查询设备信息列表
     * @param equipmentListCmd
     * @return
     */
    List<EnterpriseEquipment> selectEnterpriseEquipmentList(EquipmentListCmd equipmentListCmd);

    /**
     * 按条件查询
     * @param equipmentListCmd
     * @return
     */
    Page<EnterpriseEquipment> selectAllByCondition(EquipmentListCmd equipmentListCmd);
    /**
     * 根据企业idList查询所有设备信息
     * @param eidList
     * @return
     */
    List<EnterpriseEquipment> selectEquipmentList(@Param("eidList") List<Long> eidList);
}