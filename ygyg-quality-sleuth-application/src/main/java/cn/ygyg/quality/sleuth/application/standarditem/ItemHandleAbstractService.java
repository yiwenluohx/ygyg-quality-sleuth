package cn.ygyg.quality.sleuth.application.standarditem;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.application.model.cmd.StandardItemCmd;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.Setting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.StaticStandardSetting;
import cn.ygyg.quality.sleuth.common.enums.config.ComputeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeEnum;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.service.api.QasleuthCheckFileService;
import com.google.common.collect.Maps;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;

/**
 * 标准项公共处理
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/12 16:34
 */
public abstract class ItemHandleAbstractService<T extends StandardItemCmd> implements ItemHandler<T> {

    protected static Map<Class,ItemHandler> serviceMap = Maps.newHashMap();

    @Autowired
    QasleuthCheckFileService qasleuthCheckFileService;



    public static ItemHandler getService(Class classParam){
        return serviceMap.get(classParam);
    }


    /**
     * 参数校验
     * @param param
     */
    public void check(T param){
        checkItemBase(param);
        param.getStaticStandardSetting().setStandardType(param.getStandardType());
        checkStaticSetting(param.getStaticStandardSetting());
    }

    /**
     * 在执行之前对参数的预处理
     * @param param
     */
    protected abstract void preHandle(T param);
    /**
     * 针对项名称的校验
     * @param param
     */
    protected abstract void checkItemBase(T param);

    protected abstract void handle(T param);

    /**
     * 逻辑处理
     * @param param
     */
    public void execute(T param){
        //预处理
        preHandle(param);
        //校验
        check(param);
        //逻辑处理
        handle(param);
    }


    /**
     * 文件是否过期
     * @param fileIds
     * @return
     */
    protected Boolean validateFile(List<Long> fileIds){
        return qasleuthCheckFileService.selectStaleDatedList(fileIds).isEmpty();
    }


    /**
     * 校验不同类型的标准设置
     * @param staticStandardSetting
     */
    protected void checkStaticSetting(StaticStandardSetting staticStandardSetting) {
        List<Setting> settingList = staticStandardSetting.getSetting(staticStandardSetting.getStandardType());
        if(CollectionUtils.isEmpty(settingList)){
            throw new ServiceException("指标项配置不能为空");
        }
        settingList.forEach(x->x.check());
    }


    protected String covertDetail(StaticStandardSetting setting) {

        /******* 规则明细 ***/
        if (setting.getStandardType() == StandardTypeEnum.RATION.getType()) {
            if (setting.getComputeType() == ComputeTypeEnum.STANDARD.getCode()) {
                return JsonUtil.toJson(setting.getStandardRationSetting());
            } else {
                return JsonUtil.toJson(setting.getAttrSetRationSetting());
            }
        } else if (setting.getStandardType() == StandardTypeEnum.PROPERTY.getType()) {
            return JsonUtil.toJson(setting.getQualitativeSetting());
        } else if (setting.getStandardType() == StandardTypeEnum.ENUMS.getType()) {
            return JsonUtil.toJson(setting.getEnumsSetting());
        } else if (setting.getStandardType() == StandardTypeEnum.YES_NO.getType()) {
            return JsonUtil.toJson(setting.getJudgeSetting());
        }
        return "";
    }
}
