package cn.ygyg.quality.sleuth.core.domain.mongo.repository;

import org.springframework.stereotype.Repository;

/**
 * 运营阶段
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/3/27 16:33
 * @menu 运营阶段
 */
@Repository
public class OperateCheckItemTaskRepository{} /*{
    private static final Logger log = LoggerFactory.getLogger(OperateCheckItemTaskRepository.class);

    @Autowired
    private MongoTemplate mongoTemplate;

    public void saveTask(List<OperateCheckItemTask> operateCheckItemTasks) {
        mongoTemplate.insertAll(operateCheckItemTasks);
    }


    public OperateCheckItemTask oneMessageUUIds(String uuid) {
        Query query = new Query();
        query.addCriteria(Criteria.where("message_uuid").is(uuid));
        query.addCriteria(Criteria.where("deleteFlag").is(YesOrNo._0.getCode()));
        return mongoTemplate.findOne(query, OperateCheckItemTask.class, MongoCollectionName.OPERATE_CHECK_ITEM_TASK);
    }

    *//**
     * 根据id查询详情
     *
     * @return
     *//*
    public OperateCheckItemTaskDetail queryOperateCheckItemTaskDetail(Long itemTaskDetailId) {
        return mongoTemplate.findById(itemTaskDetailId, OperateCheckItemTaskDetail.class);
    }


    public void deleteTask(String uuid) {
        Query query = new Query();
        query.addCriteria(Criteria.where("message_uuid").is(uuid));

        Update update = new Update();
        update.set("delete_flag", 1);
        mongoTemplate.updateMulti(query, update, MongoCollectionName.OPERATE_CHECK_ITEM_TASK);
    }

    public void updateTaskByDisposeInfoId(Long disposeInfoId,Integer disposeResultType) {
        Query query = new Query();
        query.addCriteria(Criteria.where("delete_flag").is(YesOrNo._0.getCode()));
        query.addCriteria(Criteria.where("dispose_info_id").is(disposeInfoId));
        query.addCriteria(Criteria.where("dispose_code").is(DisposeStateEnum.HANDLED.getCode()));
        Update update = new Update();
        update.set("dispose_result_type", disposeResultType);
        update.set("dispose_result", QualityProblemEnum.parseCode(disposeResultType).getType());
        mongoTemplate.updateMulti(query, update, MongoCollectionName.OPERATE_CHECK_ITEM_TASK);
    }


    public void deleteMessage(String uuid) {
        Query query = new Query();
        query.addCriteria(Criteria.where("uuid").is(uuid));
        Update update = new Update();
        update.set("delete_flag", 1);

        mongoTemplate.updateMulti(query, update, MongoCollectionName.OPERATE_CHECK_MESSAGE);
    }


    public void saveMessage(OperateCheckMessage operateCheckMessage) {
        mongoTemplate.insert(operateCheckMessage);
    }


    public OperateCheckItemTask findByCondition(String ennCode, String uuid, Long projectNodeSettingId, Long projectId) {
        Query query = new Query();
        query.addCriteria(Criteria.where("enn_code").is(ennCode));
        query.addCriteria(Criteria.where("message_uuid").is(uuid));
        query.addCriteria(Criteria.where("project_node_setting_id").is(projectNodeSettingId));
        query.addCriteria(Criteria.where("delete_flag").is(YesOrNo._0.getCode()));
        query.addCriteria(Criteria.where("project_id").is(projectId));
        return mongoTemplate.findOne(query, OperateCheckItemTask.class, MongoCollectionName.OPERATE_CHECK_ITEM_TASK);
    }


    public OperateCheckItemTask queryReCheckInfo(String ennCode, String itemName, Long eid, String categoryCode) {
        Query query = new Query();
        query.addCriteria(Criteria.where("enn_code").is(ennCode));
        query.addCriteria(Criteria.where("item_name").is(itemName));
        query.addCriteria(Criteria.where("enterprise_id").is(eid));
        query.addCriteria(Criteria.where("category_unique_code").is(categoryCode));
        query.addCriteria(Criteria.where("delete_flag").is(YesOrNo._0.getCode()));
        query.with(Sort.by(Sort.Order.desc("create_time")));
        return mongoTemplate.findOne(query, OperateCheckItemTask.class, MongoCollectionName.OPERATE_CHECK_ITEM_TASK);
    }

    *//**
     * 根据主键查询单条信息
     *
     * @param operateItemTaskId
     * @return
     *//*
    public OperateCheckItemTask queryTaskInfo(Long operateItemTaskId) {
        try {
            return mongoTemplate.findById(operateItemTaskId, OperateCheckItemTask.class);
        } catch (Exception e) {
            log.error("根据ID查询OperateCheckItemTask失败，错误信息{}", e);
        }
        return null;
    }

    public PagedResultVo<OperationSearchResultBo> operationSearch(OperationFirstCmd operationFirstCmd) {

        Integer pageNum = operationFirstCmd.getPageNum();
        Integer pageSize = operationFirstCmd.getPageSize();
        List<AggregationOperation> operations = new ArrayList<>();

        if (operationFirstCmd.getEnterpriseId() != null) {
            operations.add(Aggregation.match(Criteria.where("enterprise_id").is(operationFirstCmd.getEnterpriseId())));
        }
        if (operationFirstCmd.getCategoryUniqueCode() != null) {
            operations.add(Aggregation.match(Criteria.where("category_unique_code").is(operationFirstCmd.getCategoryUniqueCode())));
        }
        if (!StringUtils.isEmpty(operationFirstCmd.getEnnCode())) {
            Pattern pattern = Pattern.compile("^.*" + operationFirstCmd.getEnnCode() + ".*$", Pattern.CASE_INSENSITIVE);
            Criteria ennCode = Criteria.where("enn_code").regex(pattern);
            operations.add(Aggregation.match(ennCode));
        }
        if (!StringUtils.isEmpty(operationFirstCmd.getBatchNo())) {
            Pattern pattern = Pattern.compile("^.*" + operationFirstCmd.getBatchNo() + ".*$", Pattern.CASE_INSENSITIVE);
            Criteria batchNo = Criteria.where("batch_no").regex(pattern);
            operations.add(Aggregation.match(batchNo));
        }
        if (!StringUtils.isEmpty(operationFirstCmd.getBeginCheckTime())) {
            Date startDate = DateUtils.parseToDate(operationFirstCmd.getBeginCheckTime(), DateUtils.FMT_DEFAULT_DATATIME);
            operations.add(Aggregation.match((Criteria.where("iot_check_time").gte(startDate))));
        }
        if (!StringUtils.isEmpty(operationFirstCmd.getEndCheckTime())) {
            Date endDate = DateUtils.parseToDate(operationFirstCmd.getEndCheckTime(), DateUtil.FMT_DEFAULT_DATATIME);
            operations.add(Aggregation.match(Criteria.where("iot_check_time").lte(endDate)));
        }
        operations.add(Aggregation.match(Criteria.where("delete_flag").is(YesOrNo._0.getCode())));
        operations.add(Aggregation.group("enterprise_id", "enn_code", "category_unique_code")
                .max("iot_check_time").as("iotCheckTime")
                .count().as("recheckCount")
                .first("category_unique_code").as("categoryUniqueCode")
                .first("enterprise_id").as("enterpriseId")
                .first("enterprise_name").as("enterpriseName")
                .first("enn_code").as("ennCode")
                .first("sn_code").as("snCode")
                .first("batch_no").as("batchNo")
        );
        //查询结果集
        Aggregation queryCount = Aggregation.newAggregation(operations);
        AggregationResults<Map> aggregate = mongoTemplate.aggregate(queryCount, MongoCollectionName.OPERATE_CHECK_ITEM_TASK, Map.class);
        long totalCount = aggregate.getMappedResults().size();
        operations.add(Aggregation.sort(Sort.Direction.DESC, "iotCheckTime"));
        operations.add(Aggregation.skip((long) ((pageNum - 1) * pageSize)));
        operations.add(Aggregation.limit(pageSize));
        Aggregation aggregation = Aggregation.newAggregation(operations);
        AggregationResults<Map> results = mongoTemplate.aggregate(aggregation, MongoCollectionName.OPERATE_CHECK_ITEM_TASK, Map.class);

        //查询结果集
        List<OperationSearchResultBo> operationSearchResultBos = JsonUtil.toList(JSONObject.toJSONString(results.getMappedResults()), OperationSearchResultBo.class);

        return PageConverter.pagedResult(operationSearchResultBos, totalCount, operationFirstCmd.getPageNum(), operationFirstCmd.getPageSize());
    }

    public List<OperateCheckItemTask> projectItemQuery(ProjectItemCmd projectItemCmd) {
        List<AggregationOperation> operations = new ArrayList<>();
        if (!StringUtils.isEmpty(projectItemCmd.getCategoryUniqueCode())) {
            operations.add(Aggregation.match((Criteria.where("category_unique_code").is(projectItemCmd.getCategoryUniqueCode()))));
        }
        if (!StringUtils.isEmpty(projectItemCmd.getEnnCode())) {
            operations.add(Aggregation.match(Criteria.where("enn_code").is(projectItemCmd.getEnnCode())));
        }
        if (projectItemCmd.getEnterpriseId() != null) {
            operations.add(Aggregation.match(Criteria.where("enterprise_id").is(projectItemCmd.getEnterpriseId())));
        }
        if (projectItemCmd.getResultCode() == null) {
            //默认查询不合格和无效的数据
            operations.add(Aggregation.match(Criteria.where("result_code").in(ItemResultCodeEnum.UNQUALIFIED.getCode(), ItemResultCodeEnum.INVALID.getCode())));
        }
        operations.add(Aggregation.match(Criteria.where("delete_flag").is(YesOrNo._0.getCode())));
        operations.add(Aggregation.group("item_name")
                .max("iot_check_time").as("iotCheckTime")
                .count().as("recheckCount")
                .last("project_id").as("projectId")
                .last("project_node_setting_id").as("projectNodeSettingId")
                .first("result_code").as("resultCode")
                .first("item_name").as("itemName")
                .last("parent_note_names").as("parentNoteNames")
                .first("enterprise_id").as("enterpriseId")
                .first("enn_code").as("ennCode")
                .first("enterprise_name").as("enterpriseName")
                .first("category_unique_code").as("categoryUniqueCode")
        );
        operations.add(Aggregation.sort(Sort.Direction.DESC, "iotCheckTime"));
        Aggregation aggregation = Aggregation.newAggregation(operations);
        AggregationResults<Map> results = mongoTemplate.aggregate(aggregation, MongoCollectionName.OPERATE_CHECK_ITEM_TASK, Map.class);

        List<OperateCheckItemTask> checkItemTasks = JsonUtil.toList(JSONObject.toJSONString(results.getMappedResults()), OperateCheckItemTask.class);

        return checkItemTasks;
    }


    *//**
     * 根据批次号+企业ID 查询相关列表
     *
     * @param enterpriseId
     * @param ennCode
     * @return
     *//*
    public List<OperateCheckItemTask> queryItemTaskByBatchNo(Long enterpriseId, String ennCode, String categoryUniqueCode) {
        Query query = new Query();
        query.addCriteria(Criteria.where("ennCode").is(ennCode));
        query.addCriteria(Criteria.where("enterpriseId").is(enterpriseId));
        query.addCriteria(Criteria.where("categoryUniqueCode").is(categoryUniqueCode));
        query.addCriteria(Criteria.where("deleteFlag").is(YesOrNo._0.getCode()));
        List<OperateCheckItemTask> operateCheckItemTasks = mongoTemplate.find(query, OperateCheckItemTask.class);
        return operateCheckItemTasks;
    }


    public Page<OperateCheckItemTask> queryTaskList(ProjectItemCmd projectItemCmd) {
        Query query = new Query();
        query.addCriteria(Criteria.where("categoryUniqueCode").is(projectItemCmd.getCategoryUniqueCode()));
        query.addCriteria(Criteria.where("ennCode").is(projectItemCmd.getEnnCode()));
        query.addCriteria(Criteria.where("enterpriseId").is(projectItemCmd.getEnterpriseId()));
        query.addCriteria(Criteria.where("item_name").is(projectItemCmd.getItemName()));
        query.addCriteria(Criteria.where("deleteFlag").is(YesOrNo._0.getCode()));
        query.addCriteria(Criteria.where("result_code").in(ItemResultCodeEnum.UNQUALIFIED.getCode(), ItemResultCodeEnum.INVALID.getCode()));

        Sort sortRecheck = Sort.by(Sort.Direction.DESC, "recheck_count");
        query.with(sortRecheck);
        Pageable pageable = PageRequest.of(projectItemCmd.getPageNum() - 1, projectItemCmd.getPageSize());
        long total = mongoTemplate.count(query, OperateCheckItemTask.class);
        List tasks = mongoTemplate.find(query.with(pageable), OperateCheckItemTask.class);

        Page tasksPage = new PageImpl(tasks, pageable, total);
        return tasksPage;
    }

    public Page<OperateCheckItemTask> queryTaskDetailList(ProjectItemCmd projectItemCmd) {
        Query query = new Query();
        query.addCriteria(Criteria.where("categoryUniqueCode").is(projectItemCmd.getCategoryUniqueCode()));
        query.addCriteria(Criteria.where("ennCode").is(projectItemCmd.getEnnCode()));
        query.addCriteria(Criteria.where("enterpriseId").is(projectItemCmd.getEnterpriseId()));
        query.addCriteria(Criteria.where("item_name").is(projectItemCmd.getItemName()));
        query.addCriteria(Criteria.where("deleteFlag").is(YesOrNo._0.getCode()));
        Sort sort = Sort.by(Sort.Direction.DESC, "create_time");
        Pageable pageable = PageRequest.of(projectItemCmd.getPageNum() - 1, projectItemCmd.getPageSize(), sort);
        long total = mongoTemplate.count(query, OperateCheckItemTask.class);
        List tasks = mongoTemplate.find(query.with(pageable), OperateCheckItemTask.class);

        Page tasksPage = new PageImpl(tasks, pageable, total);
        return tasksPage;
    }

    public List<OperationSearchResultBo> queryCountList(OperationCmd operationCmd) {
        List<AggregationOperation> operations = new ArrayList<>();
        operations.add(Aggregation.match(Criteria.where("enterprise_id").in(operationCmd.getEnterpriseIds())));
        operations.add(Aggregation.match(Criteria.where("enn_code").in(operationCmd.getEnnCodeList())));
        if (operationCmd.getResultCode() != null) {
            operations.add(Aggregation.match(Criteria.where("result_code").is(operationCmd.getResultCode())));
        } else {
            operations.add(Aggregation.match(Criteria.where("result_code").in(ItemResultCodeEnum.UNQUALIFIED.getCode(), ItemResultCodeEnum.INVALID.getCode())));
        }
        if (operationCmd.getDisposeResult() != null) {
            //查询已处理并且是质量问题
            operations.add(Aggregation.match(Criteria.where("dispose_result").is(ProblemType.QUALITY_PROBLEM.getCode())));
            operations.add(Aggregation.match(Criteria.where("dispose_code").is(DisposeStateEnum.HANDLED.getCode())));
        } else {
            //未处理
            operations.add(Aggregation.match(Criteria.where("dispose_code").is(DisposeStateEnum.NOT_HANDLE.getCode())));
        }
        operations.add(Aggregation.match(Criteria.where("delete_flag").is(YesOrNo._0.getCode())));
        operations.add(Aggregation.group("enterprise_id", "enn_code", "category_unique_code")
                .count().as("recheckCount")
                .first("category_unique_code").as("categoryUniqueCode")
                .first("enterprise_id").as("enterpriseId")
                .first("enn_code").as("ennCode")
        );
        //查询结果集
        Aggregation aggregation = Aggregation.newAggregation(operations);
        AggregationResults<Map> results = mongoTemplate.aggregate(aggregation, MongoCollectionName.OPERATE_CHECK_ITEM_TASK, Map.class);

        //查询结果集
        List<OperationSearchResultBo> operationSearchResultBos = JsonUtil.toList(JSONObject.toJSONString(results.getMappedResults()), OperationSearchResultBo.class);
        return operationSearchResultBos;
    }

    public List<SleuthCheckItemStatisticsBo> queryStatistics(Date startTime, Date endTime) {

        List<AggregationOperation> operations = new ArrayList<>();
        operations.add(Aggregation.match(Criteria.where("latest_recheck_flag").is(1)));
        operations.add(Aggregation.match(Criteria.where("delete_flag").is(YesOrNo._0.getCode())));
        if (startTime != null) {
            operations.add(Aggregation.match(Criteria.where("create_time").gte(startTime)));
        }
        operations.add(Aggregation.match(Criteria.where("create_time").lt(endTime)));
        AggregationExpression conditionTrueNum = ConditionalOperators.Cond
                .when(Criteria.where("result_code").is(1)).then(1).otherwise(0);
        AggregationExpression conditionFalseNum = ConditionalOperators.Cond.when(Criteria.where("result_code").in(2, 3)).then(1).otherwise(0);

        operations.add(Aggregation.group("enterprise_id", "category_unique_code", "batch_no", "item_name", "goods_code")
                .last("item_name").as("itemName")
                .last("batch_no").as("batchNo")
                .last("goods_code").as("goodsCode")
                .last("category_unique_code").as("categoryUniqueCode")
                .last("enterprise_id").as("enterpriseId")
                .last("enterprise_name").as("enterpriseName")
                .last("scope_type").as("nodeScope")
                .count().as("totalNum")
                .sum(conditionTrueNum).as("trueNum")
                .sum(conditionFalseNum).as("falseNum"))
        ;

        Aggregation aggregation = Aggregation.newAggregation(operations);
        AggregationResults<SleuthCheckItemStatisticsBo> results = mongoTemplate.aggregate(aggregation, MongoCollectionName.OPERATE_CHECK_ITEM_TASK, SleuthCheckItemStatisticsBo.class);
        return results.getMappedResults();
    }


    public PagedResultVo<OperationItemDetailBo> selectErrorItemDetail(ItemErrorPageCmd baseCmd) {
        LookupOperation lookupOperation = LookupOperation.newLookup()
                .from(MongoCollectionName.OPERATE_CHECK_ITEM_TASK)
                .localField("operate_item_task_id")
                .foreignField("_id")
                .as("task");
        List<AggregationOperation> operations = Lists.newArrayList(lookupOperation);
        operations.add(Aggregation.match(Criteria.where("task.item_name").is(baseCmd.getItemName())));
        operations.add(Aggregation.match(Criteria.where("task.enterprise_id").is(baseCmd.getEnterpriseId())));
        operations.add(Aggregation.match(Criteria.where("task.category_unique_code").in(baseCmd.getCategoryUniqueCodes())));
        operations.add(Aggregation.match(Criteria.where("task.create_time").gte(DateUtil.parseToDate(baseCmd.getStartDate(), DateUtils.FMT_DEFAULT_DATA))));
        operations.add(Aggregation.match(Criteria.where("task.create_time").lt(DateUtil.parseToDate(baseCmd.getEndDate(), DateUtils.FMT_DEFAULT_DATA))));
        List<Integer> resultCodes = Lists.newArrayList(ItemResultCodeEnum.UNQUALIFIED.getCode(), ItemResultCodeEnum.INVALID.getCode());
        operations.add(Aggregation.match(Criteria.where("task.result_code").in(resultCodes)));
        operations.add(Aggregation.match(Criteria.where("task.latest_recheck_flag").is(1)));
        if (baseCmd.getDisposeResultType() != null && baseCmd.getDisposeResultType() > -1) {
            operations.add(Aggregation.match(Criteria.where("task.dispose_result_type").is(baseCmd.getDisposeResultType())));
        }

        operations.add(Aggregation.unwind("task", "1"));
        //结果集映射
        ProjectionOperation projectionOperation = Aggregation.project().and("rule_config").as("ruleConfig")
                .and("task.item_name").as("itemName")
                .and("task.enterprise_id").as("enterpriseId")
                .and("task.enn_code").as("ennCode")
                .and("task.batch_no").as("batchNo")
                .and("task.create_time").as("checkTime")
                .and("task.dispose_result_type").as("disposeResultType");
        operations.add(projectionOperation);
        Long totalNum = mongoTemplate.aggregate(Aggregation.newAggregation(operations), MongoCollectionName.OPERATE_CHECK_ITEM_TASK_DETAIL, OperationItemDetailBo.class).getMappedResults().stream().count();

        SortOperation orderOperation = Aggregation.sort(Sort.by(Sort.Direction.DESC, "checkTime"));
        SkipOperation skipOperation = Aggregation.skip(Long.valueOf(baseCmd.getPageNum() - 1) * baseCmd.getPageSize());
        LimitOperation limitOperation = Aggregation.limit(baseCmd.getPageSize());
        operations.addAll(Lists.newArrayList(orderOperation, skipOperation, limitOperation));
        List<OperationItemDetailBo> taskDetails = mongoTemplate.aggregate(Aggregation.newAggregation(operations), MongoCollectionName.OPERATE_CHECK_ITEM_TASK_DETAIL, OperationItemDetailBo.class).getMappedResults();

        return PageConverter.pagedResult(taskDetails, totalNum, baseCmd.getPageNum(), baseCmd.getPageSize());
    }

    *//**
     * 实时查询时间分布
     *
     * @param cmd
     * @return
     *//*
    public List<AnomalyCountByTimeBo> queryTaskByTimeGroup(ProcessedListCmd cmd) {
        List<AggregationOperation> operations = new ArrayList<>();
        operations.add(Aggregation.match(Criteria.where("delete_flag").is(YesOrNo._0.getCode())));
        operations.add(Aggregation.match(Criteria.where("item_name").is(cmd.getItemName())));
        operations.add(Aggregation.match(Criteria.where("enterprise_id").is(cmd.getEnterpriseId())));
        operations.add(Aggregation.match(Criteria.where("scope_type").is(cmd.getScopeType())));
        operations.add(Aggregation.match(Criteria.where("result_code").is(2)));
        Aggregation aggregation = Aggregation.newAggregation(operations);
        AggregationResults<OperateCheckItemTask> results = mongoTemplate.aggregate(aggregation, MongoCollectionName.OPERATE_CHECK_ITEM_TASK, OperateCheckItemTask.class);
        List<OperateCheckItemTask> mappedResults = results.getMappedResults();
        //判空
        if (CollectionUtils.isEmpty(mappedResults)) {
            return Lists.newArrayList();
        }
        //更改时间格式为yyyy-MM-dd
        mappedResults.forEach(x -> {
            x.setCreateTime(DateUtils.parseToDate(DateUtils.format(x.getCreateTime(), DateUtils.FMT_DEFAULT_DATA)));
        });
        List<OperateCheckItemTask> taskList = new ArrayList<>();
        if (cmd.getScopeType() == 0) {
            Map<String, OperateCheckItemTask> taskMap = mappedResults.stream().collect(Collectors.toMap(x -> x.getEnnCode(), Function.identity(), (k1, k2) -> k2));
            taskList = new ArrayList<>(taskMap.values());
        }
        if (cmd.getScopeType() == 1) {
            Map<String, OperateCheckItemTask> taskMap = mappedResults.stream().collect(Collectors.toMap(x -> x.getBatchNo(), Function.identity(), (k1, k2) -> k2));
            taskList = new ArrayList<>(taskMap.values());
        }
        Map<Date, List<OperateCheckItemTask>> map = taskList.stream().collect(Collectors.groupingBy(OperateCheckItemTask::getCreateTime));
        List<AnomalyCountByTimeBo> anomalyCountByTimeBos = Lists.newArrayList();
        for (Date d : map.keySet()) {
            AnomalyCountByTimeBo anomalyCountByTimeBo = new AnomalyCountByTimeBo();
            anomalyCountByTimeBo.setDateTime(DateUtils.getFormatDate(d, DateUtils.FMT_DEFAULT_DATA));
            anomalyCountByTimeBo.setCount((long) map.get(d).size());
            anomalyCountByTimeBos.add(anomalyCountByTimeBo);
        }

        return anomalyCountByTimeBos;
    }

    *//**
     * 异常明细二级列表
     *
     * @param cmd
     * @return
     *//*
    public PagedResultVo<AnomalyDetailsBo> pageTaskDetailByCondtion(AnomalyDataBatchCmd cmd) {


        LookupOperation idea = LookupOperation.newLookup()
                // 这里是次表的名称[主表是你下面执行查询所写的哪个表]
                .from(MongoCollectionName.OPERATE_CHECK_ITEM_TASK)
                // 这里是主表打算用哪个字段来和上面那个次表进行关联
                .localField("operate_item_task_id")
                // 这里是次表用来和主表进行关联的字段
                .foreignField("_id")
                // 这样他们就有了一个临时表,给他取个别名
                .as("item_task");

        Criteria criteria = new Criteria();

        if (cmd.getDisposeInfoId() == null) {
            criteria.andOperator(
                    // 这里是在主表执行的筛选条件
                    Criteria.where("result_code").in(ItemResultCodeEnum.UNQUALIFIED.getCode(), ItemResultCodeEnum.INVALID.getCode()),
                    //  Criteria.where("create_time").lt(startTime),
                    // 这里就用上面的别名idea.status指定关联临时表中的字段筛选关系
                    Criteria.where("item_task.batch_no").is(cmd.getBatchNo()),
                    Criteria.where("item_task.dispose_code").is(DisposeStateEnum.NOT_HANDLE.getCode()),
                    Criteria.where("item_task.delete_flag").is(YesOrNo._0.getCode()),
                    Criteria.where("delete_flag").is(YesOrNo._0.getCode()),
                    Criteria.where("item_task.category_unique_code").in(cmd.getCategoryUniqueCodes()),
                    Criteria.where("item_task.item_name").is(cmd.getItemName())

            );
        } else {
            criteria.andOperator(
                    // 这里是在主表执行的筛选条件
                    Criteria.where("item_task.dispose_info_id").is(cmd.getDisposeInfoId()),
                    Criteria.where("delete_flag").is(YesOrNo._0.getCode())
            );
        }


        ProjectionOperation project = Aggregation.project()
                .and("_id").as("itemTaskDetailId")
                .and("item_task.enn_code").as("ennCode")
                .and("item_task.batch_no").as("batchNo")
                .and("item_rule_name").as("itemRuleName")
                .and("item_task.enterprise_id").as("enterpriseId")
                .and("rule_config").as("ruleConfig")
                .and("iot_check_time").as("iotCheckTime")
                .and("item_task.goods_code").as("goodsCode")
                .and("actual_value").as("actualValue")
                .and("plan_value").as("planValue")
                .and("execute_express").as("executeExpress")
                .and("create_time").as("createTime")
                .and("item_rule_condition").as("itemRuleCondition");


        Aggregation aggregation = Aggregation.newAggregation(
                // 关联临时表
                idea,
                // 添加筛选流程
                Aggregation.match(criteria),
                project,
                // 添加排序规则,[注意这里由于处理器使用在分组后，刚好需要按照分组统计后AS的别名进行排序，所以这里的排序字段一定要和AS对应]
                //   Aggregation.sort(new Sort(Sort.Direction.DESC, "likeCount")),
//                Aggregation.sort(Sort.Direction.DESC, "iotCheckTime"),
                // 进行分页配置
                Aggregation.skip((long) ((cmd.getPageNum() - 1) * cmd.getPageSize())),
                Aggregation.limit(cmd.getPageSize())
        );

        AggregationResults<AnomalyDetailsBo> results = mongoTemplate.aggregate(aggregation, MongoCollectionName.OPERATE_CHECK_ITEM_TASK_DETAIL, AnomalyDetailsBo.class);

        List<AnomalyDetailsBo> mappedResults = results.getMappedResults();

        CountOperation totalCount = Aggregation.count().as("totalCount");
        Aggregation totalAggregation = Aggregation.newAggregation(
                // 关联临时表
                idea,
                // 添加筛选流程
                Aggregation.match(criteria),
                totalCount
        );
        AggregationResults<Map> countResult = mongoTemplate.aggregate(totalAggregation, MongoCollectionName.OPERATE_CHECK_ITEM_TASK_DETAIL, Map.class);
        //如果为空 提示重新刷新页面
        Assert.isNotTrue(CollectionUtils.isEmpty(countResult.getMappedResults()), "当前批次已处理,请重新刷新页面！");
        Long total = Long.valueOf(countResult.getMappedResults().get(0).get("totalCount").toString());

        return PageConverter.pagedResult(mappedResults, total, cmd.getPageNum(), cmd.getPageSize());
    }

    *//**
     * 异常处理提交后的表更新操作
     *
     * @param cmd
     *//*
    public void updateTaskInfo(UpdateStatisticsDisposeCmd cmd) {

        Query query = new Query();
        query.addCriteria(Criteria.where("item_name").is(cmd.getItemName()));
        query.addCriteria(Criteria.where("enterprise_id").is(cmd.getEnterpriseId()));
        query.addCriteria(Criteria.where("result_code").in(ItemResultCodeEnum.UNQUALIFIED.getCode(), ItemResultCodeEnum.INVALID.getCode()));
        query.addCriteria(Criteria.where("dispose_code").is(DisposeStateEnum.NOT_HANDLE.getCode()));
        query.addCriteria(Criteria.where("delete_flag").is(0));
        query.addCriteria(Criteria.where("batch_no").in(cmd.getBatchNoList()));
        query.addCriteria(Criteria.where("create_time").lte(cmd.getDate()));
        query.addCriteria(Criteria.where("latest_recheck_flag").is(1));
        query.addCriteria(Criteria.where("category_unique_code").in(cmd.getCategoryUniqueCodes()));

        Update update = new Update();
        update.set("dispose_info_id", cmd.getDisposeInfoId());
        update.set("dispose_result_type", cmd.getDisposeResultType());
        update.set("dispose_code", DisposeStateEnum.HANDLED.getCode());
        update.set("dispose_result", cmd.getDisposeResult());
        mongoTemplate.updateMulti(query, update, MongoCollectionName.OPERATE_CHECK_ITEM_TASK);
    }

    *//**
     * 异常概述
     *
     * @param cmd
     * @return
     *//*
    public List<ExceptionSurveyBo> anomalyGoodsCount(QueryAbnormalCountCmd cmd) {

        List<AggregationOperation> operations = new ArrayList<>();

        LookupOperation idea = LookupOperation.newLookup()
                // 这里是次表的名称[主表是你下面执行查询所写的哪个表]
                .from(MongoCollectionName.OPERATE_CHECK_ITEM_TASK)
                // 这里是主表打算用哪个字段来和上面那个次表进行关联
                .localField("operate_item_task_id")
                // 这里是次表用来和主表进行关联的字段
                .foreignField("_id")
                // 这样他们就有了一个临时表,给他取个别名
                .as("item_task");
        operations.add(idea);

        Criteria criteria = new Criteria();
        criteria.andOperator(
                // 这里是在主表执行的筛选条件
                Criteria.where("result_code").in(ItemResultCodeEnum.UNQUALIFIED.getCode(), ItemResultCodeEnum.INVALID.getCode()),
                Criteria.where("item_task.enterprise_id").is(cmd.getEnterpriseId()),
                Criteria.where("item_task.item_name").is(cmd.getItemName()),
                // 这里就用上面的别名idea.status指定关联临时表中的字段筛选关系
                Criteria.where("item_task.dispose_code").is(DisposeStateEnum.NOT_HANDLE.getCode()),
                Criteria.where("item_task.delete_flag").is(YesOrNo._0.getCode()),
                Criteria.where("item_task.latest_recheck_flag").is(1),
                Criteria.where("delete_flag").is(YesOrNo._0.getCode()),
                Criteria.where("item_task.category_unique_code").in(cmd.getCategoryUniqueCodeList())
        );

        operations.add(Aggregation.match(criteria));
        if (!CollectionUtils.isEmpty(cmd.getBatchNoList())) {
            operations.add(Aggregation.match(Criteria.where("item_task.batch_no").in(cmd.getBatchNoList())));
        }
        ProjectionOperation project = Aggregation.project()
                .and("item_task.enn_code").as("ennCode")
                .and("item_rule_name").as("itemRuleName")
                .and("item_task.batch_no").as("batchNo");
        operations.add(project);

        if (cmd.getScopeType() == 1) {
            operations.add(Aggregation.group("batchNo", "itemRuleName")
                    .last("itemRuleName").as("itemRuleName")
                    .count().as("count"));
        }
        if (cmd.getScopeType() == 0) {
            operations.add(Aggregation.group("ennCode", "itemRuleName")
                    .last("itemRuleName").as("itemRuleName")
                    .count().as("count"));
        }


        Aggregation aggregation = Aggregation.newAggregation(operations);

        AggregationResults<AbnormalGoodsCount> countResult = mongoTemplate.aggregate(aggregation, MongoCollectionName.OPERATE_CHECK_ITEM_TASK_DETAIL, AbnormalGoodsCount.class);
        List<AbnormalGoodsCount> countList = countResult.getMappedResults();
        if (CollectionUtils.isEmpty(countList)) {
            return Lists.newArrayList();
        }
        Map<String, List<AbnormalGoodsCount>> listMap = countList.stream().collect(Collectors.groupingBy(AbnormalGoodsCount::getItemRuleName));
        List<ExceptionSurveyBo> bos = new ArrayList<>();
        listMap.forEach((k, v) -> {
            ExceptionSurveyBo exceptionSurveyBo = new ExceptionSurveyBo();
            exceptionSurveyBo.setCheckItemName(k);
            exceptionSurveyBo.setGoodsCount(v.size());
            bos.add(exceptionSurveyBo);
        });
        return bos;
    }

    public Long queryGoodsCount(QualityIndexQueryCmd peGoodsCmd) {
        List<AggregationOperation> operations = new ArrayList<>();

        operations.add(Aggregation.match(Criteria.where("enterprise_id").is(peGoodsCmd.getEnterpriseId())));
        operations.add(Aggregation.match(Criteria.where("category_unique_code").in(peGoodsCmd.getCategoryUniqueCodeList())));
        operations.add(Aggregation.match(Criteria.where("delete_flag").is(YesOrNo._0.getCode())));
        operations.add(Aggregation.match(Criteria.where("result_code").in(ItemResultCodeEnum.UNQUALIFIED.getCode(), ItemResultCodeEnum.INVALID.getCode())));
        if (!StringUtils.isEmpty(peGoodsCmd.getItemName())) {
            operations.add(Aggregation.match(Criteria.where("item_name").is(peGoodsCmd.getItemName())));
            operations.add(Aggregation.match(Criteria.where("dispose_code").is(DisposeStateEnum.NOT_HANDLE.getCode())));
        } else {
            operations.add(Aggregation.match(Criteria.where("item_name").ne("").ne(null)));
        }
        if (!CollectionUtils.isEmpty(peGoodsCmd.getBatchList())) {
            operations.add(Aggregation.match(Criteria.where("batch_no").in(peGoodsCmd.getBatchList())));
        }
        operations.add(Aggregation.group("enn_code")
                .first("enn_code").as("ennCode")
        );
        //查询结果集
        Aggregation aggregation = Aggregation.newAggregation(operations);
        AggregationResults<Map> aggregateMap = mongoTemplate.aggregate(aggregation, MongoCollectionName.OPERATE_CHECK_ITEM_TASK, Map.class);
        List<Map> mappedResults = aggregateMap.getMappedResults();
        if (!CollectionUtils.isEmpty(mappedResults)) {
            long count = mappedResults.size();
            return count;
        }
        return 0l;
    }

    *//**
     * 查询 指标分布
     *
     * @param cmd
     * @return
     *//*
    public List<ItemIndexDistributionBo> queryItemIndexDistributionBos(ItemIndexDistributionCmd cmd) {
        LookupOperation idea = LookupOperation.newLookup()
                // 这里是次表的名称[主表是你下面执行查询所写的哪个表]
                .from(MongoCollectionName.OPERATE_CHECK_ITEM_TASK)
                // 这里是主表打算用哪个字段来和上面那个次表进行关联
                .localField("operate_item_task_id")
                // 这里是次表用来和主表进行关联的字段
                .foreignField("_id")
                // 这样他们就有了一个临时表,给他取个别名
                .as("item_task");

        Criteria criteria = new Criteria();

        if (cmd.getDisposeInfoId() == null) {
            criteria.andOperator(
                    // 这里是在主表执行的筛选条件
                    Criteria.where("result_code").in(ItemResultCodeEnum.UNQUALIFIED.getCode(), ItemResultCodeEnum.INVALID.getCode()),
                    Criteria.where("item_task.dispose_code").is(DisposeStateEnum.NOT_HANDLE.getCode()),
                    Criteria.where("item_task.delete_flag").is(YesOrNo._0.getCode()),
                    Criteria.where("delete_flag").is(YesOrNo._0.getCode()),
                    Criteria.where("item_task.category_unique_code").in(cmd.getCategoryUniqueCodes()),
                    Criteria.where("item_task.item_name").is(cmd.getItemName()),
                    Criteria.where("item_rule_name").is(cmd.getCheckItemName()),
                    Criteria.where("item_task.enterprise_id").is(cmd.getEnterpriseId()),
                    Criteria.where("item_task.scope_type").is(cmd.getScopeType())
            );
        } else {
            criteria.andOperator(
                    // 这里是在主表执行的筛选条件
                    Criteria.where("item_task.dispose_info_id").is(cmd.getDisposeInfoId()),
                    Criteria.where("delete_flag").is(YesOrNo._0.getCode())
            );
        }

        ProjectionOperation project = Aggregation.project()
                .and("item_task.enn_code").as("ennCode")
                .and("actual_value").as("actualValue")
                .and("rule_config").as("ruleConfig");

        Aggregation aggregation = Aggregation.newAggregation(
                // 关联临时表
                idea,
                // 添加筛选流程
                Aggregation.match(criteria),
                project
        );

        AggregationResults<ItemIndexDistributionBo> results = mongoTemplate.aggregate(aggregation, MongoCollectionName.OPERATE_CHECK_ITEM_TASK_DETAIL, ItemIndexDistributionBo.class);

        List<ItemIndexDistributionBo> mappedResults = results.getMappedResults();

        return mappedResults;
    }

    public List<AbnormalGoodsCountBo> batchGoodsAnomalyCount(QualityIndexQueryCmd peGoodsCmd) {
        List<AggregationOperation> operations = new ArrayList<>();

        operations.add(Aggregation.match(Criteria.where("enterprise_id").is(peGoodsCmd.getEnterpriseId())));
        operations.add(Aggregation.match(Criteria.where("category_unique_code").in(peGoodsCmd.getCategoryUniqueCodeList())));
        operations.add(Aggregation.match(Criteria.where("delete_flag").is(YesOrNo._0.getCode())));
        operations.add(Aggregation.match(Criteria.where("result_code").in(ItemResultCodeEnum.UNQUALIFIED.getCode(), ItemResultCodeEnum.INVALID.getCode())));
        if (!StringUtils.isEmpty(peGoodsCmd.getItemName())) {
            operations.add(Aggregation.match(Criteria.where("item_name").is(peGoodsCmd.getItemName())));
            operations.add(Aggregation.match(Criteria.where("dispose_code").is(peGoodsCmd.getDisposeStatus())));
        }

        operations.add(Aggregation.match(Criteria.where("batch_no").in(peGoodsCmd.getBatchList())));

        operations.add(Aggregation.group("batch_no", "enn_code")
                .first("batch_no").as("batchNo")
                .first("enn_code").as("ennCode")
        );
        //查询结果集
        Aggregation aggregation = Aggregation.newAggregation(operations);
        AggregationResults<Map> aggregateMap = mongoTemplate.aggregate(aggregation, MongoCollectionName.OPERATE_CHECK_ITEM_TASK, Map.class);
        List<Map> mappedResults = aggregateMap.getMappedResults();
        if (CollectionUtils.isEmpty(mappedResults)) {
            return null;
        }
        List<AbnormalGoodsCountBo> abnormalGoodsCountBos = JsonUtil.toList(JSONObject.toJSONString(mappedResults), AbnormalGoodsCountBo.class);
        Map<String, List<AbnormalGoodsCountBo>> collect = abnormalGoodsCountBos.stream().collect(Collectors.groupingBy(AbnormalGoodsCountBo::getBatchNo));
        List<AbnormalGoodsCountBo> goodsCountBos = new ArrayList<>();
        for (String batchNo : collect.keySet()) {
            AbnormalGoodsCountBo goodsCountBo = new AbnormalGoodsCountBo();
            goodsCountBo.setBatchNo(batchNo);
            Integer size = collect.get(batchNo).size();
            goodsCountBo.setGoodsCount(size.longValue());
            goodsCountBos.add(goodsCountBo);
        }
        return goodsCountBos;


    }

    *//**
     * 查询数值型检测项
     *
     * @return
     *//*
    public List<RuleNameConfigBo> queryIndexCheckItem(QueryAbnormalCountCmd cmd) {
        List<AggregationOperation> operations = new ArrayList<>();

        LookupOperation idea = LookupOperation.newLookup()
                // 这里是次表的名称[主表是你下面执行查询所写的哪个表]
                .from(MongoCollectionName.OPERATE_CHECK_ITEM_TASK)
                // 这里是主表打算用哪个字段来和上面那个次表进行关联
                .localField("operate_item_task_id")
                // 这里是次表用来和主表进行关联的字段
                .foreignField("_id")
                // 这样他们就有了一个临时表,给他取个别名
                .as("item_task");
        operations.add(idea);

        Criteria criteria = new Criteria();

        if (!Objects.isNull(cmd.getDisposeInfoId())) {
            operations.add(Aggregation.match(Criteria.where("delete_flag").is(YesOrNo._0.getCode())));
            operations.add(Aggregation.match(Criteria.where("result_code").in(ItemResultCodeEnum.UNQUALIFIED.getCode(), ItemResultCodeEnum.INVALID.getCode())));
            operations.add(Aggregation.match(Criteria.where("item_task.dispose_info_id").is(cmd.getDisposeInfoId())));
        } else {
            criteria.andOperator(
                    // 这里是在主表执行的筛选条件
                    Criteria.where("result_code").in(ItemResultCodeEnum.UNQUALIFIED.getCode(), ItemResultCodeEnum.INVALID.getCode()),
                    Criteria.where("item_task.enterprise_id").is(cmd.getEnterpriseId()),
                    Criteria.where("item_task.item_name").is(cmd.getItemName()),
                    Criteria.where("item_task.scope_type").is(cmd.getScopeType()),
                    // 这里就用上面的别名idea.status指定关联临时表中的字段筛选关系
                    Criteria.where("item_task.dispose_code").is(DisposeStateEnum.NOT_HANDLE.getCode()),
                    Criteria.where("item_task.delete_flag").is(YesOrNo._0.getCode()),
                    Criteria.where("item_task.latest_recheck_flag").is(1),
                    Criteria.where("delete_flag").is(YesOrNo._0.getCode()),
                    Criteria.where("item_task.category_unique_code").in(cmd.getCategoryUniqueCodeList())
            );
        }

        operations.add(Aggregation.match(criteria));
        ProjectionOperation project = Aggregation.project()
                .and("item_rule_name").as("itemRuleName")
                .and("rule_config").as("ruleConfig");
        operations.add(project);


        Aggregation aggregation = Aggregation.newAggregation(operations);

        AggregationResults<RuleNameConfigBo> countResult = mongoTemplate.aggregate(aggregation, MongoCollectionName.OPERATE_CHECK_ITEM_TASK_DETAIL, RuleNameConfigBo.class);
        List<RuleNameConfigBo> countList = countResult.getMappedResults();
        if (CollectionUtils.isEmpty(countList)) {
            return Lists.newArrayList();
        }

        return countList;
    }
}*/
