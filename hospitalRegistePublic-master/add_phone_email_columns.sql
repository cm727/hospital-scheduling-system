USE hospital_registration;

-- 为p_doctor表添加phone和email列
ALTER TABLE p_doctor ADD COLUMN phone VARCHAR(11) DEFAULT '' COMMENT '手机号码';
ALTER TABLE p_doctor ADD COLUMN email VARCHAR(50) DEFAULT '' COMMENT '邮箱';

-- 验证列是否添加成功
DESCRIBE p_doctor;