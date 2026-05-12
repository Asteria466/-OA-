CREATE DATABASE IF NOT EXISTS campus_oa DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE campus_oa;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(50) NOT NULL,
    role VARCHAR(20) DEFAULT '学生',
    phone VARCHAR(20),
    email VARCHAR(100),
    department VARCHAR(100),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS notices (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    content TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    author VARCHAR(50) DEFAULT '系统管理员'
);

CREATE TABLE IF NOT EXISTS approvals (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    title VARCHAR(200) NOT NULL,
    type VARCHAR(50) DEFAULT '请假',
    content TEXT,
    status VARCHAR(20) DEFAULT '待审批',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

INSERT INTO users (username, password, name, role) VALUES 
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq', '系统管理员', '管理员'),
('stu01', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq', '张三', '学生'),
('stu02', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq', '李四', '学生'),
('stu03', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq', '王五', '学生');

INSERT INTO notices (title, content, created_at) VALUES 
('2026五一假期放假安排', '根据学校安排，五一假期为5月1日至5月5日，共5天。请各位同学注意安全。', '2026-04-28 00:00:00'),
('校园教学楼电路检修通知', '因电路检修，教学楼A栋将于4月30日进行停电维护，请提前做好准备。', '2026-04-25 00:00:00'),
('本学期期末时间安排公示', '本学期期末考试时间为6月15日至6月25日，请同学们合理安排复习时间。', '2026-04-20 00:00:00');

INSERT INTO approvals (user_id, title, type, content, status) VALUES 
(2, '事假申请', '请假', '因家中有事，需请假3天。', '待审批'),
(2, '办公用品报销申请', '报销', '购买办公用品共计200元。', '已同意'),
(3, '课程调整调课申请', '调课', '申请将周三下午课程调整到周五上午。', '已驳回');
