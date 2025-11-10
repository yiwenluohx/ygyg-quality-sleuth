package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.ygyg.quality.sleuth.common.enums.ClassTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.SceneTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.ServiceType;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemDetailStatistics;
import cn.ygyg.quality.sleuth.core.domain.model.bo.GoodsInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ItemAnalysisGoodsCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckItemDetailStatisticsMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckItemDetailStatisticsService;
import cn.quality.framework.mybatis.service.impl.BaseService;
import io.swagger.models.auth.In;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * sleuth_check_item_detail_statistics
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/06/07 14:01
 */
@Service("sleuthCheckItemDetailStatisticsService")
public class SleuthCheckItemDetailStatisticsServiceImpl extends BaseService<SleuthCheckItemDetailStatistics, SleuthCheckItemDetailStatisticsMapper> implements SleuthCheckItemDetailStatisticsService {


    @Override
    public List<SleuthCheckItemDetailStatistics> queryItemDetailValues(Date startTime,Date endTime,String itemDetailName,
                                                                       Integer classType, Long enterpriseId, SceneTypeEnum sceneTypeEnum,String goodsCode) {
        SleuthCheckItemDetailStatistics param = new SleuthCheckItemDetailStatistics();
        param.setItemDetailName(itemDetailName);
        param.setClassType(classType);
        param.setEnterpriseId(enterpriseId);
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setSceneType(sceneTypeEnum.getCode());
        if(classType == ClassTypeEnum.pe.getType()){
            param.setGoodsCode(goodsCode);
        }
        return this.getMapper().queryItemDetailValues(param,startTime,endTime);
    }

    @Override
    public List<String> queryItemDetailName(Date startTime,Date endTime,List<String> itemNames, Integer classType, Long enterpriseId, SceneTypeEnum sceneTypeEnum,String goodsCode) {
       return this.getMapper().queryItemDetailName(startTime,endTime,itemNames,classType,enterpriseId,sceneTypeEnum.getCode(),goodsCode);
    }

    @Override
    public void deleteByStatisticsTime(String startTime, Integer goodsFlag) {
        this.getMapper().deleteByStatisticsTime(startTime,goodsFlag);
    }


    @Override
    public List<GoodsInfoBo> selectGoodsInfo(ItemAnalysisGoodsCmd goodsCmd){
        return this.getMapper().selectGoodsInfo(goodsCmd);
    }

    @Override
    public void updateForDeletedByTime(String startTime,String endTime,Integer classType){
        this.getMapper().updateForDeletedByTime(startTime,endTime,classType);
    }
}