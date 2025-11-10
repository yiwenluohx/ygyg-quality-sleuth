package cn.ygyg.quality.sleuth.application.service.impl;


import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.DateUtils;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.handler.IotDataProcessHandler;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.IotQualityDataSourceCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.IotMonitorSearchCmd;
import cn.ygyg.quality.sleuth.application.service.api.PlatformIotDataAppService;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProjectCategoryBo;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectItemRuleService;
import cn.ygyg.quality.sleuth.application.task.kafka.OverOffSetHandler;
import cn.ygyg.quality.sleuth.common.enums.CheckKeyTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.SuccessFlagEnum;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.StringUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckMessage;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.IotMonitorCmd;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckMessageService;
import com.github.pagehelper.Page;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.Lists;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.*;
import java.util.stream.Collectors;


/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/11 上午11:34
 * @menu
 */
@Service
public class PlatformIotDataAppServiceImpl implements PlatformIotDataAppService {

    private static Logger logger = LoggerFactory.getLogger(PlatformIotDataAppServiceImpl.class);

    @Autowired
    private IotDataProcessHandler iotDataProcessHandler;
    @Autowired
    private SleuthCheckProjectItemRuleService itemRuleService;
    @Autowired
    private GoodsDataHandler goodsDataHandler;

    @Autowired
    BrainCheckMessageService brainCheckMessageService;

    @Autowired
    private OverOffSetHandler overOffSetHandler;

    @Override
    public String originalData(IotQualityDataSourceCmd iotQualityDataSourceCmd) {
        return iotDataProcessHandler.originalData(iotQualityDataSourceCmd);
    }

    @Override
    public List<IotQualityDataDetailBo> preprocessingDetail(IotQualityDataSourceCmd iotQualityDataSourceCmd) {
        return iotDataProcessHandler.getIotQualityDataDetail(iotQualityDataSourceCmd);
    }

    @Override
    public PagedResultVo<BrainCheckMsgBo> pageSearch(IotMonitorSearchCmd monitorCmd){
        logger.info("iot monitor page search param:{}", JsonUtil.toJson(monitorCmd));
        String endTime = StringUtils.isEmpty(monitorCmd.getEndTime()) ? monitorCmd.getEndTime() :
                DateUtils.format(
                        DateUtils.addDay(DateUtils.parseToDate(monitorCmd.getEndTime(),DateUtils.FMT_DEFAULT_DATA),1),
                        DateUtils.FMT_DEFAULT_DATA
                        );
        monitorCmd.setEndTime(endTime);
        List<Integer> types = StringUtils.isEmpty(monitorCmd.getErrorType()) ? Lists.newArrayList() :
                Arrays.stream(monitorCmd.getErrorType().split(",")).map(Integer::valueOf).collect(Collectors.toList());
        IotMonitorCmd monitorCmd1 = BeanMapperUtils.copyProperties(monitorCmd, IotMonitorCmd.class);
        monitorCmd1.setErrorTypes(types);
        Page<BrainCheckMessage> pageResult = brainCheckMessageService.pageSearch(monitorCmd1);
        if(CollectionUtils.isEmpty(pageResult.getResult())){
            return PageConverter.pagedResult(Lists.newArrayList(),monitorCmd.getPageNum(),monitorCmd.getPageSize(),null);
        }
        List<BrainCheckMessage> messagesList = pageResult.getResult();
        List<String> categoryUniqueCodes = messagesList.stream()
                .map(x->x.getCategoryUniqueCode()).distinct().collect(Collectors.toList());
        Map<String,String> categoryUniqueCodeMapName = goodsDataHandler.selectCategoryByUniqueCodes(categoryUniqueCodes)
                .stream().collect(Collectors.toMap(x->x.getCategoryUniqueCode(),x->x.getCategoryName(),(k1,k2)->k1));

        List<BrainCheckMsgBo> msgBoList = messagesList.stream().map(x->{
            BrainCheckMsgBo brainCheckMsgBo = new BrainCheckMsgBo();
            brainCheckMsgBo.setCategoryUniqueCode(x.getCategoryUniqueCode());
            brainCheckMsgBo.setCompanyName(x.getCompanyName());
            brainCheckMsgBo.setCategoryName(categoryUniqueCodeMapName.getOrDefault(x.getCategoryUniqueCode(),""));
            brainCheckMsgBo.setCreateTime(DateUtil.format(x.getCreateTime(), DateUtils.FMT_DEFAULT_DATATIME));
            brainCheckMsgBo.setUuid(x.getUuid());
            brainCheckMsgBo.setCheckKeyType(covertKeyType(x.getCheckKeyType()));
            brainCheckMsgBo.setCheckKeyValue(x.getCheckKeyValue());
            brainCheckMsgBo.setErrorType(SuccessFlagEnum.parseAliasDesc(x.getSuccessFlag()));
            String errorMsg = x.getSuccessFlag()==2 ? "--" : x.getErrorMsg();
            brainCheckMsgBo.setErrorMsg(errorMsg);
            return brainCheckMsgBo;
        }).collect(Collectors.toList());

        return PageConverter.pagedResult(msgBoList,pageResult.getTotal(),pageResult.getPageNum(),pageResult.getPageSize());
    }


    private String covertKeyType(String keyType){
        if(Objects.equals(keyType,CheckKeyTypeEnum.ENN_CODE.getCode())){
            return "追溯码";
        }else if(Objects.equals(keyType,CheckKeyTypeEnum.SN_CODE.getCode())){
            return "产品序号（SN）";
        }else if(Objects.equals(keyType,CheckKeyTypeEnum.RAW_MATERIAL_BATCHNO.getCode())){
            return "原材料批次号";
        }else if(Objects.equals(keyType,CheckKeyTypeEnum.SCHEDULE_BATCH_NUMBER.getCode())){
            return "生产批次";
        }else{
            return CheckKeyTypeEnum.parseCode(keyType);
        }
    }


    @Override
    public SleuthIotCountBo msgCount(){
        Long pendingCount = overOffSetHandler.getOverOffSet();
        String startDate = DateUtils.format(DateUtils.addDay(new Date(),-6),DateUtils.FMT_DEFAULT_DATA);
        String endDate = DateUtils.format(DateUtils.addDay(new Date(),1),DateUtils.FMT_DEFAULT_DATA);
        Long total = brainCheckMessageService.countIotData(startDate,endDate);
        SleuthIotCountBo countBo = new SleuthIotCountBo();
        countBo.setMsgCount(total);
        countBo.setPendingCount(pendingCount);
        return countBo;

    }

}
