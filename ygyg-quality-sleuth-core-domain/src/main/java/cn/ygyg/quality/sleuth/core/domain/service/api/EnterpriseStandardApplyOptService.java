package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.common.enums.StandardApplyOptTypeEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.EnterpriseStandardApplyOpt;
import cn.ygyg.quality.sleuth.core.domain.model.ApplyOptContent;
import javafx.util.Pair;

import java.util.List;
import java.util.Optional;

/**
 * enterprise_standard_apply_opt
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/11 10:03
 */
public interface EnterpriseStandardApplyOptService extends IBaseService<EnterpriseStandardApplyOpt> {

    /**
     * 添加操作
     *
     * @param type    类型
     * @param content 内容
     * @param esaId   企业标准申请ID
     * @param userId  用户ID
     * @param eid     企业ID
     */
    void addOpt(StandardApplyOptTypeEnum type, String content, Long esaId, Long userId, Long eid);

    /**
     * 批量添加操作
     *
     * @param type     类型
     * @param contents 标准ID和内容 left -> 企业标准申请ID right -> 操作内容
     * @param userId   用户Id
     * @param eid      企业ID
     */
    void batchAddOpt(StandardApplyOptTypeEnum type, List<Pair<Long, String>> contents, Long userId, Long eid);

    /**
     * 根据企业标准申请ID获取操作记录
     * left     -> 操作内容
     * right    -> 反馈操作对象
     *
     * @param esaId esa id
     * @return {@link Pair}<{@link List}<{@link ApplyOptContent}>, {@link Optional}<{@link ApplyOptContent}>>
     */
    Pair<List<ApplyOptContent>, Optional<ApplyOptContent>> selectByEnterpriseStandardApplyId(Long esaId);
}