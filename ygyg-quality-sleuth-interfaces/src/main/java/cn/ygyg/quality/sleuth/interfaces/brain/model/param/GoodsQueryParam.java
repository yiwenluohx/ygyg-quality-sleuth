package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import java.io.Serializable;

/**
 * 质控指标查询入参
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/7/25 16:12
 */
public class GoodsQueryParam implements Serializable {

    /**
     * 类型 全链：SLEUTH,中心仓 ：CHECK
     */
    private String serviceType;
    /**
     * 商品code
     */
    private String goodsCode;
    /**
     * 品类 0：工业报警器 1：家用报警器 2：pe管
     */
    private Integer classType;
}
