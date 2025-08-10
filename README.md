# 学生信息管理系统

一个基于Java Swing和MyBatis的学生信息管理系统，用于管理学生、课程和成绩信息。

## 功能特点

- 使用Maven进行项目管理
- 基于MyBatis的数据库操作
- 使用Java Swing构建GUI界面
- 支持多种用户角色（管理员、教师、学生）
- 完整的学生信息CRUD操作
- 课程管理功能
- 成绩管理功能
- 用户管理和权限控制

## 技术栈

- Java 11
- Swing (GUI)
- MyBatis
- MySQL
- Maven

## 系统功能

### 管理员功能
- 学生信息管理（增删改查）
- 课程信息管理
- 成绩信息管理
- 用户账号管理

### 教师功能
- 查看学生信息
- 管理课程
- 录入和修改成绩

### 学生功能
- 查看个人信息
- 查询课程信息
- 查询个人成绩

## 项目结构

```
student-management-system/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── student/
│       │           └── management/
│       │               ├── StudentManagementApp.java
│       │               ├── mapper/
│       │               ├── model/
│       │               ├── service/
│       │               ├── ui/
│       │               └── utils/
│       └── resources/
│           ├── mappers/
│           ├── mybatis-config.xml
│           └── db_script.sql
└── pom.xml
```

## 数据库设计

系统包含以下主要表：
- students - 存储学生基本信息
- courses - 存储课程信息
- scores - 存储学生成绩
- users - 存储系统用户信息

## 运行说明

### 环境要求
- JDK 11+
- Maven 3.6+
- MySQL 5.7+

### 数据库设置
1. 创建一个名为`student_management`的数据库
2. 执行`src/main/resources/db_script.sql`脚本创建表和初始数据

### 配置文件
1. 修改`src/main/resources/mybatis-config.xml`中的数据库连接信息

### 编译和运行
```bash
# 编译项目
mvn clean package

# 运行项目
java -jar target/student-management-system-1.0-SNAPSHOT-jar-with-dependencies.jar
```

## 默认登录账号

- 管理员: admin/admin123
- 教师: teacher1/teacher123
- 学生: student1/student123

## 开发计划

- [ ] 完善学生管理功能
- [ ] 完善课程管理功能
- [ ] 完善成绩管理功能
- [ ] 添加数据导入导出功能
- [ ] 添加成绩统计分析功能
- [ ] 优化UI界面
- [ ] 添加数据校验和异常处理

## 许可证

本项目采用 MIT 许可证。 