-- ============================================================================
-- meos_control 数据库公共配置初始化脚本（结构）
-- 内容：公共辅助存储过程、图标图例、信息点配置、对象信息点配置、websocket 推送配置相关表
-- 执行：在全新 meos_control 库上执行；需先于 V8.261102.0.1__init_data.sql（数据）
-- 说明：common_config、info_code_config、websocket_config 的配置数据由 R__ 脚本维护（可重复执行），不在本文件
-- ============================================================================
-- 库名走 Flyway 占位符（含环境后缀），写死 meos_control 会在带后缀环境多建一个无后缀空库
create database if not exists `${db_name}`;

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
        set @createcolumnsql = createcolumnsql;
        prepare createcolumnstmt from @createcolumnsql;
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

-- graph_icon：图标库
create table if not exists `graph_icon`
(
    `id`          bigint       not null,
    `legend_id`   varchar(100) not null comment '图标id',
    `file_url`    varchar(255)  default null comment '文件id',
    `pic_url`     varchar(1000) default null comment '文件url',
    `condition`   varchar(1000) default null comment '条件',
    `legend_code` varchar(100)  default null comment '图标编码',
    `legend_name` varchar(100)  default null comment '图标名称',
    `class_code`  varchar(40)  not null comment '对象类code',
    `create_user` varchar(100)  default null,
    `create_time` datetime     not null,
    `update_user` varchar(100)  default null,
    `update_time` datetime     not null,
    `status`      int           default null comment '状态',
    primary key (`id`),
    key `index_graph_icon` (`legend_id`, `class_code`, `legend_name`)
) comment ='图标库';

-- graph_legend：图例库
create table if not exists `graph_legend`
(
    `id`             bigint       not null,
    `legend_id`      varchar(100) not null comment '图例id',
    `status`         tinyint               default null comment '状态',
    `file_url`       varchar(1000)         default null comment '图例对应图片id',
    `pic_url`        varchar(1000)         default null comment '文件url',
    `class_code`     varchar(40)  not null comment '对象类code',
    `legend_code`    varchar(100)          default null comment '图例code',
    `obj_type`       varchar(100)          default null comment '对象类型',
    `legend_name`    varchar(100)          default null comment '图例名称',
    `attach_type`    tinyint               default null comment '是否是小附件，0不是，1是',
    `legend_version` int          not null default '1' comment '图例版本',
    `valid`          tinyint               default null comment '是否可用',
    `remark`         varchar(100)          default null comment '备注',
    `texts`          text comment '文本框',
    `size`           varchar(100)          default null comment '尺寸',
    `anchors`        text comment '锚点',
    `create_user`    varchar(100)          default null,
    `create_time`    datetime     not null,
    `update_user`    varchar(100)          default null,
    `update_time`    datetime     not null,
    primary key (`id`),
    key `index_graph_legend` (`class_code`, `legend_id`, `status`)
) comment ='图例库';

-- info_code_config：信息点配置详情
create table if not exists `info_code_config`
(
    `id`                varchar(200) not null comment '主键ID，业务生成',
    `group_code`        varchar(64)  default null comment '集团编码',
    `project_id`        varchar(50)  default null comment '项目id',
    `info_code`         varchar(200) default null comment '信息点编码',
    `name`              varchar(200) default null comment '信息点名称',
    `alias_name`        varchar(200) default null comment '信息点别名',
    `abbreviation_name` varchar(200) default null comment '缩略名',
    `class_code`        varchar(200) default null comment '对象类编码',
    `class_name`        varchar(200) default null comment '对象类名称',
    `merge_code`        varchar(200) default null comment '聚合编码',
    `merge_name`        varchar(200) default null comment '聚合名称',
    `group_info`        varchar(64)  default null comment '分组信息',
    `unit`              varchar(50)  default null comment '单位',
    `scale`             varchar(20)  default null comment '换算系数',
    `obj_type`          varchar(100) default null comment '对象类型',
    `data_type`         varchar(100) default null comment '数据类型',
    `first_tag`         varchar(200) default null comment '一级标签',
    `second_tag`        varchar(200) default null comment '二级标签',
    `ordered`           varchar(20)  default null comment '显示顺序',
    `data_source`       json         default null comment '枚举类型信息点的数据源',
    `extend_info`       json         default null comment '扩展字段',
    `create_time`       datetime     default current_timestamp comment '创建时间',
    `update_time`       datetime     default current_timestamp comment '更新时间',
    primary key (`id`),
    key `nk_info_code_config_class_code` (`class_code`) comment '设备类级别索引',
    key `nk_info_code_config_info_code` (`info_code`) comment '信息点索引'
) comment ='信息点配置详情';

-- object_info_code_config：对象信息点配置表
create table if not exists `object_info_code_config`
(
    `id`                       bigint      not null comment 'id',
    `info_code`                varchar(64) not null comment '信息点编码',
    `info_code_name`           varchar(64) not null comment '信息的名称',
    `info_code_alias_name`     varchar(64) default null comment '信息点别名',
    `info_code_type`           varchar(64) not null comment '信息点类型',
    `tack_value_logic`         json        default null comment '取值表达式',
    `show_style`               mediumtext  default null comment '展示样式',
    `sequence`                 int         not null comment '信息点顺序',
    `rel_group_code`           varchar(64) not null comment '分组编码',
    `rel_info_code_config_ids` json        default null comment '关联信息点配置id',
    `rel_template_type_id`     bigint      not null comment '关联模版类型id',
    `create_time`              datetime    not null comment '创建时间',
    `create_user`              varchar(64) default null comment '创建人',
    `update_time`              datetime    not null comment '更新时间',
    `update_user`              varchar(64) default null comment '更新人',
    primary key (`id`),
    key `object_info_code_config_idx` (`info_code_type`, `info_code`, `rel_group_code`, `rel_template_type_id`)
) comment ='对象信息点配置表';

-- object_info_code_group：对象信息点分组配置表
create table if not exists `object_info_code_group`
(
    `id`            bigint      not null comment 'id',
    `group_code`    varchar(64) not null comment '分组编码',
    `group_name`    varchar(64) not null comment '分组名称',
    `show_style`    json        default null comment '展示样式',
    `sequence`      int         not null comment '分组排序',
    `rel_parent_id` bigint      default null comment '关联上级分组id',
    `create_time`   datetime    not null comment '创建时间',
    `create_user`   varchar(64) default null comment '创建人',
    `update_time`   datetime    not null comment '更新时间',
    `update_user`   varchar(64) default null comment '更新人',
    primary key (`id`),
    key `object_info_code_group_pk` (`group_code`)
) comment ='对象信息点分组配置表';

-- object_info_code_template_type：对象模版类型配置
create table if not exists `object_info_code_template_type`
(
    `id`                          bigint      not null comment 'id',
    `running_monitor_type`        varchar(32) not null comment '运行监测类型',
    `running_monitor_second_type` varchar(32) default null comment '运行监测二级类型',
    `template_type`               varchar(32) not null comment '模版类型',
    `object_type`                 varchar(64) not null comment '对象类型',
    `class_code`                  varchar(64) not null comment '设备类编码',
    `info_code_filter`            text comment '信息点筛选',
    `sequence`                    int         default null comment '设备类顺序',
    `create_time`                 datetime    not null comment '创建时间',
    `create_user`                 varchar(64) default null comment '创建人',
    `update_time`                 datetime    not null comment '更新时间',
    `update_user`                 varchar(64) default null comment '更新人',
    primary key (`id`),
    key `object_info_code_template_type_idx` (`running_monitor_type`, `template_type`, `object_type`, `class_code`),
    key `object_info_code_template_type_idx2` (`running_monitor_type`, `running_monitor_second_type`, `template_type`,
                                               `object_type`, `class_code`)
) comment ='对象模版类型配置';

-- websocket_config：WEBSOCKET 推送数据配置详情
create table if not exists `websocket_config`
(
    `id`            varchar(200) not null comment '主键ID，无业务含义',
    `function_type` varchar(200) default null comment '功能编码',
    `class_code`    varchar(200) default null comment '对象类编码',
    `class_name`    varchar(200) default null comment '对象类名称',
    `info_code`     varchar(200) default null comment '信息点编码',
    `info_name`     varchar(200) default null comment '信息点名称',
    `first_tag`     varchar(200) default null comment '一级标签',
    `second_tag`    varchar(200) default null comment '二级标签',
    primary key (`id`),
    key `nk_websocket_function_type` (`function_type`) comment '功能编码',
    key `nk_websocket_class_code` (`class_code`) comment '设备类级别索引'
) comment ='WEBSOCKET 推送数据配置详情';
