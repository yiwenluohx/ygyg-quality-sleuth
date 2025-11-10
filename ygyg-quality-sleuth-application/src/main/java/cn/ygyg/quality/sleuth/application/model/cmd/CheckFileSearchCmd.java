package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.quality.framework.core.pager.PagerModel;
import com.alibaba.fastjson.JSON;

import java.io.Serializable;
import java.util.Date;

/**质量文件列表入参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/7/19 10:53
 * @menu
 */
public class CheckFileSearchCmd extends PagerModel implements Serializable {
    private static final long serialVersionUID = 5616102448077430983L;
    /**
     * 类目唯一code
     */
    private String categoryUniqueCode;

    /**
     * 文件名称
     */
    private String fileName;
    /**
     * 创建开始时间
     */
    private Date beginCtime;

    /**
     * 创建结束时间
     */
    private Date endCtime;

    /**
     * 状态 0 无效 1 有效
     */
    private Integer state;


    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * serialVersionUID
     *
     * @return
     */
    public static long getSerialVersionUID() {
        return serialVersionUID;
    }


    /**
     * get
     *
     * @return
     */
    public String getFileName() {
        return fileName;
    }

    /**
     * set
     *
     * @param
     */
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    /**
     * get
     *
     * @return
     */
    public Date getBeginCtime() {
        return beginCtime;
    }

    /**
     * set
     *
     * @param
     */
    public void setBeginCtime(Date beginCtime) {
        this.beginCtime = beginCtime;
    }

    /**
     * get
     *
     * @return
     */
    public Date getEndCtime() {
        return endCtime;
    }

    /**
     * set
     *
     * @param
     */
    public void setEndCtime(Date endCtime) {
        this.endCtime = endCtime;
    }

    /**
     * get
     *
     * @return
     */
    public Integer getState() {
        return state;
    }

    /**
     * set
     *
     * @param
     */
    public void setState(Integer state) {
        this.state = state;
    }

    /**
     * toString
     *
     * @return
     */
    @Override
    public String toString() {
        return JSON.toJSONString(this);
    }
}
