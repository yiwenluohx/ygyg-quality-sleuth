package cn.ygyg.quality.sleuth.core.domain.model.plannodesetting;

import java.util.List;

/**
 * @author S·D 附加信息
 * @version 1.0.0
 * @date: 2023/3/24 下午3:57
 * @menu
 */
public class ItemExtInfo {

    private String itemExtName;

    private List<ItemInfo> itemInfos;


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

    public  static  class ItemInfo{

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

        public ItemInfo(String qCode, String name, String value) {
            this.qCode = qCode;
            this.name = name;
            this.value = value;
        }

        public ItemInfo() {

        }

        public ItemInfo(String qCode, String name) {
            this.qCode = qCode;
            this.name = name;
        }
    }

    public ItemExtInfo() {
    }

    public ItemExtInfo(String itemExtName, List<ItemInfo> itemInfos) {
        this.itemExtName = itemExtName;
        this.itemInfos = itemInfos;
    }
}
