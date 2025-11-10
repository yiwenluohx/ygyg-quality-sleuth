package cn.ygyg.quality.sleuth.common.constant;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 下午8:45
 * @menu
 */
public class QlExpressConstant {

    public enum Field {
        scValue("context.scValue","scValue"), jhValue("context.jhValue","jhValue"), value("context.value","value");

        public String field;
        public String param;

        Field(String field, String param) {
            this.field = field;
            this.param = param;
        }
    }


    public enum Method {
        setIn,setAllIn, notSetIn, isEmpty, isNotEmpty
    }

}
