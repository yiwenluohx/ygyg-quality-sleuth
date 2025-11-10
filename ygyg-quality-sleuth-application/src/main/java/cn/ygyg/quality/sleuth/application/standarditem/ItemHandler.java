package cn.ygyg.quality.sleuth.application.standarditem;

import cn.ygyg.quality.sleuth.application.model.cmd.StandardItemCmd;

public interface ItemHandler<T> {


    void execute(T param);
}
