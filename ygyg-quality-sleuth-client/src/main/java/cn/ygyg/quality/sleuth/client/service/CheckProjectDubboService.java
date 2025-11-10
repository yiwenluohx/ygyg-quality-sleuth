package cn.ygyg.quality.sleuth.client.service;

import cn.ygyg.quality.sleuth.client.dto.CheckProjectItemCountDto;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.ArrayList;
import java.util.List;

/**
 * 实例dubbo接口
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/14 21:10
 * @menu 实例dubbo接口
 */
public interface CheckProjectDubboService {


    /**
     * 查询实例影响单品的质控项的数量
     *
     * @param projectIds 项目id
     * @return {@link List}<{@link CheckProjectItemCountDto}>
     */
    RdfaResult<ArrayList<CheckProjectItemCountDto>> querySingleProdItemCount(List<Long> projectIds);
}
