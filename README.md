### 本地快速启动

> 启动时指定java参数：

``` 
-Dapollo.meta=http://rdfa-cfg-config-dev.dev.ennewi.cn 
-Denv=DEV 
-Dtenant.id=1385072775085289473 
-Dspring.cloud.nacos.discovery.group=local
```

```
-Dapollo.meta=http://rdfa-cfg-config.fat.ennewi.cn
-Denv=FAT
-Dtenant.id=1385072775085289473
-Dspring.cloud.nacos.discovery.group=DEFAULT_GROUP
-Dspring.cloud.nacos.discovery.server-addr=nacos.ygyg.fat:80
-Dspring.cloud.nacos.discovery.register-enabled=false
```

```sql
create table snowflake_worker
(
    group_name       varchar(20) not null comment '分组名称',
    latest_worker_id int         not null default 0 comment '最新的workerId',
    data_version     bigint      not null default 0 comment '数据版本',
    create_time      datetime    not null default CURRENT_TIMESTAMP comment '创建时间',
    update_time      datetime    not null default CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP comment '更新时间',
    primary key (group_name)
);
alter table snowflake_worker comment '工作机器分配';


create table snowflake_worker_record
(
    record_id    bigint   not null auto_increment comment '分配记录ID',
    worker_id    int      not null default 0 comment '工作机器ID',
    host_address varchar(30) comment '主机IP',
    host_name    varchar(100) comment '主机名',
    server_port  int      not null comment '服务端口',
    create_time  datetime not null default CURRENT_TIMESTAMP comment '创建时间',
    update_time  datetime not null default CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP comment '更新时间',
    primary key (record_id)
);
alter table snowflake_worker_record comment '工作机器分配记录';

INSERT INTO `snowflake_worker` (`group_name`)
VALUES ('DefaultGroup');
```

### 框架使用说明

> 具体请参见:
http://confluence.enncloud.cn/pages/viewpage.action?pageId=451510332

### git提交规范

> Commitizen插件安装 \
> https://www.npmjs.com/package/git-cz \
> https://juejin.cn/post/6863342912320339982 \
> https://www.lmlphp.com/user/16699/article/item/481031/

### mac全局安装

```text
1、安装 commitizen
npm install -g commitizen
2、安装规范模板文件
npm install -g cz-conventional-changelog
3、使用如下命令创建.czrc 文件 【目的：写入配置】
echo '{ "path": "cz-conventional-changelog" }' > ~/.czrc
4、将git commit 替换成git cz 即可
```

#### 提交说明

| 命令  | 说明 |
|-----|---|
| feat | 新特性、新功能 |
| fix | 修改bug |
| docs | 文档修改 |
| style | 代码格式修改, 注意不是 css 修改 |
| refactor | 代码重构 |
| perf | 优化相关，比如提升性能、体验 |
| test | 测试用例修改 |
| build | 编译相关的修改，例如发布版本、对项目构建或者依赖的改动 |
| ci | 持续集成修改 |
| chore | 其他修改, 比如改变构建流程、或者增加依赖库、工具等 |
| revert | 回滚到上一个版本 |

#### YapiUpload 插件

> .idea文件夹下找到misc.xml进行如下配置:
> http://wiki.ygego.prod/pages/viewpage.action?pageId=35209092

```text
<component name="ProjectYapiConfig">
  <option name="projectToken">YApi中项目的token</option>
  <option name="projectId">YApi中项目的id</option>
  <option name="yapiUrl">http://yapi.ygego.prod</option>
  <option name="projectType">api</option>
</component>
```

> 在controller的上方注释中新增

```text
@menu yapi分组名称
```