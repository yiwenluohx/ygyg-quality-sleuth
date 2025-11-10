package cn.ygyg.quality.sleuth.core.domain.mongo.repository;

import cn.ygyg.quality.sleuth.core.domain.mongo.MongoCollectionName;
import cn.ygyg.quality.sleuth.core.domain.mongo.entity.OperateCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.mongo.entity.OperateCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.mongo.entity.OperateCheckMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;


/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/7/3 6:15 PM
 * @menu
 */
@Repository
public class WashRepository {

    @Autowired
    private MongoTemplate mongoTemplate;


    public List<OperateCheckMessage> queryMessage(Date startTime, Date endTime, int pageNum) {
        Query query = new Query();
        query.addCriteria(Criteria.where("create_time").gte(startTime).lt(endTime));
        query.with(Sort.by("create_time"));
        query.skip((pageNum - 1) * 500);
        query.limit(500);
        return mongoTemplate.find(query, OperateCheckMessage.class, MongoCollectionName.OPERATE_CHECK_MESSAGE);
    }

    public List<OperateCheckItemTask> queryTask(Date startTime, Date endTime, int pageNum) {
        Query query = new Query();
        query.addCriteria(Criteria.where("create_time").gte(startTime).lt(endTime));
        query.with(Sort.by("create_time"));
        query.skip((pageNum - 1) * 500);
        query.limit(500);
        return mongoTemplate.find(query, OperateCheckItemTask.class,MongoCollectionName.OPERATE_CHECK_ITEM_TASK);
    }


    public List<OperateCheckItemTaskDetail> queryTaskDetail(Date startTime, Date endTime, int pageNum) {
        Query query = new Query();
        query.addCriteria(Criteria.where("create_time").gte(startTime).lt(endTime));
        query.with(Sort.by("create_time"));
        query.skip((pageNum - 1) * 500);
        query.limit(500);
        return mongoTemplate.find(query, OperateCheckItemTaskDetail.class,MongoCollectionName.OPERATE_CHECK_ITEM_TASK_DETAIL);
    }


}
