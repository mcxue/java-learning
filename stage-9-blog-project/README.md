# 博客 API 项目

这是一个使用 Spring Boot 3 构建的完整博客后端 API 项目，综合了前面 8 个阶段所学的知识。

## 技术栈

- Spring Boot 3.2.5
- Spring Data JPA
- Spring Security + JWT
- H2 内存数据库
- Lombok
- Validation

## 功能模块

### 1. 用户模块 (/auth)
- 用户注册
- 用户登录
- 获取用户信息

### 2. 分类模块 (/categories)
- 获取所有分类
- 获取单个分类
- 创建分类 (管理员)
- 更新分类 (管理员)
- 删除分类 (管理员)

### 3. 文章模块 (/posts)
- 获取已发布文章列表 (分页)
- 按分类获取文章 (分页)
- 按作者获取文章 (分页)
- 获取文章详情 (自动增加浏览量)
- 创建文章 (需登录)
- 更新文章 (作者或管理员)
- 删除文章 (作者或管理员)
- 点赞文章

### 4. 评论模块 (/posts/{postId}/comments)
- 获取文章评论 (分页)
- 发表评论 (需登录)
- 删除评论 (作者或管理员)
- 点赞评论

## 快速开始

### 运行项目

```bash
cd stage-9-blog-project
mvn spring-boot:run
```

### 访问 H2 控制台

打开浏览器访问: http://localhost:8080/h2-console

连接信息:
- JDBC URL: `jdbc:h2:mem:blogdb`
- 用户名: `sa`
- 密码: (留空)

## API 使用示例

### 1. 注册用户

```bash
POST http://localhost:8080/auth/register
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123",
  "email": "test@example.com",
  "nickname": "测试用户"
}
```

### 2. 登录

```bash
POST http://localhost:8080/auth/login
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123"
}
```

响应会返回 JWT token，后续请求需要在 header 中携带:

```
Authorization: Bearer <token>
```

### 3. 创建文章

```bash
POST http://localhost:8080/posts
Content-Type: application/json
Authorization: Bearer <token>

{
  "title": "我的第一篇文章",
  "content": "这是文章内容...",
  "summary": "这是文章摘要",
  "published": true
}
```

### 4. 获取文章列表

```bash
GET http://localhost:8080/posts?page=0&size=10
```

## 项目结构

```
stage-9-blog-project/
├── src/main/java/com/learn/blog/
│   ├── BlogApplication.java          # 主启动类
│   ├── common/                       # 公共类
│   │   ├── ApiResponse.java
│   │   └── PageResult.java
│   ├── config/                       # 配置类
│   │   └── SecurityConfig.java
│   ├── exception/                    # 异常处理
│   │   ├── BusinessException.java
│   │   └── GlobalExceptionHandler.java
│   ├── security/                     # 安全相关
│   │   ├── JwtAuthFilter.java
│   │   └── JwtTokenProvider.java
│   ├── user/                         # 用户模块
│   ├── category/                     # 分类模块
│   ├── post/                         # 文章模块
│   └── comment/                      # 评论模块
└── src/main/resources/
    └── application.yml
```

## 学习要点

1. **Spring Boot 自动配置**: 理解 Spring Boot 的自动配置原理
2. **JPA 实体映射**: 掌握 @Entity、@ManyToOne、@OneToMany 等注解
3. **JWT 认证**: 理解 JWT 的生成、验证和过滤器链
4. **参数校验**: 使用 @Valid 和校验注解进行请求参数验证
5. **全局异常处理**: 统一处理应用中的各种异常
6. **分层架构**: Controller -> Service -> Repository 分层设计
7. **分页查询**: 使用 Spring Data JPA 进行分页查询
