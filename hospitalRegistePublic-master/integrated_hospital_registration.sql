-- 医院预约挂号系统数据库脚本
-- 整合版
-- 日期：2026-03-08

-- 创建数据库
CREATE DATABASE IF NOT EXISTS `hospital_registration` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `hospital_registration`;

-- 1. 用户表
CREATE TABLE IF NOT EXISTS `sys_user` (
  `user_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `dept_id` BIGINT(20) DEFAULT NULL COMMENT '部门ID',
  `username` VARCHAR(30) NOT NULL COMMENT '用户账号',
  `nick_name` VARCHAR(50) NOT NULL COMMENT '用户昵称',
  `email` VARCHAR(50) DEFAULT '' COMMENT '用户邮箱',
  `phonenumber` VARCHAR(11) DEFAULT '' COMMENT '手机号码',
  `sex` CHAR(1) DEFAULT '0' COMMENT '用户性别（0男 1女 2未知）',
  `avatar` VARCHAR(100) DEFAULT '' COMMENT '头像地址',
  `password` VARCHAR(100) DEFAULT '' COMMENT '密码',
  `status` CHAR(1) DEFAULT '0' COMMENT '账号状态（0正常 1停用）',
  `del_flag` CHAR(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `login_ip` VARCHAR(50) DEFAULT '' COMMENT '最后登录IP',
  `login_date` DATETIME DEFAULT NULL COMMENT '最后登录时间',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='用户信息表';

-- 2. 角色表
CREATE TABLE IF NOT EXISTS `sys_role` (
  `role_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` VARCHAR(30) NOT NULL COMMENT '角色名称',
  `role_key` VARCHAR(100) NOT NULL COMMENT '角色权限字符串',
  `role_sort` INT(4) NOT NULL COMMENT '显示顺序',
  `data_scope` CHAR(1) DEFAULT '1' COMMENT '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）',
  `status` CHAR(1) NOT NULL COMMENT '角色状态（0正常 1停用）',
  `del_flag` CHAR(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`role_id`),
  UNIQUE KEY `uk_role_name` (`role_name`),
  UNIQUE KEY `uk_role_key` (`role_key`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='角色信息表';

-- 3. 菜单表
CREATE TABLE IF NOT EXISTS `sys_menu` (
  `menu_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
  `menu_name` VARCHAR(50) NOT NULL COMMENT '菜单名称',
  `parent_id` BIGINT(20) DEFAULT '0' COMMENT '父菜单ID',
  `order_num` INT(4) DEFAULT '0' COMMENT '显示顺序',
  `path` VARCHAR(200) DEFAULT '' COMMENT '路由地址',
  `component` VARCHAR(255) DEFAULT NULL COMMENT '组件路径',
  `query` VARCHAR(255) DEFAULT '' COMMENT '路由参数',
  `is_frame` INT(1) DEFAULT '1' COMMENT '是否为外链（0是 1否）',
  `is_cache` INT(1) DEFAULT '0' COMMENT '是否缓存（0缓存 1不缓存）',
  `menu_type` CHAR(1) NOT NULL COMMENT '菜单类型（M目录 C菜单 F按钮）',
  `visible` CHAR(1) DEFAULT '0' COMMENT '菜单状态（0显示 1隐藏）',
  `status` CHAR(1) DEFAULT '0' COMMENT '菜单状态（0正常 1停用）',
  `perms` VARCHAR(100) DEFAULT '' COMMENT '权限标识',
  `icon` VARCHAR(100) DEFAULT '#' COMMENT '菜单图标',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`menu_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='菜单权限表';

-- 4. 部门表
CREATE TABLE IF NOT EXISTS `sys_dept` (
  `dept_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '部门ID',
  `parent_id` BIGINT(20) DEFAULT '0' COMMENT '父部门ID',
  `dept_name` VARCHAR(30) NOT NULL COMMENT '部门名称',
  `order_num` INT(4) DEFAULT '0' COMMENT '显示顺序',
  `leader` VARCHAR(20) DEFAULT NULL COMMENT '负责人',
  `phone` VARCHAR(11) DEFAULT '' COMMENT '联系电话',
  `email` VARCHAR(50) DEFAULT '' COMMENT '邮箱',
  `status` CHAR(1) DEFAULT '0' COMMENT '部门状态（0正常 1停用）',
  `del_flag` CHAR(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`dept_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='部门信息表';

-- 5. 用户角色关联表
CREATE TABLE IF NOT EXISTS `sys_user_role` (
  `user_id` BIGINT(20) NOT NULL COMMENT '用户ID',
  `role_id` BIGINT(20) NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`user_id`,`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户和角色关联表';

-- 6. 角色菜单关联表
CREATE TABLE IF NOT EXISTS `sys_role_menu` (
  `role_id` BIGINT(20) NOT NULL COMMENT '角色ID',
  `menu_id` BIGINT(20) NOT NULL COMMENT '菜单ID',
  PRIMARY KEY (`role_id`,`menu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色和菜单关联表';

-- 7. 科室表
CREATE TABLE IF NOT EXISTS `p_section` (
  `section_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '科室ID',
  `section_name` VARCHAR(50) NOT NULL COMMENT '科室名称',
  `section_desc` VARCHAR(255) DEFAULT '' COMMENT '科室描述',
  `status` CHAR(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`section_id`),
  UNIQUE KEY `uk_section_name` (`section_name`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='科室信息表';

-- 8. 医生表
CREATE TABLE IF NOT EXISTS `p_doctor` (
  `doctor_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '医生ID',
  `doctor_name` VARCHAR(30) NOT NULL COMMENT '医生姓名',
  `section_id` BIGINT(20) NOT NULL COMMENT '所属科室ID',
  `title` VARCHAR(30) DEFAULT '' COMMENT '职称',
  `phone` VARCHAR(11) DEFAULT '' COMMENT '手机号码',
  `email` VARCHAR(50) DEFAULT '' COMMENT '邮箱',
  `specialty` VARCHAR(100) DEFAULT '' COMMENT '专长',
  `description` VARCHAR(255) DEFAULT '' COMMENT '医生简介',
  `avatar` VARCHAR(100) DEFAULT '' COMMENT '医生头像',
  `status` CHAR(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`doctor_id`),
  KEY `idx_section_id` (`section_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='医生信息表';

-- 9. 排班类型表
CREATE TABLE IF NOT EXISTS `p_scheduling_type` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '排班类型ID',
  `type_name` VARCHAR(255) DEFAULT NULL COMMENT '排班类型名称',
  `start_time` VARCHAR(255) DEFAULT NULL COMMENT '开始时间',
  `end_time` VARCHAR(255) DEFAULT NULL COMMENT '结束时间',
  `description` VARCHAR(255) DEFAULT NULL COMMENT '描述',
  `status` VARCHAR(255) DEFAULT NULL COMMENT '状态（0正常 1停用）',
  `create_by` VARCHAR(255) DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(255) DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='排班类型表';

-- 10. 排班表
CREATE TABLE IF NOT EXISTS `p_scheduling` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '排班ID',
  `section_id` BIGINT(20) DEFAULT NULL COMMENT '科室ID',
  `section_name` VARCHAR(50) DEFAULT NULL COMMENT '科室名称',
  `doctor_id` BIGINT(20) NOT NULL COMMENT '医生ID',
  `doctor_name` VARCHAR(30) DEFAULT NULL COMMENT '医生姓名',
  `scheduling_date` DATE NOT NULL COMMENT '排班日期',
  `scheduling_time` VARCHAR(255) DEFAULT NULL COMMENT '排班时间段',
  `registration_fee` DECIMAL(10,2) DEFAULT NULL COMMENT '挂号费用',
  `max_number` INT(4) DEFAULT '20' COMMENT '可预约人数',
  `scheduling_type_id` BIGINT(20) DEFAULT NULL COMMENT '排班类型ID',
  `scheduling_type_name` VARCHAR(255) DEFAULT NULL COMMENT '排班类型名称',
  `current_number` INT(4) DEFAULT '0' COMMENT '已预约人数',
  `status` CHAR(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `section_config` VARCHAR(255) DEFAULT NULL COMMENT '科室特殊配置',
  `remark` VARCHAR(255) DEFAULT NULL COMMENT '备注信息',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_doctor_date_type` (`doctor_id`,`scheduling_date`,`scheduling_type_id`),
  KEY `idx_doctor_id` (`doctor_id`),
  KEY `idx_scheduling_type_id` (`scheduling_type_id`),
  KEY `idx_section_id` (`section_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='医生排班表';

-- 11. 患者表
CREATE TABLE IF NOT EXISTS `p_patient` (
  `patient_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '患者ID',
  `user_id` BIGINT(20) DEFAULT NULL COMMENT '关联用户ID',
  `patient_name` VARCHAR(30) NOT NULL COMMENT '患者姓名',
  `id_card` VARCHAR(18) NOT NULL COMMENT '身份证号',
  `phone` VARCHAR(11) NOT NULL COMMENT '手机号码',
  `sex` CHAR(1) DEFAULT '0' COMMENT '性别（0男 1女 2未知）',
  `birthday` DATE DEFAULT NULL COMMENT '出生日期',
  `address` VARCHAR(255) DEFAULT '' COMMENT '地址',
  `status` CHAR(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`patient_id`),
  UNIQUE KEY `uk_id_card` (`id_card`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='患者信息表';

-- 12. 充值表
CREATE TABLE IF NOT EXISTS `p_pay` (
  `pay_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '充值ID',
  `user_id` BIGINT(20) NOT NULL COMMENT '用户ID',
  `amount` DECIMAL(10,2) NOT NULL COMMENT '充值金额',
  `balance` DECIMAL(10,2) NOT NULL COMMENT '账户余额',
  `pay_type` CHAR(1) NOT NULL COMMENT '支付方式（0微信 1支付宝 2银行卡）',
  `status` CHAR(1) DEFAULT '0' COMMENT '状态（0待支付 1已支付 2已取消）',
  `pay_time` DATETIME DEFAULT NULL COMMENT '支付时间',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`pay_id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='充值记录表';

-- 13. 收藏表
CREATE TABLE IF NOT EXISTS `p_collect` (
  `collect_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '收藏ID',
  `user_id` BIGINT(20) NOT NULL COMMENT '用户ID',
  `doctor_id` BIGINT(20) NOT NULL COMMENT '医生ID',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`collect_id`),
  UNIQUE KEY `uk_user_doctor` (`user_id`,`doctor_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_doctor_id` (`doctor_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='收藏信息表';

-- 14. 评价表
CREATE TABLE IF NOT EXISTS `p_evaluate` (
  `evaluate_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '评价ID',
  `user_id` BIGINT(20) NOT NULL COMMENT '用户ID',
  `doctor_id` BIGINT(20) NOT NULL COMMENT '医生ID',
  `registration_id` BIGINT(20) DEFAULT NULL COMMENT '挂号ID',
  `score` INT(1) NOT NULL COMMENT '评分（1-5星）',
  `content` VARCHAR(255) DEFAULT '' COMMENT '评价内容',
  `status` CHAR(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`evaluate_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_doctor_id` (`doctor_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='评价信息表';

-- 15. 黑名单表
CREATE TABLE IF NOT EXISTS `p_blacklist` (
  `blacklist_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '黑名单ID',
  `user_id` BIGINT(20) NOT NULL COMMENT '用户ID',
  `reason` VARCHAR(255) DEFAULT '' COMMENT '黑名单原因',
  `status` CHAR(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`blacklist_id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='黑名单信息表';

-- 16. 公告表
CREATE TABLE IF NOT EXISTS `sys_notice` (
  `notice_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `notice_title` VARCHAR(50) NOT NULL COMMENT '公告标题',
  `notice_type` CHAR(1) DEFAULT '1' COMMENT '公告类型（1通知 2公告）',
  `notice_content` LONGTEXT COMMENT '公告内容',
  `status` CHAR(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`notice_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='公告信息表';

-- 17. 配置表
CREATE TABLE IF NOT EXISTS `sys_config` (
  `config_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '配置ID',
  `config_name` VARCHAR(100) NOT NULL COMMENT '配置名称',
  `config_key` VARCHAR(100) NOT NULL COMMENT '配置键名',
  `config_value` VARCHAR(500) NOT NULL COMMENT '配置键值',
  `config_type` CHAR(1) DEFAULT 'N' COMMENT '系统内置（Y是 N否）',
  `status` CHAR(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`config_id`),
  UNIQUE KEY `uk_config_key` (`config_key`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='参数配置表';

-- 18. 操作日志表
CREATE TABLE IF NOT EXISTS `sys_oper_log` (
  `oper_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '日志ID',
  `title` VARCHAR(50) DEFAULT '' COMMENT '操作标题',
  `business_type` INT(2) DEFAULT NULL COMMENT '业务类型（0其它 1新增 2修改 3删除）',
  `method` VARCHAR(100) DEFAULT '' COMMENT '方法名称',
  `request_method` VARCHAR(10) DEFAULT '' COMMENT '请求方式',
  `operator_type` INT(1) DEFAULT NULL COMMENT '操作类别（0其它 1后台用户 2手机端用户）',
  `oper_name` VARCHAR(50) DEFAULT '' COMMENT '操作人员',
  `dept_name` VARCHAR(50) DEFAULT '' COMMENT '部门名称',
  `oper_url` VARCHAR(255) DEFAULT '' COMMENT '请求URL',
  `oper_ip` VARCHAR(128) DEFAULT '' COMMENT '操作IP',
  `oper_location` VARCHAR(255) DEFAULT '' COMMENT '操作地点',
  `oper_param` VARCHAR(2000) DEFAULT '' COMMENT '请求参数',
  `json_result` VARCHAR(2000) DEFAULT '' COMMENT '返回参数',
  `status` INT(1) DEFAULT '0' COMMENT '操作状态（0正常 1异常）',
  `error_msg` VARCHAR(2000) DEFAULT '' COMMENT '错误信息',
  `oper_time` DATETIME DEFAULT NULL COMMENT '操作时间',
  PRIMARY KEY (`oper_id`),
  KEY `idx_oper_time` (`oper_time`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='操作日志表';

-- 19. 登录日志表
CREATE TABLE IF NOT EXISTS `sys_logininfor` (
  `info_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '访问ID',
  `user_name` VARCHAR(50) DEFAULT '' COMMENT '用户账号',
  `ipaddr` VARCHAR(128) DEFAULT '' COMMENT '登录IP地址',
  `login_location` VARCHAR(255) DEFAULT '' COMMENT '登录地点',
  `browser` VARCHAR(50) DEFAULT '' COMMENT '浏览器类型',
  `os` VARCHAR(50) DEFAULT '' COMMENT '操作系统',
  `status` CHAR(1) DEFAULT '0' COMMENT '登录状态（0成功 1失败）',
  `msg` VARCHAR(255) DEFAULT '' COMMENT '提示信息',
  `login_time` DATETIME DEFAULT NULL COMMENT '登录时间',
  PRIMARY KEY (`info_id`),
  KEY `idx_login_time` (`login_time`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='系统访问记录';

-- 20. 考勤表
CREATE TABLE IF NOT EXISTS `p_attendance` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
  `section_id` BIGINT(20) DEFAULT NULL,
  `section_name` VARCHAR(50) DEFAULT NULL,
  `doctor_id` BIGINT(20) DEFAULT NULL,
  `doctor_name` VARCHAR(30) DEFAULT NULL,
  `scheduling_id` BIGINT(20) DEFAULT NULL,
  `attendance_date` VARCHAR(20) DEFAULT NULL,
  `status` VARCHAR(1) DEFAULT NULL COMMENT '0正常 1迟到 2早退 3缺勤 4调休',
  `actual_start_time` VARCHAR(20) DEFAULT NULL,
  `actual_end_time` VARCHAR(20) DEFAULT NULL,
  `remark` VARCHAR(255) DEFAULT NULL,
  `create_by` VARCHAR(64) DEFAULT NULL,
  `create_time` DATETIME DEFAULT NULL,
  `update_by` VARCHAR(64) DEFAULT NULL,
  `update_time` DATETIME DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 21. 工作量表
CREATE TABLE IF NOT EXISTS `p_workload` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
  `section_id` BIGINT(20) DEFAULT NULL,
  `section_name` VARCHAR(50) DEFAULT NULL,
  `doctor_id` BIGINT(20) DEFAULT NULL,
  `doctor_name` VARCHAR(30) DEFAULT NULL,
  `statistics_month` VARCHAR(20) DEFAULT NULL,
  `total_workload` INT(11) DEFAULT NULL,
  `night_shift_count` INT(11) DEFAULT NULL,
  `night_shift_fee` DECIMAL(10,2) DEFAULT NULL,
  `total_fee` DECIMAL(10,2) DEFAULT NULL,
  `remark` VARCHAR(255) DEFAULT NULL,
  `create_by` VARCHAR(64) DEFAULT NULL,
  `create_time` DATETIME DEFAULT NULL,
  `update_by` VARCHAR(64) DEFAULT NULL,
  `update_time` DATETIME DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 22. 排班意愿表
CREATE TABLE IF NOT EXISTS `p_scheduling_wish` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '排班意愿ID',
  `doctor_id` BIGINT(20) NOT NULL COMMENT '医生ID',
  `doctor_name` VARCHAR(30) DEFAULT NULL COMMENT '医生姓名',
  `section_id` BIGINT(20) NOT NULL COMMENT '科室ID',
  `section_name` VARCHAR(50) DEFAULT NULL COMMENT '科室名称',
  `wish_date` DATE NOT NULL COMMENT '意愿日期',
  `scheduling_type_id` BIGINT(20) DEFAULT NULL COMMENT '排班类型ID',
  `scheduling_type_name` VARCHAR(255) DEFAULT NULL COMMENT '排班类型名称',
  `wish_type` VARCHAR(255) DEFAULT NULL COMMENT '意愿类型',
  `remark` VARCHAR(255) DEFAULT NULL COMMENT '备注',
  `status` CHAR(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_doctor_id` (`doctor_id`),
  KEY `idx_section_id` (`section_id`),
  KEY `idx_scheduling_type_id` (`scheduling_type_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='排班意愿表';

-- 23. 排班变更表
CREATE TABLE IF NOT EXISTS `p_scheduling_change` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '排班变更ID',
  `applicant_id` BIGINT(20) NOT NULL COMMENT '申请人ID',
  `applicant_name` VARCHAR(30) DEFAULT NULL COMMENT '申请人姓名',
  `applicant_section_id` BIGINT(20) NOT NULL COMMENT '申请人科室ID',
  `applicant_section_name` VARCHAR(50) DEFAULT NULL COMMENT '申请人科室名称',
  `original_scheduling_id` BIGINT(20) NOT NULL COMMENT '原排班ID',
  `original_date` DATE NOT NULL COMMENT '原排班日期',
  `original_scheduling_type_id` BIGINT(20) DEFAULT NULL COMMENT '原排班类型ID',
  `original_scheduling_type_name` VARCHAR(255) DEFAULT NULL COMMENT '原排班类型名称',
  `target_id` BIGINT(20) NOT NULL COMMENT '目标医生ID',
  `target_name` VARCHAR(30) DEFAULT NULL COMMENT '目标医生姓名',
  `target_section_id` BIGINT(20) NOT NULL COMMENT '目标科室ID',
  `target_section_name` VARCHAR(50) DEFAULT NULL COMMENT '目标科室名称',
  `target_scheduling_id` BIGINT(20) NOT NULL COMMENT '目标排班ID',
  `target_date` DATE NOT NULL COMMENT '目标排班日期',
  `target_scheduling_type_id` BIGINT(20) DEFAULT NULL COMMENT '目标排班类型ID',
  `target_scheduling_type_name` VARCHAR(255) DEFAULT NULL COMMENT '目标排班类型名称',
  `change_reason` VARCHAR(255) DEFAULT '' COMMENT '变更原因',
  `status` CHAR(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `approval_remark` VARCHAR(255) DEFAULT '' COMMENT '审批备注',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_applicant_id` (`applicant_id`),
  KEY `idx_target_id` (`target_id`),
  KEY `idx_original_scheduling_id` (`original_scheduling_id`),
  KEY `idx_target_scheduling_id` (`target_scheduling_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='排班变更表';

-- 24. 挂号表
CREATE TABLE IF NOT EXISTS `p_registration` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '挂号ID',
  `patient_id` BIGINT(20) NOT NULL COMMENT '患者ID',
  `user_id` BIGINT(20) DEFAULT NULL COMMENT '用户ID',
  `patient_name` VARCHAR(30) NOT NULL COMMENT '患者姓名',
  `gender` CHAR(1) DEFAULT '0' COMMENT '性别（0男 1女 2未知）',
  `age` INT(3) DEFAULT NULL COMMENT '年龄',
  `id_card` VARCHAR(18) NOT NULL COMMENT '身份证号',
  `phone` VARCHAR(11) NOT NULL COMMENT '手机号码',
  `section_id` BIGINT(20) NOT NULL COMMENT '科室ID',
  `section_name` VARCHAR(50) DEFAULT NULL COMMENT '科室名称',
  `doctor_id` BIGINT(20) NOT NULL COMMENT '医生ID',
  `doctor_name` VARCHAR(30) DEFAULT NULL COMMENT '医生姓名',
  `scheduling_id` BIGINT(20) NOT NULL COMMENT '排班ID',
  `registration_date` DATE NOT NULL COMMENT '挂号日期',
  `registration_time` DATETIME NOT NULL COMMENT '挂号时间',
  `registration_fee` DECIMAL(10,2) DEFAULT NULL COMMENT '挂号费用',
  `status` CHAR(1) DEFAULT '0' COMMENT '状态（0正常 1已就诊 2已取消）',
  `pay_type` CHAR(1) DEFAULT '0' COMMENT '支付方式（0微信 1支付宝 2银行卡）',
  `pay_time` DATETIME DEFAULT NULL COMMENT '支付时间',
  `order_no` VARCHAR(50) DEFAULT NULL COMMENT '订单号',
  `remark` VARCHAR(255) DEFAULT '' COMMENT '备注',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_patient_id` (`patient_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_doctor_id` (`doctor_id`),
  KEY `idx_scheduling_id` (`scheduling_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COMMENT='挂号表';

-- 初始化数据
-- 初始化管理员用户
INSERT INTO `sys_user` (`user_id`, `username`, `nick_name`, `password`, `status`, `create_time`) VALUES
(1, 'admin', '管理员', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', NOW());

-- 初始化角色
INSERT INTO `sys_role` (`role_id`, `role_name`, `role_key`, `role_sort`, `status`, `create_time`) VALUES
(1, '管理员', 'admin', 1, '0', NOW()),
(2, '科室主任', 'department_director', 2, '0', NOW()),
(3, '医院职工', 'hospital_staff', 3, '0', NOW());

-- 初始化用户角色关联
INSERT INTO `sys_user_role` (`user_id`, `role_id`) VALUES
(1, 1);

-- 初始化科室
INSERT INTO `p_section` (`section_id`, `section_name`, `section_desc`, `status`, `create_time`) VALUES
(1, '内科', '内科是医学的一个重要分支，主要负责诊断和治疗内脏疾病。', '0', NOW()),
(2, '外科', '外科是医学的一个重要分支，主要负责通过手术等方法治疗疾病。', '0', NOW()),
(3, '儿科', '儿科是医学的一个重要分支，主要负责诊断和治疗儿童疾病。', '0', NOW()),
(4, '妇产科', '妇产科是医学的一个重要分支，主要负责诊断和治疗女性生殖系统疾病。', '0', NOW()),
(5, '眼科', '眼科是医学的一个重要分支，主要负责诊断和治疗眼部疾病。', '0', NOW()),
(6, '口腔科', '口腔科是医学的一个重要分支，主要负责诊断和治疗口腔疾病。', '0', NOW()),
(7, '皮肤科', '皮肤科是医学的一个重要分支，主要负责诊断和治疗皮肤疾病。', '0', NOW()),
(8, '精神科', '精神科是医学的一个重要分支，主要负责诊断和治疗精神疾病。', '0', NOW());

-- 初始化医生
INSERT INTO `p_doctor` (`doctor_id`, `doctor_name`, `section_id`, `title`, `specialty`, `status`, `create_time`) VALUES
(1, '张医生', 1, '主任医师', '心血管疾病', '0', NOW()),
(2, '李医生', 2, '副主任医师', '普外科手术', '0', NOW()),
(3, '王医生', 3, '主治医师', '儿科常见疾病', '0', NOW()),
(4, '赵医生', 4, '主任医师', '妇产科疾病', '0', NOW()),
(5, '刘医生', 5, '副主任医师', '眼科疾病', '0', NOW());

-- 初始化排班类型
INSERT INTO `p_scheduling_type` (`id`, `type_name`, `start_time`, `end_time`, `description`, `status`, `create_time`) VALUES
(1, '早班', '08:00', '12:00', '上午班', '0', NOW()),
(2, '中班', '12:00', '18:00', '下午班', '0', NOW()),
(3, '晚班', '18:00', '22:00', '晚上班', '0', NOW()),
(4, '全天班', '08:00', '18:00', '全天值班', '0', NOW()),
(5, '早间班', '08:00', '15:00', '早间值班', '0', NOW()),
(6, '晚间班', '15:00', '22:00', '晚间值班', '0', NOW());

-- 初始化排班数据
INSERT INTO `p_scheduling` (`id`, `section_id`, `section_name`, `doctor_id`, `doctor_name`, `scheduling_date`, `scheduling_type_id`, `scheduling_type_name`, `max_number`, `current_number`, `status`, `create_time`) VALUES
(1, 1, '内科', 1, '张医生', CURDATE(), 1, '早班', 20, 0, '0', NOW()),
(2, 1, '内科', 1, '张医生', CURDATE(), 2, '中班', 20, 0, '0', NOW()),
(3, 2, '外科', 2, '李医生', CURDATE(), 1, '早班', 20, 0, '0', NOW()),
(4, 2, '外科', 2, '李医生', CURDATE(), 3, '晚班', 20, 0, '0', NOW()),
(5, 3, '儿科', 3, '王医生', CURDATE(), 2, '中班', 20, 0, '0', NOW());

-- 初始化配置
INSERT INTO `sys_config` (`config_id`, `config_name`, `config_key`, `config_value`, `config_type`, `status`, `create_time`) VALUES
(1, '系统名称', 'sys.name', '医院预约挂号系统', 'Y', '0', NOW()),
(2, '系统版本', 'sys.version', '1.0.0', 'Y', '0', NOW()),
(3, '系统描述', 'sys.description', '医院预约挂号系统', 'Y', '0', NOW()),
(4, '是否开启验证码', 'sys.captcha.enabled', 'true', 'Y', '0', NOW()),
(5, '是否开启记住我', 'sys.remember.enabled', 'true', 'Y', '0', NOW()),
(6, '登录失败次数限制', 'sys.login.fail.maxCount', '5', 'Y', '0', NOW()),
(7, '登录失败锁定时间', 'sys.login.fail.lockTime', '30', 'Y', '0', NOW());

-- 初始化公告
INSERT INTO `sys_notice` (`notice_id`, `notice_title`, `notice_type`, `notice_content`, `status`, `create_time`) VALUES
(1, '系统上线公告', '1', '医院预约挂号系统已正式上线，欢迎使用！', '0', NOW()),
(2, '系统维护公告', '2', '系统将于每周日凌晨2:00-4:00进行维护，请合理安排使用时间。', '0', NOW());

-- 初始化用户
INSERT INTO `sys_user` (`user_id`, `username`, `nick_name`, `password`, `email`, `phonenumber`, `status`, `create_time`) VALUES
(2, 'director', '科室主任', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', 'director@example.com', '13800138001', '0', NOW()),
(3, 'staff', '医院职工', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', 'staff@example.com', '13800138002', '0', NOW());

-- 初始化用户角色关联
INSERT INTO `sys_user_role` (`user_id`, `role_id`) VALUES
(2, 2),
(3, 3);

-- 初始化患者数据
INSERT INTO `p_patient` (`patient_id`, `user_id`, `patient_name`, `id_card`, `phone`, `sex`, `birthday`, `address`, `status`, `create_time`) VALUES
(101, 3, '张三', '110101199001011234', '13800138003', '0', '1990-01-01', '北京市海淀区', '0', NOW()),
(102, 3, '李四', '110101199202022345', '13800138004', '1', '1992-02-02', '北京市朝阳区', '0', NOW()),
(103, NULL, '王五', '110101199303033456', '13800138005', '0', '1993-03-03', '北京市西城区', '0', NOW());

COMMIT;
ALTER TABLE p_doctor ADD COLUMN phone VARCHAR(11) DEFAULT '' COMMENT '手机号码';
ALTER TABLE p_doctor ADD COLUMN email VARCHAR(50) DEFAULT '' COMMENT '邮箱';