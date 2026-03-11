-- 智能作业批改系统数据库初始化脚本
-- 创建数据库
CREATE DATABASE IF NOT EXISTS homework_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE homework_system;

-- 用户表
DROP TABLE IF EXISTS sys_user;
CREATE TABLE sys_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码',
    real_name VARCHAR(50) COMMENT '真实姓名',
    email VARCHAR(100) COMMENT '邮箱',
    phone VARCHAR(20) COMMENT '手机号',
    avatar VARCHAR(255) COMMENT '头像',
    role INT DEFAULT 0 COMMENT '角色：0学生，1教师，2管理员',
    status INT DEFAULT 1 COMMENT '状态：0禁用，1启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 课程表
DROP TABLE IF EXISTS sys_course;
CREATE TABLE sys_course (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '课程ID',
    course_name VARCHAR(100) NOT NULL COMMENT '课程名称',
    course_code VARCHAR(50) COMMENT '课程编码',
    description TEXT COMMENT '课程描述',
    teacher_id BIGINT COMMENT '教师ID',
    status INT DEFAULT 1 COMMENT '状态：0禁用，1启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程表';

-- 学生选课表
DROP TABLE IF EXISTS sys_student_course;
CREATE TABLE sys_student_course (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    student_id BIGINT NOT NULL COMMENT '学生ID',
    course_id BIGINT NOT NULL COMMENT '课程ID',
    status INT DEFAULT 1 COMMENT '状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生选课表';

-- 作业表
DROP TABLE IF EXISTS sys_homework;
CREATE TABLE sys_homework (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '作业ID',
    title VARCHAR(200) NOT NULL COMMENT '作业标题',
    description TEXT COMMENT '作业描述',
    course_id BIGINT COMMENT '课程ID',
    teacher_id BIGINT COMMENT '教师ID',
    total_score INT DEFAULT 100 COMMENT '总分',
    question_count INT DEFAULT 0 COMMENT '题目数量',
    questions TEXT COMMENT '题目内容JSON',
    answer_key TEXT COMMENT '参考答案',
    start_time DATETIME COMMENT '开始时间',
    end_time DATETIME COMMENT '截止时间',
    status INT DEFAULT 1 COMMENT '状态：0草稿，1发布，2结束',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='作业表';

-- 作业提交表
DROP TABLE IF EXISTS sys_submission;
CREATE TABLE sys_submission (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '提交ID',
    homework_id BIGINT NOT NULL COMMENT '作业ID',
    student_id BIGINT NOT NULL COMMENT '学生ID',
    content TEXT COMMENT '提交内容',
    attachments VARCHAR(500) COMMENT '附件路径',
    score INT COMMENT '分数',
    feedback TEXT COMMENT '反馈',
    status INT DEFAULT 0 COMMENT '状态：0待批改，1已批改',
    ai_analysis TEXT COMMENT 'AI分析结果',
    submit_time DATETIME COMMENT '提交时间',
    grade_time DATETIME COMMENT '批改时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='作业提交表';

-- 公告表
DROP TABLE IF EXISTS sys_notice;
CREATE TABLE sys_notice (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '公告ID',
    title VARCHAR(200) NOT NULL COMMENT '公告标题',
    content TEXT COMMENT '公告内容',
    publisher_id BIGINT COMMENT '发布人ID',
    type INT DEFAULT 0 COMMENT '类型：0普通，1重要',
    status INT DEFAULT 1 COMMENT '状态：0草稿，1发布',
    publish_time DATETIME COMMENT '发布时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='公告表';

-- 插入测试数据

-- 插入管理员
INSERT INTO sys_user (username, password, real_name, email, phone, role, status) VALUES
('admin', '21232f297a57a5a743894a0e4a801fc3', '系统管理员', 'admin@homework.com', '13800000001', 2, 1);

-- 插入教师
INSERT INTO sys_user (username, password, real_name, email, phone, role, status) VALUES
('teacher001', 'e10adc3949ba59abbe56e057f20f883e', '张老师', 'zhang@homework.com', '13800000002', 1, 1),
('teacher002', 'e10adc3949ba59abbe56e057f20f883e', '李老师', 'li@homework.com', '13800000003', 1, 1),
('teacher003', 'e10adc3949ba59abbe56e057f20f883e', '王老师', 'wang@homework.com', '13800000004', 1, 1),
('teacher004', 'e10adc3949ba59abbe56e057f20f883e', '刘老师', 'liu@homework.com', '13800000005', 1, 1),
('teacher005', 'e10adc3949ba59abbe56e057f20f883e', '陈老师', 'chen@homework.com', '13800000006', 1, 1);

-- 插入学生
INSERT INTO sys_user (username, password, real_name, email, phone, role, status) VALUES
('student001', 'e10adc3949ba59abbe56e057f20f883e', '张三', 'zhangsan@homework.com', '13900000001', 0, 1),
('student002', 'e10adc3949ba59abbe56e057f20f883e', '李四', 'lisi@homework.com', '13900000002', 0, 1),
('student003', 'e10adc3949ba59abbe56e057f20f883e', '王五', 'wangwu@homework.com', '13900000003', 0, 1),
('student004', 'e10adc3949ba59abbe56e057f20f883e', '赵六', 'zhaoliu@homework.com', '13900000004', 0, 1),
('student005', 'e10adc3949ba59abbe56e057f20f883e', '钱七', 'qianqi@homework.com', '13900000005', 0, 1),
('student006', 'e10adc3949ba59abbe56e057f20f883e', '孙八', 'sunba@homework.com', '13900000006', 0, 1),
('student007', 'e10adc3949ba59abbe56e057f20f883e', '周九', 'zhoujiu@homework.com', '13900000007', 0, 1),
('student008', 'e10adc3949ba59abbe56e057f20f883e', '吴十', 'wushi@homework.com', '13900000008', 0, 1),
('student009', 'e10adc3949ba59abbe56e057f20f883e', '郑十一', 'zheng11@homework.com', '13900000009', 0, 1),
('student010', 'e10adc3949ba59abbe56e057f20f883e', '王十二', 'wang12@homework.com', '13900000010', 0, 1);

-- 插入课程
INSERT INTO sys_course (course_name, course_code, description, teacher_id, status) VALUES
('Java程序设计', 'CS101', 'Java编程基础课程，面向对象程序设计入门', 2, 1),
('数据结构与算法', 'CS102', '数据结构与算法分析，包括线性表、树、图等', 3, 1),
('数据库原理', 'CS103', '数据库系统原理，SQL语言与数据库设计', 4, 1),
('计算机网络', 'CS104', '计算机网络基础，TCP/IP协议栈', 5, 1),
('操作系统', 'CS105', '操作系统原理，进程管理与内存管理', 6, 1),
('软件工程', 'CS106', '软件工程方法论，软件开发流程', 2, 1),
('Python编程', 'CS107', 'Python语言基础与应用开发', 3, 1),
('Web前端开发', 'CS108', 'HTML、CSS、JavaScript前端技术', 4, 1);

-- 插入选课记录
INSERT INTO sys_student_course (student_id, course_id, status) VALUES
(7, 1, 1), (7, 2, 1), (7, 3, 1),
(8, 1, 1), (8, 2, 1), (8, 4, 1),
(9, 2, 1), (9, 3, 1), (9, 5, 1),
(10, 1, 1), (10, 3, 1), (10, 6, 1),
(11, 4, 1), (11, 5, 1), (11, 7, 1),
(12, 2, 1), (12, 6, 1), (12, 8, 1),
(13, 1, 1), (13, 7, 1), (13, 8, 1),
(14, 3, 1), (14, 4, 1), (14, 5, 1),
(15, 2, 1), (15, 5, 1), (15, 6, 1),
(16, 1, 1), (16, 4, 1), (16, 7, 1);

-- 插入作业
INSERT INTO sys_homework (title, description, course_id, teacher_id, total_score, question_count, questions, answer_key, start_time, end_time, status) VALUES
('Java基础语法练习', '完成Java基本语法练习题，包括变量、数据类型、运算符等', 1, 2, 100, 5, '[{"type":"choice","question":"Java中int类型占用几个字节？","options":["2","4","8","16"],"score":20},{"type":"short","question":"简述Java中==和equals的区别","score":20},{"type":"code","question":"编写一个Java程序，计算1到100的和","score":30},{"type":"choice","question":"以下哪个不是Java的基本数据类型？","options":["int","String","boolean","double"],"score":15},{"type":"short","question":"什么是Java的多态？举例说明","score":15}]', '参考答案：1.B 2.==比较引用，equals比较内容 3.循环求和代码 4.B 5.多态定义和示例', '2024-01-01 00:00:00', '2024-12-31 23:59:59', 1),
('数据结构作业一', '线性表的基本操作实现', 2, 3, 100, 4, '[{"type":"short","question":"简述顺序表和链表的区别","score":25},{"type":"code","question":"实现单链表的插入操作","score":30},{"type":"short","question":"什么是栈？栈有什么特点？","score":20},{"type":"code","question":"实现一个简单的队列","score":25}]', '参考答案：1.存储方式不同 2.链表插入代码 3.栈是后进先出 4.队列实现代码', '2024-01-05 00:00:00', '2024-12-31 23:59:59', 1),
('SQL基础练习', '数据库查询语句练习', 3, 4, 100, 5, '[{"type":"short","question":"SQL中SELECT语句的基本格式是什么？","score":20},{"type":"code","question":"编写SQL查询所有学生信息","score":20},{"type":"short","question":"什么是主键？主键有什么特点？","score":20},{"type":"code","question":"编写SQL实现多表联查","score":20},{"type":"short","question":"简述数据库事务的ACID特性","score":20}]', '参考答案：1.SELECT格式 2.SELECT语句 3.主键定义 4.JOIN语句 5.ACID解释', '2024-01-10 00:00:00', '2024-12-31 23:59:59', 1),
('网络协议分析', 'TCP/IP协议分析作业', 4, 5, 100, 4, '[{"type":"short","question":"TCP三次握手的过程是什么？","score":30},{"type":"short","question":"UDP和TCP有什么区别？","score":25},{"type":"short","question":"什么是HTTP协议？HTTP有哪些请求方法？","score":25},{"type":"short","question":"简述OSI七层模型","score":20}]', '参考答案：1.SYN,SYN-ACK,ACK 2.连接与无连接 3.HTTP定义和GET/POST等 4.七层说明', '2024-01-15 00:00:00', '2024-12-31 23:59:59', 1),
('操作系统进程管理', '进程与线程相关练习', 5, 6, 100, 5, '[{"type":"short","question":"什么是进程？进程和程序有什么区别？","score":20},{"type":"short","question":"进程有哪几种状态？","score":20},{"type":"short","question":"什么是死锁？死锁产生的条件是什么？","score":25},{"type":"short","question":"线程和进程有什么区别？","score":20},{"type":"short","question":"简述常见的进程调度算法","score":15}]', '参考答案：1.进程定义 2.就绪、运行、阻塞 3.死锁定义和四个条件 4.区别说明 5.FCFS、SJF等', '2024-01-20 00:00:00', '2024-12-31 23:59:59', 1),
('软件工程文档编写', '需求分析与设计文档', 6, 2, 100, 3, '[{"type":"short","question":"什么是软件生命周期？","score":30},{"type":"short","question":"简述敏捷开发的核心思想","score":35},{"type":"short","question":"什么是UML？常用的UML图有哪些？","score":35}]', '参考答案：1.生命周期阶段 2.敏捷宣言和原则 3.UML定义和常用图', '2024-01-25 00:00:00', '2024-12-31 23:59:59', 1);

-- 插入作业提交
INSERT INTO sys_submission (homework_id, student_id, content, score, feedback, status, ai_analysis, submit_time, grade_time) VALUES
(1, 7, '1.B 2.==比较的是引用地址，equals比较的是内容值 3.int sum=0; for(int i=1;i<=100;i++) sum+=i; 4.B 5.多态是指同一操作作用于不同对象产生不同结果', 85, '回答基本正确，代码实现正确，多态解释可以更详细', 1, 'AI分析：答案完整度较高，代码正确', '2024-02-01 10:30:00', '2024-02-02 14:00:00'),
(1, 8, '1.C 2.==比较值，equals比较对象 3.代码略 4.B 5.多态就是多种形态', 70, '部分答案有误，需要加强基础学习', 1, 'AI分析：部分答案正确，需要改进', '2024-02-01 11:00:00', '2024-02-02 15:00:00'),
(1, 9, '1.B 2.==比较引用，equals比较内容 3.int sum = (1+100)*100/2; 4.B 5.多态是面向对象特性之一', 90, '回答优秀，思路清晰', 1, 'AI分析：答案准确完整', '2024-02-01 09:00:00', '2024-02-02 10:00:00'),
(2, 7, '1.顺序表连续存储，链表离散存储 2.链表插入代码实现 3.栈是后进先出的数据结构 4.队列实现代码', 80, '回答良好，代码实现正确', 1, 'AI分析：基本正确', '2024-02-05 10:00:00', '2024-02-06 14:00:00'),
(2, 8, '1.存储方式不同 2.插入操作代码 3.栈的特点 4.队列代码', 75, '回答基本正确，部分细节需要完善', 1, 'AI分析：答案基本正确', '2024-02-05 11:00:00', '2024-02-06 15:00:00'),
(3, 10, '1.SELECT * FROM table; 2.SELECT * FROM student; 3.主键是唯一标识 4.JOIN查询 5.ACID是原子性、一致性、隔离性、持久性', 88, '回答很好，概念清晰', 1, 'AI分析：答案准确', '2024-02-10 10:00:00', '2024-02-11 14:00:00'),
(4, 11, '1.SYN,SYN-ACK,ACK三次握手 2.TCP面向连接，UDP无连接 3.HTTP是超文本传输协议 4.OSI七层模型', 92, '回答优秀，理解深刻', 1, 'AI分析：答案完整准确', '2024-02-15 10:00:00', '2024-02-16 14:00:00'),
(5, 12, '1.进程是程序执行实例 2.就绪、运行、阻塞 3.死锁是循环等待 4.线程是轻量级进程 5.FCFS、SJF等', 78, '回答良好，部分概念需要深化', 1, 'AI分析：基本正确', '2024-02-20 10:00:00', '2024-02-21 14:00:00');

-- 插入公告
INSERT INTO sys_notice (title, content, publisher_id, type, status, publish_time) VALUES
('系统上线公告', '智能作业批改系统正式上线，欢迎使用！本系统支持作业发布、在线提交、智能批改等功能。', 1, 1, 1, '2024-01-01 09:00:00'),
('使用指南', '请各位师生仔细阅读系统使用手册，熟悉各项功能操作。如有问题请联系管理员。', 1, 0, 1, '2024-01-02 10:00:00'),
('作业提交提醒', '请同学们按时提交作业，逾期将无法提交。如有特殊情况请提前与任课教师联系。', 1, 1, 1, '2024-01-03 08:00:00'),
('系统维护通知', '系统将于每周日凌晨2:00-4:00进行例行维护，届时系统将暂停服务。', 1, 0, 1, '2024-01-04 09:00:00'),
('新功能上线', 'AI智能批改功能已上线，支持主观题智能评分和反馈，欢迎体验！', 1, 1, 1, '2024-01-05 10:00:00');
