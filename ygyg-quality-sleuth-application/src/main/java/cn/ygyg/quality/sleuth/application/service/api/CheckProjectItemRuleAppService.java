package cn.ygyg.quality.sleuth.application.service.api;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/5 下午3:22
 * @menu
 */
public interface CheckProjectItemRuleAppService {

    /**
     * 实例发布的时候调用
     * @param projectId
     */
    void create(Long projectId);


    /**
     * 实例失效的的时候调用
     * @param projectCode
     */
    void delete(String projectCode);
}
