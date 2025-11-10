package cn.ygyg.quality.sleuth.integration.hs;

import cn.ygyg.quality.sleuth.integration.hs.param.HsBlockchainParam;
import cn.ygyg.quality.sleuth.integration.hs.vo.UpChainQueryResult;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;
import com.dtflys.forest.annotation.Var;
import com.dtflys.forest.http.ForestResponse;

import java.util.List;

/**
 * 恒生区块链接口
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/18 13:37
 * @menu 恒生区块链接口
 */
public interface HsBlockchainClient {


    /**
     * 上链
     *
     * @param url     请求地址
     * @param chainId 链id
     * @param param   参数
     * @return {@link ForestResponse}<{@link String}>
     */
    @Post("{url}/chain/{chainId}/chaincode/invoke")
    ForestResponse<String> upChain(@Var("url") String url, @Var("chainId") String chainId, @JSONBody HsBlockchainParam param);

    /**
     * 上链查询
     *
     * @param url     请求地址
     * @param chainId 链id
     * @param param   参数
     * @return {@link ForestResponse}<{@link String}>
     */
    @Post("{url}/chain/{chainId}/chaincode/query")
    ForestResponse<List<UpChainQueryResult>> upChainQuery(@Var("url") String url, @Var("chainId") String chainId, @JSONBody HsBlockchainParam param);


}
