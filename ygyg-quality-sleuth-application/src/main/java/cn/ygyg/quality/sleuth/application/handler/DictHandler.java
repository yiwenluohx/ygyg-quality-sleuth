package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.redis.utils.CacheUtils;
import cn.ygyg.platform.common.client.dto.vo.DictInfoVo;
import cn.ygyg.platform.common.client.dto.vo.DictListVo;
import cn.ygyg.platform.common.client.service.DictDubboService;
import cn.ygyg.quality.sleuth.application.model.bo.DictBo;
import cn.ygyg.quality.sleuth.common.enums.RedisKeyEnum;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * @className: DictHandler
 * @description: 数据字典 http://wiki.ygego.prod/pages/viewpage.action?pageId=35197433
 * @author: J·K
 * @date: 2021/11/10 11:53 上午
 * @history: <author>          <time>          <version>          <desc>
 * 作者姓名           修改时间           版本号              数据字典
 */
@Component
public class DictHandler {

    /**
     * 日志
     */
    private final static Logger logger = LoggerFactory.getLogger(DictHandler.class);

    /**
     * 字典数据缓存有效时间，单位默认为 分钟
     */
    private final static int DICT_CACHE_TIME = 5;

    @DubboReference
    private DictDubboService dictDubboService;

    /**
     * 通过dictCode获取已启用字典列表（数据字典列表）
     *
     * @param dictCode         字典分类code
     * @param childrenDictCode 子节点字典code（如果为空，就查询所有的）
     * @return 通过dictCode获取已启用字典列表
     * @author J·K
     * @version 1.0
     * @since 2021/11/25
     */
    public List<DictBo> getDictList(String dictCode, String childrenDictCode) {
        List<DictBo> list = Lists.newArrayList();
        // 调用dubbo接口获取已启用的字典列表
        List<DictListVo> activeDictList = getActiveListByDictCode(dictCode, childrenDictCode);
        // 判断列表是否为空
        if (activeDictList != null && activeDictList.size() > 0) {
            // 循环处理
            activeDictList.forEach(x -> {
                if (x != null && x.getDictId() != null) {
                    DictBo dicVo = new DictBo();
                    //  字典ID
                    dicVo.setDictId(x.getDictId().toString());
                    // 字典CODE
                    dicVo.setDictCode(x.getDictCode());
                    // 字典名称
                    dicVo.setDictName(x.getDictName());
                    // 字典PID
                    dicVo.setPid(x.getDictId().toString());
                    list.add(dicVo);
                }
            });
        }
        return list;
    }

    /**
     * 通过dictCode获取字典信息（单个数据字典信息）
     *
     * @param dictCode         字典分类code
     * @param childrenDictCode 子节点字典code（如果为空，就查询所有的）
     * @return 通过dictCode获取已启用字典列表
     * @author J·K
     * @version 1.0
     * @since 2021/11/25
     */
    public DictBo getInfoByDictCode(String dictCode, String childrenDictCode) {
        logger.info("[getInfoByDictCode]准备通过dictCode获取单个字典信息，请求参数：dictCode：{}，childrenDictCode：{}", dictCode, childrenDictCode);
        // 参数dictCode判断
        if (StringUtils.isBlank(dictCode)) {
            throw new ServiceException("字典分类code不能为空");
        }
        // 参数childrenDictCode判断
        if (StringUtils.isBlank(childrenDictCode)) {
            throw new ServiceException("子节点字典code不能为空");
        }
        DictBo dicVo = new DictBo();
        // 构建缓存key
        String cacheKey = String.format(RedisKeyEnum.DICT_ONE_CACHE.getFuncPrefixKey(), dictCode, childrenDictCode);
        // 根据缓存key获取缓存数据
        Object object = null;
        try {
            object = CacheUtils.get(cacheKey);
        } catch (Exception e) {
            logger.error("", e);
        }
        // 判断是否有缓存
        if (object == null) {
            // 通过dubbo服务获取字典信息
            logger.info("准备通过dictCode获取字典信息，请求参数：dictCode：{}，childrenDictCode：{}", dictCode, childrenDictCode);
            RdfaResult<DictInfoVo> rdfaResult = dictDubboService.getInfoByDictCode(dictCode, childrenDictCode);
            logger.info("通过dictCode获取字典信息，返回结果：{}", JSON.toJSONString(rdfaResult));
            // 判断是否获取成功
            if (!rdfaResult.isSuccess()) {
                logger.error("通过dictCode获取字典信息异常，异常原因：" + rdfaResult.getMessage());
            }
            // 返回数据
            DictInfoVo infoVo = rdfaResult.getData();
            if (null != infoVo) {
                dicVo.setDictId(infoVo.getDictId().toString());
                dicVo.setDictCode(infoVo.getDictCode());
                dicVo.setDictName(infoVo.getDictName());
                dicVo.setPid(infoVo.getDictId().toString());
                // 获取到的字典信息不为空时，将字典数据进行缓存
                logger.info("开始缓存单个数据字典信息......");
                CacheUtils.set(cacheKey, dicVo, DICT_CACHE_TIME, TimeUnit.MINUTES);
                logger.info("缓存单个数据字典信息完成......");
            }
            return dicVo;
        } else {
            // 有缓存就直接返回
            logger.info("从缓存获取获取单个字典信息......");
            return (DictBo) object;
        }
    }

    /**
     * 通过dictCode获取已启用字典列表（直接调用dubbo接口）
     *
     * @param dictCode         字典分类code
     * @param childrenDictCode 子节点字典code（如果为空，就查询所有的）
     * @return 通过dictCode获取已启用字典列表
     * @author J·K
     * @version 1.0
     * @since 2021/11/25
     */
    private List<DictListVo> getActiveListByDictCode(String dictCode, String childrenDictCode) {
        logger.info("[getActiveListByDictCode]准备获取已启用的数据字典列表，请求参数：dictCode：{}，childrenDictCode：{}", dictCode, childrenDictCode);
        //验证dictCode是否为空
        if (StringUtils.isBlank(dictCode)) {
            //为空直接抛出异常
            throw new ServiceException("字典分类code不能为空");
        }
        // 构建缓存key
        String cacheKey = String.format(RedisKeyEnum.DICT_CACHE.getFuncPrefixKey(), dictCode, childrenDictCode);
        // 根据缓存key获取缓存数据
        Object object = null;
        try {
            object = CacheUtils.get(cacheKey);
        }catch (Exception e){
            logger.error("getActiveListByDictCode query redis error:{}",e);
        }
        // 判断是否有缓存
        if (object == null) {
            logger.info("调用数据字典Dubbo服务获取字典列表......");
            try {
                //通过字典dubbo获取对应的code信息
                RdfaResult<ArrayList<DictListVo>> rdfaResult = dictDubboService.getActiveListByDictCode(dictCode, childrenDictCode);
                logger.info("获取数据字典返回结果：{}", JSON.toJSONString(rdfaResult));
                // 判断是否获取成功
                if (!rdfaResult.isSuccess()) {
                    throw new ServiceException("获取数据字典信息异常，异常原因：" + rdfaResult.getMessage());
                }
                List<DictListVo> resultData = rdfaResult.getData();
                // 为空判断
                if (CollectionUtils.isEmpty(resultData)) {
                    return null;
                }
                // 获取到的字典信息不为空时，将字典数据进行缓存
                logger.info("开始缓存数据字典结果数据......");
                CacheUtils.set(cacheKey, resultData, DICT_CACHE_TIME, TimeUnit.MINUTES);
                logger.info("缓存数据字典结果数据完成......");
                return resultData;
            } catch (Exception ex) {
                //捕获异常
                logger.error("调用数据字典服务dictDubboService异常；ex=" + ex);
                return new ArrayList<>();
            }
        } else {
            //有缓存就直接返回
            logger.info("从缓存获取获取字典列表......");
            return (List<DictListVo>) object;
        }
    }

    /**
     * @param : rootCode
     * @param : childrenDictCode
     * @return :
     * @throws :
     * @Description ：根据code获取名称
     * @author : pujianhua
     * @date : 2021/12/21 3:12 PM
     */
    public String getDicName(String rootCode, String childrenDictCode) {
        String name = "";
        DictBo dicVo = this.getInfoByDictCode(rootCode, childrenDictCode);
        if (Objects.nonNull(dicVo)) {
            name = dicVo.getDictName();
        }
        return name;
    }

    /**
     * 根据一级CODE和二级CODE获取数据字典Map
     *
     * @param dictCode         字典分类code
     * @param childrenDictCode 子节点字典code（如果为空，就查询所有的）
     * @return
     * @author guoxin
     * @version 1.0
     * @date 2021-12-26 13:46:47
     **/
    public Map<String, String> getDictMap(String dictCode, String childrenDictCode) {
        try {
            // 获取数据字典列表
            List<DictBo> dictList = this.getDictList(dictCode, childrenDictCode);
            // 判断列表是否为空
            if (CollectionUtils.isEmpty(dictList)) {
                return Maps.newHashMap();
            }
            // 转换为map
            return dictList.stream().collect(Collectors.toMap(DictBo::getDictCode, DictBo::getDictName));
        } catch (Exception ex) {
            // 异常处理
            logger.error("获取数字模板类型getTemplateTypeDictMap字典服务，发生异常，异常信息ex=" + ex);
        }
        return Maps.newHashMap();
    }

}
