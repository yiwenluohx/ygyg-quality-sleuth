package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;
import java.util.List;

/**
 * 附加信息列表
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/3/27 14:19
 * @menu 附加信息列表
 */
public class ExtInfoVo implements Serializable {
    private String itemExtName;

    private List<ExtInfoVo.ItemInfo> itemInfos;


    public String getItemExtName() {
        return itemExtName;
    }

    public void setItemExtName(String itemExtName) {
        this.itemExtName = itemExtName;
    }

    public List<ItemInfo> getItemInfos() {
        return itemInfos;
    }

    public void setItemInfos(List<ItemInfo> itemInfos) {
        this.itemInfos = itemInfos;
    }

    public static class ItemInfo {

        private String qCode;

        private String name;

        private String value;

        public String getqCode() {
            return qCode;
        }

        public void setqCode(String qCode) {
            this.qCode = qCode;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }
}
