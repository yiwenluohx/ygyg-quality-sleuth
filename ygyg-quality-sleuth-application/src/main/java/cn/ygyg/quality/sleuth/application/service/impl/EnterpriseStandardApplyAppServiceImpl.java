package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.CustomerHandler;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.handler.UserInfoHandler;
import cn.ygyg.quality.sleuth.application.model.AttachmentModel;
import cn.ygyg.quality.sleuth.application.model.EnterpriseInfoModel;
import cn.ygyg.quality.sleuth.application.model.bo.EnterpriseStandardApplyAppPageBo;
import cn.ygyg.quality.sleuth.application.model.bo.EnterpriseStandardApplyDetailBo;
import cn.ygyg.quality.sleuth.application.model.cmd.EnterpriseStandardApplyFeedbackCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.EnterpriseStandardApplySubmitCmd;
import cn.ygyg.quality.sleuth.application.service.api.EnterpriseStandardApplyAppService;
import cn.ygyg.quality.sleuth.application.utils.no.FormNoSerialUtil;
import cn.ygyg.quality.sleuth.application.utils.no.FormNoTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.EnterpriseStandardApply;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandard;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.ApplyOptContent;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ApplyStandardListBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseStandardApplyPageBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.StandardApplyCountBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.StandardApplyQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EnterpriseStandardApplyPageCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.StandardApplyQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.service.api.EnterpriseStandardApplyOptService;
import cn.ygyg.quality.sleuth.core.domain.service.api.EnterpriseStandardApplyService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardService;
import cn.ygyg.user.client.dto.userinfo.vo.UserInfoDubboVO;
import com.github.pagehelper.Page;
import com.google.common.collect.Lists;
import com.sun.tools.doclets.formats.html.resources.standard;
import javafx.util.Pair;
import org.apache.commons.collections4.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 企业标准申请App 实现
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/11 10:26
 * @menu 企业标准申请App 实现
 */
@Service
public class EnterpriseStandardApplyAppServiceImpl implements EnterpriseStandardApplyAppService {

    /**
     * 日志
     */
    private final static Logger log = LoggerFactory.getLogger(EnterpriseStandardApplyAppServiceImpl.class);

    @Resource
    private EnterpriseStandardApplyService applyService;

    @Resource
    private CustomerHandler customerHandler;

    @Resource
    private GoodsDataHandler goodsDataHandler;

    @Resource
    private SnowflakeHandler snowflakeHandler;

    @Resource
    private UserInfoHandler userInfoHandler;

    @Resource
    private EnterpriseStandardApplyOptService applyOptService;

    @Resource
    private SleuthPlatformStandardService platformStandardService;


    @Override
    public PagedResultVo<EnterpriseStandardApplyAppPageBo> pageSearch(EnterpriseStandardApplyPageCmd cmd) {
        Page<EnterpriseStandardApplyPageBo> esaPage = this.applyService.pageSearch(cmd);
        if (esaPage.isEmpty()) {
            return PageConverter.pagedResult(cmd.getPageNum(), cmd.getPageSize());
        }
        List<EnterpriseStandardApplyPageBo> dataList = esaPage.getResult();
        // 企业ID
        List<Long> eidList = dataList.stream().map(EnterpriseStandardApplyPageBo::getCreateByEnterpriseId).collect(Collectors.toList());
        // 获取所有企业
        Map<Long, String> entNameMap = this.customerHandler.batchEntName(eidList);
        // 获取类目编码对应的名称
        List<String> categoryCodeList = dataList.stream().map(EnterpriseStandardApplyPageBo::getCategoryUniqueCode).collect(Collectors.toList());
        Map<String, String> categoryNamePathMap = this.goodsDataHandler.batchCategoryNamePath(categoryCodeList);
        // 转换对象
        return PageConverter.pagedResult(esaPage, (EnterpriseStandardApplyPageBo data) -> {
            EnterpriseStandardApplyAppPageBo result = BeanMapperUtils.copyProperties(data, EnterpriseStandardApplyAppPageBo.class);
            result.seteName(entNameMap.get(data.getCreateByEnterpriseId()));
            result.setCategoryNamePath(categoryNamePathMap.get(data.getCategoryUniqueCode()));
            result.setApplyUserId(data.getCreateByUserId());
            result.setEid(data.getCreateByEnterpriseId());
            return result;
        });
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void applySubmit(EnterpriseStandardApplySubmitCmd cmd) {
        // 查询名称
        EnterpriseStandardApply search = new EnterpriseStandardApply();
        search.setDeleteFlag(YesOrNo._0.getCode());
        search.setCreateByEnterpriseId(LocalContext.getEid());
        search.setApplyName(cmd.getApplyName());
        if (this.applyService.count(search) > 0) {
            throw new ServiceException("[" + cmd.getApplyName() + "]申请名称已经存在，请更换其他名称", Level.INFO);
        }
        EnterpriseStandardApply apply = BeanMapperUtils.copyProperties(cmd, EnterpriseStandardApply.class);
        long id = snowflakeHandler.nextId();
        apply.setEnterpriseStandardApplyId(id);
        apply.setApplyCode(FormNoSerialUtil.generateFormNo(FormNoTypeEnum.ENTERPRISE_STANDARD_APPLY_CODE));
        apply.setApplyType(1);
        apply.setApplyState(StandardApplyStateEnum.SUBMIT.getState());
        apply.setAttachment(JsonUtil.toJson(cmd.getAttachments()));
        apply.setCreateByUserId(LocalContext.getUserId());
        apply.setCreateByEnterpriseId(LocalContext.getEid());
        apply.setUpdateByUserId(LocalContext.getUserId());
        apply.setUpdateByEnterpriseId(LocalContext.getEid());
        // 获取用户信息
        UserInfoDubboVO user = this.userInfoHandler.getUserInfo(LocalContext.getUserId());
        apply.setApplyUserName(user.getRealUserName());
        apply.setApplyUserPhone(user.getPhoneNumber());
        this.applyService.insert(apply);
        // 插入操作
        this.applyOptSubmit(id, user.getUserId(), user.getRealUserName(), user.getPhoneNumber(), LocalContext.getEid());
    }

    /**
     * 操作提交
     *
     * @param esaId     企业标准申请ID
     * @param userId    用户ID
     * @param userName  用户名
     * @param userPhone 用户电话
     * @param eid       企业ID
     */
    private void applyOptSubmit(long esaId, long userId, String userName, String userPhone, long eid) {
        ApplyOptContent optc = new ApplyOptContent();
        optc.setTitle("申请单提交");
        optc.setUserName(userName);
        optc.setUserPhone(userPhone);
        optc.setOptSubject(customerHandler.entName(eid));
        optc.setOptTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        this.applyOptService.addOpt(StandardApplyOptTypeEnum.SUBMIT, JsonUtil.toJsonFilterNull(optc), esaId, userId, eid);
    }

    @Override
    public EnterpriseStandardApplyDetailBo applyDetail(Long applyId, Long eid) {
        EnterpriseStandardApply apply = this.applyService.selectById(applyId);
        if (apply == null || apply.getDeleteFlag().equals(YesOrNo._1.getCode()) || !apply.getCreateByEnterpriseId().equals(eid)) {
            throw new ServiceException("申请单不存在", Level.INFO);
        }
        EnterpriseStandardApplyDetailBo bo = BeanMapperUtils.copyProperties(apply, EnterpriseStandardApplyDetailBo.class);
        // 获取类目名称
        bo.setCategoryNamePath(this.goodsDataHandler.categoryNamePath(apply.getCategoryUniqueCode()));
        // 申请人ID
        bo.setApplyUserId(apply.getCreateByUserId());
        // 企业信息
        bo.setEid(apply.getCreateByEnterpriseId());
        bo.seteName(this.customerHandler.entName(apply.getCreateByEnterpriseId()));
        // 文件列表
        bo.setAttachmentList(JsonUtil.toList(apply.getAttachment(), AttachmentModel.class));
        // 操作日志 l->操作记录，r->反馈操作记录
        Pair<List<ApplyOptContent>, Optional<ApplyOptContent>> optPair = this.applyOptService.selectByEnterpriseStandardApplyId(applyId);
        bo.setApplyOptContents(optPair.getKey());
        // 获取标准
        Optional<ApplyOptContent> feedbackOpt = optPair.getValue();
        if (feedbackOpt.isPresent()) {
            ApplyOptContent feedback = feedbackOpt.get();
            bo.setStandardId(feedback.getStandardId());
            bo.setStandardName(feedback.getStandardName());
            bo.setStandardCode(feedback.getStandardCode());
        }
        return bo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchAccept(List<Long> esaIds) {
        List<EnterpriseStandardApply> applyList = this.applyService.selectList(esaIds);
        if (CollectionUtils.isEmpty(applyList)) return;
        // 组装数据，进行批量更新
        List<EnterpriseStandardApply> updateList = applyList.stream()
                .filter(f -> f.getApplyState().equals(StandardApplyStateEnum.SUBMIT.getState()))
                .map(a -> {
                    EnterpriseStandardApply apply = new EnterpriseStandardApply();
                    apply.setEnterpriseStandardApplyId(a.getEnterpriseStandardApplyId());
                    apply.setApplyState(StandardApplyStateEnum.ACCEPT.getState());
                    apply.setUpdateByUserId(LocalContext.getUserId());
                    apply.setUpdateByEnterpriseId(LocalContext.getEid());
                    return apply;
                }).collect(Collectors.toList());

        if (updateList.isEmpty()) {
            return;
        }
        this.applyService.updateList(updateList);
        // 进行操作日志插入
        UserInfoDubboVO user = this.userInfoHandler.getUserInfo(LocalContext.getUserId());
        this.applyBatchOptAccept(updateList, user.getUserId(), user.getRealUserName(), user.getPhoneNumber(), LocalContext.getEid());
    }

    /**
     * 批量操作受理
     *
     * @param applyList 企业标准申请列表
     * @param userId    用户ID
     * @param userName  用户名
     * @param userPhone 用户电话
     * @param eid       企业ID
     */
    private void applyBatchOptAccept(List<EnterpriseStandardApply> applyList, long userId, String userName, String userPhone, long eid) {
        // 组装数据
        String optTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        List<Pair<Long, String>> insertList = applyList.stream().map(a -> {
            ApplyOptContent optc = new ApplyOptContent();
            optc.setTitle("申请单受理");
            optc.setUserName(userName);
            optc.setUserPhone(userPhone);
            optc.setOptSubject("平台运营");
            optc.setOptTime(optTime);
            return new Pair<Long, String>(a.getEnterpriseStandardApplyId(), JsonUtil.toJsonFilterNull(optc));
        }).collect(Collectors.toList());
        // 批量插入
        this.applyOptService.batchAddOpt(StandardApplyOptTypeEnum.ACCEPT, insertList, userId, eid);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void feedback(EnterpriseStandardApplyFeedbackCmd cmd) {
        EnterpriseStandardApply apply = this.applyService.selectById(cmd.getApplyId());
        if (apply == null || apply.getApplyState().equals(StandardApplyStateEnum.SUBMIT.getState())) {
            throw new ServiceException("受理单据不存在或还未受理", Level.INFO);
        }
        if (apply.getApplyState().equals(StandardApplyStateEnum.FEEDBACK.getState())) {
            throw new ServiceException("单据已经反馈，请忽再次反馈", Level.INFO);
        }
        // 如果标准不为空，则验证标准是否存在
        String standardCode = null;
        String standardName = null;
        if (cmd.getStandardId() != null && cmd.getStandardId() > 0) {
            SleuthPlatformStandard standard = this.platformStandardService.selectById(cmd.getStandardId());
            if (standard == null) {
                throw new ServiceException("引用标准不能存在", Level.INFO);
            }
            standardCode = standard.getPlatformStandardUniqueCode();
            standardName = standard.getStandardName();
        }
        EnterpriseStandardApply update = new EnterpriseStandardApply();
        update.setEnterpriseStandardApplyId(cmd.getApplyId());
        update.setApplyState(StandardApplyStateEnum.FEEDBACK.getState());
        update.setUpdateByUserId(LocalContext.getUserId());
        update.setUpdateByEnterpriseId(LocalContext.getEid());
        // 进行反馈状态操作，如果成功，则添加操作日志
        if (this.applyService.update(update) > 0) {
            // 获取用户信息
            UserInfoDubboVO user = this.userInfoHandler.getUserInfo(LocalContext.getUserId());
            this.applyOptFeedback(cmd, standardCode, standardName, user.getUserId(), user.getRealUserName(), user.getPhoneNumber(), LocalContext.getEid());
        }
    }

    @Override
    public PagedResultVo<StandardApplyQueryBo> queryStandardApply(StandardApplyQueryCmd cmd) {
        Page<StandardApplyQueryBo> applyBos = applyService.queryStandardApply(cmd);
        if (applyBos.isEmpty()) return PageConverter.pagedResult(cmd.getPageNum(), cmd.getPageSize());
        List<StandardApplyQueryBo> applyRes = applyBos.getResult();
        List<Long> eidList = applyRes.stream().map(StandardApplyQueryBo::getApplyEid).collect(Collectors.toList());
        // 获取所有企业
        Map<Long, String> entNameMap = this.customerHandler.batchEntName(eidList);
        // 获取类目编码对应的名称
        List<String> categoryCodeList = applyRes.stream().map(StandardApplyQueryBo::getCategoryUniqueCode).collect(Collectors.toList());
        Map<String, String> categoryNamePathMap = this.goodsDataHandler.batchCategoryNamePath(categoryCodeList);
        applyBos.forEach(k -> {
            k.setApplyEName(entNameMap.get(k.getApplyEid()));
            k.setCategoryNamePath(categoryNamePathMap.get(k.getCategoryUniqueCode()));
            k.setApplyTypeText(StandardApplyTypeEnum.STANDAARDSOURCE_MAP.get(k.getApplyType()));
            k.setStateText(StandardApplyStateEnum.STANDAARDSOURCE_MAP.get(k.getState()));
        });
        StandardApplyCountBo countBo = new StandardApplyCountBo(applyService.getToBeAcceptedNum(), applyService.getToBeFedBackNum());
        return PageConverter.pagedResult(applyBos, cmd.getPageNum(), cmd.getPageSize(), countBo);
    }

    /**
     * 操作反馈
     *
     * @param content      操作内容
     * @param standardCode
     * @param standardName
     * @param userId       用户ID
     * @param userName     用户名
     * @param userPhone    用户电话
     * @param eid          企业ID
     */
    private void applyOptFeedback(EnterpriseStandardApplyFeedbackCmd content, String standardCode, String standardName, long userId, String userName, String userPhone, long eid) {
        ApplyOptContent optc = new ApplyOptContent();
        optc.setTitle("申请单反馈");
        optc.setUserName(userName);
        optc.setUserPhone(userPhone);
        optc.setOptSubject("平台运营");
        optc.setOptTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        optc.setFeedbackType(content.getFeedbackType());
        optc.setFeedbackMsg(content.getFeedbackMsg());
        optc.setStandardId(content.getStandardId());
        optc.setStandardCode(standardCode);
        optc.setStandardName(standardName);
        this.applyOptService.addOpt(StandardApplyOptTypeEnum.FEEDBACK, JsonUtil.toJsonFilterNull(optc), content.getApplyId(), userId, eid);
    }

    @Override
    public List<EnterpriseInfoModel> applyEnterpriseList() {
        List<Long> eIds = this.applyService.applyEnterpriseIdList();
        if (CollectionUtils.isEmpty(eIds)) {
            return Lists.newArrayList();
        }
        // 通过企业ID获取对应的企业信息
        Map<Long, String> entNameMap = this.customerHandler.batchEntName(eIds);
        // 转换返回
        return eIds.stream().map(eid -> {
            EnterpriseInfoModel ei = new EnterpriseInfoModel();
            ei.setEnterpriseId(eid);
            ei.setEnterpriseName(entNameMap.get(eid));
            return ei;
        }).collect(Collectors.toList());
    }

    @Override
    public Pair<Integer, Integer> findSubmitAndAcceptStateCount() {
        EnterpriseStandardApply entity = new EnterpriseStandardApply();
        entity.setDeleteFlag(YesOrNo._0.getCode());

        // 获取未受理的
        entity.setApplyState(StandardApplyStateEnum.SUBMIT.getState());
        Integer notAcceptCount = this.applyService.count(entity);
        // 获取未反馈的
        entity.setApplyState(StandardApplyStateEnum.ACCEPT.getState());
        Integer notFeedbackCount = this.applyService.count(entity);
        return new Pair<>(notAcceptCount == null ? 0 : notAcceptCount, notFeedbackCount == null ? 0 : notFeedbackCount);
    }

    @Override
    public List<ApplyStandardListBo> selectApplyStandards(Long eid, String categoryUniqueCode) {
        List<ApplyStandardListBo> applyList = Lists.newArrayList();
        List<SleuthPlatformStandard> applies = this.platformStandardService.selectStandardList(eid, categoryUniqueCode);
        if (CollectionUtils.isEmpty(applies)) return applyList;
        applies.forEach(k -> applyList.add(new ApplyStandardListBo(k.getPlatformStandardId(), k.getStandardName())));
        return applyList;
    }
}
