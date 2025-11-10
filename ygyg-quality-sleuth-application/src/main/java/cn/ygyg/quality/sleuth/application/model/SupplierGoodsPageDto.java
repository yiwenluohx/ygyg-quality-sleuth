package cn.ygyg.quality.sleuth.application.model;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Date;

/**
 * @author luohx
 * @version 1.0.0
 * @date: 2022/12/13 下午2:30
 * @menu
 */
public class SupplierGoodsPageDto implements Serializable {

    /**
     * 商品名称
     */
    private String name;
    /**
     * 商品编码
     */
    private String code;
    /**
     * 编码或者名称
     */
    private String codeOrName;

    /**
     * 商品类目唯一code
     */
    private String categoryUniqueCode;

    /**
     * 开始时间
     */
    private Date startTime;
    /**
     * 结束时间
     */
    private Date endTime;
    /**
     * 企业ID
     */
    private Long enterpriseId;
    /**
     * 商品状态 1：正常  2：临时
     */
    @ApiModelProperty(value = "状态")
    private Integer status = 1;
    /**
     * 当前页 默认 = 1
     */
    private Integer pageNum = 1;
    /**
     * 每页条数 默认 = 20
     */
    private Integer pageSize = 20;

    /**
     * get
     *
     * @return
     */
    public String getName() {
        return name;
    }

    /**
     * set
     *
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * get
     *
     * @return
     */
    public String getCode() {
        return code;
    }

    /**
     * set
     *
     * @param code
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Gets the value of codeOrName. *
     *
     * @return the value of codeOrName
     */
    public String getCodeOrName() {
        return codeOrName;
    }

    /**
     * Sets the codeOrName.
     *
     * <p>You can use getCodeOrName() to get the value of codeOrName</p>
     *
     * @param codeOrName codeOrName
     */
    public void setCodeOrName(String codeOrName) {
        this.codeOrName = codeOrName;
    }

    /**
     * get
     *
     * @return
     */
    public Date getStartTime() {
        return startTime;
    }

    /**
     * set
     *
     * @param startTime
     */
    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    /**
     * get
     *
     * @return
     */
    public Date getEndTime() {
        return endTime;
    }

    /**
     * set
     *
     * @param endTime
     */
    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    /**
     * get
     *
     * @return
     */
    public Integer getPageNum() {
        return pageNum;
    }

    /**
     * set
     *
     * @param pageNum
     */
    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    /**
     * get
     *
     * @return
     */
    public Integer getPageSize() {
        return pageSize;
    }

    /**
     * set
     *
     * @param pageSize
     */
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    /**
     * Gets the value of categoryUniqueCode.
     *
     * @return the value of categoryUniqueCode
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the categoryUniqueCode. *
     * <p>You can use getCategoryUniqueCode() to get the value of categoryUniqueCode</p>
     * * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * get
     *
     * @return
     */
    public Long getEnterpriseId() {
        return enterpriseId;
    }

    /**
     * set
     *
     * @param enterpriseId
     */
    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    /**
     * Gets the value of status.
     *
     * @return the value of status
     */
    public Integer getStatus() {
        return status;
    }

    /**
     * Sets the status. *
     * <p>You can use getStatus() to get the value of status</p>
     * * @param status status
     */
    public void setStatus(Integer status) {
        this.status = status;
    }
}