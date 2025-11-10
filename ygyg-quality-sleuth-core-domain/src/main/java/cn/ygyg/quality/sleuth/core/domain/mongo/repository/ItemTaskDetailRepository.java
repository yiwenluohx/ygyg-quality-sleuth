package cn.ygyg.quality.sleuth.core.domain.mongo.repository;

import org.springframework.stereotype.Repository;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/4/4 9:47
 * @menu
 */
@Repository
public class ItemTaskDetailRepository{} /*{
    private static final Logger log = LoggerFactory.getLogger(ItemTaskDetailRepository.class);

    @Autowired
    private MongoTemplate mongoTemplate;


    public List<OperateCheckItemTaskDetail> queryItemDetail(List<Long> taskIds) {
        Query query = new Query();
        query.addCriteria(Criteria.where("operateItemTaskId").in(taskIds));
        query.addCriteria(Criteria.where("deleteFlag").is(YesOrNo._0.getCode()));
        List<OperateCheckItemTaskDetail> operateCheckItemTaskDetails = mongoTemplate.find(query, OperateCheckItemTaskDetail.class);
        return operateCheckItemTaskDetails;
    }

    public void saveTaskDetail(List<OperateCheckItemTaskDetail> operateCheckItemTaskDetails) {
        mongoTemplate.insertAll(operateCheckItemTaskDetails);
    }


    public List<OperateCheckItemTaskDetail> listByDataUUIds(List<String> uuids) {
        Query query = new Query();
        query.addCriteria(Criteria.where("data_uuid").in(uuids));
        query.addCriteria(Criteria.where("deleteFlag").is(YesOrNo._0.getCode()));
        return mongoTemplate.find(query, OperateCheckItemTaskDetail.class);
    }



    public void deleteTaskDetail(String uuid) {
        Query query = new Query();
        query.addCriteria(Criteria.where("message_uuid").is(uuid));

        Update update = new Update();
        update.set("delete_flag", 1);
        mongoTemplate.updateMulti(query, update, MongoCollectionName.OPERATE_CHECK_ITEM_TASK_DETAIL);
    }
}*/
