-- ============================================
-- 在线考试系统 数据库初始化脚本
-- 数据库: online_exam
-- ============================================

DROP DATABASE IF EXISTS online_exam;
CREATE DATABASE online_exam DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE online_exam;

-- ----------------------------
-- 1. 登录账号表
-- ----------------------------
DROP TABLE IF EXISTS account;
CREATE TABLE account (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '登录用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码',
    role VARCHAR(20) NOT NULL COMMENT '角色: teacher / student'
) COMMENT='登录账号表';

-- ----------------------------
-- 2. 教师信息表
-- ----------------------------
DROP TABLE IF EXISTS teacher;
CREATE TABLE teacher (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    account_id BIGINT NOT NULL COMMENT '关联账号id',
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    gender VARCHAR(10) COMMENT '性别',
    phone VARCHAR(20) COMMENT '手机号',
    teacher_no VARCHAR(50) COMMENT '工号',
    college VARCHAR(100) COMMENT '所在学院'
) COMMENT='教师信息表';

-- ----------------------------
-- 3. 学生信息表
-- ----------------------------
DROP TABLE IF EXISTS student;
CREATE TABLE student (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    account_id BIGINT NOT NULL COMMENT '关联账号id',
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    gender VARCHAR(10) COMMENT '性别',
    phone VARCHAR(20) COMMENT '手机号',
    student_no VARCHAR(50) COMMENT '学号',
    college VARCHAR(100) COMMENT '所在学院'
) COMMENT='学生信息表';

-- ----------------------------
-- 4. 课程表
-- ----------------------------
DROP TABLE IF EXISTS course;
CREATE TABLE course (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    name VARCHAR(100) NOT NULL COMMENT '课程名称',
    teacher_id BIGINT NOT NULL COMMENT '授课/出题教师id'
) COMMENT='课程表';

-- ----------------------------
-- 5. 学生选课表 (学生-课程 多对多)
-- ----------------------------
DROP TABLE IF EXISTS student_course;
CREATE TABLE student_course (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    student_id BIGINT NOT NULL COMMENT '学生id',
    course_id BIGINT NOT NULL COMMENT '课程id',
    UNIQUE KEY uk_student_course (student_id, course_id)
) COMMENT='学生选课表';

-- ----------------------------
-- 6. 考题表
-- type: single 单选, multiple 多选, judge 判断
-- options: JSON 格式, 如 {"A":"选项1","B":"选项2"}
-- answer: 正确答案, 单选如 "A", 多选如 "A,C", 判断如 "A"
-- ----------------------------
DROP TABLE IF EXISTS question;
CREATE TABLE question (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    course_id BIGINT NOT NULL COMMENT '所属课程id',
    type VARCHAR(20) NOT NULL COMMENT '题型: single/multiple/judge',
    title VARCHAR(500) NOT NULL COMMENT '题干',
    options TEXT COMMENT '选项JSON',
    answer VARCHAR(100) NOT NULL COMMENT '正确答案',
    score INT NOT NULL DEFAULT 0 COMMENT '分值'
) COMMENT='考题表';

-- ----------------------------
-- 7. 考试记录表 (每次考试一条记录, 重考即新增)
-- student_answers: JSON, 如 {"1":"A","2":"B"}  key为题id, value为学生答案
-- ----------------------------
DROP TABLE IF EXISTS exam_record;
CREATE TABLE exam_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    student_id BIGINT NOT NULL COMMENT '学生id',
    course_id BIGINT NOT NULL COMMENT '课程id',
    student_answers TEXT COMMENT '学生答案JSON',
    score INT NOT NULL DEFAULT 0 COMMENT '得分',
    exam_time DATETIME NOT NULL COMMENT '考试时间'
) COMMENT='考试记录表';


-- ============================================
-- 测试数据
-- ============================================

-- 账号: 2个教师, 2个学生
INSERT INTO account (username, password, role) VALUES
('t001', '123456', 'teacher'),
('t002', '123456', 'teacher'),
('s001', '123456', 'student'),
('s002', '123456', 'student');

-- 教师 (account_id 对应上面)
INSERT INTO teacher (account_id, name, gender, phone, teacher_no, college) VALUES
(1, '张老师', '男', '13800000001', 'T2021001', '计算机学院'),
(2, '李老师', '女', '13800000002', 'T2021002', '软件学院');

-- 学生
INSERT INTO student (account_id, name, gender, phone, student_no, college) VALUES
(3, '王小明', '男', '13900000001', '20210001', '计算机学院'),
(4, '赵小红', '女', '13900000002', '20210002', '软件学院');

-- 课程 (teacher_id 关联教师)
INSERT INTO course (name, teacher_id) VALUES
('Java程序设计', 1),
('数据结构', 1),
('数据库原理', 2);

-- 学生选课: 王小明选前两门, 赵小红选后两门
INSERT INTO student_course (student_id, course_id) VALUES
(1, 1), (1, 2),
(2, 2), (2, 3);

-- 考题: 课程1 (Java) 3道题
INSERT INTO question (course_id, type, title, options, answer, score) VALUES
(1, 'single', 'Java中用于定义类的关键字是？', '{"A":"class","B":"interface","C":"struct","D":"enum"}', 'A', 20),
(1, 'multiple', '以下哪些是Java的基本数据类型？', '{"A":"int","B":"String","C":"boolean","D":"double"}', 'A,C,D', 30),
(1, 'judge', 'Java是一门面向对象的编程语言。', '{"A":"正确","B":"错误"}', 'A', 20);

-- 考题: 课程2 (数据结构) 2道题
INSERT INTO question (course_id, type, title, options, answer, score) VALUES
(2, 'single', '下列哪种数据结构是先进先出(FIFO)？', '{"A":"栈","B":"队列","C":"树","D":"图"}', 'B', 25),
(2, 'judge', '栈的特点是先进后出。', '{"A":"正确","B":"错误"}', 'A', 25);

-- 考题: 课程3 (数据库) 2道题
INSERT INTO question (course_id, type, title, options, answer, score) VALUES
(3, 'single', 'SQL中用于查询数据的关键字是？', '{"A":"SELECT","B":"INSERT","C":"UPDATE","D":"DELETE"}', 'A', 25),
(3, 'multiple', '下列哪些属于关系型数据库？', '{"A":"MySQL","B":"Redis","C":"Oracle","D":"MongoDB"}', 'A,C', 30);

-- 考试记录: 王小明考过课程1 (两次), 赵小红考过课程2
INSERT INTO exam_record (student_id, course_id, student_answers, score, exam_time) VALUES
(1, 1, '{"1":"A","2":"A,C","3":"A"}', 70, '2026-11-20 10:00:00'),
(1, 1, '{"1":"A","2":"A,C,D","3":"B"}', 70, '2026-11-25 14:00:00'),
(2, 2, '{"4":"B","5":"A"}', 50, '2026-11-22 09:00:00');