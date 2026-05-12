-- 管理员账号
INSERT INTO users (username, password, name, role, department, phone, email, created_at)
VALUES ('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5E', '系统管理员', 'admin', '行政部', '13800000000', 'admin@campus.edu', CURRENT_TIMESTAMP);

-- 教师账号
INSERT INTO users (username, password, name, role, department, phone, email, created_at)
VALUES ('teacher01', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5E', '张老师', 'teacher', '数学系', '13800000001', 'teacher@campus.edu', CURRENT_TIMESTAMP);

-- 学生账号
INSERT INTO users (username, password, name, role, department, phone, email, created_at)
VALUES ('student01', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5E', '李同学', 'student', '计算机系', '13800000002', 'student@campus.edu', CURRENT_TIMESTAMP);