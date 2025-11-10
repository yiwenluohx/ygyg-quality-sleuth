package cn.ygyg.quality.sleuth.application.model;

/**
 * @author luohx
 * @version 1.0.0
 * @date: 2022/12/13 下午2:28
 * @menu
 */
public class AttrDTO {
    /**
     *  名称
     */
    private String label;
    /**
     * 内容值
     */
    private String value;

    public AttrDTO(String label, String value) {
        this.label = label;
        this.value = value;
    }

    /**
     * get
     *
     * @return
     */
    public String getLabel() {
        return label;
    }

    /**
     * set
     *
     * @param label
     */
    public void setLabel(String label) {
        this.label = label;
    }

    /**
     * get
     *
     * @return
     */
    public String getValue() {
        return value;
    }

    /**
     * set
     *
     * @param value
     */
    public void setValue(String value) {
        this.value = value;
    }
}