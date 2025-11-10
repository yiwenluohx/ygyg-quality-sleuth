package cn.ygyg.quality.sleuth.integration.hs;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.integration.hs.constant.BlockchainConstant;
import cn.ygyg.quality.sleuth.integration.hs.err.HsBlockchainErr500;
import cn.ygyg.quality.sleuth.integration.hs.err.HsBlockchainErr500Code101;
import cn.ygyg.quality.sleuth.integration.hs.param.HsBlockchainParam;
import cn.ygyg.quality.sleuth.integration.hs.param.HsBlockchainQueryParam;
import cn.ygyg.quality.sleuth.integration.hs.param.HsBlockchainUpParam;
import cn.ygyg.quality.sleuth.integration.hs.vo.UpChainQueryResult;
import com.dtflys.forest.http.ForestResponse;
import com.dtflys.forest.http.HttpStatus;
import com.google.common.collect.Lists;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * 恒生区块链请求service
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/18 13:38
 * @menu 恒生区块链请求service
 */
@Component
public class HsBlockchainService {

    /**
     * 日志
     */
    private final static Logger log = LoggerFactory.getLogger(HsBlockchainService.class);

    /**
     * 恒生请求地址
     */
    @Value("${hs.blockchain.api.url}")
    private String url;

    /**
     * 恒生的链ID，需要放到请求地址上
     */
    @Value("${hs.blockchain.api.chain.id}")
    private String chainId;

    @Resource
    private HsBlockchainClient client;

    /** 如果恒生系统返回500状态，则判断code是否是101，如果是，则取返回的message中的txid */
    private final static Integer ERR500_CODE101 = 101;

    /**
     * 上链
     *
     * @param tc          追溯码 Y
     * @param bizType     业务类型 Y  1-质控项（追溯码） 2-质控项（批次号） 3-追溯码信息上链
     * @param content     上链内容 Y
     * @param contentHash 上链内容哈希 Y
     * @param remark      备注 N
     * @return {@link String}
     */
    public String upChain(String tc, String bizType, String content, String contentHash, String remark) {
        if (StringUtils.isBlank(tc) || StringUtils.isBlank(bizType) || StringUtils.isBlank(content) || StringUtils.isBlank(contentHash)) {
            throw new ServiceException("数据内容上区块链，缺少参数");
        }
        HsBlockchainUpParam arg = new HsBlockchainUpParam(tc, bizType, content, contentHash, remark);
        HsBlockchainParam param = new HsBlockchainParam(BlockchainConstant.METHOD_UP, Lists.newArrayList("", JsonUtil.toJson(arg)));

        log.info("请求恒生内容上链接口[hs-upChain]，请求参数：{}", JsonUtil.toJson(param));
        ForestResponse<String> response = client.upChain(url, chainId, param);
        log.info("请求恒生内容上链接口[hs-upChain]，请求返回，状态：{},内容：{}", response.getStatusCode(), JsonUtil.toJson(response.getResult()));
        // 如果成功则直接返回txId
        if (response.isSuccess()) {
            log.info("请求恒生内容上链接口[hs-upChain]，上链成功，txId：{}", response.getResult());
            return response.getResult();
        }
        // 如果失败，且status = 500，则解析其错误内容
        if (response.statusIs(HttpStatus.INTERNAL_SERVER_ERROR)) {
            HsBlockchainErr500 err500 = response.get(HsBlockchainErr500.class);
            // 验证是否是 code = 101
            if (err500.getCode() != null && err500.getCode().equals(ERR500_CODE101)) {
                HsBlockchainErr500Code101 code101 = JsonUtil.toBean(err500.getMessage(), HsBlockchainErr500Code101.class);
                if (code101 != null && StringUtils.isNotBlank(code101.getTxId())) {
                    return code101.getTxId();
                }
            }
            log.error("请求恒生内容上链接口[hs-upChain]，状态返回500，错误编码：{},错误内容：{}", err500.getCode(), err500.getMessage());
            throw new ServiceException(err500.getMessage());
        }
        // 判断是否是超时
        if (response.isTimeout()) {
            log.error("请求恒生内容上链接口[hs-upChain]，返回失败，请求超时：{}，请求内容：{}", response.getTimeAsMillisecond(), JsonUtil.toJson(param));
            throw new ServiceException("请求恒生系统超时");
        }
        // 如果其他，则一律抛出错误内容
        throw new ServiceException("请求恒生系统异常");
    }

    /**
     * 上链查询
     *
     * @param tc       追溯码 Y
     * @param bizType  业务类型 N
     *                 1-质控项（追溯码） 2-质控项（批次号） 3-追溯码信息上链
     * @param txId     交易ID N
     * @param sortTime 是否按照时间排序 N 0 正序，1 倒序
     * @return {@link List}<{@link UpChainQueryResult}>
     */
    public List<UpChainQueryResult> upChainQuery(String tc, String bizType, String txId, Integer sortTime) {
        if (StringUtils.isBlank(tc) || (StringUtils.isNotBlank(txId) && StringUtils.isBlank(bizType))) {
            throw new ServiceException("区块链内容查询，缺少参数");
        }
        HsBlockchainQueryParam arg = new HsBlockchainQueryParam(tc, bizType, txId, sortTime == null ? null : sortTime.toString());
        HsBlockchainParam param = new HsBlockchainParam(BlockchainConstant.METHOD_QUERY, Lists.newArrayList("", JsonUtil.toJson(arg)));

        log.info("请求恒生内容上链查询接口[hs-upChainQuery]，请求参数：{}", JsonUtil.toJson(param));
        ForestResponse<List<UpChainQueryResult>> response = client.upChainQuery(url, chainId, param);
        log.info("请求恒生内容上链查询接口[hs-upChainQuery]，返回参数：{}", JsonUtil.toJson(response));
        // 如果成功，则直接返回对应内容
        if (response.isSuccess()) {
            return response.getResult();
        }
        // 如果失败，且status = 500，则解析其错误内容
        if (response.statusIs(HttpStatus.INTERNAL_SERVER_ERROR)) {
            HsBlockchainErr500 err500 = response.get(HsBlockchainErr500.class);
            log.error("请求恒生内容上链接口[hs-upChain]，状态返回500，错误编码：{},错误内容：{}", err500.getCode(), err500.getMessage());
            throw new ServiceException(err500.getMessage());
        }
        // 如果其他，则一律抛出错误内容
        throw new ServiceException("请求恒生系统异常");
    }
}
