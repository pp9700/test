-- 创建数据库
CREATE DATABASE IF NOT EXISTS student_management;

-- 使用数据库
USE student_management;

-- 创建学生表
CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id VARCHAR(20) UNIQUE NOT NULL COMMENT '学号',
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    gender VARCHAR(10) NOT NULL COMMENT '性别',
    age INT COMMENT '年龄',
    class_name VARCHAR(50) COMMENT '班级',
    department VARCHAR(50) COMMENT '院系',
    phone VARCHAR(20) COMMENT '电话',
    email VARCHAR(50) COMMENT '邮箱',
    address VARCHAR(255) COMMENT '住址',
    entry_date DATE COMMENT '入学日期',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 创建课程表
CREATE TABLE IF NOT EXISTS courses (
    id INT PRIMARY KEY AUTO_INCREMENT,
    course_id VARCHAR(20) UNIQUE NOT NULL COMMENT '课程编号',
    name VARCHAR(100) NOT NULL COMMENT '课程名称',
    credit FLOAT NOT NULL COMMENT '学分',
    teacher VARCHAR(50) COMMENT '授课教师',
    description TEXT COMMENT '课程描述'
);

-- 创建成绩表
CREATE TABLE IF NOT EXISTS scores (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id VARCHAR(20) NOT NULL COMMENT '学号',
    course_id VARCHAR(20) NOT NULL COMMENT '课程编号',
    score FLOAT COMMENT '分数',
    exam_date DATE COMMENT '考试日期',
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE,
    CONSTRAINT unique_student_course UNIQUE (student_id, course_id)
);

-- 创建用户表
CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码',
    role VARCHAR(20) NOT NULL COMMENT '角色: admin, teacher, student',
    real_name VARCHAR(50) COMMENT '真实姓名',
    last_login TIMESTAMP COMMENT '最后登录时间'
);

-- 插入测试数据
INSERT INTO users (username, password, role, real_name) VALUES
('admin', 'admin123', 'admin', '管理员'),
('teacher1', 'teacher123', 'teacher', '张老师'),
('student1', 'student123', 'student', '李明');

INSERT INTO students (student_id, name, gender, age, class_name, department, phone, email) VALUES
('2023001', '李明', '男', 20, '计算机科学1班', '计算机学院', '13800138001', 'liming@example.com'),
('2023002', '王芳', '女', 19, '计算机科学1班', '计算机学院', '13800138002', 'wangfang@example.com'),
('2023003', '张伟', '男', 21, '软件工程2班', '软件学院', '13800138003', 'zhangwei@example.com');

INSERT INTO courses (course_id, name, credit, teacher, description) VALUES
('CS001', '计算机导论', 3.0, '张老师', '介绍计算机基础知识'),
('CS002', 'Java程序设计', 4.0, '王老师', 'Java语言基础及应用'),
('CS003', '数据库原理', 3.5, '李老师', '数据库设计与应用');

INSERT INTO scores (student_id, course_id, score, exam_date) VALUES
('2023001', 'CS001', 85, '2023-06-15'),
('2023001', 'CS002', 92, '2023-06-20'),
('2023002', 'CS001', 78, '2023-06-15'),
('2023003', 'CS003', 88, '2023-06-25'); 