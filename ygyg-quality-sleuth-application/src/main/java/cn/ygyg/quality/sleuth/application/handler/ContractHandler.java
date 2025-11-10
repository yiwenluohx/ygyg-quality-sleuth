package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.multipartcontract.client.dto.CreateContractInfoDto;
import cn.ygyg.multipartcontract.client.enums.ContractCategoryEnum;
import cn.ygyg.multipartcontract.client.param.ContractDataParam;
import cn.ygyg.multipartcontract.client.param.ContractPartyParam;
import cn.ygyg.multipartcontract.client.param.CreateGeneralContractParam;
import cn.ygyg.multipartcontract.client.param.FillContractDataParam;
import cn.ygyg.multipartcontract.client.service.ContractDubboService;
import cn.ygyg.quality.sleuth.application.model.ContractInfoModel;
import cn.ygyg.quality.sleuth.application.model.ContractSignModel;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.ApolloConfigUtil;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import org.apache.commons.lang.time.DateUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/4/12 16:29
 */
@Component
public class ContractHandler {
    private static Logger logger = LoggerFactory.getLogger(ContractHandler.class);


    @DubboReference
    ContractDubboService contractDubboService;

    @Autowired
    ApolloConfigUtil apolloConfigUtil;

    /**
     * 创建通用合同
     * @param entId
     * @param entName
     * @return
     */
    public ContractInfoModel createGelContract(Long entId, String entName, Boolean specialFlag){
        ContractSignModel signModel = JsonUtil.toBean(apolloConfigUtil.getContractInfo(),ContractSignModel.class);
        if(Objects.isNull(signModel)){
            throw new ServiceException("配置信息获取失败,请联系管理员", Level.INFO);
        }
        if(specialFlag){
            //特殊模板信息
            signModel = signModel.getSpecialInfo();
        }
        CreateGeneralContractParam contractParam = new CreateGeneralContractParam();
        contractParam.setUserId(LocalContext.getUserId()==null?0:LocalContext.getUserId());
        contractParam.setEnterpriseId(entId);
        contractParam.setContractName(signModel.getContractName());
        contractParam.setTemplateId(signModel.getTemplateId());

        Date startDate = DateUtil.parseToDate(signModel.getStartDate(),DateUtil.FMT_DEFAULT_DATA);
        Date endDate = DateUtil.parseToDate(signModel.getEndDate(), DateUtil.FMT_DEFAULT_DATA);
        contractParam.setStartDate(DateUtil.Date2LocalDate(startDate));
        contractParam.setEndDate(DateUtil.Date2LocalDate(endDate));
        contractParam.setCategoryEnum(ContractCategoryEnum.WLBSHZBWL);

        ContractPartyParam param = new ContractPartyParam();
        param.setEnterpriseId(entId);
        param.setEnterpriseName(entName);
        //供应商 ：1L
        param.setIdentityCategory(1L);
        param.setSignSubjectType(2);

        //合同平台方信息
        ContractPartyParam platform = new ContractPartyParam();
        platform.setEnterpriseId(signModel.getEnterpriseId());
        platform.setEnterpriseName(signModel.getEnterpriseName());
        platform.setIdentityCategory(64L);
        platform.setSignSubjectType(1);

        contractParam.setContractPartyList(Lists.newArrayList(param,platform));
        try {
            RdfaResult<CreateContractInfoDto> rdfaResult = contractDubboService.createGeneralContract(contractParam);
            logger.info("createGeneralContract param:{} ,result:{}",JsonUtil.toJson(contractParam),JsonUtil.toJson(rdfaResult));
            if(rdfaResult.isSuccess()&&rdfaResult.getData()!=null){
                CreateContractInfoDto createContractInfoDto = rdfaResult.getData();
                Boolean fillSuccess = fillContractData(createContractInfoDto.getContractId(),contractParam.getContractPartyList(),contractParam.getStartDate(),contractParam.getEndDate());
                if(fillSuccess){
                    return BeanMapperUtils.copyProperties(createContractInfoDto,ContractInfoModel.class);
                }
            }
        }catch (Exception e){
            logger.info("createGeneralContract error param:{}", JsonUtil.toJson(contractParam),e);

        }
        return null;
    }


    public Boolean fillContractData(Long contractId,List<ContractPartyParam> entList,LocalDate startDate,LocalDate endDate){
        FillContractDataParam dataParam = new FillContractDataParam();
        dataParam.setContractId(contractId);
        //合同填充参数
        List<ContractDataParam> params = initContractData(entList,startDate,endDate);
        dataParam.setContractDataList(params);
        logger.info("fillContractData param:{}",JsonUtil.toJson(dataParam));
        RdfaResult rdfaResult = contractDubboService.fillContractData(dataParam);
        return rdfaResult.isSuccess();
    }

    private List<ContractDataParam> initContractData(List<ContractPartyParam> entList,LocalDate startDate,LocalDate endDate){

        List<ContractDataParam> paramList =  entList.stream().map(x->{
            ContractDataParam param = new ContractDataParam();
            String objectName = x.getIdentityCategory() == 1L ? "sellPartyList" : "buyPartyList" ;
            param.setObjectName(objectName);
            param.setObjectData(JsonUtil.toJson(Lists.newArrayList(ImmutableMap.of("enterpriseId",x.getEnterpriseId(),"enterpriseName",x.getEnterpriseName()))));
            return param;
        }).collect(Collectors.toList());

        ContractDataParam param1 = new ContractDataParam();
        param1.setObjectName("contractEffectInfo");
        String startDateString = DateUtil.format(DateUtil.localDateToDate(startDate),DateUtil.FMT_DEFAULT_DATA2);
        String endDateString = DateUtil.format(DateUtil.localDateToDate(endDate),DateUtil.FMT_DEFAULT_DATA2);
        param1.setObjectData(JsonUtil.toJson(ImmutableMap.of("startDate",startDateString,"endDate",endDateString)));
        paramList.add(param1);
        return paramList;
    }





}
