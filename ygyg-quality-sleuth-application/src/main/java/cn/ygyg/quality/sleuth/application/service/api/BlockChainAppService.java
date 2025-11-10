package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.quality.sleuth.application.task.dto.ItemTaskInfo;

import java.util.List;

public interface BlockChainAppService {
    void handleBlockChain(ItemTaskInfo taskInfo);

    void handleBlockChains(List<ItemTaskInfo> taskInfos);
}
