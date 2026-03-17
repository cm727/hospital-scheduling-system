USE hospital_registration;

-- 删除旧的唯一索引
ALTER TABLE sys_user DROP INDEX uk_username;

-- 创建新的唯一索引，包含 del_flag 字段
CREATE UNIQUE INDEX uk_username ON sys_user(username, del_flag);