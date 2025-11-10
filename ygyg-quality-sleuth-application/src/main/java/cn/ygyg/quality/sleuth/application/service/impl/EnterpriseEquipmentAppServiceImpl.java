package cn.ygyg.quality.sleuth.application.service.impl;

import cn.hutool.poi.excel.cell.CellSetter;
import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.utils.DateUtils;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.EnterpriseHandler;
import cn.ygyg.quality.sleuth.application.model.bo.EnterpriseEquipmentInfoBo;
import cn.ygyg.quality.sleuth.application.model.bo.EnterpriseEquipmentListBo;
import cn.ygyg.quality.sleuth.common.enums.EquipmentTypeEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EquipmentListCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.EquipmentManageCmd;
import cn.ygyg.quality.sleuth.application.service.api.EnterpriseEquipmentAppService;
import cn.ygyg.quality.sleuth.core.domain.entity.EnterpriseEquipment;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseListBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EquipmentUpdateCmd;
import cn.ygyg.quality.sleuth.core.domain.service.api.EnterpriseEquipmentService;
import cn.ygyg.user.client.dto.enterprise.vo.EnterpriseIdNameDubboVO;
import com.github.pagehelper.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 设备管理实现类
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/23 12:06
 * @menu 设备管理实现类
 */
@Service
public class EnterpriseEquipmentAppServiceImpl implements EnterpriseEquipmentAppService {

    @Autowired
    private SnowflakeHandler snowflakeHandler;
    @Autowired
    private EnterpriseEquipmentService enterpriseEquipmentService;
    @Autowired
    private EnterpriseHandler enterpriseHandler;

    @Override
    public Long insertInfo(EquipmentManageCmd equipmentManageCmd) {

        EnterpriseEquipment enterpriseEquipment = BeanMapperUtils.copyProperties(equipmentManageCmd, EnterpriseEquipment.class);
        enterpriseEquipment.setPublishDate(DateUtil.parseToDate(equipmentManageCmd.getDate()));
        enterpriseEquipment.setEnterpriseEquipmentId(snowflakeHandler.nextId());
        //获取企业名称
        enterpriseEquipment.setEnterpriseName(enterpriseHandler.getEntName(enterpriseEquipment.getEnterpriseId()));
        //判断设备编号是否重复
        queryRepeatByequipmentCode(enterpriseEquipment.getEquipmentCode(),enterpriseEquipment.getEnterpriseId());
        enterpriseEquipmentService.insertEquipmentInfo(enterpriseEquipment);
        //添加完成后 返回设备主键ID
        return enterpriseEquipment.getEnterpriseEquipmentId();
    }

    /**
     * 根据设备编码，企业ID查重
     *
     * @param equipmentCode
     * @return
     */
    private void queryRepeatByequipmentCode(String equipmentCode,Long eid) {
        EnterpriseEquipment enterpriseEquipment = new EnterpriseEquipment();
        enterpriseEquipment.setEquipmentCode(equipmentCode);
        enterpriseEquipment.setEnterpriseId(eid);
        if (null != enterpriseEquipmentService.selectOne(enterpriseEquipment)) {
            throw new ServiceException("设备编码重复");
        }
    }


    @Override
    public EnterpriseEquipmentInfoBo details(Long enterpriseEquipmentId) {
        //根据主键ID查询设备详情
        EnterpriseEquipment equipment = new EnterpriseEquipment();
        equipment.setEnterpriseEquipmentId(enterpriseEquipmentId);
        EnterpriseEquipment enterpriseEquipment = enterpriseEquipmentService.selectOne(equipment);
        EnterpriseEquipmentInfoBo equipmentInfoBo = BeanMapperUtils.copyProperties(enterpriseEquipment, EnterpriseEquipmentInfoBo.class);
        equipmentInfoBo.setDate(DateUtil.getFormatDate(enterpriseEquipment.getPublishDate(), DateUtils.FMT_DEFAULT_DATA));
        return equipmentInfoBo;
    }

    @Override
    public PagedResultVo<EnterpriseEquipmentListBo> queryEquipmentList(EquipmentListCmd equipmentListCmd) {
        //获取 以企业为维度的设备列表信息
        Page<EnterpriseListBo> enterpriseListBos = enterpriseEquipmentService.queryEnterpriseList(equipmentListCmd);
        List<EnterpriseEquipmentListBo> listBos = BeanMapperUtils.copyProperties(enterpriseListBos, EnterpriseEquipmentListBo.class);

        //查询设备列表
        List<EnterpriseEquipment> enterpriseEquipmentList = enterpriseEquipmentService.queryEquipmentInfoList(equipmentListCmd);
        List<EnterpriseEquipmentInfoBo> enterpriseEquipmentInfoBos = BeanMapperUtils.copyProperties(enterpriseEquipmentList, EnterpriseEquipmentInfoBo.class);
        enterpriseEquipmentInfoBos.stream().forEach(x -> x.setDate(DateUtil.getFormatDate(x.getPublishDate(), DateUtils.FMT_DEFAULT_DATA)));
        //设置企业下设备详情列表
        for (EnterpriseEquipmentListBo x : listBos) {
            //得到该企业下设备列表
            List<EnterpriseEquipmentInfoBo> equipmentInfoBos = enterpriseEquipmentInfoBos.stream().filter(a -> a.getEnterpriseId().equals(x.getEnterpriseId())).collect(Collectors.toList());
            x.setEnterpriseEquipmentList(equipmentInfoBos);
        }
        PagedResultVo<EnterpriseEquipmentListBo> pagedResultVo = new PagedResultVo<>(enterpriseListBos, listBos);
        return pagedResultVo;
    }

    @Override
    public PagedResultVo<EnterpriseEquipmentInfoBo> queryEnterpriseEquipment(EquipmentListCmd equipmentListCmd) {
        equipmentListCmd.setEnterpriseId(LocalContext.getEid());
        //查询该企业下 所有设备
        Page<EnterpriseEquipment> enterpriseEquipments = enterpriseEquipmentService.queryEquipmentList(equipmentListCmd);
        List<EnterpriseEquipmentInfoBo> listBos = BeanMapperUtils.copyProperties(enterpriseEquipments, EnterpriseEquipmentInfoBo.class);
        listBos.stream().forEach(x -> x.setDate(DateUtil.getFormatDate(x.getPublishDate(), DateUtils.FMT_DEFAULT_DATA)));
        PagedResultVo<EnterpriseEquipmentInfoBo> pagedResultVo = new PagedResultVo<>(enterpriseEquipments, listBos);
        return pagedResultVo;
    }

    @Override
    public Integer updateEquipmentInfo(EquipmentUpdateCmd equipmentUpdateCmd) {
        //供应商添加时身份判断
        if (EquipmentTypeEnum.ENTERPEISE.getCode() == equipmentUpdateCmd.getEquipmentType()) {
            judgeSupplier(equipmentUpdateCmd.getEnterpriseEquipmentId());
        }
        return enterpriseEquipmentService.updateEquipment(equipmentUpdateCmd);
    }

    /**
     * 判断供应商身份
     *
     * @param enterpriseEquipmentId
     * @return
     */
    private void judgeSupplier(Long enterpriseEquipmentId) {
        EnterpriseEquipment enterpriseEquipment = new EnterpriseEquipment();
        enterpriseEquipment.setEnterpriseEquipmentId(enterpriseEquipmentId);
        if (!LocalContext.getEid().equals(enterpriseEquipmentService.selectOne(enterpriseEquipment).getEnterpriseId())) {
            throw new ServiceException("当前身份不符，无法进行修改");
        }
    }
}
