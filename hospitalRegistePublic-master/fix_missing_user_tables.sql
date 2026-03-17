-- Create user-post relation table
CREATE TABLE IF NOT EXISTS `sys_user_post` (
  `user_id` bigint(20) NOT NULL,
  `post_id` bigint(20) NOT NULL,
  PRIMARY KEY (`user_id`,`post_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_post_id` (`post_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Create post table
CREATE TABLE IF NOT EXISTS `sys_post` (
  `post_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `post_code` varchar(64) NOT NULL,
  `post_name` varchar(50) NOT NULL,
  `post_sort` int(4) NOT NULL,
  `status` char(1) NOT NULL,
  `create_by` varchar(64) DEFAULT '',
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT '',
  `update_time` datetime DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`post_id`),
  UNIQUE KEY `uk_post_code` (`post_code`),
  UNIQUE KEY `uk_post_name` (`post_name`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4;

-- Insert default post data
INSERT INTO `sys_post` (`post_id`, `post_code`, `post_name`, `post_sort`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES
(1, 'CEO', 'Chief Executive Officer', 1, '0', 'admin', NOW(), 'admin', NOW(), 'Company leader'),
(2, 'CTO', 'Chief Technology Officer', 2, '0', 'admin', NOW(), 'admin', NOW(), 'Technology department leader'),
(3, 'HR', 'Human Resources', 3, '0', 'admin', NOW(), 'admin', NOW(), 'Human resources department'),
(4, 'FIN', 'Finance', 4, '0', 'admin', NOW(), 'admin', NOW(), 'Finance department'),
(5, 'DEV', 'Developer', 5, '0', 'admin', NOW(), 'admin', NOW(), 'Software developer');

-- Create department table
CREATE TABLE IF NOT EXISTS `sys_dept` (
  `dept_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `parent_id` bigint(20) DEFAULT '0',
  `dept_name` varchar(30) NOT NULL,
  `order_num` int(4) DEFAULT '0',
  `leader` varchar(20) DEFAULT NULL,
  `phone` varchar(11) DEFAULT NULL,
  `email` varchar(50) DEFAULT NULL,
  `status` char(1) NOT NULL,
  `del_flag` char(1) DEFAULT '0',
  `create_by` varchar(64) DEFAULT '',
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT '',
  `update_time` datetime DEFAULT NULL,
  PRIMARY KEY (`dept_id`),
  KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4;

-- Insert default department data
INSERT INTO `sys_dept` (`dept_id`, `parent_id`, `dept_name`, `order_num`, `leader`, `phone`, `email`, `status`, `del_flag`, `create_by`, `create_time`, `update_by`, `update_time`) VALUES
(1, 0, 'Headquarters', 1, 'admin', '13800138000', 'admin@example.com', '0', '0', 'admin', NOW(), 'admin', NOW()),
(2, 1, 'Technology Department', 2, 'admin', '13800138001', 'tech@example.com', '0', '0', 'admin', NOW(), 'admin', NOW()),
(3, 1, 'HR Department', 3, 'admin', '13800138002', 'hr@example.com', '0', '0', 'admin', NOW(), 'admin', NOW()),
(4, 1, 'Finance Department', 4, 'admin', '13800138003', 'finance@example.com', '0', '0', 'admin', NOW(), 'admin', NOW()),
(5, 2, 'Development Team', 5, 'admin', '13800138004', 'dev@example.com', '0', '0', 'admin', NOW(), 'admin', NOW()),
(6, 2, 'Testing Team', 6, 'admin', '13800138005', 'test@example.com', '0', '0', 'admin', NOW(), 'admin', NOW());