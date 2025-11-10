package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;
import java.util.List;

/**
 * 质控中心扩展信息
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/3/27 15:47
 * @menu 质控中心扩展信息
 */
public class ExtInfoBo implements Serializable {
    private String itemExtName;

    private List<ExtInfoBo.ItemInfo> itemInfos;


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
