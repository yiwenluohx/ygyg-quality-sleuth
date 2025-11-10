package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.starter.config.Authorize;
import cn.ygyg.quality.sleuth.application.handler.DictHandler;
import cn.ygyg.quality.sleuth.interfaces.core.AbstractController;
import cn.ygyg.quality.sleuth.interfaces.model.param.DictQueryParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.DictVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.validation.Valid;
import java.util.ArrayList;

/**
 * 数据字典
 *
 * @author G.X
 * @version 1.0.0
 * @date: 2022/7/21 10:02
 * @menu 数据字典New
 */
@Api(tags = "数据字典")
@RestController
@RequestMapping("/dict")
public class DictController extends AbstractController {

    @Autowired
    private DictHandler dictHandler;

    /**
     * 通过dictCode获取已启用字典列表
     **/
    @ApiOperation(value = "获取已启用的数据字典列表", notes = "获取已启用的数据字典列表")
    @PostMapping("/query")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<ArrayList<DictVo>> getActiveListByDictCode(@Valid @RequestBody DictQueryParam param) {
        return Resp.ok(dictHandler.getDictList(param.getDictCode(), param.getChildrenDictCode()));
    }

    /**
     * 通过dictCode获取字典信息
     *
     **/
    @ApiOperation(value = "获取单个数据字典信息(GX)", notes = "获取单个数据字典信息(GX)")
    @PostMapping("/get")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<DictVo> getInfoByDictCode(@Valid @RequestBody DictQueryParam param) {
        if (StringUtils.isBlank(param.getChildrenDictCode())) {
            throw new ServiceException("数据字典子节点code不能为空");
        }
        return Resp.ok(dictHandler.getInfoByDictCode(param.getDictCode(), param.getChildrenDictCode()));
    }
}
