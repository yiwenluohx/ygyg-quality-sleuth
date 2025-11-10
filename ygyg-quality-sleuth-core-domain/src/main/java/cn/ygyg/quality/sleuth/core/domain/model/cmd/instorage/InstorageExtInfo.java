package cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage;

import java.io.Serializable;

/**
 * 入库扩展信息
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/17 13:59
 */
public class InstorageExtInfo implements Serializable {

    /**
     * 收货单号
     */
    private String receiveNo;
    /**
     * 仓库名称
     */
    private String wareHouseName;

    public String getWareHouseName() {
        return wareHouseName;
    }

    public void setWareHouseName(String wareHouseName) {
        this.wareHouseName = wareHouseName;
    }

    public String getReceiveNo() {
        return receiveNo;
    }

    public void setReceiveNo(String receiveNo) {
        this.receiveNo = receiveNo;
    }
}
