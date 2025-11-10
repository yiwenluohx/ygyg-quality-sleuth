package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckTemplate;
import cn.ygyg.quality.sleuth.core.domain.model.bo.IndustryTemplateQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.IndustryTemplateQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckTemplateMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckTemplateService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * sleuth_check_template
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/23 09:56
 */
@Service("sleuthCheckTemplateService")
public class SleuthCheckTemplateServiceImpl extends BaseService<SleuthCheckTemplate, SleuthCheckTemplateMapper> implements SleuthCheckTemplateService {


    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateNotDel(SleuthCheckTemplate sct) {
        SleuthCheckTemplate notDel = this.selectById(sct.getTemplateId());
        if (notDel != null && YesOrNo._0.getCode().equals(notDel.getDeleteFlag())) {
            return this.update(sct);
        }
        return 0;
    }
    @Override
    public Page<IndustryTemplateQueryBo> queryTempWithPage(IndustryTemplateQueryCmd cmd) {
        PageHelper.startPage(cmd.getPageNum(), cmd.getPageSize());
        return this.getMapper().queryTempWithPage(cmd);
    }
}