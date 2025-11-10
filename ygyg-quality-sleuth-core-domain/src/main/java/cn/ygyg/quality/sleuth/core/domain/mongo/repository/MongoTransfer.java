package cn.ygyg.quality.sleuth.core.domain.mongo.repository;

import org.springframework.stereotype.Service;

/**
 * 事务
 *
 * @author S·D
 * @version 1.0.0
 * @date: 2023/3/28 下午3:54
 * @menu
 */
@Service
public class MongoTransfer{} /*{

    *//**
     * 日志
     *//*
    private final static Logger log = LoggerFactory.getLogger(MongoTransfer.class);

    @Autowired
    private MongoClient mongoClient;

    public <T> T transfer(Supplier<T> handleFun) {
        ClientSession clientSession = mongoClient.startSession();

        try {
            clientSession.startTransaction();
            T t = handleFun.get();
            clientSession.commitTransaction();
            return t;
        } catch (Exception e) {
            log.error("MongoTransfer-error", e);
            clientSession.abortTransaction();
        } finally {
            clientSession.close();
        }
        return null;
    }

}*/
