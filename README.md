# 在线判题系统后端

### 项目介绍

这是一个基于Spring Boot 2的在线判题系统后端项目，提供了用户管理、题目管理和代码提交判题等功能。项目整合了常用的开发工具和框架，提供了快速开始的开发环境。

### 项目功能

- 用户管理：用户注册、登录、个人信息管理
- 题目管理：题目的增删改查、标签分类
- 代码提交：用户提交代码并获取判题结果
- 全局响应类封装
- 响应工具类封装
- 全局异常处理封装
- 全局跨域配置

### 主流框架

- **Spring Boot版本**: 2.7.2
- **Spring MVC**
- **MyBatis + MyBatis Plus**
- **Java版本**: 1.8
- **构建工具**: Maven
- **数据库**: MySQL
- **缓存**: Redis
- **搜索引擎**: Elasticsearch
- **API文档**: Knife4j

### 数据存储

- **MySQL** - 存储用户信息、题目信息、提交记录等
- **Redis** - 缓存和会话管理
- **Elasticsearch** - 全文搜索

### 工具类

- **Hutool 5.8.8** - 丰富的Java工具包，包含日期、加密、文件等常用功能
- **Lombok** - 通过注解简化Java代码，减少样板代码

### 访问API文档
启动后，可以通过以下地址访问自动生成的API文档：
```
http://localhost:8123/api/doc.html
```

## 项目结构

```
src/
├── main/
│   ├── java/           # Java源代码
│   │   └── com/proj/ojbackend/
│   │       ├── controller/  # 控制器层
│   │       ├── service/     # 服务层
│   │       ├── mapper/      # 数据访问层
│   │       ├── model/       # 实体类
│   │       ├── config/      # 配置类
│   │       └── OjbackendApplication.java  # 应用启动类
│   └── resources/      # 资源文件
│       ├── application.yml  # 配置文件
│       └── mapper/          # MyBatis映射文件
└── test/               # 测试代码
```

### 数据库设计

项目包含以下主要数据表：

- **user表**：存储用户信息，包括账号、密码、昵称、头像等
- **question表**：存储题目信息，包括标题、内容、标签、答案等
- **question_submit表**：存储代码提交记录，包括代码、语言、判题状态等

### 快速开始

1. 确保已安装Java 1.8、Maven和MySQL
2. 创建数据库并导入`sql/create_table.sql`中的表结构
3. 修改`application.yml`中的数据库连接信息
4. 运行`mvn spring-boot:run`启动项目
5. 访问API文档地址查看接口

## 参考文档

- [Spring Boot官方文档](https://docs.spring.io/spring-boot/docs/2.7.2/reference/html/)
- [MyBatis-Plus文档](https://baomidou.com/getting-started/)
- [Hutool文档](https://doc.hutool.cn/pages/index/)
- [Knife4j文档](https://doc.xiaominfo.com/docs/quick-start)
- [Maven官方文档](https://maven.apache.org/guides/index.html)

