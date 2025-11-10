package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * @author J·K
 * @description: 数据字典
 * @date 2021/11/11 7:31 下午
 */
public class DictBo implements Serializable {

    /**
     * 字典ID
     */
    private String dictId;
    /**
     * 字典名称
     */
    private String dictName;
    /**
     * 字典CODE
     */
    private String dictCode;
    /**
     * pid
     */
    private String pid;

    // 构造方法
    public DictBo(String dictId, String dictName, String dictCode, String pid) {
        this.dictId = dictId;
        this.dictName = dictName;
        this.dictCode = dictCode;
        this.pid = pid;
    }

    // 构造方法
    public DictBo() {
    }

    /**
     * getter
     */
    public String getDictId() {
        return dictId;
    }

    /**
     * setter
     */
    public void setDictId(String dictId) {
        this.dictId = dictId;
    }

    /**
     * getter
     */
    public String getDictName() {
        return dictName;
    }

    /**
     * setter
     */
    public void setDictName(String dictName) {
        this.dictName = dictName;
    }

    /**
     * getter
     */
    public String getDictCode() {
        return dictCode;
    }

    /**
     * setter
     */
    public void setDictCode(String dictCode) {
        this.dictCode = dictCode;
    }

    /**
     * getter
     */
    public String getPid() {
        return pid;
    }

    /**
     * setter
     */
    public void setPid(String pid) {
        this.pid = pid;
    }
}
