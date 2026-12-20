-- ============================================================================
-- meos_control 数据库初始化脚本（数据）
-- 内容：信息点编码（rc_info_code_cfg）与基础配置（rc_basics_config）初始化数据
-- 执行：在全新 meos_control 库上执行；需在 V8.261102.0.0__ddl.sql（结构）之后
-- ============================================================================

-- 信息点编码配置（rc_info_code_cfg）初始化数据
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('GPBZ001', '0', '0', 'grouping', null, 'ACCC', null, null, null, '泵组信息', null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('GPCC001', '0', '0', 'grouping', null, 'ACCC', null, null, null, '效率', null, null, null, null, null,
        null, null, '3', null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('GPFJ001', '0', '0', 'grouping', null, 'ACCC', null, null, null, '风机信息', null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('GPJC001', '0', '0', 'grouping', null, 'ACCC', null, null, null, '设备基础信息', null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('GPLD001', '0', '0', 'grouping', null, 'ACCC', null, null, null, '冷冻侧', null, null, null, null, null,
        null, null, '1', null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('GPLQ001', '0', '0', 'grouping', null, 'ACCC', null, null, null, '冷却侧', null, null, null, null, null,
        null, null, '2', null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('GPLQT001', '0', '0', 'grouping', null, 'ACCC', null, null, null, '冷却塔信息', null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('GPLZJC001', '0', '0', 'grouping', null, 'ACCC', null, null, null, '冷站基础参数', null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('GPLZSD001', '0', '0', 'grouping', null, 'ACCC', null, null, null, '冷站参数设定', null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('GPSD001', '0', '0', 'grouping', null, 'ACCC', null, null, null, '设备参数设定', null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('GPYX001', '0', '0', 'grouping', null, 'ACCC', null, null, null, '设备运行情况', null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000001', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'localName', '系统本地名称', null, null,
        null, null, null,
        null, null, '1', 'GPLZJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000002', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'primaryChillWaterMainSupplyTemp',
        '冷冻水一次侧供水干管温度', null, null, '℃', null, 1,
        null, null, '1', 'GPLD001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000003', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'primaryChillWaterMainReturnTemp',
        '冷冻水一次侧回水干管温度', null, null, '℃', null, 1,
        null, null, '2', 'GPLD001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000004', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'chillWaterMainSupplyPress',
        '冷冻一次侧供水压力', '冷冻一次侧供水压力', null, 'kPa', null, 1,
        null, null, '3', 'GPLD001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000005', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'chillWaterMainReturnPress',
        '冷冻一次侧回水压力', '冷冻一次侧回水压力', null, 'kPa', null, 1,
        null, null, '4', 'GPLD001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000006', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'primaryChillWaterFlow', '冷冻一次侧总流量',
        '冷冻一次侧总流量', null, 'm³/h', null, 1,
        null, null, '5', 'GPLD001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000007', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'chillWaterDetaTemp',
        '冷冻一次侧供回水温差', '冷冻一次侧供回水温差', null, '℃', null, 1,
        null, null, '6', 'GPLD001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000008', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'distributorCollectorDetaPress',
        '分集水器压差', null, null, 'kPa', null, 1,
        null, null, '7', 'GPLD001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000009', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'coolWaterMainReturnTemp', '冷却水回水温度',
        '冷却水回水温度', null, '℃', null, 1,
        null, null, '1', 'GPLQ001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000010', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'coolWaterMainSupplyTemp', '冷却水出水温度',
        '冷却水出水温度', null, '℃', null, 1,
        null, null, '2', 'GPLQ001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000011', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'coolWaterMainReturnPress',
        '冷却水回水压力', '冷却水回水压力', null, 'kPa', 1000, 1,
        null, null, '3', 'GPLQ001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000012', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'coolWaterMainSupplyPress',
        '冷却水出水压力', '冷却水出水压力', null, 'kPa', 1000, 1,
        null, null, '4', 'GPLQ001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000013', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'coolWaterFlow', '冷却水总流量', null, null,
        'm³/h', null, 1,
        null, null, '5', 'GPLQ001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000014', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'sysCOP', '冷站EER', '冷站EER', null, null,
        null, 1,
        null, null, '1', 'GPCC001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000015', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'chillersCOP', '冷机组COP', null, null,
        null, null, 1,
        null, null, '2', 'GPCC001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000016', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'wTFch', '冷冻水输配系数', null, null, null,
        null, 1,
        null, null, '3', 'GPCC001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000017', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'wTFc', '冷却水输配系数', null, null, null,
        null, 1,
        null, null, '4', 'GPCC001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000018', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'coolWaterReturnTempSet',
        '冷却塔出水温度设定', '冷却塔出水温度设定', null, '℃', null, 1,
        null, null, '1', 'GPLZSD001', '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000019', '0', '0', 'info', null, 'ACCC', 'ACCC', '中央供冷系统', 'distributorCollectorDetaPressSet',
        '分集水器压差设定', null, null, 'kPa', 1000, 1,
        null, null, '2', 'GPLZSD001', '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000020', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'localId', '设备本地编码', null, null,
        null, null, null,
        null, null, '1', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000021', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'GPJC001', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000022', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'ratedP', '额定功率', null, null, 'kW',
        null, null,
        null, null, '3', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000023', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'ratedCool', '额定制冷量', null, null,
        'kW', null, null,
        null, null, '4', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000024', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'ratedCOP', '额定COP', null, null, null,
        null, null,
        null, null, '5', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000025', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'startDate', '投产日期', null, null,
        null, null, null,
        null, null, '6', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000026', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'onlineStatus', '在线状态', null, null,
        null, null, 0,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000027', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'runStatus', '运行状态', null, null,
        null, null, 0,
        null, null, '2', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000028', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'faultStatus', '故障状态', null, null,
        null, null, 0,
        null, null, '3', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "故障"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000029', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'manualAutoStatus', '手自动状态', null,
        null, null, null, 0,
        null, null, '4', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000030', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'localRemoteStatus', '本地远程状态',
        null, null, null, null, 0,
        null, null, '5', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "本地"}, {"code": "1", "name": "远程"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000031', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'chillWaterValveSwitch',
        '冷冻侧水阀开关', null, null, null, null, 0,
        null, null, '6', 'GPYX001', '运行参数', '["details"]', null,
        '[{"code": "1", "name": "开启"}, {"code": "2", "name": "关闭"}, {"code": "3", "name": "进行中"}, {"code": "99", "name": "其他"}]',
        null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000032', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'coolWaterValveSwitch',
        '冷却侧水阀开关', null, null, null, null, 0,
        null, null, '7', 'GPYX001', '运行参数', '["details"]', null,
        '[{"code": "1", "name": "开启"}, {"code": "2", "name": "关闭"}, {"code": "3", "name": "进行中"}, {"code": "99", "name": "其他"}]',
        null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000033', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'evapWaterInTemp', '冷机冷冻水回水温度',
        '冷机冷冻水回水温度', null, '℃', null, 1,
        null, null, '8', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000034', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'evapWaterOutTemp',
        '冷机冷冻水出水温度', '冷机冷冻水出水温度', null, '℃', null, 1,
        null, null, '9', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000035', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'condWaterInTemp', '冷机冷却水回水温度',
        '冷机冷却水回水温度', null, '℃', null, 1,
        null, null, '10', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000036', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'condWaterOutTemp',
        '冷机冷却水出水温度', '冷机冷却水出水温度', null, '℃', null, 1,
        null, null, '11', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000037', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'evapWaterInPress',
        '冷机冷冻水回水压力', '冷机冷冻水回水压力', null, 'kPa', 1000, 1,
        null, null, '12', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000038', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'evapWaterOutPress',
        '冷机冷冻水出水压力', '冷机冷冻水出水压力', null, 'kPa', 1000, 1,
        null, null, '13', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000039', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'condWaterInPress',
        '冷机冷却水回水压力', '冷机冷却水回水压力', null, 'kPa', 1000, 1,
        null, null, '14', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000040', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'condWaterOutPress',
        '冷机冷却水出水压力', '冷机冷却水出水压力', null, 'kPa', 1000, 1,
        null, null, '15', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000041', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'chillWaterFlow', '冷冻水流量', null,
        null, 'm³/h', null, 1,
        null, null, '16', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000042', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'coolWaterFlow', '冷却水流量', null,
        null, 'm³/h', null, 1,
        null, null, '17', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000043', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'aPhaseU', 'A相电压', null, null, 'V',
        null, 1,
        null, null, '18', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000044', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'bPhaseU', 'B相电压', null, null, 'V',
        null, 1,
        null, null, '19', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000045', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'cPhaseU', 'C相电压', null, null, 'V',
        null, 1,
        null, null, '20', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000046', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'i', '运行电流', null, null, 'A', null,
        1,
        null, null, '21', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000047', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'iPLR', '电流负载率', null, null, '%',
        null, 1,
        null, null, '22', 'GPYX001', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000048', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'cOP', 'COP', null, null, null, null, 1,
        null, null, '23', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000049', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'condApproachTemp', '冷凝趋近温度',
        null, null, '℃', null, 1,
        null, null, '24', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000050', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'evapApproachTemp', '蒸发趋近温度',
        null, null, '℃', null, 1,
        null, null, '25', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000051', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'evapTemp', '蒸发温度', null, null, '℃',
        null, 1,
        null, null, '26', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000052', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'evapPress', '蒸发压力', null, null,
        'kPa', null, 1,
        null, null, '27', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000053', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'condTemp', '冷凝温度', null, null, '℃',
        null, 1,
        null, null, '28', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000054', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'condPress', '冷凝压力', null, null,
        'kPa', null, 1,
        null, null, '29', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000055', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'compressOutTemp', '压缩机排气温度',
        null, null, '℃', null, 1,
        null, null, '30', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000056', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'compressOutPress', '压缩机排气压力',
        null, null, 'kPa', 1000, 1,
        null, null, '31', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000057', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'lubeTemp', '油温', null, null, '℃',
        null, 1,
        null, null, '32', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000058', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'lubePress', '供油压力', null, null,
        'kPa', null, 1,
        null, null, '33', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000059', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'manualAutoSet', '手自动状态设定', null,
        null, null, null, 0,
        null, null, '1', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000060', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'enableCtrl', '启用命令', null, null,
        null, null, 0,
        null, null, '2', 'GPSD001', '设定参数', '["details"]',
        '[{"infoCode": "equipSwitchSet", "classCode": "ACCCCC"}, {"infoCode": "chillWaterValveSwitchSet", "classCode": "ACCCCC"}, {"infoCode": "coolWaterValveSwitchSet", "classCode": "ACCCCC"}]',
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]',
        '{"variables": [{"dataType": 0, "infoCode": "onlineStatus"}, {"dataType": 1, "infoCode": "enableCtrl"}, {"dataType": 0, "infoCode": "runStatus"}], "sourceIotType": 0, "triggerFormula": "(onlineStatus == nil || onlineStatus != 1) ? -1 : (enableCtrl == nil ? (runStatus == nil ? -1 : runStatus) : (enableCtrl == 0 ? (runStatus == nil || runStatus == 0 ? 0 : 3) : (runStatus == nil || runStatus == 0 ? 2 : 1)))", "triggerInfoCode": "rcRunStatus"}',
        null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000061', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'chillWaterOutTempSet',
        '冷机出水温度设定', '冷机出水温度设定', null, '℃', null, 1,
        null, null, '3', 'GPSD001', '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000062', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'equipSwitchSet', '设备开关设定', null,
        null, null, null, 0,
        null, null, '1', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]',
        '{"variables": [{"dataType": 0, "infoCode": "onlineStatus"}, {"dataType": 1, "infoCode": "equipSwitchSet"}, {"dataType": 0, "infoCode": "runStatus"}], "sourceIotType": 0, "triggerFormula": "(onlineStatus == nil || onlineStatus != 1) ? -1 : (equipSwitchSet == nil ? (runStatus == nil ? -1 : runStatus) : (equipSwitchSet == 0 ? (runStatus == nil || runStatus == 0 ? 0 : 3) : (runStatus == nil || runStatus == 0 ? 2 : 1)))", "triggerInfoCode": "rcRunStatus"}',
        null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000063', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'chillWaterValveSwitchSet',
        '冷冻侧水阀开关设定', null, null, null, null, 0,
        null, null, '2', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000064', '0', '0', 'info', null, 'ACCC', 'ACCCCC', '离心式冷水机组', 'coolWaterValveSwitchSet',
        '冷却侧水阀开关设定', null, null, null, null, 0,
        null, null, '3', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000065', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'localId', '设备本地编码', null, null,
        null, null, null,
        null, null, '1', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000066', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'GPJC001', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000067', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'ratedI', '额定电流', null, null, 'A',
        null, null,
        null, null, '3', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000068', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'ratedP', '额定功率', null, null, 'kW',
        null, null,
        null, null, '4', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000069', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'vFDMinFreq', '变频最低频率', null, null,
        'Hz', null, null,
        null, null, '5', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000070', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'startDate', '投产日期', null, null, null,
        null, null,
        null, null, '6', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000071', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'onlineStatus', '在线状态', null, null,
        null, null, 0,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000072', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'runStatus', '运行状态', null, null, null,
        null, 0,
        null, null, '2', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000073', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'faultStatus', '故障状态', null, null,
        null, null, 0,
        null, null, '3', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "故障"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000074', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'localRemoteStatus', '本地远程状态', null,
        null, null, null, 0,
        null, null, '4', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "本地"}, {"code": "1", "name": "远程"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000075', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'manualAutoStatus', '手自动状态', null,
        null, null, null, 0,
        null, null, '5', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000076', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'aPhaseU', 'A相电压', null, null, 'V',
        null, 1,
        null, null, '6', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000077', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'bPhaseU', 'B相电压', null, null, 'V',
        null, 1,
        null, null, '7', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000078', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'cPhaseU', 'C相电压', null, null, 'V',
        null, 1,
        null, null, '8', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000079', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'i', '运行电流', null, null, 'A', null, 1,
        null, null, '9', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000080', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'workFreq', '运行频率', null, null, 'Hz',
        null, 1,
        null, null, '10', 'GPYX001', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000081', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'manualAutoSet', '手自动状态设定', null,
        null, null, null, 0,
        null, null, '1', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000082', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'equipSwitchSet', '设备开关设定', null,
        null, null, null, 0,
        null, null, '2', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]',
        '{"variables": [{"dataType": 0, "infoCode": "onlineStatus"}, {"dataType": 1, "infoCode": "equipSwitchSet"}, {"dataType": 0, "infoCode": "runStatus"}], "sourceIotType": 0, "triggerFormula": "(onlineStatus == nil || onlineStatus != 1) ? -1 : (equipSwitchSet == nil ? (runStatus == nil ? -1 : runStatus) : (equipSwitchSet == 0 ? (runStatus == nil || runStatus == 0 ? 0 : 3) : (runStatus == nil || runStatus == 0 ? 2 : 1)))", "triggerInfoCode": "rcRunStatus"}',
        null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000083', '0', '0', 'info', null, 'ACCC', 'ACCCCP', '供冷冷冻水泵', 'equipFreqSet', '水泵频率设定',
        '水泵频率设定', null, 'Hz', null, 1,
        null, null, '3', 'GPSD001', '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000084', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'localId', '设备本地编码', null, null,
        null, null, null,
        null, null, '1', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000085', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'GPJC001', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000086', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'ratedI', '额定电流', null, null, 'A',
        null, null,
        null, null, '3', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000087', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'ratedP', '额定功率', null, null, 'kW',
        null, null,
        null, null, '4', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000088', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'vFDMinFreq', '变频最低频率', null, null,
        'Hz', null, null,
        null, null, '5', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000089', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'startDate', '投产日期', null, null, null,
        null, null,
        null, null, '6', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000090', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'runStatus', '运行状态', null, null, null,
        null, 0,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000091', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'faultStatus', '故障状态', null, null,
        null, null, 0,
        null, null, '2', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "故障"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000092', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'onlineStatus', '在线状态', null, null,
        null, null, 0,
        null, null, '3', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000093', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'manualAutoStatus', '手自动状态', null,
        null, null, null, 0,
        null, null, '4', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000094', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'localRemoteStatus', '本地远程状态', null,
        null, null, null, 0,
        null, null, '5', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "本地"}, {"code": "1", "name": "远程"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000095', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'aPhaseU', 'A相电压', null, null, 'V',
        null, 1,
        null, null, '6', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000096', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'bPhaseU', 'B相电压', null, null, 'V',
        null, 1,
        null, null, '7', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000097', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'cPhaseU', 'C相电压', null, null, 'V',
        null, 1,
        null, null, '8', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000098', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'i', '运行电流', null, null, 'A', null, 1,
        null, null, '9', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000099', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'workFreq', '运行频率', null, null, 'Hz',
        null, 1,
        null, null, '10', 'GPYX001', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000100', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'manualAutoSet', '手自动状态设定', null,
        null, null, null, 0,
        null, null, '1', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000101', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'equipSwitchSet', '设备开关设定', null,
        null, null, null, 0,
        null, null, '2', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]',
        '{"variables": [{"dataType": 0, "infoCode": "onlineStatus"}, {"dataType": 1, "infoCode": "equipSwitchSet"}, {"dataType": 0, "infoCode": "runStatus"}], "sourceIotType": 0, "triggerFormula": "(onlineStatus == nil || onlineStatus != 1) ? -1 : (equipSwitchSet == nil ? (runStatus == nil ? -1 : runStatus) : (equipSwitchSet == 0 ? (runStatus == nil || runStatus == 0 ? 0 : 3) : (runStatus == nil || runStatus == 0 ? 2 : 1)))", "triggerInfoCode": "rcRunStatus"}',
        null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000102', '0', '0', 'info', null, 'ACCC', 'ACCCOP', '供冷冷却水泵', 'equipFreqSet', '水泵频率设定',
        '水泵频率设定', null, 'Hz', null, 1,
        null, null, '3', 'GPSD001', '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000103', '0', '0', 'info', null, 'ACCC', 'ACOTU', '冷却塔控制单元', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'GPJC001', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000104', '0', '0', 'info', null, 'ACCC', 'ACOTU', '冷却塔控制单元', 'runStatus', '运行状态', null, null,
        null, null, 0,
        null, null, '3', 'GPLQT001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000105', '0', '0', 'info', null, 'ACCC', 'ACOTU', '冷却塔控制单元', 'manualAutoStatus', '手自动状态', null,
        null, null, null, 0,
        null, null, '4', 'GPLQT001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000106', '0', '0', 'info', null, 'ACCC', 'ACOTU', '冷却塔控制单元', 'manualAutoSet', '手自动状态设定', null,
        null, null, null, 0,
        null, null, '1', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000107', '0', '0', 'info', null, 'ACCC', 'ACOTU', '冷却塔控制单元', 'enableCtrl', '启用命令', null, null,
        null, null, 0,
        null, null, '2', 'GPSD001', '设定参数', '["details"]',
        '[{"relCode": "Eg2Eq", "infoCode": "equipSwitchSet", "classCode": "ACCCOF", "graphCode": "CombineSubset", "relDirection": "from"}, {"relCode": "Eg2Eq", "infoCode": "equipFreqSet", "classCode": "ACCCOF", "graphCode": "CombineSubset", "relDirection": "from"}, {"relCode": "Eg2Eq", "infoCode": "switchStatusCtrl", "classCode": "ACVVEO", "graphCode": "CombineSubset", "relDirection": "from"}]',
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]',
        '{"variables": [{"dataType": 1, "infoCode": "enableCtrl"}, {"dataType": 0, "infoCode": "runStatus"}], "sourceIotType": 0, "triggerFormula": "enableCtrl == nil ? runStatus == nil ? -1 : runStatus : enableCtrl == 0 ? runStatus == nil ? enableCtrl : runStatus == 0 ? 0 : 3 : runStatus == nil ? enableCtrl : runStatus == 1 ? 1 : 2", "triggerInfoCode": "rcRunStatus"}',
        null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000108', '0', '0', 'info', null, 'ACCC', 'ACCCOF', '冷却塔风机', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000109', '0', '0', 'info', null, 'ACCC', 'ACCCOF', '冷却塔风机', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'GPJC001', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000110', '0', '0', 'info', null, 'ACCC', 'ACCCOF', '冷却塔风机', 'onlineStatus', '在线状态', null, null,
        null, null, 0,
        null, null, '3', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000111', '0', '0', 'info', null, 'ACCC', 'ACCCOF', '冷却塔风机', 'runStatus', '运行状态', null, null, null,
        null, 0,
        null, null, '4', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000112', '0', '0', 'info', null, 'ACCC', 'ACCCOF', '冷却塔风机', 'faultStatus', '故障状态', null, null, null,
        null, 0,
        null, null, '5', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "故障"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000113', '0', '0', 'info', null, 'ACCC', 'ACCCOF', '冷却塔风机', 'localRemoteStatus', '本地远程状态', null,
        null, null, null, 0,
        null, null, '6', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "本地"}, {"code": "1", "name": "远程"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000114', '0', '0', 'info', null, 'ACCC', 'ACCCOF', '冷却塔风机', 'freq', '工作频率', null, null, 'Hz', null,
        1,
        null, null, '9', 'GPYX001', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000115', '0', '0', 'info', null, 'ACCC', 'ACCCOF', '冷却塔风机', 'equipSwitchSet', '设备开关设定', null,
        null, null, null, 0,
        null, null, '7', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]',
        '{"variables": [{"dataType": 0, "infoCode": "onlineStatus"}, {"dataType": 1, "infoCode": "equipSwitchSet"}, {"dataType": 0, "infoCode": "runStatus"}], "sourceIotType": 0, "triggerFormula": "(onlineStatus == nil || onlineStatus != 1) ? -1 : (equipSwitchSet == nil ? (runStatus == nil ? -1 : runStatus) : (equipSwitchSet == 0 ? (runStatus == nil || runStatus == 0 ? 0 : 3) : (runStatus == nil || runStatus == 0 ? 2 : 1)))", "triggerInfoCode": "rcRunStatus"}',
        null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000116', '0', '0', 'info', null, 'ACCC', 'ACCCOF', '冷却塔风机', 'equipFreqSet', '设备频率设定', null, null,
        'Hz', null, 1,
        null, null, '8', 'GPSD001', '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000117', '0', '0', 'info', null, 'ACCC', 'ACCPC', '冷冻水泵控制组', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000118', '0', '0', 'info', null, 'ACCC', 'ACCPC', '冷冻水泵控制组', 'branchDetaTempSet', '供回水温差设定',
        '供回水温差设定', null, '℃', null, null,
        null, null, '3', 'GPSD001', '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000119', '0', '0', 'info', null, 'ACCC', 'ACCPC', '冷冻水泵控制组', 'branchDetaPressSet', '供回水压差设定',
        '供回水压差设定', null, 'kPa', 1000, null,
        null, null, '4', 'GPSD001', '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000120', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000121', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'GPJC001', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000122', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'runStatus', '运行状态', null, null, null,
        null, 0,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000123', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'manualAutoStatus', '手自动状态', null,
        null, null, null, 0,
        null, null, '2', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000124', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'lowInTemp', '低温侧进水温度', null, null,
        '℃', null, 1,
        null, null, '3', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000125', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'lowInPress', '低温侧进水压力', null, null,
        'kPa', 1000, 1,
        null, null, '4', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000126', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'lowOutTemp', '低温侧出水温度', null, null,
        '℃', null, 1,
        null, null, '5', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000127', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'lowOutPress', '低温侧出水压力', null, null,
        'kPa', 1000, 1,
        null, null, '6', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000128', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'lowFlow', '低温侧瞬时流量', null, null,
        'm³/h', null, 1,
        null, null, '7', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000129', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'lowValveSwitch', '低温侧水阀开关', null,
        null, null, null, 0,
        null, null, '8', 'GPYX001', '运行参数', '["details"]', null,
        '[{"code": "1", "name": "开启"}, {"code": "2", "name": "关闭"}, {"code": "3", "name": "进行中"}, {"code": "99", "name": "其他"}]',
        null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000130', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'highInTemp', '高温侧进水温度', null, null,
        '℃', null, 1,
        null, null, '9', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000131', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'highInPress', '高温侧进水压力', null, null,
        'kPa', 1000, 1,
        null, null, '10', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000132', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'highOutTemp', '高温侧出水温度', null, null,
        '℃', null, 1,
        null, null, '11', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000133', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'highOutPress', '高温侧出水压力', null,
        null, 'kPa', 1000, 1,
        null, null, '12', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000134', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'highFlow', '高温侧瞬时流量', null, null,
        'm³/h', null, 1,
        null, null, '13', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000135', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'highValveSwitch', '高温侧水阀开关', null,
        null, null, null, 0,
        null, null, '14', 'GPYX001', '运行参数', '["details"]', null,
        '[{"code": "1", "name": "开启"}, {"code": "2", "name": "关闭"}, {"code": "3", "name": "进行中"}, {"code": "99", "name": "其他"}]',
        null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000136', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'manualAutoSet', '手自动状态设定', null,
        null, null, null, 0,
        null, null, '1', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000137', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'equipSwitchSet', '设备开关设定', null,
        null, null, null, 0,
        null, null, '2', 'GPSD001', '设定参数', '["details"]',
        '[{"infoCode": "lowValveSwitchSet", "classCode": "ACGEHE"}, {"infoCode": "highValveSwitchSet", "classCode": "ACGEHE"}]',
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000138', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'lowValveSwitchSet', '低温侧水阀开关设定',
        null, null, null, null, 0,
        null, null, '3', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000139', '0', '0', 'info', null, 'ACCC', 'ACGEHE', '空调换热器', 'highValveSwitchSet', '高温侧水阀开关设定',
        null, null, null, null, 0,
        null, null, '4', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000140', '0', '0', 'info', null, 'ACCC', 'ACGEDB', '分水器', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '1', 'GPJC001', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000141', '0', '0', 'info', null, 'ACCC', 'ACGEDB', '分水器', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '2', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000142', '0', '0', 'info', null, 'ACCC', 'ACGEDB', '分水器', 'branchPipeNum', '分管数量', null, null, null,
        null, null,
        null, null, '3', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000143', '0', '0', 'info', null, 'ACCC', 'ACGEDB', '分水器', 'tankPress', '罐体压力', null, null, 'kPa',
        1000, 1,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000144', '0', '0', 'info', null, 'ACCC', 'ACGECL', '集水器', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '1', 'GPJC001', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000145', '0', '0', 'info', null, 'ACCC', 'ACGECL', '集水器', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '2', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000146', '0', '0', 'info', null, 'ACCC', 'ACGECL', '集水器', 'branchPipeNum', '分管数量', null, null, null,
        null, null,
        null, null, '3', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000147', '0', '0', 'info', null, 'ACCC', 'ACGECL', '集水器', 'tankPress', '罐体压力', null, null, 'kPa',
        1000, 1,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000148', '0', '0', 'info', null, 'ACCC', 'ACGEFP', '补水泵', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000149', '0', '0', 'info', null, 'ACCC', 'ACGEFP', '补水泵', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'GPJC001', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000150', '0', '0', 'info', null, 'ACCC', 'ACGEFP', '补水泵', 'runStatus', '运行状态', null, null, null, null,
        0,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000151', '0', '0', 'info', null, 'ACCC', 'ACGEFP', '补水泵', 'faultStatus', '故障状态', null, null, null,
        null, 0,
        null, null, '2', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "故障"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000152', '0', '0', 'info', null, 'ACCC', 'ACGEFP', '补水泵', 'onlineStatus', '在线状态', null, null, null,
        null, 0,
        null, null, '3', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000153', '0', '0', 'info', null, 'ACCC', 'ACGEFP', '补水泵', 'i', '运行电流', null, null, 'A', null, 1,
        null, null, '4', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000154', '0', '0', 'info', null, 'ACCC', 'ACGEFP', '补水泵', 'workFreq', '运行频率', null, null, 'Hz', null,
        1,
        null, null, '5', 'GPYX001', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000155', '0', '0', 'info', null, 'ACCC', 'ACCCWT', '补水箱', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000156', '0', '0', 'info', null, 'ACCC', 'ACCCWT', '补水箱', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'GPJC001', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000157', '0', '0', 'info', null, 'ACCC', 'ACCCWT', '补水箱', 'onlineStatus', '在线状态', null, null, null,
        null, 0,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000158', '0', '0', 'info', null, 'ACCC', 'ACCCWT', '补水箱', 'tankWaterLev', '水箱水位', null, null, 'm',
        null, 1,
        null, null, '2', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000159', '0', '0', 'info', null, 'ACCC', 'ACGEET', '膨胀水箱', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000160', '0', '0', 'info', null, 'ACCC', 'ACGEET', '膨胀水箱', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'GPJC001', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000161', '0', '0', 'info', null, 'ACCC', 'ACGEET', '膨胀水箱', 'onlineStatus', '在线状态', null, null, null,
        null, 0,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000162', '0', '0', 'info', null, 'ACCC', 'ACGEET', '膨胀水箱', 'tankWaterLev', '水箱水位', null, null, 'm',
        null, 1,
        null, null, '2', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000163', '0', '0', 'info', null, 'ACCC', 'ACCCCD', '水加药装置', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000164', '0', '0', 'info', null, 'ACCC', 'ACCCCD', '水加药装置', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'GPJC001', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000165', '0', '0', 'info', null, 'ACCC', 'ACCCCD', '水加药装置', 'runStatus', '运行状态', null, null, null,
        null, 0,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000166', '0', '0', 'info', null, 'ACCC', 'ACCCCD', '水加药装置', 'faultStatus', '故障状态', null, null, null,
        null, 0,
        null, null, '2', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "故障"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000167', '0', '0', 'info', null, 'ACCC', 'ACCCCD', '水加药装置', 'onlineStatus', '在线状态', null, null,
        null, null, 0,
        null, null, '3', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000168', '0', '0', 'info', null, 'ACCC', 'ACCCCD', '水加药装置', 'chemicalRemain', '药剂余量', null, null,
        'g', null, 1,
        null, null, '4', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000169', '0', '0', 'info', null, 'ACCC', 'WESSTP', '温度传感器', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000170', '0', '0', 'info', null, 'ACCC', 'WESSTP', '温度传感器', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000171', '0', '0', 'info', null, 'ACCC', 'WESSTP', '温度传感器', 'temp', '温度', '温度', null, '℃', null, 1,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000172', '0', '0', 'info', null, 'ACCC', 'WESSPM', '水压表', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000173', '0', '0', 'info', null, 'ACCC', 'WESSPM', '水压表', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000174', '0', '0', 'info', null, 'ACCC', 'WESSPM', '水压表', 'press', '压力', '压力', null, 'kPa', null, 1,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000175', '0', '0', 'info', null, 'ACCC', 'WESSFL', '流量传感器', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000176', '0', '0', 'info', null, 'ACCC', 'WESSFL', '流量传感器', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000177', '0', '0', 'info', null, 'ACCC', 'WESSFL', '流量传感器', 'flow', '流量', '流量', null, 'm³/h', null,
        1,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000178', '0', '0', 'info', null, 'ACCC', 'WESSHS', '热量表', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000179', '0', '0', 'info', null, 'ACCC', 'WESSHS', '热量表', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000180', '0', '0', 'info', null, 'ACCC', 'WESSHS', '热量表', 'heatAccCool', '累计冷量测量值', null, null,
        'kWh', null, 1,
        null, null, '1', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000181', '0', '0', 'info', null, 'ACCC', 'WESSHS', '热量表', 'highSideTemp', '高温侧水温', null, null, '℃',
        null, 1,
        null, null, '2', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000182', '0', '0', 'info', null, 'ACCC', 'WESSHS', '热量表', 'lowSideTemp', '低温侧水温', null, null, '℃',
        null, 1,
        null, null, '3', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000183', '0', '0', 'info', null, 'ACCC', 'WESSHS', '热量表', 'heatTempDifference', '温差测量值',
        '温差测量值', null, '℃', null, 1,
        null, null, '4', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000184', '0', '0', 'info', null, 'ACCC', 'WESSHS', '热量表', 'heatFlow', '流量', '流量', null, 'm³/h', null,
        1,
        null, null, '5', 'GPYX001', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000185', '0', '0', 'info', null, 'ACCC', 'ACVVEO', '通断水阀', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000186', '0', '0', 'info', null, 'ACCC', 'ACVVEO', '通断水阀', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000187', '0', '0', 'info', null, 'ACCC', 'ACVVEO', '通断水阀', 'switchStatus', '开闭状态', null, null, null,
        null, 0,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "1", "name": "开启"}, {"code": "2", "name": "关闭"}, {"code": "3", "name": "进行中"}, {"code": "99", "name": "其他"}]',
        null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000188', '0', '0', 'info', null, 'ACCC', 'ACVVEO', '通断水阀', 'manualAutoStatus', '手自动状态', null, null,
        null, null, 0,
        null, null, '2', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000189', '0', '0', 'info', null, 'ACCC', 'ACVVEO', '通断水阀', 'manualAutoSet', '手自动状态设定', null, null,
        null, null, 0,
        null, null, '1', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000190', '0', '0', 'info', null, 'ACCC', 'ACVVEO', '通断水阀', 'switchStatusCtrl', '开闭状态控制', null,
        null, null, null, 0,
        null, null, '2', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000191', '0', '0', 'info', null, 'ACCC', 'ACVVEJ', '调节水阀', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000192', '0', '0', 'info', null, 'ACCC', 'ACVVEJ', '调节水阀', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000193', '0', '0', 'info', null, 'ACCC', 'ACVVEJ', '调节水阀', 'opening', '开度', null, null, '%', null, 1,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000194', '0', '0', 'info', null, 'ACCC', 'ACVVEJ', '调节水阀', 'manualAutoStatus', '手自动状态', null, null,
        null, null, 0,
        null, null, '2', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000195', '0', '0', 'info', null, 'ACCC', 'ACVVEJ', '调节水阀', 'manualAutoSet', '手自动状态设定', null, null,
        null, null, 0,
        null, null, '1', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000196', '0', '0', 'info', null, 'ACCC', 'ACVVEJ', '调节水阀', 'openingSet', '开度设定', null, null, '%',
        null, null,
        null, null, '2', 'GPSD001', '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000197', '0', '0', 'info', null, 'ACCC', 'ACAT', '空调末端系统', 'localName', '系统本地名称', null, null,
        null, null, null,
        null, null, '1', 'GPLZJC001', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000198', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'localId', '设备本地编码', null, null,
        null, null, null,
        null, null, '1', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000199', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'GPJC001', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000200', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'ratedP', '额定功率', null, null, 'kW',
        null, null,
        null, null, '3', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000201', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'ratedCool', '额定制冷量', null, null,
        'kW', null, null,
        null, null, '4', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000202', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'ratedCOP', '额定COP', null, null, null,
        null, null,
        null, null, '5', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000203', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'startDate', '投产日期', null, null,
        null, null, null,
        null, null, '6', 'GPJC001', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000204', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'onlineStatus', '在线状态', null, null,
        null, null, 0,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000205', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'runStatus', '运行状态', null, null,
        null, null, 0,
        null, null, '2', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000206', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'faultStatus', '故障状态', null, null,
        null, null, 0,
        null, null, '3', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "故障"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000207', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'manualAutoStatus', '手自动状态', null,
        null, null, null, 0,
        null, null, '4', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000208', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'localRemoteStatus', '本地远程状态',
        null, null, null, null, 0,
        null, null, '5', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "本地"}, {"code": "1", "name": "远程"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000209', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'chillWaterValveSwitch',
        '冷冻侧水阀开关', null, null, null, null, 0,
        null, null, '6', 'GPYX001', '运行参数', '["details"]', null,
        '[{"code": "1", "name": "开启"}, {"code": "2", "name": "关闭"}, {"code": "3", "name": "进行中"}, {"code": "99", "name": "其他"}]',
        null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000210', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'coolWaterValveSwitch',
        '冷却侧水阀开关', null, null, null, null, 0,
        null, null, '7', 'GPYX001', '运行参数', '["details"]', null,
        '[{"code": "1", "name": "开启"}, {"code": "2", "name": "关闭"}, {"code": "3", "name": "进行中"}, {"code": "99", "name": "其他"}]',
        null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000211', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'evapWaterInTemp', '冷机冷冻水回水温度',
        '冷机冷冻水回水温度', null, '℃', null, 1,
        null, null, '8', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000212', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'evapWaterOutTemp',
        '冷机冷冻水出水温度', '冷机冷冻水出水温度', null, '℃', null, 1,
        null, null, '9', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000213', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'condWaterInTemp', '冷机冷却水回水温度',
        '冷机冷却水回水温度', null, '℃', null, 1,
        null, null, '10', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000214', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'condWaterOutTemp',
        '冷机冷却水出水温度', '冷机冷却水出水温度', null, '℃', null, 1,
        null, null, '11', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000215', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'evapWaterInPress',
        '冷机冷冻水回水压力', '冷机冷冻水回水压力', null, 'kPa', 1000, 1,
        null, null, '12', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000216', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'evapWaterOutPress',
        '冷机冷冻水出水压力', '冷机冷冻水出水压力', null, 'kPa', 1000, 1,
        null, null, '13', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000217', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'condWaterInPress',
        '冷机冷却水回水压力', '冷机冷却水回水压力', null, 'kPa', 1000, 1,
        null, null, '14', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000218', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'condWaterOutPress',
        '冷机冷却水出水压力', '冷机冷却水出水压力', null, 'kPa', 1000, 1,
        null, null, '15', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000219', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'chillWaterFlow', '冷冻水流量', null,
        null, 'm³/h', null, 1,
        null, null, '16', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000220', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'coolWaterFlow', '冷却水流量', null,
        null, 'm³/h', null, 1,
        null, null, '17', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000221', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'aPhaseU', 'A相电压', null, null, 'V',
        null, 1,
        null, null, '18', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000222', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'bPhaseU', 'B相电压', null, null, 'V',
        null, 1,
        null, null, '19', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000223', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'cPhaseU', 'C相电压', null, null, 'V',
        null, 1,
        null, null, '20', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000224', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'i', '运行电流', null, null, 'A', null,
        1,
        null, null, '21', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000225', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'iPLR', '电流负载率', null, null, '%',
        null, 1,
        null, null, '22', 'GPYX001', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000226', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'cOP', 'COP', null, null, null, null, 1,
        null, null, '23', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000227', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'condApproachTemp', '冷凝趋近温度',
        null, null, '℃', null, 1,
        null, null, '24', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000228', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'evapApproachTemp', '蒸发趋近温度',
        null, null, '℃', null, 1,
        null, null, '25', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000229', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'evapTemp', '蒸发温度', null, null, '℃',
        null, 1,
        null, null, '26', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000230', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'evapPress', '蒸发压力', null, null,
        'kPa', null, 1,
        null, null, '27', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000231', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'condTemp', '冷凝温度', null, null, '℃',
        null, 1,
        null, null, '28', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000232', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'condPress', '冷凝压力', null, null,
        'kPa', null, 1,
        null, null, '29', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000233', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'compressOutTemp', '压缩机排气温度',
        null, null, '℃', null, 1,
        null, null, '30', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000234', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'compressOutPress', '压缩机排气压力',
        null, null, 'kPa', 1000, 1,
        null, null, '31', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000235', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'lubeTemp', '油温', null, null, '℃',
        null, 1,
        null, null, '32', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000236', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'lubePress', '供油压力', null, null,
        'kPa', null, 1,
        null, null, '33', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000237', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'manualAutoSet', '手自动状态设定', null,
        null, null, null, 0,
        null, null, '1', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000238', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'enableCtrl', '启用命令', null, null,
        null, null, 0,
        null, null, '2', 'GPSD001', '设定参数', '["details"]',
        '[{"infoCode": "equipSwitchSet", "classCode": "ACCCCC"}, {"infoCode": "chillWaterValveSwitchSet", "classCode": "ACCCCC"}, {"infoCode": "coolWaterValveSwitchSet", "classCode": "ACCCCC"}]',
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]',
        '{"variables": [{"dataType": 0, "infoCode": "onlineStatus"}, {"dataType": 1, "infoCode": "enableCtrl"}, {"dataType": 0, "infoCode": "runStatus"}], "sourceIotType": 0, "triggerFormula": "(onlineStatus == nil || onlineStatus != 1) ? -1 : (enableCtrl == nil ? (runStatus == nil ? -1 : runStatus) : (enableCtrl == 0 ? (runStatus == nil || runStatus == 0 ? 0 : 3) : (runStatus == nil || runStatus == 0 ? 2 : 1)))", "triggerInfoCode": "rcRunStatus"}',
        null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000239', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'chillWaterOutTempSet',
        '冷机出水温度设定', '冷机出水温度设定', null, '℃', null, 1,
        null, null, '3', 'GPSD001', '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000240', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'equipSwitchSet', '设备开关设定', null,
        null, null, null, 0,
        null, null, '1', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]',
        '{"variables": [{"dataType": 0, "infoCode": "onlineStatus"}, {"dataType": 1, "infoCode": "equipSwitchSet"}, {"dataType": 0, "infoCode": "runStatus"}], "sourceIotType": 0, "triggerFormula": "(onlineStatus == nil || onlineStatus != 1) ? -1 : (equipSwitchSet == nil ? (runStatus == nil ? -1 : runStatus) : (equipSwitchSet == 0 ? (runStatus == nil || runStatus == 0 ? 0 : 3) : (runStatus == nil || runStatus == 0 ? 2 : 1)))", "triggerInfoCode": "rcRunStatus"}',
        null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000241', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'chillWaterValveSwitchSet',
        '冷冻侧水阀开关设定', null, null, null, null, 0,
        null, null, '2', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000242', '0', '0', 'info', null, 'ACCC', 'ACCCSC', '螺杆式冷水机组', 'coolWaterValveSwitchSet',
        '冷却侧水阀开关设定', null, null, null, null, 0,
        null, null, '3', 'GPSD001', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000243', '0', '0', 'info', null, 'ACCC', 'ACVVEO', '通断水阀', 'onlineStatus', '在线状态', null, null, null,
        null, 0,
        null, null, '1', 'GPYX001', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000244', '0', '0', 'info', null, 'ACCC', 'GeneralZone', '物业分区', 'tdb', '室内温度', null, null, '℃', null,
        1,
        null, null, '1', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIGP001', '0', '0', 'grouping', null, 'ACCI', null, null, null, '用户侧', null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIGP002', '0', '0', 'grouping', null, 'ACCI', null, null, null, '效率', null, null, null, null, null,
        null, null, null, null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIGP003', '0', '0', 'grouping', null, 'ACCI', null, null, null, '设备基础信息', null, null, null, null, null,
        null, null, '3', null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIGP004', '0', '0', 'grouping', null, 'ACCI', null, null, null, '设备运行情况', null, null, null, null, null,
        null, null, '2', null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIGP005', '0', '0', 'grouping', null, 'ACCI', null, null, null, '设备参数设定', null, null, null, null, null,
        null, null, '1', null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF001', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'localName', '系统本地名称', null, null,
        null, null, null,
        null, null, '1', null, '基础参数', '["home_page"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF002', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'coolHeatSourceType', '冷热源类型', null,
        null, null, null, null,
        null, null, '2', null, '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF003', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'chillWaterMainSupplyTemp',
        '供水干管温度', '总管供水温度', null, '℃', null, null,
        null, null, '1', 'ACCIGP001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF004', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'chillWaterMainReturnTemp',
        '回水干管温度', '总管回水温度', null, '℃', null, null,
        null, null, '2', 'ACCIGP001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF005', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'chillWaterMainSupplyPress',
        '供水干管压力', '总管供水压力', null, 'kPa', null, null,
        null, null, '3', 'ACCIGP001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF006', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'chillWaterMainReturnPress',
        '回水干管压力', '总管回水压力', null, 'kPa', null, null,
        null, null, '4', 'ACCIGP001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF007', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'chillWaterFlow', '循环水总流量',
        '总管流量', null, 'm³/h', null, null,
        null, null, '5', 'ACCIGP001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF008', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'chillWaterMainDifferenceTemp',
        '供回水温差', '总管供回水温差', null, '℃', null, null,
        null, null, '6', 'ACCIGP001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF009', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'chillWaterMainDifferencePress',
        '供回水压差', '总管供回水压差', null, 'kPa', null, null,
        null, null, '7', 'ACCIGP001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF010', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'distributorCollectorDetaPress',
        '分集水器压差', '旁通阀压差', null, 'kPa', null, null,
        null, null, '8', 'ACCIGP001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF011', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'sysCOP', '系统COP', '系统EER', null,
        null, null, null,
        null, null, '9', 'ACCIGP002', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF012', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'chillersCOP', '冷机组COP', '主机COP',
        null, null, null, null,
        null, null, '10', 'ACCIGP002', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF013', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'wTFch', '冷冻水输配系数',
        '循环泵输配系数', null, null, null, null,
        null, null, '11', 'ACCIGP002', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF014', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'seasonSwitchStatus', '季节转换状态',
        null, null, null, null, null,
        null, null, '1', null, '设定参数', '["details"]', null,
        '[{"code": "1", "name": "供冷季"}, {"code": "2", "name": "过渡季"}, {"code": "3", "name": "供暖季"}]', null,
        null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF015', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'seasonChangeSet', '季节转换设定', null,
        null, null, null, null,
        null, null, '2', null, '设定参数', '["details"]', null,
        '[{"code": "1", "name": "夏季"}, {"code": "3", "name": "冬季"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF016', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'chillWaterOutTempSet',
        '制冷供水温度设定', '主机出水温度设定', null, '℃', null, null,
        null, null, '3', null, '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF017', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'heatWaterSupplyTempSet',
        '制热供水温度设定', '主机出水温度设定', null, '℃', null, null,
        null, null, '4', null, '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF018', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'chillWaterDetaTempSet', '供水温差设定',
        '供回水温差设定', null, '℃', null, null,
        null, null, '5', null, '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF019', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'chillWaterDetaPressSet', '供水压差设定',
        '供回水压差设定值', null, 'kPa', null, null,
        null, null, '6', null, '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF020', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'worstTerminalDetaPressSet',
        '最不利末端供回水压差设定', '最不利末端压差设定', null, 'kPa', null, null,
        null, null, '7', null, '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF021', '0', '0', 'info', null, 'ACCI', 'ACCI', '中央冷热源系统', 'distributorCollectorDetaPressSet',
        '分集水器压差设定', '旁通阀压差设定', null, 'kPa', null, null,
        null, null, '8', null, '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF022', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'localId', '设备本地编码', null, null,
        null, null, null,
        null, null, '1', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF023', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'ACCIGP003', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF024', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'ratedP', '额定功率', null, null, 'kW',
        null, null,
        null, null, '3', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF025', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'ratedCool', '额定制冷量', null, null,
        'kW', null, null,
        null, null, '4', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF026', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'ratedCoolCOP', '额定制冷COP', null, null,
        null, null, null,
        null, null, '5', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF027', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'ratedHeat', '额定制热量', null, null,
        'kW', null, null,
        null, null, '6', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF028', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'ratedHeatCOP', '额定制热COP', null, null,
        null, null, null,
        null, null, '7', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF029', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'coolRatedIndoorMeduimFlow',
        '制冷工况室内侧载冷剂额定流量', null, null, 'm³/h', null, null,
        null, null, '8', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF030', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'heatRatedIndoorMeduimFlow',
        '制热工况室内侧载冷剂额定流量', null, null, 'm³/h', null, null,
        null, null, '9', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF031', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'startDate', '投产日期', null, null, null,
        null, null,
        null, null, '10', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF032', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'onlineStatus', '在线状态', null, null,
        null, null, null,
        null, null, '1', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF033', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'runStatus', '运行状态', null, null, null,
        null, null,
        null, null, '2', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF034', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'faultStatus', '故障状态', null, null,
        null, null, null,
        null, null, '3', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "故障"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF035', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'manualAutoStatus', '手自动状态', null,
        null, null, null, null,
        null, null, '4', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF036', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'localRemoteStatus', '本地远程状态', null,
        null, null, null, null,
        null, null, '5', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "本地"}, {"code": "1", "name": "远程"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF037', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'indoorMediumInTemp',
        '室内侧机组入口载冷剂温度', '主机回水温度', null, '℃', null, null,
        null, null, '6', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF038', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'indoorMediumOutTemp',
        '室内侧机组出口载冷剂温度', '主机出水温度', null, '℃', null, null,
        null, null, '7', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF039', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'indoorMediumInPress',
        '室内侧机组入口载冷剂压力', '主机回水压力', null, 'kPa', null, null,
        null, null, '8', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF040', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'indoorMediumOutPress',
        '室内侧机组出口载冷剂压力', '主机出水压力', null, 'kPa', null, null,
        null, null, '9', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF041', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'indoorMediumFlow', '室内侧载冷剂流量',
        null, null, 'm³/h', null, null,
        null, null, '10', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF042', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'aPhaseU', 'A相电压', null, null, 'V',
        null, null,
        null, null, '11', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF043', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'bPhaseU', 'B相电压', null, null, 'V',
        null, null,
        null, null, '12', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF044', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'cPhaseU', 'C相电压', null, null, 'V',
        null, null,
        null, null, '13', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF045', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'i', '运行电流', null, null, 'A', null,
        null,
        null, null, '14', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF046', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'iPLR', '电流负载率', null, null, '%',
        null, null,
        null, null, '15', 'ACCIGP004', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF047', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'cOP', 'COP', '主机COP', null, null, null,
        null,
        null, null, '16', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF048', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'compressOutTemp', '压缩机排气温度', null,
        null, '℃', null, null,
        null, null, '17', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF049', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'compressOutPress', '压缩机排气压力', null,
        null, 'kPa', null, null,
        null, null, '18', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF050', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'orderFailAlarm', '状态反馈与指令不符报警',
        null, null, null, null, null,
        null, null, '19', 'ACCIGP004', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF051', '0', '0', 'info', null, 'ACCI', 'ACCCAH', '空气源热泵', 'accRunTime', '累计运行时间', null, null,
        'h', null, null,
        null, null, '20', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF052', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'localId', '本地编码', null, null,
        null, null, null,
        null, null, '1', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF053', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'localName', '本地名称', null, null,
        null, null, null,
        null, null, '2', 'ACCIGP003', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF054', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵控制组', 'coolRatedIndoorMeduimFlow',
        '制冷工况室内侧载冷剂额定流量', null, null, 'm3/h', null, null,
        null, null, '3', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF055', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵控制组', 'heatRatedIndoorMeduimFlow',
        '制热工况室内侧载冷剂额定流量', null, null, 'm3/h', null, null,
        null, null, '4', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF056', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'workMode', '运行模式', null, null,
        null, null, null,
        null, null, '1', 'ACCIGP004', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF057', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'onlineStatus', '在线状态', null,
        null, null, null, null,
        null, null, '2', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF058', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'runStatus', '运行状态', null, null,
        null, null, null,
        null, null, '3', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF059', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'faultStatus', '故障状态', null, null,
        null, null, null,
        null, null, '4', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "故障"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF060', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'manualAutoStatus', '手自动状态',
        null, null, null, null, null,
        null, null, '5', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF061', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'localRemoteStatus', '本地远程状态',
        null, null, null, null, null,
        null, null, '6', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "本地"}, {"code": "1", "name": "远程"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF062', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'iPLR', '电流负载率', null, null,
        null, null, null,
        null, null, '7', 'ACCIGP004', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF063', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'indoorMediumInTemp',
        '室内侧机组入口载冷剂温度', '进水温度', null, '℃', null, null,
        null, null, '8', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF064', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'indoorMediumOutTemp',
        '室内侧机组出口载冷剂温度', '出水温度', null, '℃', null, null,
        null, null, '9', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF065', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'indoorMediumInPress',
        '室内侧机组入口载冷剂压力', '进水压力', null, 'kPa', null, null,
        null, null, '10', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF066', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'indoorMediumOutPress',
        '室内侧机组出口载冷剂压力', '出水压力', null, 'kPa', null, null,
        null, null, '11', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF067', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'indoorMediumFlow',
        '室内侧载冷剂流量', '流量', null, 'm³/h', null, null,
        null, null, '12', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF068', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'indoorMediumValveSwitch',
        '室内侧载冷剂阀门开关', '空调水阀开关状态', null, null, null, null,
        null, null, '13', 'ACCIGP004', '运行参数', '["details"]', null,
        '[{"code": "1", "name": "开启"}, {"code": "2", "name": "关闭"}, {"code": "3", "name": "进行中"}, {"code": "99", "name": "其他"}]',
        null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF069', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵控制组', 'orderFailAlarm',
        '状态反馈与指令不符报警', null, null, null, null, null,
        null, null, '14', 'ACCIGP004', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF070', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵控制组', 'indoorMediumVlvOrderFailAlarm',
        '室内侧载冷剂阀门开关状态反馈与指令不符报警', '空调水水阀开关状态反馈与指令不符报警', null, null, null, null,
        null, null, '15', 'ACCIGP004', '运行参数', '["details"]', null,
        '[{"code": "1", "name": "正常"}, {"code": "2", "name": "不一致"}, {"code": "3", "name": "超时"}, {"code": "99", "name": "其他"}]',
        null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF071', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵控制组', 'accRunTime', '累计运行时间', null,
        null, 'h', null, null,
        null, null, '16', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF072', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'workModeSet', '运行模式设定', null,
        null, null, null, null,
        null, null, '1', 'ACCIGP005', '设定参数', '["details"]', null,
        '[{"code": "1", "name": "制冷"}, {"code": "2", "name": "制热"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF073', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'enableCtrl', '启用命令', null, null,
        null, null, null,
        null, null, '2', 'ACCIGP005', '设定参数', '["details"]',
        '[{"infoCode": "equipSwitchSet", "classCode": "ACAHC"}, {"infoCode": "indoorMediumValveSwitchSet", "classCode": "ACAHC"}]',
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF074', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵控制组', 'equipSwitchSet', '设备开关设定',
        null, null, null, null, null,
        null, null, '3', 'ACCIGP005', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF075', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'manualAutoSet', '手自动状态设定',
        null, null, null, null, null,
        null, null, '4', 'ACCIGP005', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF076', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'chillWaterOutTempSet',
        '室内侧制冷供水温度设定', '风冷热泵出水温度设定', null, '℃', null, null,
        null, null, '5', 'ACCIGP005', '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF077', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'heatWaterSupplyTempSet',
        '室内侧制热供水温度设定', '风冷热泵出水温度设定', null, '℃', null, null,
        null, null, '6', 'ACCIGP005', '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF078', '0', '0', 'info', null, 'ACCI', 'ACAHC', '空气源热泵设备组', 'indoorMediumValveSwitchSet',
        '室内侧载冷剂阀门开关设定', null, null, null, null, null,
        null, null, '7', 'ACCIGP005', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF079', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'localId', '设备本地编码', null, null,
        null, null, null,
        null, null, '1', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF080', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'localName', '设备本地名称', null,
        null, null, null, null,
        null, null, '2', 'ACCIGP003', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF081', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'ratedI', '额定电流', null, null, 'A',
        null, null,
        null, null, '3', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF082', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'ratedP', '额定功率', null, null, 'kW',
        null, null,
        null, null, '4', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF083', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'vFDMinFreq', '变频最低频率', null,
        null, 'Hz', null, null,
        null, null, '5', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF084', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'startDate', '投产日期', null, null,
        null, null, null,
        null, null, '6', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF085', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'isTerminalPump', '是否末级水泵', null,
        null, null, null, null,
        null, null, '7', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF086', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'onlineStatus', '在线状态', null, null,
        null, null, null,
        null, null, '1', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF087', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'runStatus', '运行状态', null, null,
        null, null, null,
        null, null, '2', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF088', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'faultStatus', '故障状态', null, null,
        null, null, null,
        null, null, '3', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "故障"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF089', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'localRemoteStatus', '本地远程状态',
        null, null, null, null, null,
        null, null, '4', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "本地"}, {"code": "1", "name": "远程"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF090', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'manualAutoStatus', '手自动状态', null,
        null, null, null, null,
        null, null, '5', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF091', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'aPhaseU', 'A相电压', null, null, 'V',
        null, null,
        null, null, '6', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF092', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'bPhaseU', 'B相电压', null, null, 'V',
        null, null,
        null, null, '7', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF093', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'cPhaseU', 'C相电压', null, null, 'V',
        null, null,
        null, null, '8', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF094', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'i', '运行电流', null, null, 'A', null,
        null,
        null, null, '9', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF095', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'workFreq', '运行频率', null, null,
        'Hz', null, null,
        null, null, '10', 'ACCIGP004', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF096', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'equipSwitchSet', '设备开关设定', null,
        null, null, null, null,
        null, null, '1', 'ACCIGP005', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF097', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'manualAutoSet', '手自动状态设定',
        null, null, null, null, null,
        null, null, '2', 'ACCIGP005', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF098', '0', '0', 'info', null, 'ACCI', 'ACCHCH', '冷热水循环水泵', 'equipFreqSet', '设备频率设定',
        '水泵频率设定', null, 'Hz', null, null,
        null, null, '3', 'ACCIGP005', '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF099', '0', '0', 'info', null, 'ACCI', 'ACPPC', '冷热共用水泵控制组', 'localName', '本地名称', null, null,
        null, null, null,
        null, null, '1', 'ACCIGP003', '基础参数', null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF100', '0', '0', 'info', null, 'ACCI', 'ACPPC', '冷热共用水泵控制组', 'branchDetaTempSet',
        '对应支路供回水温差设定', null, null, '℃', null, null,
        null, null, '1', 'ACCIGP005', '设定参数', null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF101', '0', '0', 'info', null, 'ACCI', 'ACPPC', '冷热共用水泵控制组', 'branchDetaPressSet',
        '对应支路供回水压差设定', null, null, 'kPa', null, null,
        null, null, '2', 'ACCIGP005', '设定参数', null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF102', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'localId', '设备本地编码', null, null,
        null, null, null,
        null, null, '1', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF103', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'ACCIGP003', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF104', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'runStatus', '运行状态', null, null, null,
        null, null,
        null, null, '1', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF105', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'manualAutoStatus', '手自动状态', null,
        null, null, null, null,
        null, null, '2', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF106', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'lowInTemp', '低温侧进水温度', null, null,
        '℃', null, null,
        null, null, '3', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF107', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'lowInPress', '低温侧进水压力', null, null,
        'kPa', null, null,
        null, null, '4', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF108', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'lowOutTemp', '低温侧出水温度', null, null,
        '℃', null, null,
        null, null, '5', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF109', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'lowOutPress', '低温侧出水压力', null,
        null, 'kPa', null, null,
        null, null, '6', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF110', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'lowFlow', '低温侧瞬时流量', null, null,
        'm³/h', null, null,
        null, null, '7', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF111', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'lowValveSwitch', '低温侧水阀开关', null,
        null, null, null, null,
        null, null, '8', 'ACCIGP004', '运行参数', '["details"]', null,
        '[{"code": "1", "name": "开启"}, {"code": "2", "name": "关闭"}, {"code": "3", "name": "进行中"}, {"code": "99", "name": "其他"}]',
        null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF112', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'highInTemp', '高温侧进水温度', null, null,
        '℃', null, null,
        null, null, '9', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF113', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'highInPress', '高温侧进水压力', null,
        null, 'kPa', null, null,
        null, null, '10', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF114', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'highOutTemp', '高温侧出水温度', null,
        null, '℃', null, null,
        null, null, '11', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF115', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'highOutPress', '高温侧出水压力', null,
        null, 'kPa', null, null,
        null, null, '12', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF116', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'highFlow', '高温侧瞬时流量', null, null,
        'm³/h', null, null,
        null, null, '13', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF117', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'highValveSwitch', '高温侧水阀开关', null,
        null, null, null, null,
        null, null, '14', 'ACCIGP004', '运行参数', '["details"]', null,
        '[{"code": "1", "name": "开启"}, {"code": "2", "name": "关闭"}, {"code": "3", "name": "进行中"}, {"code": "99", "name": "其他"}]',
        null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF118', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'manualAutoSet', '手自动状态设定', null,
        null, null, null, null,
        null, null, '1', 'ACCIGP005', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF119', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'equipSwitchSet', '设备开关设定', null,
        null, null, null, null,
        null, null, '2', 'ACCIGP005', '设定参数', '["details"]',
        '[{"infoCode": "lowValveSwitchSet", "classCode": "ACGEHE"}, {"infoCode": "highValveSwitchSet", "classCode": "ACGEHE"}]',
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF120', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'lowValveSwitchSet', '低温侧水阀开关设定',
        null, null, null, null, null,
        null, null, '3', 'ACCIGP005', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF121', '0', '0', 'info', null, 'ACCI', 'ACGEHE', '空调换热器', 'highValveSwitchSet', '高温侧水阀开关设定',
        null, null, null, null, null,
        null, null, '4', 'ACCIGP005', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF122', '0', '0', 'info', null, 'ACCI', 'ACGEFP', '补水泵', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF123', '0', '0', 'info', null, 'ACCI', 'ACGEFP', '补水泵', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'ACCIGP003', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF124', '0', '0', 'info', null, 'ACCI', 'ACGEFP', '补水泵', 'runStatus', '运行状态', null, null, null,
        null, null,
        null, null, '1', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF125', '0', '0', 'info', null, 'ACCI', 'ACGEFP', '补水泵', 'faultStatus', '故障状态', null, null, null,
        null, null,
        null, null, '2', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "故障"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF126', '0', '0', 'info', null, 'ACCI', 'ACGEFP', '补水泵', 'onlineStatus', '在线状态', null, null, null,
        null, null,
        null, null, '3', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF127', '0', '0', 'info', null, 'ACCI', 'ACGEFP', '补水泵', 'i', '运行电流', null, null, 'A', null, null,
        null, null, '4', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF128', '0', '0', 'info', null, 'ACCI', 'ACGEFP', '补水泵', 'workFreq', '运行频率', null, null, 'Hz', null,
        null,
        null, null, '5', 'ACCIGP004', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF129', '0', '0', 'info', null, 'ACCI', 'ACCCWT', '补水箱', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF130', '0', '0', 'info', null, 'ACCI', 'ACCCWT', '补水箱', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'ACCIGP003', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF131', '0', '0', 'info', null, 'ACCI', 'ACCCWT', '补水箱', 'onlineStatus', '在线状态', null, null, null,
        null, null,
        null, null, '1', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF132', '0', '0', 'info', null, 'ACCI', 'ACCCWT', '补水箱', 'tankWaterLev', '水箱水位', null, null, 'm',
        null, null,
        null, null, '2', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF133', '0', '0', 'info', null, 'ACCI', 'ACGEET', '膨胀水箱', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF134', '0', '0', 'info', null, 'ACCI', 'ACGEET', '膨胀水箱', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'ACCIGP003', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF135', '0', '0', 'info', null, 'ACCI', 'ACGEET', '膨胀水箱', 'onlineStatus', '在线状态', null, null, null,
        null, null,
        null, null, '1', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF136', '0', '0', 'info', null, 'ACCI', 'ACGEET', '膨胀水箱', 'tankWaterLev', '水箱水位', null, null, 'm',
        null, null,
        null, null, '2', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF137', '0', '0', 'info', null, 'ACCI', 'ACCCCD', '水加药装置', 'localId', '设备本地编码', null, null,
        null, null, null,
        null, null, '1', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF138', '0', '0', 'info', null, 'ACCI', 'ACCCCD', '水加药装置', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF139', '0', '0', 'info', null, 'ACCI', 'ACCCCD', '水加药装置', 'runStatus', '运行状态', null, null, null,
        null, null,
        null, null, '1', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF140', '0', '0', 'info', null, 'ACCI', 'ACCCCD', '水加药装置', 'faultStatus', '故障状态', null, null,
        null, null, null,
        null, null, '2', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "故障"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF141', '0', '0', 'info', null, 'ACCI', 'ACCCCD', '水加药装置', 'onlineStatus', '在线状态', null, null,
        null, null, null,
        null, null, '3', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF142', '0', '0', 'info', null, 'ACCI', 'ACCCCD', '水加药装置', 'chemicalRemain', '药剂余量', null, null,
        'g', null, null,
        null, null, '4', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF143', '0', '0', 'info', null, 'ACCI', 'WESSTP', '温度传感器', 'localId', '设备本地编码', null, null,
        null, null, null,
        null, null, '1', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF144', '0', '0', 'info', null, 'ACCI', 'WESSTP', '温度传感器', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF145', '0', '0', 'info', null, 'ACCI', 'WESSTP', '温度传感器', 'temp', '温度传感器温度测量值', '温度',
        null, '℃', null, null,
        null, null, '1', 'ACCIGP004', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF146', '0', '0', 'info', null, 'ACCI', 'WESSPM', '水压表', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF147', '0', '0', 'info', null, 'ACCI', 'WESSPM', '水压表', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF148', '0', '0', 'info', null, 'ACCI', 'WESSPM', '水压表', 'press', '压力传感器压力测量值', '压力', null,
        'kPa', null, null,
        null, null, '1', 'ACCIGP004', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF149', '0', '0', 'info', null, 'ACCI', 'WESSFL', '流量传感器', 'localId', '设备本地编码', null, null,
        null, null, null,
        null, null, '1', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF150', '0', '0', 'info', null, 'ACCI', 'WESSFL', '流量传感器', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF151', '0', '0', 'info', null, 'ACCI', 'WESSFL', '流量传感器', 'flow', '流量传感器流量测量值', '流量',
        null, 'm³/h', null, null,
        null, null, '1', 'ACCIGP004', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF152', '0', '0', 'info', null, 'ACCI', 'WESSHS', '热量表', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF153', '0', '0', 'info', null, 'ACCI', 'WESSHS', '热量表', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF154', '0', '0', 'info', null, 'ACCI', 'WESSHS', '热量表', 'heatAccCool', '累计冷量测量值', null, null,
        'kWh', null, null,
        null, null, '1', 'ACCIGP004', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF155', '0', '0', 'info', null, 'ACCI', 'WESSHS', '热量表', 'highSideTemp', '高温侧水温', null, null, '℃',
        null, null,
        null, null, '2', 'ACCIGP004', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF156', '0', '0', 'info', null, 'ACCI', 'WESSHS', '热量表', 'lowSideTemp', '低温侧水温', null, null, '℃',
        null, null,
        null, null, '3', 'ACCIGP004', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF157', '0', '0', 'info', null, 'ACCI', 'WESSHS', '热量表', 'heatTempDifference', '热量传感器温差测量值',
        '温差测量值', null, '℃', null, null,
        null, null, '4', 'ACCIGP004', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF158', '0', '0', 'info', null, 'ACCI', 'WESSHS', '热量表', 'heatFlow', '热量传感器流量测量值', '流量',
        null, 'm³/h', null, null,
        null, null, '5', 'ACCIGP004', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF159', '0', '0', 'info', null, 'ACCI', 'ACVVEO', '通断水阀', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF160', '0', '0', 'info', null, 'ACCI', 'ACVVEO', '通断水阀', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF161', '0', '0', 'info', null, 'ACCI', 'ACVVEO', '通断水阀', 'switchStatus', '开闭状态', null, null, null,
        null, null,
        null, null, '1', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "1", "name": "开启"}, {"code": "2", "name": "关闭"}, {"code": "3", "name": "进行中"}, {"code": "99", "name": "其他"}]',
        null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF162', '0', '0', 'info', null, 'ACCI', 'ACVVEO', '通断水阀', 'manualAutoStatus', '手自动状态', null, null,
        null, null, null,
        null, null, '2', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF163', '0', '0', 'info', null, 'ACCI', 'ACVVEO', '通断水阀', 'manualAutoSet', '手自动状态设定', null,
        null, null, null, null,
        null, null, '1', 'ACCIGP005', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF164', '0', '0', 'info', null, 'ACCI', 'ACVVEO', '通断水阀', 'switchStatusCtrl', '开闭状态控制', null,
        null, null, null, null,
        null, null, '2', 'ACCIGP005', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF165', '0', '0', 'info', null, 'ACCI', 'ACVVEJ', '调节水阀', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF166', '0', '0', 'info', null, 'ACCI', 'ACVVEJ', '调节水阀', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'ACCIGP003', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF167', '0', '0', 'info', null, 'ACCI', 'ACVVEJ', '调节水阀', 'opening', '开度', null, null, '%', null,
        null,
        null, null, '1', 'ACCIGP004', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF168', '0', '0', 'info', null, 'ACCI', 'ACVVEJ', '调节水阀', 'manualAutoStatus', '手自动状态', null, null,
        null, null, null,
        null, null, '2', 'ACCIGP004', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF169', '0', '0', 'info', null, 'ACCI', 'ACVVEJ', '调节水阀', 'manualAutoSet', '手自动状态设定', null,
        null, null, null, null,
        null, null, '1', 'ACCIGP005', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACCIIF170', '0', '0', 'info', null, 'ACCI', 'ACVVEJ', '调节水阀', 'openingSet', '开度设定', null, null, '%',
        null, null,
        null, null, '2', 'ACCIGP005', '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACATGP001', '0', '0', 'grouping', null, 'ACAT', null, null, null, '设备基本信息', null, null, null, null, null,
        null, null, '3', null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACATGP002', '0', '0', 'grouping', null, 'ACAT', null, null, null, '设备运行情况', null, null, null, null, null,
        null, null, '2', null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACATGP003', '0', '0', 'grouping', null, 'ACAT', null, null, null, '设备参数设定', null, null, null, null, null,
        null, null, '1', null, null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACATGP004', '0', '0', 'grouping', null, 'ACAT', null, null, null, '基础信息', null, null, null, null, null,
        null, null, '1', 'ACATGP001', null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACATGP005', '0', '0', 'grouping', null, 'ACAT', null, null, null, '技术参数', null, null, null, null, null,
        null, null, '2', 'ACATGP001', null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACATGP006', '0', '0', 'grouping', null, 'ACAT', null, null, null, '运行总览', null, null, null, null, null,
        null, null, '1', 'ACATGP002', null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACATGP007', '0', '0', 'grouping', null, 'ACAT', null, null, null, '冷/热水数据', null, null, null, null, null,
        null, null, '2', 'ACATGP002', null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACATGP008', '0', '0', 'grouping', null, 'ACAT', null, null, null, '新风数据', null, null, null, null, null,
        null, null, '3', 'ACATGP002', null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACATGP009', '0', '0', 'grouping', null, 'ACAT', null, null, null, '回风数据', null, null, null, null, null,
        null, null, '4', 'ACATGP002', null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACATGP010', '0', '0', 'grouping', null, 'ACAT', null, null, null, '送风数据', null, null, null, null, null,
        null, null, '5', 'ACATGP002', null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACATGP011', '0', '0', 'grouping', null, 'ACAT', null, null, null, '异常监测', null, null, null, null, null,
        null, null, '6', 'ACATGP002', null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACATGP012', '0', '0', 'grouping', null, 'ACAT', null, null, null, '过滤段', null, null, null, null, null,
        null, null, '7', 'ACATGP002', null, null, null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0001', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'localName', '设备本地名称', null,
        null, null, null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0002', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'localId', '设备本地编码', null, null,
        null, null, null,
        null, null, '2', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0003', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'brand', '品牌', null, null, null,
        null, null,
        null, null, '3', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0004', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'specification', '设备型号', null,
        null, null, null, null,
        null, null, '4', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0005', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'startDate', '投产日期', null, null,
        null, null, null,
        null, null, '5', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0006', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'installType', '安装类型', null, null,
        null, null, null,
        null, null, '1', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0007', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'isCoolCoilSection', '有无表冷段',
        null, null, null, null, null,
        null, null, '2', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0008', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'isHotWaterFunc', '有无热水加热功能',
        null, null, null, null, null,
        null, null, '3', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0009', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'isReturnAirValve', '有无回风阀', null,
        null, null, null, null,
        null, null, '4', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0010', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'isReturnFan', '有无回风机', null,
        null, null, null, null,
        null, null, '5', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0011', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'isDSection', '有无加湿段', null, null,
        null, null, null,
        null, null, '6', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0012', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'isFanVFD', '风机有无变频功能', null,
        null, null, null, null,
        null, null, '7', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0013', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'isMixSection', '有无混风段', null,
        null, null, null, null,
        null, null, '8', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0014', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'isReheatSection', '有无再热段', null,
        null, null, null, null,
        null, null, '9', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0015', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'isFreshAirPreheat',
        '是否有新风预热设备', null, null, null, null, null,
        null, null, '10', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0016', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'freshAirHeatRecoveryType',
        '新风热回收类型', null, null, null, null, null,
        null, null, '11', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0017', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'ratedFanFlow', '风机额定风量', null,
        null, null, null, null,
        null, null, '12', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0018', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'maxFreshAirFlow', '设计最大新风量',
        null, null, null, null, null,
        null, null, '13', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0019', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'designExcessPress', '设计机外余压',
        null, null, null, null, null,
        null, null, '14', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0020', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'localRemoteStatus', '本地远程状态',
        null, null, null, null, null,
        null, null, '1', 'ACATGP006', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "本地"}, {"code": "1", "name": "远程"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0021', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'manualAutoStatus', '手自动状态', null,
        null, null, null, null,
        null, null, '2', 'ACATGP006', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0022', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'onlineStatus', '在线状态', null, null,
        null, null, null,
        null, null, '3', 'ACATGP006', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0023', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'runStatus', '运行状态', null, null,
        null, null, null,
        null, null, '4', 'ACATGP006', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0024', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'frozenSwitchStatus', '防冻开关状态',
        null, null, null, null, null,
        null, null, '5', 'ACATGP006', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0025', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'chillWaterInTemp', '水阀进水温度',
        '水阀进水温度', null, '℃', null, null,
        null, null, '1', 'ACATGP007', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0026', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'chillWaterOutTemp', '水阀回水温度',
        '水阀回水温度', null, '℃', null, null,
        null, null, '2', 'ACATGP007', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0027', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'chillWaterValveOpening',
        '水阀水阀开度', '水阀水阀开度', null, '%', null, null,
        null, null, '3', 'ACATGP007', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0028', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'freshAirTemp', '新风温度', null, null,
        '℃', null, null,
        null, null, '1', 'ACATGP008', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0029', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'freshAirRH', '新风相对湿度', null,
        null, '%', null, null,
        null, null, '2', 'ACATGP008', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0030', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'freshAirValveOpening', '新风阀开度',
        null, null, '%', null, null,
        null, null, '3', 'ACATGP008', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0031', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'tTarget', '服务区域目标温度', null,
        null, '℃', null, null,
        null, null, '1', 'ACATGP009', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0032', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'returnAirTemp', '回风温度', null,
        null, '℃', null, null,
        null, null, '2', 'ACATGP009', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0033', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'returnAirRH', '回风相对湿度', null,
        null, '%RH', null, null,
        null, null, '3', 'ACATGP009', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0034', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'cO2Target', '服务区域目标CO2浓度',
        null, null, 'ppm', null, null,
        null, null, '4', 'ACATGP009', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0035', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'returnAirCO2', '回风CO₂浓度', null,
        null, 'ppm', null, null,
        null, null, '5', 'ACATGP009', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0036', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'returnAirValveOpening', '回风阀开度',
        null, null, '%', null, null,
        null, null, '6', 'ACATGP009', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0037', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'supplyAirTemp', '送风温度', null,
        null, '℃', null, null,
        null, null, '1', 'ACATGP010', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0038', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'supplyAirRH', '送风相对湿度', null,
        null, '%', null, null,
        null, null, '2', 'ACATGP010', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0039', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'supplyFanFreq', '送风机频率', null,
        null, null, null, null,
        null, null, '3', 'ACATGP010', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0040', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'manualAutoSet', '手自动状态设定',
        'AI控制模式', null, null, null, null,
        null, null, '1', 'ACATGP003', '设定参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动控制"}, {"code": "1", "name": "AI控制"}]', null, '{"force": -1}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0041', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'equipSwitchSet', '设备开关设定', null,
        null, null, null, null,
        null, null, '2', 'ACATGP003', '设定参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, '{"force": -1}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0042', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'returnAirTempSet', '回风温度设定',
        null, null, '℃', null, null,
        null, null, '3', 'ACATGP003', '设定参数', '["home_page", "details"]', null, null, null, '{"force": 1}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0043', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'supplyAirTempSet', '送风温度设定',
        null, null, '℃', null, null,
        null, null, '4', 'ACATGP003', '设定参数', '["home_page", "details"]', null, null, null, '{"force": 1}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0044', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'cO2TargetSet', '室内目标CO2浓度设定',
        '室内目标CO2浓度设定', null, 'ppm', null, null,
        null, null, '5', 'ACATGP003', '设定参数', '["home_page", "details"]', null, null, null, '{"force": 1}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0045', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'runModeSet', '运行模式设定', null,
        null, null, null, null,
        null, null, '6', 'ACATGP003', '设定参数', '["home_page", "details"]', null,
        '[{"code": "1", "name": "供冷"}, {"code": "2", "name": "供热"}]', null, '{"view": true, "force": 1}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0046', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'regulateMode', '控制调节模式设定',
        null, null, null, null, null,
        null, null, '7', 'ACATGP003', '设定参数', '["home_page", "details"]', null, null, null, '{"force": 1}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0047', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'supplyFanFreqSet', '送风机频率设定',
        null, null, 'Hz', null, null,
        null, null, '8', 'ACATGP003', '设定参数', '["home_page", "details"]', null, null, null, '{"force": 0}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0048', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'freshAirValveOpeningSet',
        '新风阀开度设定', null, null, '%', null, null,
        null, null, '9', 'ACATGP003', '设定参数', '["home_page", "details"]', null, null, null, '{"force": 0}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0049', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'returnAirValveOpeningSet',
        '回风阀开度设定', null, null, '%', null, null,
        null, null, '10', 'ACATGP003', '设定参数', '["home_page", "details"]', null, null, null, '{"force": 0}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0050', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'chillWaterValveOpeningSet',
        '水阀开度设定', '水阀开度设定', null, '%', null, null,
        null, null, '11', 'ACATGP003', '设定参数', '["home_page", "details"]', null, null, null, '{"force": 0}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0051', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'coolCoilAirTemp', '表冷段后温度',
        null, null, '℃', null, null,
        null, null, '1', 'ACATGP011', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0052', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'mixAirPress', '混风段后压力', null,
        null, 'Pa', null, null,
        null, null, '2', 'ACATGP011', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0053', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'primFilter', '初效过滤器后压力', null,
        null, 'Pa', null, null,
        null, null, '3', 'ACATGP011', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0054', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'medFilter', '中效过滤器后压力', null,
        null, 'Pa', null, null,
        null, null, '4', 'ACATGP011', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0055', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'supplyAirPress', '送风压力', null,
        null, null, null, null,
        null, null, '5', 'ACATGP011', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0056', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'frozenAlarm', '防冻报警', null, null,
        null, null, null,
        null, null, '6', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0057', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'supplyFanErrorAlarm',
        '送风机故障报警', null, null, null, null, null,
        null, null, '7', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0058', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'fanPressAlarm', '风机送风欠压报警',
        null, null, null, null, null,
        null, null, '8', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0059', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'primFilterAlarm', '初效过滤器报警',
        null, null, null, null, null,
        null, null, '9', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0060', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'medFilterAlarm', '中效过滤器报警',
        null, null, null, null, null,
        null, null, '10', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0061', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'freshAirValveOpeningSet',
        '新风阀状态反馈与指令不符报警', null, null, null, null, null,
        null, null, '11', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0062', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'returnAirValveOpeningSet',
        '回风阀状态反馈与指令不符报警', null, null, null, null, null,
        null, null, '12', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0063', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'chillWaterValorderFailAlarm',
        '冷水阀状态反馈与指令不符报警', null, null, null, null, null,
        null, null, '13', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0064', '0', '0', 'info', null, 'ACAT', 'ACATAHG', '组合式空调机组', 'supplyFanorderFailAlarm',
        '送风机状态反馈与指令不符报警', null, null, null, null, null,
        null, null, '14', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0066', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0067', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '2', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0068', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'brand', '品牌', null, null, null, null,
        null,
        null, null, '3', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0069', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'specification', '设备型号', null, null,
        null, null, null,
        null, null, '4', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0070', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'startDate', '投产日期', null, null, null,
        null, null,
        null, null, '5', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0071', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'installType', '安装类型', null, null, null,
        null, null,
        null, null, '1', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0072', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'isCoolCoilSection', '有无表冷段', null,
        null, null, null, null,
        null, null, '2', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0073', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'isHotWaterFunc', '有无热水加热功能', null,
        null, null, null, null,
        null, null, '3', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0074', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'isReturnAirValve', '有无回风阀', null, null,
        null, null, null,
        null, null, '4', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0075', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'isReturnFan', '有无回风机', null, null,
        null, null, null,
        null, null, '5', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0076', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'isDSection', '有无加湿段', null, null, null,
        null, null,
        null, null, '6', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0077', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'isFanVFD', '风机有无变频功能', null, null,
        null, null, null,
        null, null, '7', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0078', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'isMixSection', '有无混风段', null, null,
        null, null, null,
        null, null, '8', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0079', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'isReheatSection', '有无再热段', null, null,
        null, null, null,
        null, null, '9', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0080', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'isFreshAirPreheat', '是否有新风预热设备',
        null, null, null, null, null,
        null, null, '10', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0081', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'freshAirHeatRecoveryType', '新风热回收类型',
        null, null, null, null, null,
        null, null, '11', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0082', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'designExcessPress', '设计机外余压', null,
        null, null, null, null,
        null, null, '12', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0083', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'localRemoteStatus', '本地远程状态', null,
        null, null, null, null,
        null, null, '1', 'ACATGP006', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "本地"}, {"code": "1", "name": "远程"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0084', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'manualAutoStatus', '手自动状态', null, null,
        null, null, null,
        null, null, '2', 'ACATGP006', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0085', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'onlineStatus', '在线状态', null, null, null,
        null, null,
        null, null, '3', 'ACATGP006', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0086', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'runStatus', '运行状态', null, null, null,
        null, null,
        null, null, '4', 'ACATGP006', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0087', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'chillWaterInTemp', '水阀进水温度',
        '水阀进水温度', null, '℃', null, null,
        null, null, '1', 'ACATGP007', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0088', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'chillWaterOutTemp', '水阀回水温度',
        '水阀回水温度', null, '℃', null, null,
        null, null, '2', 'ACATGP007', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0089', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'chillWaterValveOpening', '水阀水阀开度',
        '水阀水阀开度', null, '%', null, null,
        null, null, '3', 'ACATGP007', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0090', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'tTarget', '服务区域目标温度', null, null,
        '℃', null, null,
        null, null, '1', 'ACATGP009', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0091', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'returnAirTemp', '回风温度', null, null, '℃',
        null, null,
        null, null, '2', 'ACATGP009', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0092', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'supplyAirTemp', '送风温度', null, null, '℃',
        null, null,
        null, null, '1', 'ACATGP010', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0093', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'manualAutoSet', '手自动状态设定',
        'AI控制模式', null, null, null, null,
        null, null, '1', 'ACATGP003', '设定参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动控制"}, {"code": "1", "name": "AI控制"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0094', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'equipSwitchSet', '设备开关设定', null, null,
        null, null, null,
        null, null, '2', 'ACATGP003', '设定参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, '{"force": -1}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0095', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'returnAirTempSet', '回风温度设定', null,
        null, '℃', null, null,
        null, null, '3', 'ACATGP003', '设定参数', '["home_page", "details"]', null, null, null, '{"force": 1}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0096', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'runModeSet', '运行模式设定', null, null,
        null, null, null,
        null, null, '4', 'ACATGP003', '设定参数', '["home_page", "details"]', null,
        '[{"code": "1", "name": "供冷"}, {"code": "2", "name": "供热"}]', null, '{"view": true, "force": 1}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0097', '0', '0', 'info', null, 'ACAT', 'ACATAHZ', '吊装空调', 'chillWaterValveOpeningSet', '水阀开度设定',
        '水阀开度设定', null, '%', null, null,
        null, null, '5', 'ACATGP003', '设定参数', '["home_page", "details"]', null, null, null, '{"force": 0}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0098', '0', '0', 'info', null, 'ACAT', 'ACATAH', '吊装空调', 'primFilterAirPress', '初效过滤器后压力',
        null, null, 'Pa', null, null,
        null, null, '1', 'ACATGP011', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0099', '0', '0', 'info', null, 'ACAT', 'ACATAH', '吊装空调', 'supplyAirPress', '送风压力', null, null,
        'Pa', null, null,
        null, null, '2', 'ACATGP011', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0100', '0', '0', 'info', null, 'ACAT', 'ACATAH', '吊装空调', 'returnAirPress', '回风压力', null, null,
        'Pa', null, null,
        null, null, '3', 'ACATGP011', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0101', '0', '0', 'info', null, 'ACAT', 'ACATAH', '吊装空调', 'supplyFanErrorAlarm', '送风机故障报警', null,
        null, null, null, null,
        null, null, '4', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0102', '0', '0', 'info', null, 'ACAT', 'ACATAH', '吊装空调', 'fanPressAlarm', '风机送风欠压报警', null,
        null, null, null, null,
        null, null, '5', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0103', '0', '0', 'info', null, 'ACAT', 'ACATAH', '吊装空调', 'primFilterAlarm', '初效过滤器报警', null,
        null, null, null, null,
        null, null, '6', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0104', '0', '0', 'info', null, 'ACAT', 'ACATAH', '吊装空调', 'chillWaterValorderFailAlarm',
        '冷水阀状态反馈与指令不符报警', null, null, null, null, null,
        null, null, '7', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0105', '0', '0', 'info', null, 'ACAT', 'ACATAH', '吊装空调', 'supplyFanorderFailAlarm',
        '送风机状态反馈与指令不符报警', null, null, null, null, null,
        null, null, '8', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0107', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0108', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '2', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0109', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'brand', '品牌', null, null, null, null, null,
        null, null, '3', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0110', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'specification', '设备型号', null, null, null,
        null, null,
        null, null, '4', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0111', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'startDate', '投产日期', null, null, null,
        null, null,
        null, null, '5', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0112', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'isCoolCoilSection', '有无表冷段', null, null,
        null, null, null,
        null, null, '1', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0113', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'isHotWaterFunc', '有无热水加热功能', null,
        null, null, null, null,
        null, null, '2', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0114', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'isExhaustFan', '有无排风机', null, null,
        null, null, null,
        null, null, '3', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0115', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'isDSection', '有无加湿段', null, null, null,
        null, null,
        null, null, '4', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0116', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'isFanVFD', '风机有无变频功能', null, null,
        null, null, null,
        null, null, '5', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0117', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'isReheatSection', '有无再热段', null, null,
        null, null, null,
        null, null, '6', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0118', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'isFreshAirPreheat', '是否有新风预热设备',
        null, null, null, null, null,
        null, null, '7', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0119', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'freshAirHeatRecoveryType', '新风热回收类型',
        null, null, null, null, null,
        null, null, '8', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0120', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'designExcessPress', '设计机外余压', null,
        null, null, null, null,
        null, null, '9', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0121', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'localRemoteStatus', '本地远程状态', null,
        null, null, null, null,
        null, null, '1', 'ACATGP006', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "本地"}, {"code": "1", "name": "远程"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0122', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'manualAutoStatus', '手自动状态', null, null,
        null, null, null,
        null, null, '2', 'ACATGP006', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0123', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'onlineStatus', '在线状态', null, null, null,
        null, null,
        null, null, '3', 'ACATGP006', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0124', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'runStatus', '运行状态', null, null, null,
        null, null,
        null, null, '4', 'ACATGP006', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0125', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'frozenSwitchStatus', '防冻开关状态', null,
        null, null, null, null,
        null, null, '5', 'ACATGP006', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0126', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'filtSecDetaPress', '过滤段压差', null, null,
        'Pa', null, null,
        null, null, '1', 'ACATGP012', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0127', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'chillWaterInTemp', '水阀进水温度',
        '水阀进水温度', null, '℃', null, null,
        null, null, '1', 'ACATGP007', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0128', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'chillWaterOutTemp', '水阀回水温度',
        '水阀回水温度', null, '℃', null, null,
        null, null, '2', 'ACATGP007', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0129', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'chillWaterValveOpening', '水阀水阀开度',
        '水阀水阀开度', null, '%', null, null,
        null, null, '3', 'ACATGP007', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0130', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'freshAirTemp', '新风温度', null, null, '℃',
        null, null,
        null, null, '1', 'ACATGP008', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0131', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'freshAirRH', '新风相对湿度', null, null, '%',
        null, null,
        null, null, '2', 'ACATGP008', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0132', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'freshAirValveStatus', '新风阀开闭状态', null,
        null, null, null, null,
        null, null, '3', 'ACATGP008', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0133', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'supplyAirTemp', '送风温度', null, null, '℃',
        null, null,
        null, null, '1', 'ACATGP010', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0134', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'supplyFanFreq', '送风机频率', null, null,
        'Hz', null, null,
        null, null, '2', 'ACATGP010', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0135', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'supplyAirRH', '送风相对湿度', null, null,
        '%', null, null,
        null, null, '3', 'ACATGP010', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0136', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'fanSecDetaPress', '风机段压差', null, null,
        'Pa', null, null,
        null, null, '4', 'ACATGP010', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0137', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'cO2TargetOverRate',
        '服务区域目标CO2浓度超限率', null, null, '%', null, null,
        null, null, '5', 'ACATGP010', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0138', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'manualAutoSet', '手自动状态设定',
        'AI控制模式', null, null, null, null,
        null, null, '1', 'ACATGP003', '设定参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动控制"}, {"code": "1", "name": "AI控制"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0139', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'equipSwitchSet', '设备开关设定', null, null,
        null, null, null,
        null, null, '2', 'ACATGP003', '设定参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, '{"force": -1}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0140', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'tTargetSet', '室内目标温度设定',
        '室内目标温度设定', null, '℃', null, null,
        null, null, '3', 'ACATGP003', '设定参数', '["home_page", "details"]', null, null, null, '{"force": 1}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0141', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'runModeSet', '运行模式设定', null, null,
        null, null, null,
        null, null, '4', 'ACATGP003', '设定参数', '["home_page", "details"]', null,
        '[{"code": "1", "name": "供冷"}, {"code": "2", "name": "供热"}]', null, '{"view": true, "force": 1}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0142', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'supplyFanFreqSet', '送风机频率设定', null,
        null, 'Hz', null, null,
        null, null, '5', 'ACATGP003', '设定参数', '["home_page", "details"]', null, null, null, '{"force": 0}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0143', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'freshAirValveSwitchSet', '新风阀开关设定',
        null, null, null, null, null,
        null, null, '6', 'ACATGP003', '设定参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, '{"force": 0}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0144', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'chillWaterValveOpeningSet', '水阀开度设定',
        '水阀开度设定', null, '%', null, null,
        null, null, '7', 'ACATGP003', '设定参数', '["home_page", "details"]', null, null, null, '{"force": 0}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0145', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'coolCoilAirTemp', '表冷段后温度', null, null,
        '℃', null, null,
        null, null, '1', 'ACATGP011', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0146', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'frozenAlarm', '防冻报警', null, null, null,
        null, null,
        null, null, '2', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0147', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'supplyFanErrorAlarm', '送风机故障报警', null,
        null, null, null, null,
        null, null, '3', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0148', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'fanPressAlarm', '风机送风欠压报警', null,
        null, null, null, null,
        null, null, '4', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0149', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'converterErrorAlarm', '变频器故障报警', null,
        null, null, null, null,
        null, null, '5', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0150', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'primFilterAlarm', '初效过滤器报警', null,
        null, null, null, null,
        null, null, '6', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0151', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'medFilterAlarm', '中效过滤器报警', null,
        null, null, null, null,
        null, null, '7', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0152', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'elecDustErrorAlarm', '静电除尘故障报警',
        null, null, null, null, null,
        null, null, '8', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0153', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'freshAirValveOpeningSet',
        '新风阀状态反馈与指令不符报警', null, null, null, null, null,
        null, null, '9', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0154', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'chillWaterValorderFailAlarm',
        '冷水阀状态反馈与指令不符报警', null, null, null, null, null,
        null, null, '10', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0155', '0', '0', 'info', null, 'ACAT', 'ACATFU', '新风机组', 'supplyFanorderFailAlarm',
        '送风机状态反馈与指令不符报警', null, null, null, null, null,
        null, null, '11', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0157', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0158', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '2', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0159', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'brand', '品牌', null, null, null, null, null,
        null, null, '3', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0160', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'specification', '设备型号', null, null, null,
        null, null,
        null, null, '4', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0161', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'startDate', '投产日期', null, null, null,
        null, null,
        null, null, '5', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0162', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'isFanGear', '风机有无档位选项', null, null,
        null, null, null,
        null, null, '1', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0163', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'isFanVFD', '风机有无变频功能', null, null,
        null, null, null,
        null, null, '2', 'ACATGP005', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0164', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'localRemoteStatus', '本地远程状态', null,
        null, null, null, null,
        null, null, '1', 'ACATGP006', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "本地"}, {"code": "1", "name": "远程"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0165', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'manualAutoStatus', '手自动状态', null, null,
        null, null, null,
        null, null, '2', 'ACATGP006', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0166', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'onlineStatus', '在线状态', null, null, null,
        null, null,
        null, null, '3', 'ACATGP006', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0167', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'runStatus', '运行状态', null, null, null,
        null, null,
        null, null, '4', 'ACATGP006', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0168', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'chillWaterValveSwitchStatus',
        '盘管冷水阀开关状态', null, null, null, null, null,
        null, null, '1', 'ACATGP007', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0169', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'tTargetSet', '服务区域目标温度', null, null,
        '℃', null, null,
        null, null, '1', 'ACATGP009', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0170', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'returnAirTemp', '回风温度', null, null, '℃',
        null, null,
        null, null, '2', 'ACATGP009', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0171', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'fanGear', '风机档位', null, null, null, null,
        null,
        null, null, '1', 'ACATGP010', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "关"}, {"code": "1", "name": "低"}, {"code": "2", "name": "中"}, {"code": "3", "name": "高"}, {"code": "99", "name": "其他"}]',
        null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0172', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'manualAutoSet', '手自动状态设定',
        'AI控制模式', null, null, null, null,
        null, null, '1', 'ACATGP003', '设定参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动控制"}, {"code": "1", "name": "AI控制"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0173', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'equipSwitchSet', '设备开关设定', null, null,
        null, null, null,
        null, null, '2', 'ACATGP003', '设定参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, '{"force": -1}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0174', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'indoorAirTempSet', '室内温度设定', null,
        null, '℃', null, null,
        null, null, '3', 'ACATGP003', '设定参数', '["home_page", "details"]', null, null, null, '{"force": 1}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0175', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'runModeSet', '运行模式设定', null, null,
        null, null, null,
        null, null, '4', 'ACATGP003', '设定参数', '["home_page", "details"]', null,
        '[{"code": "1", "name": "供冷"}, {"code": "2", "name": "供热"}]', null, '{"view": true, "force": 1}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0176', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'chillWaterValveSwitchSet', '水阀开关设定',
        '水阀开关设定', null, null, null, null,
        null, null, '5', 'ACATGP003', '设定参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, '{"force": 0}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0177', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'fanGearSet', '风机档位设定', null, null,
        null, null, null,
        null, null, '6', 'ACATGP003', '设定参数', '["home_page", "details"]', null,
        '[{"code": "1", "name": "低档"}, {"code": "2", "name": "中档"}, {"code": "3", "name": "高档"}]', null,
        '{"force": 0}');
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0178', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'fanErrorAlarm', '风机故障报警', null, null,
        null, null, null,
        null, null, '1', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0179', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'orderFailAlarm', '状态反馈与指令不符报警',
        null, null, null, null, null,
        null, null, '2', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0180', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'chillWaterValorderFailAlarm',
        '冷水阀状态反馈与指令不符报警', null, null, null, null, null,
        null, null, '3', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0181', '0', '0', 'info', null, 'ACAT', 'ACATFC', '风机盘管', 'fanGearorderFailAlarm',
        '风机档位状态反馈与指令不符报警', null, null, null, null, null,
        null, null, '4', 'ACATGP011', '运行参数', '["details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "报警"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0182', '0', '0', 'info', null, 'ACAT', 'ACGEDB', '分水器', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0183', '0', '0', 'info', null, 'ACAT', 'ACGEDB', '分水器', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '2', 'ACATGP004', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0184', '0', '0', 'info', null, 'ACAT', 'ACGEDB', '分水器', 'branchPipeNum', '分管数量', null, null, null,
        null, null,
        null, null, '3', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0185', '0', '0', 'info', null, 'ACAT', 'ACGEDB', '分水器', 'tankPress', '罐体压力', null, null, 'kPa',
        1000, null,
        null, null, '1', 'ACATGP002', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0186', '0', '0', 'info', null, 'ACAT', 'ACGECL', '集水器', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0187', '0', '0', 'info', null, 'ACAT', 'ACGECL', '集水器', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '2', 'ACATGP004', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0188', '0', '0', 'info', null, 'ACAT', 'ACGECL', '集水器', 'branchPipeNum', '分管数量', null, null, null,
        null, null,
        null, null, '3', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0189', '0', '0', 'info', null, 'ACAT', 'ACGECL', '集水器', 'tankPress', '罐体压力', null, null, 'kPa',
        1000, null,
        null, null, '1', 'ACATGP002', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0190', '0', '0', 'info', null, 'ACAT', 'ACGEFP', '补水泵', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0191', '0', '0', 'info', null, 'ACAT', 'ACGEFP', '补水泵', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'ACATGP004', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0192', '0', '0', 'info', null, 'ACAT', 'ACGEFP', '补水泵', 'runStatus', '运行状态', null, null, null, null,
        null,
        null, null, '1', 'ACATGP002', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0193', '0', '0', 'info', null, 'ACAT', 'ACGEFP', '补水泵', 'faultStatus', '故障状态', null, null, null,
        null, null,
        null, null, '2', 'ACATGP002', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "故障"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0194', '0', '0', 'info', null, 'ACAT', 'ACGEFP', '补水泵', 'onlineStatus', '在线状态', null, null, null,
        null, null,
        null, null, '3', 'ACATGP002', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0195', '0', '0', 'info', null, 'ACAT', 'ACGEFP', '补水泵', 'i', '运行电流', null, null, 'A', null, 1,
        null, null, '4', 'ACATGP002', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0196', '0', '0', 'info', null, 'ACAT', 'ACGEFP', '补水泵', 'workFreq', '运行频率', null, null, 'Hz', null,
        1,
        null, null, '5', 'ACATGP002', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0197', '0', '0', 'info', null, 'ACAT', 'ACCCWT', '补水箱', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0198', '0', '0', 'info', null, 'ACAT', 'ACCCWT', '补水箱', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'ACATGP004', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0199', '0', '0', 'info', null, 'ACAT', 'ACCCWT', '补水箱', 'onlineStatus', '在线状态', null, null, null,
        null, null,
        null, null, '1', 'ACATGP002', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0200', '0', '0', 'info', null, 'ACAT', 'ACCCWT', '补水箱', 'tankWaterLev', '水箱水位', null, null, 'm',
        null, 1,
        null, null, '2', 'ACATGP002', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0201', '0', '0', 'info', null, 'ACAT', 'ACGEET', '膨胀水箱', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0202', '0', '0', 'info', null, 'ACAT', 'ACGEET', '膨胀水箱', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'ACATGP004', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0203', '0', '0', 'info', null, 'ACAT', 'ACGEET', '膨胀水箱', 'onlineStatus', '在线状态', null, null, null,
        null, null,
        null, null, '1', 'ACATGP002', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0204', '0', '0', 'info', null, 'ACAT', 'ACGEET', '膨胀水箱', 'tankWaterLev', '水箱水位', null, null, 'm',
        null, 1,
        null, null, '2', 'ACATGP002', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0205', '0', '0', 'info', null, 'ACAT', 'ACCCCD', '水加药装置', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0206', '0', '0', 'info', null, 'ACAT', 'ACCCCD', '水加药装置', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'ACATGP004', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0207', '0', '0', 'info', null, 'ACAT', 'ACCCCD', '水加药装置', 'runStatus', '运行状态', null, null, null,
        null, null,
        null, null, '1', 'ACATGP002', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "停止"}, {"code": "1", "name": "运行"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0208', '0', '0', 'info', null, 'ACAT', 'ACCCCD', '水加药装置', 'faultStatus', '故障状态', null, null, null,
        null, null,
        null, null, '2', 'ACATGP002', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "正常"}, {"code": "1", "name": "故障"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0209', '0', '0', 'info', null, 'ACAT', 'ACCCCD', '水加药装置', 'onlineStatus', '在线状态', null, null,
        null, null, null,
        null, null, '3', 'ACATGP002', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "离线"}, {"code": "1", "name": "在线"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0210', '0', '0', 'info', null, 'ACAT', 'ACCCCD', '水加药装置', 'chemicalRemain', '药剂余量', null, null,
        'g', null, 1,
        null, null, '4', 'ACATGP002', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0211', '0', '0', 'info', null, 'ACAT', 'WESSTP', '温度传感器', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0212', '0', '0', 'info', null, 'ACAT', 'WESSTP', '温度传感器', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'ACATGP004', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0213', '0', '0', 'info', null, 'ACAT', 'WESSTP', '温度传感器', 'temp', '温度', '温度', null, '℃', null, 1,
        null, null, '1', 'ACATGP002', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0214', '0', '0', 'info', null, 'ACAT', 'WESSPM', '水压表', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0215', '0', '0', 'info', null, 'ACAT', 'WESSPM', '水压表', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'ACATGP004', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0216', '0', '0', 'info', null, 'ACAT', 'WESSPM', '水压表', 'press', '压力', '压力', null, 'kPa', null,
        null,
        null, null, '1', 'ACATGP002', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0217', '0', '0', 'info', null, 'ACAT', 'WESSFL', '流量传感器', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0218', '0', '0', 'info', null, 'ACAT', 'WESSFL', '流量传感器', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '2', 'ACATGP004', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0219', '0', '0', 'info', null, 'ACAT', 'WESSFL', '流量传感器', 'flow', '流量', '流量', null, 'm³/h', null,
        null,
        null, null, '1', 'ACATGP002', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0220', '0', '0', 'info', null, 'ACAT', 'WESSHS', '热量表', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0221', '0', '0', 'info', null, 'ACAT', 'WESSHS', '热量表', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'ACATGP004', '基础参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0222', '0', '0', 'info', null, 'ACAT', 'WESSHS', '热量表', 'heatAccCool', '累计冷量测量值', null, null,
        'kWh', null, null,
        null, null, '1', 'ACATGP002', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0223', '0', '0', 'info', null, 'ACAT', 'WESSHS', '热量表', 'highSideTemp', '高温侧水温', null, null, '℃',
        null, null,
        null, null, '2', 'ACATGP002', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0224', '0', '0', 'info', null, 'ACAT', 'WESSHS', '热量表', 'lowSideTemp', '低温侧水温', null, null, '℃',
        null, null,
        null, null, '3', 'ACATGP002', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0225', '0', '0', 'info', null, 'ACAT', 'WESSHS', '热量表', 'heatTempDifference', '温差测量值',
        '温差测量值', null, '℃', null, null,
        null, null, '4', 'ACATGP002', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0226', '0', '0', 'info', null, 'ACAT', 'WESSHS', '热量表', 'heatFlow', '流量', '流量', null, 'm³/h', null,
        null,
        null, null, '5', 'ACATGP002', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0227', '0', '0', 'info', null, 'ACAT', 'ACVVEO', '通断水阀', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0228', '0', '0', 'info', null, 'ACAT', 'ACVVEO', '通断水阀', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0229', '0', '0', 'info', null, 'ACAT', 'ACVVEO', '通断水阀', 'switchStatus', '开闭状态', null, null, null,
        null, null,
        null, null, '1', 'ACATGP002', '运行参数', '["home_page", "details"]', null,
        '[{"code": "1", "name": "开启"}, {"code": "2", "name": "关闭"}, {"code": "3", "name": "进行中"}, {"code": "99", "name": "其他"}]',
        null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0230', '0', '0', 'info', null, 'ACAT', 'ACVVEO', '通断水阀', 'manualAutoStatus', '手自动状态', null, null,
        null, null, null,
        null, null, '2', 'ACATGP002', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0231', '0', '0', 'info', null, 'ACAT', 'ACVVEO', '通断水阀', 'manualAutoSet', '手自动状态设定',
        'AI控制模式', null, null, null, null,
        null, null, '1', 'ACATGP003', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0232', '0', '0', 'info', null, 'ACAT', 'ACVVEO', '通断水阀', 'switchStatusCtrl', '开闭状态控制', null,
        null, null, null, null,
        null, null, '2', 'ACATGP003', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "关闭"}, {"code": "1", "name": "开启"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0233', '0', '0', 'info', null, 'ACAT', 'ACVVEJ', '调节水阀', 'localId', '设备本地编码', null, null, null,
        null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0234', '0', '0', 'info', null, 'ACAT', 'ACVVEJ', '调节水阀', 'localName', '设备本地名称', null, null, null,
        null, null,
        null, null, '2', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0235', '0', '0', 'info', null, 'ACAT', 'ACVVEJ', '调节水阀', 'opening', '开度', null, null, '%', null,
        null,
        null, null, '1', 'ACATGP002', '运行参数', '["home_page", "details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0236', '0', '0', 'info', null, 'ACAT', 'ACVVEJ', '调节水阀', 'manualAutoStatus', '手自动状态', null, null,
        null, null, null,
        null, null, '2', 'ACATGP002', '运行参数', '["home_page", "details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0237', '0', '0', 'info', null, 'ACAT', 'ACVVEJ', '调节水阀', 'manualAutoSet', '手自动状态设定',
        'AI控制模式', null, null, null, null,
        null, null, '1', 'ACATGP003', '设定参数', '["details"]', null,
        '[{"code": "0", "name": "手动"}, {"code": "1", "name": "自动"}]', null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0238', '0', '0', 'info', null, 'ACAT', 'ACVVEJ', '调节水阀', 'openingSet', '开度设定', null, null, '%',
        null, null,
        null, null, '2', 'ACATGP003', '设定参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0239', '0', '0', 'info', null, 'ACAT', 'WESSTP', '温度传感器', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0240', '0', '0', 'info', null, 'ACAT', 'WESSTP', '温度传感器', 'temp', '实时温度', '实时温度', null, '℃',
        null, null,
        null, null, '1', 'ACATGP002', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0241', '0', '0', 'info', null, 'ACAT', 'WESSRH', '湿度传感器', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0242', '0', '0', 'info', null, 'ACAT', 'WESSRH', '湿度传感器', 'rH', '实时湿度', '实时湿度', null, '%RH',
        null, null,
        null, null, '1', 'ACATGP002', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0243', '0', '0', 'info', null, 'ACAT', 'WESSTH', '温湿度传感器', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0244', '0', '0', 'info', null, 'ACAT', 'WESSTH', '温湿度传感器', 'temp', '实时温度', '实时温度', null, '℃',
        null, null,
        null, null, '1', 'ACATGP002', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0245', '0', '0', 'info', null, 'ACAT', 'WESSTH', '温湿度传感器', 'rH', '实时湿度', '实时湿度', null, '%RH',
        null, null,
        null, null, '2', 'ACATGP002', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0246', '0', '0', 'info', null, 'ACAT', 'WESSCT', '浓度传感器', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0247', '0', '0', 'info', null, 'ACAT', 'WESSCT', '浓度传感器', 'cO2Concentrate', '实时CO2浓度',
        '实时CO2浓度', null, 'ppm', null, null,
        null, null, '1', 'ACATGP002', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0248', '0', '0', 'info', null, 'ACAT', 'WESSCB', '组合式传感器', 'localName', '设备本地名称', null, null,
        null, null, null,
        null, null, '1', 'ACATGP004', '基础参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0249', '0', '0', 'info', null, 'ACAT', 'WESSCB', '组合式传感器', 'temp', '实时温度', '实时温度', null, '℃',
        null, null,
        null, null, '1', 'ACATGP002', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0250', '0', '0', 'info', null, 'ACAT', 'WESSCB', '组合式传感器', 'rH', '实时湿度', '实时湿度', null, '%RH',
        null, null,
        null, null, '2', 'ACATGP002', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('ACAT0251', '0', '0', 'info', null, 'ACAT', 'WESSCB', '组合式传感器', 'cO2Concentrate', '实时CO2浓度',
        '实时CO2浓度', null, 'ppm', null, null,
        null, null, '3', 'ACATGP002', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000245', '0', '0', 'info', null, 'ACAT', 'GeneralZone', '物业分区', 'tdb', '室内温度', null, null, '℃', null,
        1,
        null, null, '1', 'GPYX001', '运行参数', '["details"]', null, null, null, null);
insert ignore into `rc_info_code_cfg` (`id`, `group_code`, `project_id`, `data_type`, `system_id`, `system_type`,
                                       `class_code`, `class_name`,
                                       `info_code`, `name`, `alias`, `feedback_code`, `unit`, `scale`, `iot_decimal`,
                                       `max`, `min`, `ordered`, `group_info`, `parameter_type`, `display_position`,
                                       `force_info`, `data_source`, `extend_info`, `remark_config`)
values ('IF000246', '0', '0', 'info', null, 'ACAT', 'GeneralZone', '物业分区', 'cO2', 'CO2浓度', null, null, 'ppm',
        null, 1,
        null, null, '1', 'GPYX001', '运行参数', '["details"]', null, null, null, null);

-- 基础配置（rc_basics_config）初始化数据
insert IGNORE into rc_basics_config (id, type, st, result)
values ('01', 'auto_set_enum_value', 'valid', replace('##{dateTime} 系统自动##{dataValue}##{localName}', '##', '$'));
insert IGNORE into rc_basics_config (id, type, st, result)
values ('02', 'auto_set_no_enum_value', 'valid',
        replace('##{dateTime} ##{localName}的##{infoCodeCfg.name}设定为##{dataValue}##{infoCodeCfg.unit}}', '##', '$'));
insert IGNORE into rc_basics_config (id, type, st, result)
values ('03', 'manual_set_enum_value', 'valid',
        replace('##{dateTime} ##{userName}手动##{dataValue}##{localName}', '##', '$'));
insert IGNORE into rc_basics_config (id, type, st, result)
values ('04', 'manual_set_no_enum_value', 'valid', replace(
        '##{dateTime} ##{userName}手动将##{localName}的##{infoCodeCfg.name}设定为##{dataValue}##{infoCodeCfg.unit}',
        '##', '$'));
insert IGNORE into rc_basics_config (id, type, st, result)
values ('05', 'manual_chiller_set_enum_value', 'valid', replace(
        '##{dateTime} ##{userName}手动##{dataValue}冷站，#if(##{detail.runStatus} == ''OPEN'')冷机开启台数设定为##{detail.chillerLNum}大##{detail.chillerSNum}小，冷机出水温度设定设定为##{detail.chillWaterOutTempSet}℃，#end将于##{endTime}恢复为自动模式，原因为##{adjustReason}',
        '##', '$'));
insert IGNORE into rc_basics_config (id, type, st, result)
values ('06', 'manual_chiller_set_no_enum_value', 'valid', replace(
        '##{dateTime} ##{userName}手动将##{infoCodeCfg.name}设定为##{dataValue}##{infoCodeCfg.unit}，将于##{endTime}恢复为自动模式，原因为##{adjustReason}',
        '##', '$'));
insert IGNORE into rc_basics_config (id, type, st, result)
values ('07', 'manual_lastpumb_set_enum_value', 'valid', replace(
        '##{dateTime} ##{userName}手动##{dataValue}##{localName}，将于##{endTime}恢复为自动模式，原因为##{adjustReason}',
        '##', '$'));
insert IGNORE into rc_basics_config (id, type, st, result)
values ('08', 'manual_lastpumb_set_no_enum_value', 'valid', replace(
        '##{dateTime} ##{userName}手动将##{infoCodeCfg.name}设定为##{dataValue}##{infoCodeCfg.unit}，将于##{endTime}恢复为自动模式，原因为##{adjustReason}',
        '##', '$'));
insert IGNORE into rc_basics_config (id, type, st, result)
values ('09', 'switch_to_manual', 'valid',
        replace('##{dateTime} ##{userName}将系统所有设备切换到##{dataValue}，有效期至##{endTime}，原因为##{adjustReason}',
                '##', '$'));
insert IGNORE into rc_basics_config (id, type, st, result)
values ('10', 'switch_to_auto', 'valid',
        replace('##{dateTime} ##{userName}将系统所有设备提前恢复到##{dataValue}', '##', '$'));
insert IGNORE into rc_basics_config (id, type, st, result)
values ('11', 'switch_eq_to_manual', 'valid', replace(
        '##{dateTime} ##{userName}将##{localName}切换到##{dataValue}，有效期至##{endTime}，原因为##{adjustReason}', '##',
        '$'));
insert IGNORE into rc_basics_config (id, type, st, result)
values ('12', 'switch_eq_to_auto', 'valid',
        replace('##{dateTime} ##{userName}将##{localName}提前恢复到##{dataValue}', '##', '$'));

-- 基础配置：室内温度区间参数（roomTemp）
INSERT IGNORE INTO rc_basics_config (id, TYPE, st, result, create_time, update_time)
VALUES ('roomTemp', 'room_temp_range', 'valid',
        '[{"valueMin":null,"isIncludeMin":null,"valueMax":18, "isIncludeMax":false, "range":"<18"},{"valueMin":18,"isIncludeMin":true,"valueMax":20, "isIncludeMax":false, "range":"[18, 20)"},{"valueMin":20,"isIncludeMin":true,"valueMax":22, "isIncludeMax":false, "range":"[20, 22)"},{"valueMin":22,"isIncludeMin":true,"valueMax":24, "isIncludeMax":false, "range":"[22, 24)"},{"valueMin":24,"isIncludeMin":true,"valueMax":26, "isIncludeMax":false, "range":"[24, 26)"},{"valueMin":26,"isIncludeMin":true,"valueMax":28, "isIncludeMax":true, "range":"[26, 28)"},{"valueMin":28,"isIncludeMin":false,"valueMax":null, "isIncludeMax":null, "range":">28"},{"valueMin":null,"isIncludeMin":null,"valueMax":null, "isIncludeMax":null, "range":"无数据"}]',
        NOW(), NOW());

-- 基础配置：空间不足阈值参数（spaceDeficiency）
insert IGNORE into rc_basics_config (id, type, st, result)
values ('spaceDeficiency', 'space_deficiency_config', 'valid',
        '{"tempHighValue":0.5, "tempLowValue":-0.5, "co2HighValue":100,"offSetTime":30}');

