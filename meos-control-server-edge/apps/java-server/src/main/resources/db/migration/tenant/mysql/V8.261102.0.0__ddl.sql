-- ============================================================================
-- meos_control 数据库初始化脚本（结构）
-- 内容：全部表与公共例程（公共例程位于文件顶部）
-- 执行：在全新 meos_control 库上执行；需先于 V8.261102.0.1__init_data.sql（数据）
-- 说明：下列表由控制服务（dtp-meos-server）负责创建与维护，不在本文件中：
--   equip_record、equip_record_log、rc_calculate_result、rc_calculate_result_detail、
--   strategy_cfg、strategy_date_cfg、strategy_plan_cfg、demand_compute_result、
--   demand_strategy、demand_strategy_date、demand_strategy_plan
-- ============================================================================

-- ============================================================================
-- 公共例程
-- ============================================================================

-- add_table_index：索引不存在时创建（幂等，供增量脚本使用）
-- 参数：tablename-目标表；indexname-索引名；createindexsql-完整 create index 语句
drop procedure if exists add_table_index;
delimiter $$
create procedure add_table_index(in tablename varchar(64), in indexname varchar(64), in createindexsql text)
    modifies sql data
begin
    declare indexcount int;

    select count(*)
    into indexcount
    from information_schema.STATISTICS
    where table_schema = database()
      and table_name = tablename
      and index_name = indexname;

    if (indexcount = 0) then
        set @createindexsql = createindexsql;
        prepare createindexstmt from @createindexsql;
        execute createindexstmt;
        deallocate prepare createindexstmt;
    end if;
end $$
delimiter ;

-- drop_table_index：索引存在时删除（幂等，供增量脚本使用）
-- 参数：tablename-目标表；indexname-索引名
drop procedure if exists drop_table_index;
delimiter $$
create procedure drop_table_index(in tablename varchar(64), in indexname varchar(64))
    modifies sql data
begin
    declare indexcount int;

    select count(*)
    into indexcount
    from information_schema.STATISTICS
    where table_schema = database()
      and table_name = tablename
      and index_name = indexname;

    if (indexcount > 0) then
        set @dropindexsql = concat('drop index ', indexname, ' on ', tablename);
        prepare dropindexstmt from @dropindexsql;
        execute dropindexstmt;
        deallocate prepare dropindexstmt;
    end if;
end $$
delimiter ;

-- add_table_column：列不存在时新增（幂等，供增量脚本使用）
-- 参数：tablename-目标表；columnname-列名；createcolumnsql-完整 add column 语句
drop procedure if exists add_table_column;
delimiter $$
create procedure add_table_column(in tablename varchar(64), in columnname varchar(64), in createcolumnsql text)
    modifies sql data
begin
    declare columncount int;

    select count(*)
    into columncount
    from information_schema.COLUMNS
    where table_schema = database()
      and table_name = tablename
      and column_name = columnname;

    if (columncount = 0) then
        set @updatecolumnsql = createcolumnsql;
        prepare createcolumnstmt from @updatecolumnsql;
        execute createcolumnstmt;
        deallocate prepare createcolumnstmt;
    end if;
end $$
delimiter ;

-- edit_table_column：列存在时修改（供增量脚本使用）
-- 参数：tablename-目标表；columnname-列名；updatecolumnsql-完整 modify 语句
drop procedure if exists edit_table_column;
delimiter $$
create procedure edit_table_column(in tablename varchar(64), in columnname varchar(64), in updatecolumnsql text)
    modifies sql data
begin
    declare columncount int;

    select count(*)
    into columncount
    from information_schema.COLUMNS
    where table_schema = database()
      and table_name = tablename
      and column_name = columnname;

    if (columncount > 0) then
        set @updatecolumnsql = updatecolumnsql;
        prepare updatecolumnstmt from @updatecolumnsql;
        execute updatecolumnstmt;
        deallocate prepare updatecolumnstmt;
    end if;
end $$
delimiter ;

-- drop_table_column：列存在时删除（幂等，供增量脚本使用）
-- 参数：tablename-目标表；columnname-列名
drop procedure if exists drop_table_column;
delimiter $$
create procedure drop_table_column(in tablename varchar(64), in columnname varchar(64))
    modifies sql data
begin
    declare columncount int;

    select count(*)
    into columncount
    from information_schema.COLUMNS
    where table_schema = database()
      and table_name = tablename
      and column_name = columnname;

    if (columncount > 0) then
        set @dropcolumnsql = concat('alter table ', tablename, ' drop column ', columnname);
        prepare dropcolumnstmt from @dropcolumnsql;
        execute dropcolumnstmt;
        deallocate prepare dropcolumnstmt;
    end if;
end $$
delimiter ;

-- alarm_comment：报警批注
create table if not exists `alarm_comment`
(
    `id`            varchar(80) not null comment '主键',
    `record_id`     varchar(40) not null default '' comment '报警记录id',
    `content`       text        not null comment '批注内容',
    `create_user`   varchar(32) not null comment '创建人',
    `project_id`    varchar(50) null comment '项目id',
    `group_code`    varchar(50) null comment '集团编码',
    `create_time`   datetime    not null default current_timestamp comment '创建时间',
    `update_time`   datetime    not null default current_timestamp on update current_timestamp comment '更新时间',
    `update_user`   varchar(32) null comment '更新人',
    `valid`         int                  default '1' comment '删除标记 1:true,0:false',
    `event_type_id` varchar(50) null comment '报警类型',
    `syn_time`      datetime    null comment '同步时间',
    primary key (`id`)
) comment ='报警批注';

-- alarm_condition_v2：报警条件
create table if not exists `alarm_condition_v2`
(
    `id`                 varchar(64)  not null comment '主键',
    `info_codes`         json         null comment '包含的参数',
    `trigger_frontend`   json         null comment '触发条件-前端展示',
    `trigger_backend`    text comment '触发条件-后端使用',
    `trigger_rules`      varchar(255) null comment '触发规则-中文描述',
    `trigger_uphold`     int default '0' comment '持续多久后触发',
    `end_uphold`         int          null comment '持续多久后恢复',
    `end_frontend`       json         null comment '恢复条件-前端',
    `end_backend`        text comment '恢复条件-后端',
    `end_rules`          varchar(255) null comment '恢复规则-中文描述',
    `alarm_level`        varchar(10)  null comment '报警等级',
    `effect_time_type`   varchar(10)  null comment '生效时间类型',
    `effect_time_detail` json         null comment '生效时间详情',
    `ts`                 datetime     null comment '乐观锁',
    `creator`            varchar(64)  null comment '创建人',
    `creation_time`      datetime     null comment '创建时间',
    `modifier`           varchar(64)  null comment '修改人',
    `modified_time`      datetime     null comment '修改时间',
    `valid`              int default '1' comment '删除标志',
    `syn_time`           datetime     null comment '同步时间',
    primary key (`id`)
) comment ='报警条件';

-- alarm_record：报警记录
create table if not exists `alarm_record`
(
    `id`                varchar(50)  not null,
    `item_code`         varchar(40)  not null comment '报警类型编码',
    `project_id`        varchar(50)  not null comment '项目id',
    `obj_id`            varchar(120) not null comment '对象id',
    `obj_name`          varchar(200) null comment '对象名称',
    `class_code`        varchar(50)  null comment '对象类型编码',
    `level`             varchar(10)  null comment '严重程度',
    `remark`            text comment '报警描述',
    `create_user`       varchar(80)  null comment '创建人',
    `create_time`       datetime     not null default current_timestamp comment '创建时间',
    `update_user`       varchar(80)  null comment '更新人',
    `update_time`       datetime     not null default current_timestamp on update current_timestamp comment '更新时间',
    `handler`           varchar(50)  null,
    `handle_time`       datetime     null comment '处理时间',
    `valid`             int          not null default '1' comment '删除标记 1:true,0:false',
    `name`              varchar(200) null,
    `category`          varchar(80)  null comment '报警系统',
    `concern`           int          null comment '是否重点关注',
    `state`             int          null comment '报警状态',
    `effect_start_time` datetime     null comment '有效期开始时间',
    `effect_end_time`   datetime     null comment '有效期结束时间',
    `nature`            int          null comment '报警性质',
    `treat_mode`        int                   default '0' comment '处理方式',
    `treat_state`       int                   default '1' comment '处理状态',
    `alarm_state`       int                   default '0' comment '报警状态',
    `group_code`        varchar(50)  null,
    `condition`         json         null comment '触发和恢复条件',
    `trigger_info`      json         null comment '触发值信息',
    `end_info`          json         null comment '恢复值信息',
    `trigger_time`      datetime     null comment '报警触发时间',
    `end_time`          datetime     null comment '恢复时间',
    `order_id`          varchar(50)  null,
    `order_state`       varchar(10)  null,
    `supplement`        json         null comment '补充说明',
    `target_id`         varchar(100) null,
    `extend_info`       varchar(255) null comment '房间等信息',
    `syn_time`          datetime     null comment '同步时间',
    primary key (`id`),
    constraint `unique_index` unique (`item_code`, `obj_id`, `trigger_time`),
    key `index2` (`item_code`),
    key `index3` (`obj_id`),
    key `index4` (`trigger_time`),
    key `index5` (`class_code`),
    key `category` (`category`),
    key `project_id` (`project_id`),
    key `level` (`level`),
    key `state` (`state`),
    key `treat_state` (`treat_state`),
    key `treat_mode` (`treat_mode`),
    key `group_code` (`group_code`),
    key `index_alarm_state` (`alarm_state`)
) comment ='报警记录';

-- cache_info_code_template：缓存-信息点模版表
create table if not exists `cache_info_code_template`
(
    `id`                          bigint       not null comment 'ID' primary key,
    `project_id`                  varchar(64)  not null comment '项目ID',
    `running_monitor_type`        varchar(64)  not null comment '运行监测类型',
    `running_monitor_second_type` varchar(64)  null comment '运行监测二级类型',
    `custom_key`                  varchar(255) not null comment '模版唯一 Key',
    `data_json`                   json         null comment '数据',
    `rel_template_id`             bigint       not null comment '关联模版ID',
    `create_time`                 datetime     not null comment '创建时间',
    `create_user`                 varchar(64)  null comment '创建人',
    `update_time`                 datetime     not null comment '更新时间',
    `update_user`                 varchar(64)  null comment '更新人',
    key `idx` (`project_id`, `running_monitor_type`, `running_monitor_second_type`, `custom_key`),
    key `idx_3` (`project_id`, `rel_template_id`),
    key `idx_custom_key` (`project_id`, `custom_key`)
) comment ='缓存-信息点模版表';

-- cache_iot_rule：缓存-IOT规则表
create table if not exists `cache_iot_rule`
(
    `id`                          bigint       not null comment 'ID' primary key,
    `project_id`                  varchar(64)  not null comment '项目ID',
    `running_monitor_type`        varchar(64)  not null comment '运行监测类型',
    `running_monitor_second_type` varchar(64)  null comment '运行监测二级类型',
    `custom_key`                  varchar(255) not null comment '自定义 Key',
    `object_id`                   varchar(64)  not null comment '对象ID',
    `info_code`                   varchar(64)  not null comment '信息点编码',
    `type`                        varchar(32)  not null comment '类型',
    `create_time`                 datetime     not null comment '创建时间',
    `create_user`                 varchar(64)  null comment '创建人',
    `update_time`                 datetime     not null comment '更新时间',
    `update_user`                 varchar(64)  null comment '更新人',
    key `idx` (`project_id`, `custom_key`, `type`),
    key `idx_3` (`project_id`, `custom_key`, `type`, `object_id`)
) comment ='缓存-IOT规则表';

-- cache_object：缓存对象表
create table if not exists `cache_object`
(
    `id`                             varchar(64)  not null comment '对象ID' primary key,
    `project_id`                     varchar(50)  not null comment '项目ID',
    `local_id`                       varchar(64)  null comment '对象本地ID',
    `local_name`                     varchar(100) null comment '对象名称',
    `class_code`                     varchar(32)  not null comment '对象类编码',
    `object_type`                    varchar(32)  not null comment '对象类型',
    `floor_id`                       varchar(64)  null comment '楼层ID',
    `building_id`                    varchar(64)  null comment '建筑ID',
    `monitoring_surveillance_status` varchar(64)  null comment '监测监控状态码',
    `object_data`                    json         null comment '对象扩展数据',
    `create_time`                    datetime(6)  not null comment '创建时间',
    `create_user`                    varchar(64)  null comment '创建人',
    `update_time`                    datetime(6)  not null comment '更新时间',
    `update_user`                    varchar(64)  null comment '更新人',
    key `idx_project` (`project_id`),
    key `idx_monitoring_status` (`project_id`, `monitoring_surveillance_status`),
    key `idx_building` (`project_id`, `building_id`),
    key `idx_floor` (`project_id`, `floor_id`)
) comment ='缓存对象表';

-- cache_object_key_rel：缓存键与对象关系表
create table if not exists `cache_object_key_rel`
(
    `id`          bigint       not null comment 'ID' primary key,
    `project_id`  varchar(50)  not null comment '项目ID',
    `cache_key`   varchar(255) not null comment '缓存键',
    `object_id`   varchar(64)  not null comment '对象ID',
    `create_time` datetime(6)  not null comment '创建时间',
    `create_user` varchar(64)  null comment '创建人',
    `update_time` datetime(6)  not null comment '更新时间',
    `update_user` varchar(64)  null comment '更新人',
    key `idx_cache_key` (`project_id`, `cache_key`),
    key `idx_object` (`project_id`, `object_id`)
) comment ='缓存键与对象关系表';

-- cache_object_model_view：缓存对象模型视图表
create table if not exists `cache_object_model_view`
(
    `id`          varchar(64)  not null comment '对象ID' primary key,
    `project_id`  varchar(50)  not null comment '项目ID',
    `local_name`  varchar(100) null comment '对象名称',
    `class_code`  varchar(32)  not null comment '对象类编码',
    `object_type` varchar(32)  not null comment '对象类型',
    `building_id` varchar(64)  null comment '建筑ID',
    `floor_id`    varchar(64)  null comment '楼层ID',
    `view_data`   json         null comment '模型视图扩展数据',
    `create_time` datetime(6)  not null comment '创建时间',
    `create_user` varchar(64)  null comment '创建人',
    `update_time` datetime(6)  not null comment '更新时间',
    `update_user` varchar(64)  null comment '更新人',
    key `idx_project` (`project_id`),
    key `idx_building` (`project_id`, `building_id`),
    key `idx_floor` (`project_id`, `floor_id`)
) comment ='缓存对象模型视图表';

-- cache_object_rel：缓存对象关系表
create table if not exists `cache_object_rel`
(
    `id`            bigint      not null comment 'ID' primary key,
    `project_id`    varchar(50) not null comment '项目ID',
    `object_id`     varchar(64) not null comment '对象ID',
    `graph_code`    varchar(64) not null comment '图谱编码',
    `rel_code`      varchar(64) not null comment '关系编码',
    `rel_object_id` varchar(64) not null comment '关联对象ID',
    `create_time`   datetime(6) not null comment '创建时间',
    `create_user`   varchar(64) null comment '创建人',
    `update_time`   datetime(6) not null comment '更新时间',
    `update_user`   varchar(64) null comment '更新人',
    key `idx_object` (`project_id`, `object_id`, `graph_code`, `rel_code`),
    key `idx_rel_object` (`project_id`, `rel_object_id`, `graph_code`, `rel_code`)
) comment ='缓存对象关系表';

-- cache_rule：缓存规则表
create table if not exists `cache_rule`
(
    `id`          bigint      not null comment 'ID' primary key,
    `project_id`  varchar(50) not null comment '项目ID',
    `object_id`   varchar(64) not null comment '对象ID',
    `info_code`   varchar(64) not null comment '信息点编码',
    `type`        varchar(32) not null comment '规则类型',
    `create_time` datetime(6) not null comment '创建时间',
    `create_user` varchar(64) null comment '创建人',
    `update_time` datetime(6) not null comment '更新时间',
    `update_user` varchar(64) null comment '更新人',
    key `idx_project_object_rule` (`project_id`, `object_id`, `info_code`, `type`)
) comment ='缓存规则表';

-- cache_rule_key_rel：缓存键与规则关系表
create table if not exists `cache_rule_key_rel`
(
    `id`          bigint       not null comment 'ID' primary key,
    `project_id`  varchar(50)  not null comment '项目ID',
    `cache_key`   varchar(255) not null comment '缓存键',
    `rule_id`     bigint       not null comment '规则ID',
    `create_time` datetime(6)  not null comment '创建时间',
    `create_user` varchar(64)  null comment '创建人',
    `update_time` datetime(6)  not null comment '更新时间',
    `update_user` varchar(64)  null comment '更新人',
    key `idx_cache_key` (`project_id`, `cache_key`, `rule_id`),
    key `idx_rule` (`project_id`, `rule_id`, `cache_key`)
) comment ='缓存键与规则关系表';

-- cache_rwd_object：物理世界对象缓存
create table if not exists `cache_rwd_object`
(
    `id`                   bigint       not null comment '主键',
    `object_type`          varchar(32)  not null comment '实例类型',
    `object_id`            varchar(64)  not null comment '实例ID',
    `class_code`           varchar(32)  not null comment '分类编码',
    `running_monitor_type` varchar(50)  not null comment '监测类型',
    `custom_index_key`     varchar(200) not null comment '自定义索引 key，方法入参md5',
    `object_data`          json         null comment '数据 JSON',
    `project_id`           varchar(50)  not null comment '项目id',
    `create_user`          varchar(64)  null comment '创建人',
    `create_time`          datetime     not null comment '创建时间',
    `update_user`          varchar(64)  null comment '更新人',
    `update_time`          datetime     not null comment '更新时间',
    primary key (`id`),
    key `idx_running_monitor_type` (`project_id`, `running_monitor_type`),
    key `idx_custom_index_key` (`project_id`, `custom_index_key`)
) comment ='物理世界对象缓存';

-- cache_template_object_detail：缓存模板对象取值明细表
create table if not exists `cache_template_object_detail`
(
    `id`           bigint       not null comment 'ID' primary key,
    `project_id`   varchar(50)  not null comment '项目ID',
    `template_key` varchar(255) not null comment '模板键',
    `object_id`    varchar(64)  not null comment '对象ID',
    `info_code`    varchar(64)  not null comment '信息点编码',
    `result_json`  json         not null comment '取值结果',
    `create_time`  datetime(6)  not null comment '创建时间',
    `create_user`  varchar(64)  null comment '创建人',
    `update_time`  datetime(6)  not null comment '更新时间',
    `update_user`  varchar(64)  null comment '更新人',
    key `idx_template_object_info` (`project_id`, `template_key`, `object_id`, `info_code`)
) comment ='缓存模板对象取值明细表';

-- class_define_config：设备类定义表
create table if not exists `class_define_config`
(
    `class_code`     varchar(200) not null comment '本方自定义的classCode',
    `group_code`     varchar(100) null comment '集团编码',
    `project_id`     varchar(20)  null comment '项目id',
    `ref_class_code` varchar(255) not null comment '对应中台的classCode',
    `class_name`     varchar(200) null comment '设备类名称',
    `ordered`        int      default '0' comment '显示顺序',
    `extend_info`    json         null comment '该设备类业务应用的地方',
    `create_time`    datetime default current_timestamp comment '创建时间',
    `update_time`    datetime default current_timestamp comment '更新时间',
    primary key (`class_code`),
    key `nk_define_config_project_id` (`project_id`) comment '项目级别索引'
) comment ='设备类定义表';

-- class_position_code_config：设备半剖图展示信息点配置
create table if not exists `class_position_code_config`
(
    `id`            varchar(200) not null comment '主键ID',
    `group_code`    varchar(100) null comment '集团编码',
    `project_id`    varchar(50)  null comment '项目id',
    `class_code`    varchar(255) not null comment '中台的classCode',
    `position_code` varchar(255) null comment '部件编码',
    `position_name` varchar(255) null comment '部件名称',
    `info_code`     varchar(255) null comment '信息点编码',
    `create_time`   datetime default current_timestamp comment '创建时间',
    `update_time`   datetime default current_timestamp comment '更新时间',
    primary key (`id`),
    key `nk_position_code_project_id` (`project_id`) comment '项目级别索引',
    key `nk_position_code_class_code` (`class_code`) comment '设备类级别索引'
) comment ='设备半剖图展示信息点配置';

-- demand_config：需求配置表
create table if not exists `demand_config`
(
    `id`                   bigint       not null auto_increment comment 'ID' primary key,
    `project_id`           varchar(255) not null comment '项目ID',
    `demand_instance_type` varchar(32)  not null comment '需求实例类型',
    `demand_instance_id`   varchar(255) not null comment '需求实例ID',
    `config_data`          json         null comment '配置数据',
    `rel_template_Id`      bigint       not null comment '关联模版ID',
    `rel_scene_id`         bigint       null comment '关联场景ID',
    `rel_group_id`         bigint       null comment '关联分组ID',
    `create_time`          datetime     not null comment '创建时间',
    `create_user`          varchar(255) null comment '创建人',
    `update_time`          datetime     not null comment '更新时间',
    `update_user`          varchar(255) null comment '更新人',
    key `demand_config_group_scene_pk` (`project_id`, `demand_instance_type`, `demand_instance_id`, `rel_template_Id`,
                                        `rel_scene_id`, `rel_group_id`),
    key `demand_config_scene_pk` (`project_id`, `demand_instance_type`, `demand_instance_id`, `rel_template_Id`,
                                  `rel_scene_id`),
    key `demand_config_group_idx` (`project_id`, `demand_instance_type`, `demand_instance_id`, `rel_template_Id`,
                                   `rel_group_id`),
    key `demand_config_idx` (`project_id`, `demand_instance_type`, `demand_instance_id`, `rel_template_Id`)
) comment ='需求配置表';

-- demand_config_airconditioning：需求配置-空调表
create table if not exists `demand_config_airconditioning`
(
    `id`                     bigint      not null auto_increment comment 'ID' primary key,
    `project_id`             varchar(64) not null comment '项目ID',
    `demand_type`            varchar(32) not null comment '需求类型',
    `demand_template_type`   varchar(32) not null comment '需求模版类型',
    `demand_template_Tag`    varchar(32) not null comment '需求模版标签',
    `demand_instance_type`   varchar(32) not null comment '需求实例类型',
    `demand_instance_id`     varchar(64) not null comment '需求实例ID',
    `is_customized_setting`  tinyint     not null comment '是否自定义配置;当不是自定义配置时则查询引用配置',
    `config_data`            json        not null comment '配置数据',
    `rel_demand_template_id` bigint      not null comment '关联需求模版ID',
    `st`                     varchar(32) not null default 'valid' comment '状态',
    `create_time`            datetime    not null comment '创建时间',
    `create_user`            varchar(64) null comment '创建人',
    `update_time`            datetime    not null comment '更新时间',
    `update_user`            varchar(64) null comment '更新人',
    key `demand_config_airconditioning_idx` (`project_id`, `demand_type`, `demand_template_type`, `demand_template_Tag`,
                                             `demand_instance_type`, `demand_instance_id`, `is_customized_setting`,
                                             `rel_demand_template_id`, `st`)
) comment ='需求配置-空调表';

-- demand_config_airconditioning_custom：需求管理-空调需求-定制功能表
create table if not exists `demand_config_airconditioning_custom`
(
    `id`                   bigint       not null auto_increment comment 'ID' primary key,
    `project_id`           varchar(64)  null comment '项目ID',
    `demand_instance_type` varchar(32)  null comment '需求实例类型',
    `demand_instance_id`   varchar(32)  null comment '需求实例ID',
    `config_data`          json         null comment '配置数据',
    `rel_template_id`      varchar(200) null comment '关联需求模版ID',
    `rel_scene_id`         varchar(200) null comment '关联需求场景ID',
    `create_time`          datetime default current_timestamp comment '创建时间',
    `create_user`          varchar(64)  null comment '创建人',
    `update_time`          datetime default current_timestamp comment '更新时间',
    `update_user`          varchar(64)  null comment '更新人',
    key `nk_airconditioning_custom_instance_template` (`project_id`, `demand_instance_id`, `rel_template_id`) comment '模板索引'
) comment ='需求管理-空调需求-定制功能表';

-- demand_config_airconditioning_custom_snapshot：需求管理-空调需求-定制功能表快照表
create table if not exists `demand_config_airconditioning_custom_snapshot`
(
    `id`                   bigint       not null auto_increment comment 'ID',
    `project_id`           varchar(64)  null comment '项目ID',
    `demand_instance_type` varchar(32)  null comment '需求实例类型',
    `demand_instance_id`   varchar(32)  null comment '需求实例ID',
    `config_data`          json         null comment '配置数据',
    `rel_template_id`      varchar(200) null comment '关联需求模版ID',
    `rel_scene_id`         varchar(200) null comment '关联需求场景ID',
    `create_time`          datetime default current_timestamp comment '创建时间',
    `create_user`          varchar(64)  null comment '创建人',
    `update_time`          datetime default current_timestamp comment '更新时间',
    `update_user`          varchar(64)  null comment '更新人',
    `valid_end_time`       datetime(6)  not null comment '生效截止日期',
    primary key (`id`, `valid_end_time`),
    key `demand_config_airconditioning_custom_snapshot_idx` (`project_id`, `demand_instance_id`, `rel_template_id`,
                                                             `update_time`, `valid_end_time`) comment '模板索引'
) comment ='需求管理-空调需求-定制功能表快照表';

-- demand_config_group：需求配置组表
create table if not exists `demand_config_group`
(
    `id`              bigint       not null auto_increment comment 'ID' primary key,
    `project_id`      varchar(255) not null comment '项目ID',
    `group_name`      text         not null comment '分组名称',
    `rel_template_Id` bigint       not null comment '关联模版ID',
    `rel_scene_id`    bigint       null comment '关联场景ID',
    `create_time`     datetime     not null comment '创建时间',
    `create_user`     varchar(255) null comment '创建人',
    `update_time`     datetime     not null comment '更新时间',
    `update_user`     varchar(255) null comment '更新人',
    key `demand_config_group_idx` (`project_id`, `rel_template_Id`, `rel_scene_id`)
) comment ='需求配置组表';

-- demand_config_group_snapshot：需求配置组快照表
create table if not exists `demand_config_group_snapshot`
(
    `id`              bigint       not null auto_increment comment 'ID',
    `project_id`      varchar(255) not null comment '项目ID',
    `group_name`      text         not null comment '分组名称',
    `rel_template_Id` bigint       not null comment '关联模版ID',
    `rel_scene_id`    bigint       null comment '关联场景ID',
    `create_time`     datetime     not null comment '创建时间',
    `create_user`     varchar(255) null comment '创建人',
    `update_time`     datetime     not null comment '更新时间',
    `update_user`     varchar(255) null comment '更新人',
    `valid_end_time`  datetime(6)  not null comment '生效截止日期',
    primary key (`id`, `valid_end_time`),
    key `demand_config_group_snapshot_idx` (`project_id`, `rel_template_Id`, `rel_scene_id`, `update_time`,
                                            `valid_end_time`)
) comment ='需求配置组快照表';

-- demand_config_lighting：需求配置-照明表
create table if not exists `demand_config_lighting`
(
    `id`                           bigint      not null auto_increment comment 'ID' primary key,
    `project_id`                   varchar(64) not null comment '项目ID',
    `demand_type`                  varchar(32) not null comment '需求类型',
    `demand_template_type`         varchar(32) not null comment '需求模版类型',
    `demand_template_Tag`          varchar(32) not null comment '需求模版标签',
    `demand_instance_type`         varchar(32) not null comment '需求实例类型',
    `demand_instance_id`           varchar(64) not null comment '需求实例ID',
    `is_customized_setting`        tinyint     not null comment '是否自定义配置;当不是自定义配置时则查询引用配置',
    `config_data`                  json        not null comment '配置数据',
    `rel_demand_template_id`       bigint      not null comment '关联需求模版ID',
    `rel_demand_lighting_scene_id` bigint      not null comment '关联照明场景ID',
    `st`                           varchar(32) not null default 'valid' comment '状态',
    `create_time`                  datetime    not null comment '创建时间',
    `create_user`                  varchar(64) null comment '创建人',
    `update_time`                  datetime    not null comment '更新时间',
    `update_user`                  varchar(64) null comment '更新人',
    key `demand_config_lighting_idx` (`project_id`, `demand_type`, `demand_template_type`, `demand_template_Tag`,
                                      `demand_instance_type`, `demand_instance_id`, `is_customized_setting`,
                                      `rel_demand_template_id`, `rel_demand_lighting_scene_id`, `st`)
) comment ='需求配置-照明表';

-- demand_config_lighting_result：需求管理-照明结果表
create table if not exists `demand_config_lighting_result`
(
    `id`                           bigint       not null auto_increment comment 'ID' primary key,
    `project_id`                   varchar(64)  not null comment '项目ID',
    `circuit_id`                   varchar(64)  not null comment '照明回路ID',
    `config_data`                  json         not null comment '配置数据',
    `rel_demand_template_id`       bigint       not null comment '关联需求模版ID',
    `config_source_obj_id`         varchar(128) null comment '配置来源对象 ID',
    `config_source_type`           varchar(64)  null comment '配置来源类型',
    `rel_demand_lighting_scene_id` bigint       not null comment '关联照明场景ID',
    `create_time`                  datetime     not null comment '创建时间',
    `create_user`                  varchar(64)  null comment '创建人',
    `update_time`                  datetime     not null comment '更新时间',
    `update_user`                  varchar(64)  null comment '更新人',
    key `demand_config_lighting_result_idx` (`project_id`, `circuit_id`, `rel_demand_template_id`,
                                             `rel_demand_lighting_scene_id`)
) comment ='需求管理-照明结果表';

-- demand_config_lighting_scene：需求配置-照明场景表
create table if not exists `demand_config_lighting_scene`
(
    `id`                     bigint      not null auto_increment comment 'ID' primary key,
    `project_id`             varchar(64) not null comment '项目ID',
    `demand_type`            varchar(32) not null comment '需求类型',
    `demand_template_type`   varchar(32) not null comment '需求模版类型',
    `demand_template_Tag`    varchar(32) not null comment '需求模版标签',
    `begin_time`             json        not null comment '开始时间',
    `end_time`               json        not null comment '结束时间',
    `scene_name`             varchar(64) not null comment '场景名称',
    `sequence`               int         not null default '0' comment '排序',
    `st`                     varchar(32) not null default 'valid' comment '状态',
    `rel_demand_template_id` bigint      not null comment '关联需求模版ID',
    `create_time`            datetime    not null comment '创建时间',
    `create_user`            varchar(64) null comment '创建人',
    `update_time`            datetime    not null comment '更新时间',
    `update_user`            varchar(64) null comment '更新人',
    key `demand_config_lighting_scene_idx` (`project_id`, `demand_type`, `demand_template_type`, `demand_template_Tag`,
                                            `scene_name`, `rel_demand_template_id`, `st`)
) comment ='需求配置-照明场景表';

-- demand_config_result：需求配置预计算结果表
create table if not exists `demand_config_result`
(
    `id`                     bigint      not null auto_increment comment 'ID' primary key,
    `project_id`             varchar(50) not null comment '项目ID',
    `demand_template_type`   varchar(32) not null comment '需求模板类型',
    `demand_instance_type`   varchar(32) not null comment '需求实例类型',
    `demand_instance_id`     varchar(64) not null comment '需求实例ID',
    `final_config_json`      json        null comment '最终合并后的配置JSON',
    `is_customized_config`   tinyint     not null default '0' comment '是否自身存在自定义配置',
    `is_shielded`            tinyint     not null default '0' comment '是否屏蔽空间',
    `inherit_instances_json` json        null comment '从自身到项目的继承链路JSON',
    `rel_template_id`        bigint      not null comment '关联需求模板ID',
    `rel_scene_id`           bigint      null comment '关联需求场景ID',
    `create_time`            datetime(6) not null comment '创建时间',
    `create_user`            varchar(64) null comment '创建人',
    `update_time`            datetime(6) not null comment '更新时间',
    `update_user`            varchar(64) null comment '更新人',
    key `idx_project_template_scene_instance` (`project_id`, `rel_template_id`, `rel_scene_id`, `demand_instance_type`,
                                               `demand_instance_id`),
    key `idx_project_template_instance` (`project_id`, `rel_template_id`, `demand_instance_type`, `demand_instance_id`),
    key `idx_project_template_type_instance` (`project_id`, `demand_template_type`, `demand_instance_type`,
                                              `demand_instance_id`, `rel_template_id`, `rel_scene_id`)
) comment ='需求配置预计算结果表';

-- demand_config_result_snapshot：需求配置预计算结果快照表
create table if not exists `demand_config_result_snapshot`
(
    `id`                     bigint      not null comment 'ID',
    `project_id`             varchar(50) not null comment '项目ID',
    `demand_template_type`   varchar(32) not null comment '需求模板类型',
    `demand_instance_type`   varchar(32) not null comment '需求实例类型',
    `demand_instance_id`     varchar(64) not null comment '需求实例ID',
    `final_config_json`      json        null comment '最终合并后的配置JSON',
    `is_customized_config`   tinyint     not null default '0' comment '是否自身存在自定义配置',
    `is_shielded`            tinyint     not null default '0' comment '是否屏蔽空间',
    `inherit_instances_json` json        null comment '从自身到项目的继承链路JSON',
    `rel_template_id`        bigint      not null comment '关联需求模板ID',
    `rel_scene_id`           bigint      null comment '关联需求场景ID',
    `create_time`            datetime(6) not null comment '创建时间',
    `create_user`            varchar(64) null comment '创建人',
    `update_time`            datetime(6) not null comment '更新时间',
    `update_user`            varchar(64) null comment '更新人',
    `valid_end_time`         datetime(6) not null comment '生效截止时间',
    primary key (`id`, `valid_end_time`),
    key `idx_result_snapshot_business` (`project_id`, `rel_template_id`, `rel_scene_id`, `demand_instance_type`,
                                        `demand_instance_id`, `valid_end_time`, `update_time`),
    key `idx_result_snapshot_template_instance` (`project_id`, `rel_template_id`, `demand_instance_type`,
                                                 `demand_instance_id`, `valid_end_time`, `update_time`)
) comment ='需求配置预计算结果快照表';

-- demand_config_snapshot：需求配置快照表
create table if not exists `demand_config_snapshot`
(
    `id`                   bigint       not null auto_increment comment 'ID',
    `project_id`           varchar(255) not null comment '项目ID',
    `demand_instance_type` varchar(32)  not null comment '需求实例类型',
    `demand_instance_id`   varchar(255) not null comment '需求实例ID',
    `config_data`          json         null comment '配置数据',
    `rel_template_Id`      bigint       not null comment '关联模版ID',
    `rel_scene_id`         bigint       null comment '关联场景ID',
    `rel_group_id`         bigint       null comment '关联分组ID',
    `create_time`          datetime     not null comment '创建时间',
    `create_user`          varchar(255) null comment '创建人',
    `update_time`          datetime     not null comment '更新时间',
    `update_user`          varchar(255) null comment '更新人',
    `valid_end_time`       datetime(6)  not null comment '生效截止日期',
    primary key (`id`, `valid_end_time`),
    key `demand_config_snapshot_idx` (`project_id`, `demand_instance_type`, `demand_instance_id`, `rel_template_Id`,
                                      `rel_scene_id`, `update_time`, `valid_end_time`),
    key `demand_config_group_snapshot_idx` (`project_id`, `demand_instance_type`, `demand_instance_id`,
                                            `rel_template_Id`, `rel_scene_id`, `rel_group_id`, `update_time`,
                                            `valid_end_time`)
) comment ='需求配置快照表';

-- demand_config_ventilation：需求配置-通风表
create table if not exists `demand_config_ventilation`
(
    `id`                     bigint      not null auto_increment comment 'ID' primary key,
    `project_id`             varchar(64) not null comment '项目ID',
    `demand_type`            varchar(32) not null comment '需求类型',
    `demand_template_type`   varchar(32) not null comment '需求模版类型',
    `demand_template_Tag`    varchar(32) not null comment '需求模版标签',
    `demand_instance_type`   varchar(32) not null comment '需求实例类型',
    `demand_instance_id`     varchar(64) not null comment '需求实例ID',
    `is_customized_setting`  tinyint     not null comment '是否自定义配置;当不是自定义配置时则查询引用配置',
    `config_data`            json        not null comment '配置数据',
    `rel_demand_template_id` bigint      not null comment '关联需求模版ID',
    `st`                     varchar(32) not null default 'valid' comment '状态',
    `create_time`            datetime    not null comment '创建时间',
    `create_user`            varchar(64) null comment '创建人',
    `update_time`            datetime    not null comment '更新时间',
    `update_user`            varchar(64) null comment '更新人',
    key `demand_config_ventilation_idx` (`project_id`, `demand_type`, `demand_template_type`, `demand_template_Tag`,
                                         `demand_instance_type`, `demand_instance_id`, `is_customized_setting`,
                                         `rel_demand_template_id`, `st`)
) comment ='需求配置-通风表';

-- demand_custom_config：业务需求自定义配置表
create table if not exists `demand_custom_config`
(
    `id`          varchar(200) not null comment '主键ID',
    `project_id`  varchar(20)  null comment '项目id',
    `module_code` varchar(200) null comment '模块编码',
    `object_id`   varchar(200) null comment '对象ID',
    `config_type` varchar(200) null comment '配置类型',
    `config_data` json         null comment '配置数据',
    `extend_info` json         null comment '扩展字段',
    `create_time` datetime default current_timestamp comment '入库时间',
    primary key (`id`),
    key `idx_demand_custom_config_index` (`project_id`, `object_id`, `config_type`) comment '业务查询索引'
) comment ='业务需求自定义配置表';

-- demand_instance_config：需求实例配置表
create table if not exists `demand_instance_config`
(
    `id`                   bigint      not null comment 'ID' primary key,
    `project_id`           varchar(64) not null comment '项目ID',
    `demand_type`          varchar(32) null comment '需求类型',
    `demand_template_type` varchar(32) not null comment '需求模版类型',
    `demand_instance_type` varchar(32) not null comment '需求实例类型',
    `demand_instance_id`   varchar(64) not null comment '需求实例ID',
    `config_data`          json        not null comment '配置数据',
    `st`                   varchar(32) not null default 'valid' comment '状态',
    `create_time`          datetime    not null comment '创建时间',
    `create_user`          varchar(64) null comment '创建人',
    `update_time`          datetime    not null comment '更新时间',
    `update_user`          varchar(64) null comment '更新人',
    key `demand_instance_config_idx` (`project_id`, `demand_type`, `demand_template_type`, `demand_instance_type`,
                                      `demand_instance_id`, `st`)
) comment ='需求实例配置表';

-- demand_instance_config_snapshot：需求实例配置快照表
create table if not exists `demand_instance_config_snapshot`
(
    `id`                   bigint      not null comment 'ID',
    `project_id`           varchar(64) not null comment '项目ID',
    `demand_type`          varchar(32) null comment '需求类型',
    `demand_template_type` varchar(32) not null comment '需求模版类型',
    `demand_instance_type` varchar(32) not null comment '需求实例类型',
    `demand_instance_id`   varchar(64) not null comment '需求实例ID',
    `config_data`          json        not null comment '配置数据',
    `st`                   varchar(32) not null default 'valid' comment '状态',
    `create_time`          datetime    not null comment '创建时间',
    `create_user`          varchar(64) null comment '创建人',
    `update_time`          datetime    not null comment '更新时间',
    `update_user`          varchar(64) null comment '更新人',
    `valid_end_time`       datetime(6) not null comment '生效截止日期',
    primary key (`id`, `valid_end_time`),
    key `demand_instance_config_snapshot_idx` (`project_id`, `demand_type`, `demand_template_type`,
                                               `demand_instance_type`, `demand_instance_id`, `st`, `update_time`,
                                               `valid_end_time`)
) comment ='需求实例配置快照表';

-- demand_instance_group：需求实例-分组表
create table if not exists `demand_instance_group`
(
    `id`            bigint       not null comment 'ID',
    `project_id`    varchar(64)  not null comment '项目ID',
    `template_type` varchar(32)  not null comment '需求模版类型',
    `name`          varchar(64)  not null comment '分组名称',
    `purpose`       varchar(256) null comment '分组用途',
    `tag`           varchar(32)  null comment '分组标签',
    `create_time`   datetime     not null comment '创建时间',
    `create_user`   varchar(64)  null comment '创建人',
    `update_time`   datetime     not null comment '更新时间',
    `update_user`   varchar(64)  null comment '更新人',
    primary key (`id`),
    key `idx_demand_instance_group` (`project_id`, `template_type`, `name`)
) comment ='需求实例-分组表';

-- demand_instance_group_detail：需求实例-分组详情表
create table if not exists `demand_instance_group_detail`
(
    `id`            bigint      not null comment 'ID',
    `project_id`    varchar(64) not null comment '项目ID',
    `instance_type` varchar(32) not null comment '实例类型',
    `instance_id`   varchar(64) not null comment '实例ID',
    `rel_group_id`  bigint      not null comment '关联分组ID',
    `create_time`   datetime    not null comment '创建时间',
    `create_user`   varchar(64) null comment '创建人',
    `update_time`   datetime    not null comment '更新时间',
    `update_user`   varchar(64) null comment '更新人',
    primary key (`id`),
    key `idx_demand_instance_group_detail` (`project_id`, `instance_type`, `rel_group_id`, `instance_id`)
) comment ='需求实例-分组详情表';

-- demand_scene：需求场景表
create table if not exists `demand_scene`
(
    `id`                   bigint       not null auto_increment comment 'ID' primary key,
    `project_id`           varchar(255) not null comment '项目ID',
    `demand_template_type` varchar(32)  not null comment '需求模版类型',
    `demand_template_Tag`  varchar(32)  not null comment '需求模版标签',
    `scene_name`           varchar(255) not null comment '场景名称',
    `begin_time`           json         not null comment '开始时间',
    `end_time`             json         not null comment '结束时间',
    `sequence`             int          not null default '0' comment '排序',
    `rel_template_id`      bigint       not null comment '关联需求模版ID',
    `create_time`          datetime     not null comment '创建时间',
    `create_user`          varchar(255) null comment '创建人',
    `update_time`          datetime     not null comment '更新时间',
    `update_user`          varchar(255) null comment '更新人',
    key `demand_scene_idx` (`project_id`, `rel_template_id`, `scene_name`)
) comment ='需求场景表';

-- demand_scene_snapshot：需求场景快照表
create table if not exists `demand_scene_snapshot`
(
    `id`                   bigint       not null auto_increment comment 'ID',
    `project_id`           varchar(255) not null comment '项目ID',
    `demand_template_type` varchar(32)  not null comment '需求模版类型',
    `demand_template_Tag`  varchar(32)  not null comment '需求模版标签',
    `scene_name`           varchar(255) not null comment '场景名称',
    `begin_time`           json         not null comment '开始时间',
    `end_time`             json         not null comment '结束时间',
    `sequence`             int          not null default '0' comment '排序',
    `rel_template_id`      bigint       not null comment '关联需求模版ID',
    `create_time`          datetime     not null comment '创建时间',
    `create_user`          varchar(255) null comment '创建人',
    `update_time`          datetime     not null comment '更新时间',
    `update_user`          varchar(255) null comment '更新人',
    `valid_end_time`       datetime(6)  not null comment '生效截止日期',
    primary key (`id`, `valid_end_time`),
    key `demand_scene_snapshot_idx` (`project_id`, `rel_template_id`, `update_time`, `valid_end_time`, `scene_name`)
) comment ='需求场景快照表';

-- demand_template：需求模版表
create table if not exists `demand_template`
(
    `id`                   bigint      not null auto_increment comment 'ID' primary key,
    `project_id`           varchar(64) not null comment '项目ID',
    `demand_type`          varchar(32) not null comment '需求类型',
    `demand_template_type` varchar(32) not null comment '需求模版类型',
    `demand_template_tag`  varchar(32) not null comment '需求模版标签',
    `demand_template_name` varchar(64) not null comment '模版名称',
    `is_initialized`       tinyint     not null comment '是否为预置模版',
    `is_enabled`           tinyint     not null comment '是否启用',
    `st`                   varchar(32) not null default 'valid' comment '状态',
    `create_time`          datetime    not null comment '创建时间',
    `create_user`          varchar(64) null comment '创建人',
    `update_time`          datetime    not null comment '更新时间',
    `update_user`          varchar(64) null comment '更新人',
    key `demand_template_idx` (`project_id`, `demand_type`, `demand_template_type`, `demand_template_tag`,
                               `demand_template_name`, `is_initialized`, `is_enabled`, `st`),
    key `demand_template_pk` (`project_id`, `demand_type`, `demand_template_type`, `demand_template_tag`,
                              `demand_template_name`)
) comment ='需求模版表';

-- demand_template_calendar：需求模版日历表
create table if not exists `demand_template_calendar`
(
    `id`                     bigint      not null auto_increment comment 'ID' primary key,
    `project_id`             varchar(64) not null comment '项目ID',
    `demand_type`            varchar(32) not null comment '需求类型',
    `demand_template_type`   varchar(32) not null comment '需求模版类型',
    `work_date`              date        not null comment '日期',
    `is_customized_setting`  tinyint     not null comment '是否自定义配置',
    `rel_demand_template_id` bigint      not null comment '关联需求模版ID',
    `st`                     varchar(32) not null default 'valid' comment '状态',
    `create_time`            datetime    not null comment '创建时间',
    `create_user`            varchar(64) null comment '创建人',
    `update_time`            datetime    not null comment '更新时间',
    `update_user`            varchar(64) null comment '更新人',
    key `demand_template_calendar_idx` (`project_id`, `demand_type`, `demand_template_type`, `work_date`,
                                        `is_customized_setting`, `rel_demand_template_id`, `st`),
    key `demand_template_calendar_pk` (`project_id`, `demand_type`, `demand_template_type`, `work_date`, `st`)
) comment ='需求模版日历表';

-- demand_template_snapshot：需求模版快照表
create table if not exists `demand_template_snapshot`
(
    `id`                   bigint      not null auto_increment comment 'ID',
    `project_id`           varchar(64) not null comment '项目ID',
    `demand_type`          varchar(32) not null comment '需求类型',
    `demand_template_type` varchar(32) not null comment '需求模版类型',
    `demand_template_tag`  varchar(32) not null comment '需求模版标签',
    `demand_template_name` varchar(64) not null comment '模版名称',
    `is_initialized`       tinyint     not null comment '是否为预置模版',
    `is_enabled`           tinyint     not null comment '是否启用',
    `st`                   varchar(32) not null default 'valid' comment '状态',
    `create_time`          datetime    not null comment '创建时间',
    `create_user`          varchar(64) null comment '创建人',
    `update_time`          datetime    not null comment '更新时间',
    `update_user`          varchar(64) null comment '更新人',
    `valid_end_time`       datetime(6) not null comment '生效截止日期',
    primary key (`id`, `valid_end_time`),
    key `demand_template_snapshot_idx` (`project_id`, `demand_type`, `demand_template_type`, `demand_template_tag`,
                                        `demand_template_name`, `is_initialized`, `is_enabled`, `st`, `update_time`,
                                        `valid_end_time`)
) comment ='需求模版快照表';

-- history_storage_result：蓄冷蓄热结果表
create table if not exists `history_storage_result`
(
    `id`          bigint       not null,
    `record_date` datetime     null comment '记录时间',
    `content`     text comment '内容',
    `project_id`  varchar(64)  not null comment '项目id',
    `create_time` datetime     null,
    `create_user` varchar(100) null,
    `update_time` datetime     null,
    `update_user` varchar(100) null,
    primary key (`id`),
    key `IN_record_date` (`record_date`, `project_id`)
) comment ='蓄冷蓄热结果表';

-- info_code_set_extend：对象信息点设置扩展表
create table if not exists `info_code_set_extend`
(
    `id`          int         not null auto_increment,
    `project_id`  varchar(50) null comment '项目ID',
    `system_id`   varchar(50) null comment '系统ID',
    `obj_id`      varchar(50) not null comment '设备对象ID',
    `info_code`   varchar(50) not null comment '信息点编码',
    `create_time` datetime default current_timestamp comment '创建时间',
    `update_time` datetime default current_timestamp comment '修改时间',
    `extend`      json        null comment '扩展字段',
    primary key (`id`),
    key `nk_obj_id_info_code` (`info_code`) comment '信息点索引'
) comment ='对象信息点设置扩展表';

-- instance_config：实例配置表
create table if not exists `instance_config`
(
    `id`                          bigint       not null comment '主键',
    `running_monitor_type`        varchar(50)  not null comment '运行监测枚举',
    `running_monitor_second_type` varchar(50)  null comment '运行监测二级类型枚举',
    `object_type`                 varchar(50)  not null comment '实例类型',
    `config_type`                 varchar(64)  not null comment '配置类型: WHITE_LIST白名单, BLACK_LIST黑名单',
    `config_data`                 json         null comment '配置数据',
    `rel_msg`                     varchar(128) null comment '关联信息',
    `project_id`                  varchar(50)  not null comment '项目id',
    `create_user`                 varchar(64)  null comment '创建人',
    `create_time`                 datetime     not null comment '创建时间',
    `update_user`                 varchar(64)  null comment '更新人',
    `update_time`                 datetime     not null comment '更新时间',
    primary key (`id`),
    key `idx_instance_config` (`running_monitor_type`, `running_monitor_second_type`, `object_type`, `config_type`)
) comment ='实例配置表';

-- intervention_config：人工干预配置表
create table if not exists `intervention_config`
(
    `id`                          bigint       not null comment 'ID' primary key,
    `project_id`                  varchar(64)  not null comment '项目ID',
    `running_monitor_second_type` varchar(32)  not null comment '运行监测二级类型',
    `instance_type`               varchar(32)  not null comment '实例类型',
    `instance_id`                 varchar(64)  not null comment '实例ID',
    `begin_time`                  datetime     not null comment '开始时间',
    `end_time`                    datetime     not null comment '结束时间',
    `config_data`                 json         not null comment '干预数据',
    `reason`                      varchar(512) not null comment '干预原因',
    `create_time`                 datetime     not null comment '创建时间',
    `create_user`                 varchar(64)  null comment '创建人',
    `update_time`                 datetime     not null comment '更新时间',
    `update_user`                 varchar(64)  null comment '更新人',
    constraint `intervention_config_pk` unique (`project_id`, `running_monitor_second_type`, `instance_type`,
                                                `instance_id`,
                                                `begin_time`, `end_time`)
) comment ='人工干预配置表';

-- intervention_task_config：干预任务配置表
create table if not exists `intervention_task_config`
(
    `id`                          bigint       not null comment '主键 ID',
    `project_id`                  varchar(64)  null comment '项目 ID',
    `task_id`                     bigint       not null comment '任务ID(雪花 id)',
    `task_name`                   varchar(512) null comment '任务名称',
    `running_monitor_type`        varchar(32)  not null comment '一级监测类型',
    `running_monitor_second_type` varchar(32)  null comment '运行监测二级类型',
    `data_type`                   int          not null comment '数据类型(0主配置/1关联配置)',
    `source_type`                 varchar(32) default 'WEB' comment '来源类型(app/web)',
    `instance_type`               varchar(64)  null comment '实例类型',
    `instance_id`                 varchar(128) null comment '实例ID',
    `begin_time`                  datetime     null comment '开始生效时间',
    `end_time`                    datetime     null comment '生效结束时间',
    `config_data`                 json         null comment '配置信息(回路列表的开关状态)',
    `reason`                      varchar(512) null comment '原因',
    `create_time`                 datetime     not null comment '创建时间',
    `create_user`                 varchar(64) default 'system' comment '创建人',
    `update_time`                 datetime     null comment '更新时间',
    `update_user`                 varchar(64) default 'system' comment '更新人',
    primary key (`id`),
    key `running_monitor_begin_time_end_time_index` (`project_id`, `running_monitor_type`, `begin_time`, `end_time`),
    key `running_monitor_id_type_instance_id_index` (`project_id`, `running_monitor_type`, `task_id`, `data_type`,
                                                     `instance_id`)
) comment ='干预任务配置表';

-- logtrace_node_extend
create table if not exists `logtrace_node_extend`
(
    `id`            bigint       not null,
    `node_code`     varchar(512) null comment '节点编码',
    `node_id`       bigint       null comment '节点id',
    `extend_code`   varchar(255) null comment '业务数据key',
    `extend_name`   varchar(255) null comment '业务数据名字',
    `extend_value`  varchar(512) null comment '业务数据值',
    `business_time` datetime     null comment '业务时间，跟节点业务时间保持一致',
    `create_time`   datetime     null,
    primary key (`id`),
    key `node_id_index` (`node_id`)
);

-- logtrace_node_info
create table if not exists `logtrace_node_info`
(
    `id`            bigint       not null,
    `code`          varchar(255) null comment '节点业务编码',
    `business_id`   varchar(512) null comment '业务对应id',
    `application`   varchar(255) null comment '业务所属方',
    `business_time` datetime     null comment '业务时间',
    `description`   varchar(255) null comment '节点描述',
    `create_time`   datetime     null comment '节点创建时间',
    primary key (`id`)
);

-- logtrace_node_relation
create table if not exists `logtrace_node_relation`
(
    `id`             bigint   not null,
    `node_id`        bigint   not null comment '节点id',
    `parent_node_id` bigint   null comment '节点父id',
    `create_time`    datetime null comment '节点创建时间',
    primary key (`id`),
    key `node_id_index` (`node_id`)
);

-- logtrace_querytemplate
create table if not exists `logtrace_querytemplate`
(
    `id`                    bigint        not null,
    `code`                  varchar(255)  null comment '模板编码',
    `name`                  varchar(255)  null comment '模板名称',
    `group_id`              bigint        null comment '模板所属分组id',
    `query_index_node_code` varchar(255)  null comment '模板开始查询树起始节点编码',
    `order_num`             int           null comment '模板排序',
    `query_param`           varchar(1024) null comment '模板查询条件参数',
    `create_time`           datetime      null comment '模板创建时间',
    `last_update_time`      datetime      null comment '模板更新时间',
    `application`           varchar(255)  null comment '业务所属方',
    primary key (`id`)
);

-- logtrace_querytemplate_group
create table if not exists `logtrace_querytemplate_group`
(
    `id`               bigint       not null,
    `group_code`       varchar(255) null comment '分组code',
    `group_name`       varchar(255) null comment '分组名称',
    `order_num`        int          null comment '分组排序',
    `application`      varchar(255) null comment '业务所属方',
    `create_time`      datetime     null,
    `last_update_time` datetime     null,
    primary key (`id`)
);

-- logtrace_querytemplate_group_relation
create table if not exists `logtrace_querytemplate_group_relation`
(
    `id`               bigint       not null,
    `group_id`         bigint       null comment '分组id',
    `group_parent_id`  bigint       null comment '分组的父id',
    `create_time`      datetime     null,
    `last_update_time` datetime     null,
    `application`      varchar(255) null comment '业务所属方',
    primary key (`id`)
);

-- logtrace_querytemplate_header
create table if not exists `logtrace_querytemplate_header`
(
    `id`                bigint       not null,
    `query_template_id` bigint       null comment '表头所属模板id',
    `order_num`         int          null comment '表头排序',
    `header_type`       int          null comment '1为固定表头，2为动态表头',
    `header_code`       varchar(255) null comment '表头编码',
    `header_name`       varchar(255) null comment '表头名',
    `create_time`       datetime     null,
    `last_update_time`  datetime     null,
    `application`       varchar(255) null comment '业务所属方',
    primary key (`id`)
);

-- logtrace_querytemplate_header_extractkey_relation
create table if not exists `logtrace_querytemplate_header_extractkey_relation`
(
    `id`               bigint       not null,
    `header_id`        bigint       null comment '表头id',
    `extract_object`   varchar(512) null comment '业务编码',
    `extract_key`      varchar(255) null comment '业务对象中的key',
    `create_time`      datetime     null,
    `last_update_time` datetime     null,
    `application`      varchar(255) null comment '业务所属方',
    primary key (`id`)
);

-- logtrace_querytemplate_header_relation
create table if not exists `logtrace_querytemplate_header_relation`
(
    `id`               bigint       not null,
    `header_id`        bigint       null comment '表头id',
    `header_parent_id` bigint       null comment '表头父id',
    `create_time`      datetime     null,
    `last_update_time` datetime     null,
    `application`      varchar(255) null comment '业务所属方',
    primary key (`id`)
);

-- logtrace_querytemplate_relation
create table if not exists `logtrace_querytemplate_relation`
(
    `id`                 bigint       not null,
    `template_id`        bigint       null comment '模板id',
    `template_parent_id` bigint       null comment '模板父id',
    `create_time`        datetime     null,
    `last_update_time`   datetime     null,
    `application`        varchar(255) null comment '业务所属方',
    primary key (`id`)
);

-- object_group：设备编组表
create table if not exists `object_group`
(
    `id`          bigint        not null comment '主键',
    `group_name`  varchar(100)  not null comment '编组名称',
    `group_type`  varchar(50)   not null comment '编组类型',
    `layout`      varchar(1000) null comment '布局',
    `sequence`    int           null comment '排序',
    `project_id`  varchar(50)   not null comment '项目id',
    `create_user` varchar(64)   null comment '创建人',
    `create_time` datetime      not null comment '创建时间',
    `update_user` varchar(64)   null comment '更新人',
    `update_time` datetime      not null comment '更新时间',
    primary key (`id`),
    key `idx_object_group` (`project_id`, `group_type`)
) comment ='设备编组表';

-- object_group_relation：设备编组关系表
create table if not exists `object_group_relation`
(
    `id`          bigint       not null comment '主键',
    `object_id`   varchar(100) not null comment '对象id',
    `group_id`    bigint       not null comment '分组id',
    `sequence`    int          null comment '排序',
    `project_id`  varchar(50)  not null comment '项目id',
    `create_user` varchar(64)  null comment '创建人',
    `create_time` datetime     not null comment '创建时间',
    `update_user` varchar(64)  null comment '更新人',
    `update_time` datetime     not null comment '更新时间',
    primary key (`id`),
    key `idx_object_group_relation` (`group_id`, `object_id`, `project_id`)
) comment ='设备编组关系表';

-- project_alarm_rule：项目报警规则
create table if not exists `project_alarm_rule`
(
    `id`                 varchar(64) not null comment '主键',
    `group_id`           varchar(64) null comment '分组id',
    `alarm_item_code`    varchar(50) null comment '报警条目编码',
    `alarm_item_name`    varchar(50) null comment '报警条目名称',
    `alarm_condition_id` varchar(64) null comment '报警条件id',
    `belong`             int default '0' comment '所属类型（0项目自定义、1集团标准）',
    `project_id`         varchar(50) null comment '项目id',
    `ts`                 datetime    null comment '乐观锁',
    `creator`            varchar(64) null comment '创建人',
    `creation_time`      datetime    null comment '创建时间',
    `modifier`           varchar(64) null comment '修改人',
    `modified_time`      datetime    null comment '修改时间',
    `valid`              int default '1' comment '删除标志(0 否1 是)',
    `ext_info`           json        null comment '扩展的信息',
    `syn_time`           datetime    null comment '同步时间',
    primary key (`id`)
) comment ='项目报警规则';

-- project_alarm_rule_obj_rel：项目报警规则与监测对象的关联
create table if not exists `project_alarm_rule_obj_rel`
(
    `id`                    varchar(64) not null comment '主键',
    `project_alarm_rule_id` varchar(64) null comment '项目报警规则id',
    `obj_id`                varchar(64) null comment '设备ID',
    `obj_name`              varchar(64) null comment '设备名称',
    `open`                  int default '1' comment '屏蔽状态 1-open、0- 屏蔽',
    `project_id`            varchar(50) null comment '项目id',
    `ts`                    datetime    null comment '乐观锁',
    `creator`               varchar(64) null comment '创建人',
    `creation_time`         datetime    null comment '创建时间',
    `modifier`              varchar(64) null comment '修改人',
    `modified_time`         datetime    null comment '修改时间',
    `valid`                 int default '1' comment '删除标志',
    `syn_time`              datetime    null comment '同步时间',
    primary key (`id`)
) comment ='项目报警规则与监测对象的关联';

-- rc_basics_async_task：基础任务表（配置定时任务）
create table if not exists `rc_basics_async_task`
(
    `id`                varchar(64)  not null comment '日志ID',
    `project_id`        varchar(64)  null comment '项目ID',
    `architecture_code` varchar(64)  null comment '建筑编码',
    `floor_code`        varchar(64)  null comment '楼层编码',
    `room_code`         varchar(64)  null comment '房间编码',
    `facility_code`     varchar(64)  null comment '设备编码',
    `type`              varchar(64)  not null comment '配置类型',
    `sys`               varchar(64)  not null comment '执行系统 云端端还是本地某个系统',
    `task_st`           varchar(32)  not null default 'valid' comment '配置状态 默认生效 valid',
    `sp_el`             varchar(128) null comment '匹配表达式(后续扩展使用)',
    `execute_st`        varchar(32)  not null default 'init' comment '最新执行状态  init 初始化，fail 执行失败，succeed执行成功，underway执行中',
    `time_frequency`    int          null comment '执行评率（分钟）默认 60分钟',
    `start_time`        datetime     null comment '任务开始时间',
    `end_time`          datetime     null comment '任务结束时间',
    `ctx`               varchar(512) null comment '任务上下文',
    `extend_info`       varchar(512) null comment '扩展信息',
    `memo`              varchar(128) null comment '备注说明',
    `create_user`       varchar(64)  null comment '创建人',
    `create_time`       datetime     null comment '创建时间',
    `update_time`       datetime     null on update current_timestamp comment '更新时间',
    `syn_time`          datetime     null comment '同步时间',
    primary key (`id`),
    key `nk` (`update_time`, `syn_time`) comment '数据同步校验索引'
) comment ='基础任务表（配置定时任务）';

-- rc_basics_config：基础配置表
create table if not exists `rc_basics_config`
(
    `id`                varchar(64)  not null comment '主键ID',
    `project_id`        varchar(64)  null comment '项目ID',
    `type`              varchar(64)  not null comment '配置类型',
    `child_type`        varchar(64)  null comment '子配置类型',
    `st`                varchar(32)  not null default 'valid' comment '配置状态(有效无效)',
    `architecture_code` varchar(64)  null comment '建筑编码',
    `floor_code`        varchar(64)  null comment '楼层编码',
    `room_code`         varchar(64)  null comment '房间编码',
    `facility_code`     varchar(64)  null comment '设备编码',
    `system_id`         varchar(64)  null comment '系统编号',
    `sp_el`             varchar(255) null comment '表达式',
    `start_time`        datetime     null comment '配置生效时间',
    `end_time`          datetime     null comment '配置失效时间',
    `md`                varchar(255) null comment '配置结果MD5(配置结果的MD5用于配置幂等判断)',
    `result`            mediumtext   null comment '配置结果',
    `extend_info`       text comment '扩展字段',
    `memo`              varchar(255) null comment '配置备注',
    `create_user`       varchar(64)  null comment '创建人',
    `create_time`       datetime     null comment '创建时间',
    `update_user`       varchar(64)  null comment '修改人',
    `update_time`       datetime     null on update current_timestamp comment '修改时间',
    `syn_time`          datetime     null comment '同步时间',
    primary key (`id`),
    key `nk` (`update_time`, `syn_time`) comment '数据同步校验索引'
) comment ='基础配置表';

-- rc_basics_config_log：配置日志表
create table if not exists `rc_basics_config_log`
(
    `id`                varchar(64)  not null comment '主键ID',
    `parent_id`         varchar(64)  null comment '配置变更前配置ID',
    `project_id`        varchar(64)  null comment '项目ID',
    `type`              varchar(50)  null comment '配置类型',
    `child_type`        varchar(50)  null comment '子配置类型',
    `st`                varchar(255) null comment '配置状态(有效无效)',
    `architecture_code` varchar(64)  null comment '建筑编码',
    `floor_code`        varchar(64)  null comment '楼层编码',
    `room_code`         varchar(64)  null comment '房间编码',
    `facility_code`     varchar(64)  null comment '设备编码',
    `system_id`         varchar(64)  null comment '系统编号',
    `sp_el`             varchar(255) null comment '表达式',
    `start_time`        datetime     null comment '配置生效时间',
    `end_time`          datetime     null comment '配置失效时间',
    `md`                varchar(255) null comment '配置结果MD5(配置结果的MD5用于配置幂等判断)',
    `result`            text comment '配置结果',
    `extend_info`       text comment '扩展字段',
    `memo`              varchar(255) null comment '配置备注',
    `create_user`       varchar(125) null comment '创建人',
    `create_time`       datetime     null comment '创建时间',
    `syn_time`          datetime     null comment '同步时间',
    primary key (`id`),
    constraint `uk` unique (`parent_id`),
    key `nk_time` (`syn_time`) comment '数据同步校验索引'
) comment ='配置日志表';

-- rc_basics_relation：基础关系表
create table if not exists `rc_basics_relation`
(
    `id`          varchar(64)  not null comment '主键ID',
    `type`        varchar(64)  not null comment '关系类型',
    `obj_from`    varchar(256) not null comment '被关联ID',
    `obj_to`      varchar(256) not null comment '关联对象ID',
    `extend_info` text comment '扩展信息',
    `create_time` datetime     not null comment '创建时间',
    `create_user` varchar(64)  null comment '创建人',
    `update_time` datetime     not null comment '更新时间',
    `update_user` varchar(64)  null comment '更新人',
    `sync_time`   datetime     null comment '同步时间',
    primary key (`id`),
    constraint `rc_basics_relation_type_obj_from_obj_to_uindex` unique (`type`, `obj_from`, `obj_to`) comment '关系类型-被关联ID-关联对象ID',
    constraint `rc_basics_relation_type_sync_time_obj_from_obj_to_index` unique (`type`, `sync_time`, `obj_from`, `obj_to`) comment '关系类型-同步时间-被关联ID-关联对象ID'
) comment ='基础关系表';

-- rc_calculate_receive_message：算法推送的开关机时间点数据
create table if not exists `rc_calculate_receive_message`
(
    `id`              varchar(200) not null comment '时间点+空间Id',
    `group_code`      varchar(64)  null comment '集团编码',
    `project_id`      varchar(20)  null comment '项目id',
    `space_id`        varchar(200) not null comment '空间ID',
    `work_time`       varchar(20)  not null comment '时间点',
    `startup_minutes` int          null comment '提前开机时长',
    `storage_minutes` int          null comment '提前蓄冷/蓄热时长',
    `advance_minutes` int          null comment '提前关机时长',
    `tag`             varchar(10)  null comment '蓄冷、蓄热类型，0-蓄冷，1-蓄热',
    `extend_info`     json         null comment '扩展字段',
    `create_time`     datetime default current_timestamp comment '创建时间',
    `update_time`     datetime default current_timestamp comment '更新时间',
    primary key (`id`),
    key `nk_open_close_time_space_id` (`space_id`) comment '空间级别索引',
    key `nk_open_close_time_work_time` (`work_time`) comment '时间点索引'
) comment ='算法推送的开关机时间点数据';

-- rc_eq_info_code_cfg：设备信息点配置 已经绑定的设备信息通过rc_info_code_cfg配置生成
create table if not exists `rc_eq_info_code_cfg`
(
    `id`               varchar(64)  not null comment '配置ID',
    `project_id`       varchar(64)  null comment '项目id',
    `equipment_id`     varchar(64)  null comment '设备id',
    `class_code`       varchar(64)  null comment '设备类',
    `info_code`        varchar(64)  null comment '信息点',
    `name`             varchar(128) null comment '信息点名称',
    `alias`            varchar(128) null comment '信息点别名',
    `unit`             varchar(64)  null comment '单位名称',
    `scale`            double       null comment '换算系数。页面展示的数值=采集数据*换算系数',
    `display_position` varchar(128) null comment '展示位置，枚举类型。如页面展示的数值=采集数据*换算系数',
    `max`              int          null comment '最大值',
    `min`              int          null comment '最小值',
    `ordered`          int          null comment '展示顺序',
    `parameter_type`   varchar(32)  null comment '参数类型：运行参数，设定参数',
    `extend_info`      varchar(512) null comment '扩展信息',
    `create_time`      datetime     null comment '创建时间',
    `sys_time`         datetime     null comment '同步时间',
    `system_id`        varchar(64)  null comment '系统Id',
    `group_info`       varchar(64)  null comment '分组信息',
    `enum`             varchar(255) null comment '状态,枚举类型.',
    primary key (`id`),
    key `nk_time` (`sys_time`) comment '数据同步校验索引'
) comment ='设备信息点配置 已经绑定的设备信息通过rc_info_code_cfg配置生成';

-- rc_info_code_cfg：信息点配置
create table if not exists `rc_info_code_cfg`
(
    `id`               varchar(64)  not null comment '配置ID',
    `group_code`       varchar(64)  null comment '集团编码',
    `project_id`       varchar(32)  null comment '项目id',
    `data_type`        varchar(32)  not null comment '数据类型, grouping 分组，info 信息点',
    `system_id`        varchar(64)  null comment '系统ID',
    `system_type`      varchar(64)  null comment '系统类型',
    `class_code`       varchar(20)  null comment '设备类编码',
    `class_name`       varchar(128) null comment '设备类名称',
    `info_code`        varchar(64)  null comment '信息点编码',
    `name`             varchar(128) null comment '信息点名称',
    `alias`            varchar(128) null comment '信息点别名',
    `feedback_code`    varchar(64)  null comment '反馈信息点编码',
    `unit`             varchar(32)  null comment 'IOT数据单位',
    `scale`            double       null comment '换算系数',
    `iot_decimal`      int          null comment 'IOT数据保留的小数位',
    `max`              int          null comment '最大值限制',
    `min`              int          null comment '最小值限制',
    `ordered`          varchar(32)  null comment '显示顺序',
    `group_info`       varchar(64)  null comment '分组信息',
    `parameter_type`   varchar(32)  null comment '参数类型，与BDTP保持一致',
    `display_position` json         null comment '展示位置',
    `force_info`       json         null comment '该信息点对应的强控信息点集合',
    `data_source`      json         null comment '枚举类型信息点的数据源',
    `extend_info`      json         null comment '扩展信息',
    `create_time`      datetime     not null default current_timestamp comment '创建时间',
    `syn_time`         datetime     null comment '同步时间',
    `remark_config`    json         null comment '额外所有的配置都在这里配置',
    primary key (`id`),
    key `nk_info_code_system_id` (`system_id`) comment '系统级别索引',
    key `nk_info_code_project_id` (`project_id`, `group_code`) comment '项目级别索引',
    key `nk_info_code_syn_time` (`syn_time`) comment '数据同步校验索引'
) comment ='信息点配置';

-- rc_intelligent_control_percentage：自控运行占比计算表
create table if not exists `rc_intelligent_control_percentage`
(
    `id`                    varchar(64) not null comment '主键ID',
    `system_id`             varchar(64) not null comment '对象ID',
    `type`                  varchar(64) not null comment '关系类型',
    `data_time`             datetime    not null comment '数据时间',
    `self_control_duration` bigint      not null comment '自控运行时长',
    `run_duration`          bigint      not null comment '运行时长',
    `intact`                varchar(64) not null comment '是否是完整数据',
    `extend_info`           text comment '扩展信息',
    `create_time`           datetime    not null comment '创建时间',
    `update_time`           datetime    not null comment '更新时间',
    `sync_time`             datetime    null comment '同步时间',
    primary key (`id`),
    key `rc_intelligent_control_percentage_multi_index` (`type`, `data_time` DESC, `system_id`, `self_control_duration`,
                                                         `intact`) comment '关系类型-数据时间-对象ID-比例-是否是完整数据'
) comment ='自控运行占比计算表';

-- rc_object_relation_cfg：关联设备查询-关系配置
create table if not exists `rc_object_relation_cfg`
(
    `id`                varchar(64)  not null comment '配置ID',
    `group_code`        varchar(64)  null comment '集团编码',
    `project_id`        varchar(32)  null comment '项目id',
    `system_id`         varchar(64)  null comment '系统ID',
    `system_type`       varchar(64)  null comment '系统类型',
    `master_class_code` varchar(20)  not null comment '主设备类编码-需要进行关联设备查询的主对象对应的设备类编码',
    `master_class_name` varchar(128) not null comment '主设备类名称-需要进行关联设备查询的主对象对应的设备类名称',
    `slave_class_code`  varchar(20)  not null comment '从设备类编码-关系对象的设备类编码',
    `slave_class_name`  varchar(128) not null comment '从设备类名称-关系对象的设备类名称',
    `graph_code`        varchar(64)  not null comment '图类型编码',
    `graph_name`        varchar(128) not null comment '图类型名称',
    `rel_code`          varchar(64)  not null comment '边类型编码',
    `rel_name`          varchar(128) not null comment '边类型名称',
    `rel_direction`     varchar(10)  not null comment '关系方向，主或从，from-主，to-从',
    `group_name`        varchar(128) not null comment '分组名称-实指关系类型的名称',
    `extend_info`       json         null comment '扩展信息-保留字段',
    `create_time`       datetime     not null default current_timestamp comment '创建时间',
    `syn_time`          datetime     null comment '同步时间',
    primary key (`id`),
    key `nk_object_relation_system_id` (`system_id`) comment '系统级别索引',
    key `nk_object_relation_project_id` (`project_id`, `group_code`) comment '项目级别索引',
    key `nk_object_relation_syn_time` (`syn_time`) comment '数据同步校验索引'
) comment ='关联设备查询-关系配置';

-- rc_sys_log：通用操作日志记录表
create table if not exists `rc_sys_log`
(
    `id`             varchar(64)  not null comment '配置ID',
    `group_code`     varchar(64)  null comment '集团编码',
    `project_id`     varchar(32)  null comment '项目id',
    `system_id`      varchar(64)  null comment '系统ID',
    `system_type`    varchar(64)  null comment '系统类型',
    `object_id`      varchar(64)  null comment '对象ID',
    `local_id`       varchar(64)  null comment '对象本地编码',
    `local_name`     varchar(128) null comment '对象本地名称',
    `class_code`     varchar(20)  null comment '设备类编码',
    `class_name`     varchar(128) null comment '设备类名称',
    `log_source`     varchar(64)  null comment '日志来源，LogSourceEnum，系统或用户',
    `log_type`       varchar(64)  null comment '日志类型，LogTypeEnum',
    `data_type`      varchar(64)  null comment '数据类型，DataTypeEnum',
    `operate_type`   varchar(64)  null comment '操作类型，OperateTypeEnum',
    `operate_reason` varchar(255) null comment '操作原因',
    `point_info`     json         null comment '指令详情',
    `content_info`   text comment '文本内容，一般是前端展示需要',
    `result_info`    text comment '操作结果，失败原因等',
    `ip`             varchar(255) null comment '接口ip地址',
    `extend_info`    json         null comment '扩展信息',
    `create_user`    varchar(64)  null comment '任务类型',
    `create_time`    datetime     not null default current_timestamp comment '操作时间',
    `syn_time`       datetime     null comment '同步时间',
    primary key (`id`),
    key `nk_sys_log_system_id` (`object_id`) comment '对象级别索引',
    key `nk_sys_log_project_id` (`project_id`, `group_code`) comment '项目级别索引',
    key `nk_sys_log_syn_time` (`syn_time`) comment '数据同步校验索引'
) comment ='通用操作日志记录表';

-- rc_system_pic：系统图表
create table if not exists `rc_system_pic`
(
    `id`           varchar(64)  not null comment '配置ID',
    `group_code`   varchar(64)  null comment '集团编码',
    `project_id`   varchar(32)  null comment '项目id',
    `object_id`    varchar(64)  null comment '对象ID，指的是这系统图是提供给谁查询的',
    `name`         varchar(64)  null comment '名称，指的是这个系统图数据的名称',
    `type`         varchar(20)  null comment '图片类型：system，model，equipment',
    `width`        double       null comment '宽',
    `height`       double       null comment '高',
    `picture_code` longtext     null comment '图片base64字符串',
    `compressed`   tinyint(1)   null comment '结果集是否进行了压缩，true-是',
    `class_code`   varchar(64)  null comment '设备类',
    `class_status` varchar(32)  null comment '设备状态',
    `deviation`    varchar(512) null comment '偏差量，表示设备管道的连接位置',
    `create_time`  datetime     not null default current_timestamp comment '创建时间',
    `create_user`  varchar(64)  null comment '创建人',
    `update_time`  datetime     not null default current_timestamp comment '更新时间',
    `update_user`  varchar(64)  null comment '更新人',
    `syn_time`     datetime     null comment '同步时间',
    primary key (`id`),
    key `nk_system_pic_object_id` (`object_id`) comment '对象级别索引',
    key `nk_system_pic_project_id` (`project_id`, `group_code`) comment '项目级别索引',
    key `nk_system_pic_syn_time` (`syn_time`) comment '数据同步校验索引'
) comment ='系统图表';

-- rc_user：本地用户信息表
create table if not exists `rc_user`
(
    `user_id`    varchar(50)  not null comment '用户ID',
    `project_id` varchar(50)  not null comment '项目编号',
    `user_name`  varchar(125) null comment '用户名称',
    `password`   varchar(255) null comment '密码（MD5密码）',
    `functions`  json         null comment '用户权限',
    `state`      varchar(50)  null comment '状态',
    `lock_state` varchar(255) null comment '账号是否锁定，0-未锁定，1-锁定',
    `sys_time`   datetime default current_timestamp on update current_timestamp comment '同步时间',
    `valid_time` datetime     null comment '账号生效时间',
    primary key (`user_id`)
) comment ='本地用户信息表';

-- running_log：感知运行日志表
create table if not exists `running_log`
(
    `id`                    bigint       not null comment '主键 id',
    `project_id`            varchar(64)  not null comment '项目 ID',
    `type`                  int          not null comment '日志类型  1:自动/2人工/3 报警',
    `object_id`             varchar(128) not null comment '操作对象id',
    `object_name`           text comment '操作对象名称',
    `state`                 int          not null comment '反馈状态(-1控制结果未知/1成功/2失败/3超时/4终止/5异常)',
    `key_word`              varchar(32)  not null comment '操作关键字',
    `create_user`           varchar(128) not null default '系统' comment '操作人名称(默认\'系统\')',
    `data_time`             datetime     not null comment '数据时间',
    `create_time`           datetime     not null comment '创建时间',
    `content`               json         not null comment '操作内容',
    `class_code`            varchar(32)  null comment '对象类型',
    `system_id`             varchar(64)  null comment '所属于系统 ID',
    `system_name`           varchar(128) null comment '系统名称',
    `system_class_code`     varchar(32)  null comment '系统编码',
    `effect_start_time`     datetime     null comment '生效开始时间',
    `effect_end_time`       datetime     null comment '生效结束时间',
    `trace_id`              varchar(64)  null comment '追踪ID',
    `info_code`             varchar(64)  null comment '信息点编码',
    `info_value`            varchar(64)  null comment '信息点设定值',
    `source_type`           varchar(64)  null comment '来源数据类型(时间表等)',
    `first_level_category`  varchar(64)  not null comment '一级分类',
    `second_level_category` varchar(64)  not null comment '二级分类',
    primary key (`id`),
    key `running_log_data_time_type_index` (`data_time`, `type`),
    key `running_log_system_id_data_time_index` (`system_id`, `data_time`),
    key `running_log_trace_id_object_id_info_code_state_index` (`trace_id`, `object_id`, `info_code`, `state`),
    key `running_log_category_index` (`project_id`, `first_level_category`, `second_level_category`) comment '分类索引'
) comment ='感知运行日志表';

-- system_graph：系统图表
create table if not exists `system_graph`
(
    `id`                        bigint       not null,
    `class_code`                varchar(32)  null comment '设备类code',
    `system_object_id`          varchar(255) not null comment '系统实例id',
    `graph_type_code`           varchar(128) null comment '关系图类',
    `system_graph_duplicate_id` bigint       null comment '副本id',
    `graph_name`                varchar(100) null comment '关系图图名称',
    `project_id`                varchar(32)  null comment '项目id',
    `status`                    tinyint      null comment '状态：1成功，0失败',
    `pass_by`                   tinyint      null comment '小附件创建标识：1 有 0 无',
    `create_user`               varchar(255) null,
    `create_time`               datetime     not null,
    `update_user`               varchar(255) null,
    `update_time`               datetime     not null,
    primary key (`id`),
    key `index_graph` (`class_code`, `system_object_id`, `graph_type_code`, `project_id`)
) comment ='系统图表';

-- system_graph_data：系统图数据表
create table if not exists `system_graph_data`
(
    `id`            bigint       not null,
    `request_param` varchar(32)  null comment '访问参数',
    `data`          longtext     null comment '系统图数据',
    `project_id`    varchar(32)  null comment '项目id',
    `status`        tinyint      null comment '状态，1已发布，0未发布',
    `create_user`   varchar(100) null,
    `create_time`   datetime     not null,
    `update_user`   varchar(100) null,
    `update_time`   datetime     not null,
    primary key (`id`)
) comment ='系统图数据表';

-- system_graph_detail：系统图细节调整表
create table if not exists `system_graph_detail`
(
    `id`                        bigint       not null,
    `project_id`                varchar(50)  not null comment '项目id',
    `system_graph_duplicate_id` bigint       null comment '副本id',
    `code`                      varchar(100) null comment '编码',
    `type`                      tinyint      null comment '1:设备2:信息点3:标签4:分组',
    `data`                      text comment '细节调整相关数据，如信息点列表，名称，位置等',
    `create_user`               varchar(100) null,
    `create_time`               datetime     not null,
    `update_user`               varchar(100) null,
    `update_time`               datetime     not null,
    primary key (`id`)
) comment ='系统图细节调整表';

-- system_graph_duplicate：系统图副本表
create table if not exists `system_graph_duplicate`
(
    `id`                     bigint       not null,
    `class_code`             varchar(32)  null comment '设备类code',
    `template_id`            varchar(64)  null comment '模板ID',
    `system_object_id`       varchar(255) null comment '系统实例id',
    `graph_type_code`        varchar(128) null comment '关系图类',
    `system_graph_data_id`   bigint       null comment '系统图数据id',
    `system_graph_detail_id` bigint       null comment '系统图细节调整id',
    `generate_id`            varchar(100) null comment '生成id，系统图引擎返回',
    `name`                   varchar(100) null comment '关系图图名称',
    `project_id`             varchar(32)  null comment '项目id',
    `is_not_edit`            tinyint      null comment '是否不可编辑',
    `status`                 tinyint      null comment '状态：0未发布，1已发布，2已下架',
    `order`                  tinyint      null comment '副本序号',
    `graph_type`             tinyint      null comment '0、原图，1、副本',
    `create_user`            varchar(100) null,
    `create_time`            datetime     not null,
    `update_user`            varchar(100) null,
    `update_time`            datetime     not null,
    primary key (`id`),
    key `index_graph` (`class_code`, `system_object_id`, `graph_type_code`, `project_id`, `system_graph_data_id`,
                       `system_graph_detail_id`)
) comment ='系统图副本表';
