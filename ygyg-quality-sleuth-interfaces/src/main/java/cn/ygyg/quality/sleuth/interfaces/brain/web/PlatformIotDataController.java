package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.IotDataProcessHandler;
import cn.ygyg.quality.sleuth.application.model.bo.IotQualityDataBo;
import cn.ygyg.quality.sleuth.application.model.bo.IotQualityDataDetailBo;
import cn.ygyg.quality.sleuth.application.model.cmd.IotDataListCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.IotQualityDataSourceCmd;
import cn.ygyg.quality.sleuth.application.service.api.PlatformIotDataAppService;
import cn.ygyg.quality.sleuth.common.enums.IotCategoryEnum;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.IotDataListParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.IotQualityDataSourceParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.IotQualityCategoryVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.IotQualityDataDetailVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.IotQualityDataVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/2/17 上午10:05OI
 * @menu 物联数据查询相关接口
 */
@RestController
@RequestMapping("/brain/platform/iot")
public class PlatformIotDataController {

    @Autowired
    private PlatformIotDataAppService platformIotDataAppService;
    @Autowired
    private IotDataProcessHandler iotDataProcessHandler;

    @ApiOperation("物联数据原json查询(sd)")
    @PostMapping("/original/data")
    public RdfaResult<String> originalData(@RequestBody @Valid IotQualityDataSourceParam iotQualityDataSourceParam) {
        IotQualityDataSourceCmd iotQualityDataSourceCmd = BeanMapperUtils.copyProperties(iotQualityDataSourceParam, IotQualityDataSourceCmd.class);

        return Resp.ok(platformIotDataAppService.originalData(iotQualityDataSourceCmd));
    }

    @ApiOperation("物联消息列表(zjy)")
    @PostMapping("/data/list")
    public RdfaResult<PagedResultVo<IotQualityDataVo>> queryIotInfoList(@RequestBody IotDataListParam param) {
        IotDataListCmd cmd = BeanMapperUtils.copyProperties(param, IotDataListCmd.class);
        PagedResultVo<IotQualityDataBo> bos = iotDataProcessHandler.queryIotQualityData(cmd);
        List<IotQualityDataVo> vos = BeanMapperUtils.copyProperties(bos.getRecords(), IotQualityDataVo.class);
        return Resp.ok(PageConverter.pagedResult(vos, bos.getTotal(), bos.getPageNum(), bos.getPageSize()));
    }

    @ApiOperation("预处理数据（chenzhongyu）")
    @PostMapping("/preprocessing/detail")
    public RdfaResult<ArrayList<IotQualityDataDetailVo>> preprocessingDetail(@RequestBody @Valid IotQualityDataSourceParam iotQualityDataSourceParam) {
        IotQualityDataSourceCmd iotQualityDataSourceCmd = BeanMapperUtils.copyProperties(iotQualityDataSourceParam, IotQualityDataSourceCmd.class);
        List<IotQualityDataDetailBo> iotQualityDataDetail = platformIotDataAppService.preprocessingDetail(iotQualityDataSourceCmd);
        return Resp.ok(BeanMapperUtils.copyProperties(iotQualityDataDetail, IotQualityDataDetailVo.class));
    }

    @ApiOperation("类目集合（chenzhongyu）")
    @PostMapping("/category")
    public RdfaResult<ArrayList<IotQualityCategoryVo>> queryCategoryList() {
        List<IotQualityCategoryVo> iotQualityCategoryBos = new ArrayList<>();
        for (IotCategoryEnum iotCategoryEnum : IotCategoryEnum.values()) {
            IotQualityCategoryVo iotQualityCategoryVo = new IotQualityCategoryVo();
            iotQualityCategoryVo.setCategoryName(iotCategoryEnum.getDesc());
            iotQualityCategoryVo.setCategoryUniqueCode(iotCategoryEnum.getCode());
            iotQualityCategoryBos.add(iotQualityCategoryVo);
        }
        return Resp.ok(BeanMapperUtils.copyProperties(iotQualityCategoryBos, IotQualityCategoryVo.class));
    }
}
