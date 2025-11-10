package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.pager.PagerModel;
import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.EnterpriseEquipment;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseListBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EquipmentListCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EquipmentUpdateCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.EnterpriseEquipmentMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.EnterpriseEquipmentService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * enterprise_equipment
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/23 09:56
 */
@Service("enterpriseEquipmentService")
public class EnterpriseEquipmentServiceImpl extends BaseService<EnterpriseEquipment,EnterpriseEquipmentMapper> implements EnterpriseEquipmentService {


    @Override
    @Transactional
    public Integer insertEquipmentInfo(EnterpriseEquipment enterpriseEquipment) {
        enterpriseEquipment.setCreateByEnterpriseId(LocalContext.getEid());
        enterpriseEquipment.setUpdateByEnterpriseId(LocalContext.getEid());
        enterpriseEquipment.setCreateByUserId(LocalContext.getUserId());
        enterpriseEquipment.setUpdateByUserId(LocalContext.getUserId());
        return this.getMapper().insert(enterpriseEquipment);
    }

    @Override
    public Page<EnterpriseListBo> queryEnterpriseList(EquipmentListCmd equipmentListCmd) {
        PageHelper.startPage(equipmentListCmd);
        return this.getMapper().queryEquipmentList(equipmentListCmd);
    }

    @Override
    public List<EnterpriseEquipment> queryEquipmentInfoList(EquipmentListCmd equipmentListCmd) {
        return this.getMapper().selectEnterpriseEquipmentList(equipmentListCmd);
    }

    @Override
    public Page<EnterpriseEquipment> queryEquipmentList(EquipmentListCmd equipmentListCmd) {
        PageHelper.startPage(equipmentListCmd);
        return this.getMapper().selectAllByCondition(equipmentListCmd);
    }

    @Override
    @Transactional
    public Integer updateEquipment(EquipmentUpdateCmd equipmentUpdateCmd){
        EnterpriseEquipment equipment = BeanMapperUtils.copyProperties(equipmentUpdateCmd,EnterpriseEquipment.class);
        equipment.setCreateByUserId(LocalContext.getUserId());
        equipment.setUpdateByUserId(LocalContext.getUserId());
        equipment.setPublishDate(DateUtil.parseToDate(equipmentUpdateCmd.getDate()));
        return this.getMapper().update(equipment);
    }


    @Override
    public List<EnterpriseEquipment> selectEquipmentList(List<Long> eidList) {
        return this.getMapper().selectEquipmentList(eidList);
    }

    @Override
    public List<EnterpriseEquipment> selectEquipmentsByEid(Long eid) {
        EnterpriseEquipment equipment = new EnterpriseEquipment();
        equipment.setEnterpriseId(eid);
        equipment.setDeleteFlag(YesOrNo._0.getCode());
        return this.getMapper().selectList(equipment);
    }
}