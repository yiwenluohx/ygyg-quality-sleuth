package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.ygyg.quality.sleuth.common.enums.StandardApplyOptTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.EnterpriseStandardApplyOpt;
import cn.ygyg.quality.sleuth.core.domain.model.ApplyOptContent;
import cn.ygyg.quality.sleuth.core.domain.repository.EnterpriseStandardApplyOptMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.EnterpriseStandardApplyOptService;
import cn.quality.framework.mybatis.service.impl.BaseService;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Lists;
import javafx.util.Pair;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * enterprise_standard_apply_opt
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/11 10:03
 */
@Service("enterpriseStandardApplyOptService")
public class EnterpriseStandardApplyOptServiceImpl extends BaseService<EnterpriseStandardApplyOpt, EnterpriseStandardApplyOptMapper> implements EnterpriseStandardApplyOptService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addOpt(StandardApplyOptTypeEnum type, String content, Long esaId, Long userId, Long eid) {
        EnterpriseStandardApplyOpt opt = new EnterpriseStandardApplyOpt();
        opt.setOptType(type.getType());
        opt.setOptContent(content);
        opt.setEnterpriseStandardApplyId(esaId);
        opt.setCreateByUserId(userId);
        opt.setCreateByEnterpriseId(eid);
        opt.setDeleteFlag(YesOrNo._0.getCode());
        this.insert(opt);
    }

    @Override
    public void batchAddOpt(StandardApplyOptTypeEnum type, List<Pair<Long, String>> contents, Long userId, Long eid) {
        List<EnterpriseStandardApplyOpt> opts = contents.stream().map(c -> {
            EnterpriseStandardApplyOpt opt = new EnterpriseStandardApplyOpt();
            opt.setOptType(type.getType());
            opt.setEnterpriseStandardApplyId(c.getKey());
            opt.setOptContent(c.getValue());
            opt.setCreateByUserId(userId);
            opt.setCreateByEnterpriseId(eid);
            opt.setDeleteFlag(YesOrNo._0.getCode());
            return opt;
        }).collect(Collectors.toList());
        // 批量插入
        this.insertList(opts);
    }

    @Override
    public Pair<List<ApplyOptContent>, Optional<ApplyOptContent>> selectByEnterpriseStandardApplyId(Long esaId) {
        EnterpriseStandardApplyOpt opt = new EnterpriseStandardApplyOpt();
        opt.setEnterpriseStandardApplyId(esaId);
        opt.setDeleteFlag(YesOrNo._0.getCode());
        List<EnterpriseStandardApplyOpt> opts = this.selectList(opt);
        if (CollectionUtils.isEmpty(opts)) {
            return new Pair<>(Lists.newArrayList(), null);
        }
        // 获取反馈的内容
        Optional<ApplyOptContent> feedback = opts.stream()
                .filter(f -> f.getOptType().equals(StandardApplyOptTypeEnum.FEEDBACK.getType()))
                .map(x -> JSON.parseObject(x.getOptContent(), ApplyOptContent.class)).findFirst();
        // 转换列表
        List<ApplyOptContent> contents = opts.stream().sorted(Comparator.comparing(EnterpriseStandardApplyOpt::getOptId).reversed())
                .map(x -> JSON.parseObject(x.getOptContent(), ApplyOptContent.class)).collect(Collectors.toList());

        return new Pair<>(contents, feedback);
    }
}