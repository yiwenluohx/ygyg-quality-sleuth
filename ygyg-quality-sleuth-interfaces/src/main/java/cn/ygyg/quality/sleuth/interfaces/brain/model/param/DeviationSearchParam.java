package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.quality.framework.core.pager.PagerModel;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/7/25 14:17
 * @menu
 */
public class DeviationSearchParam  extends PagerModel implements Serializable {
    /**
     * 企业ID
     * Code generator automatic generation
     */
    @NotNull(message = "企业id不能为空")
    private Long enterpriseId;
    /**
     * 类目唯一编码
     */
    @NotEmpty(message = "类目不能为空")
    private List<String> categoryCodeList;
    /**
     * 商品名称
     * Code generator automatic generation
     */
    private String goodsName;
    /**
     * 排序  1综合偏差降序、2按壁厚平均值偏差率降序、3按外径平均值偏差率降序、4按生产端壁厚标准差降序、5按生产端平均外径标准差降序
     * Code generator automatic generation
     */
    private Integer sortType;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public List<String> getCategoryCodeList() {
        return categoryCodeList;
    }

    public void setCategoryCodeList(List<String> categoryCodeList) {
        this.categoryCodeList = categoryCodeList;
    }

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public Integer getSortType() {
        return sortType;
    }

    public void setSortType(Integer sortType) {
        this.sortType = sortType;
    }
}
