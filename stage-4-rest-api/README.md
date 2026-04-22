# 阶段4：RESTful API开发与分层架构

## 项目结构
```
stage-4-rest-api/
├── pom.xml
├── src/main/java/com/learn/
│   ├── RestApiApplication.java       # 启动类
│   ├── common/
│   │   └── Result.java               # 统一API响应结构
│   ├── controller/
│   │   └── UserController.java       # 接口层/控制层
│   ├── service/
│   │   └── UserService.java          # 业务逻辑层
│   ├── entity/
│   │   └── User.java                 # 实体类
│   ├── dto/
│   │   ├── CreateUserRequest.java    # 创建用户请求DTO
│   │   ├── UpdateUserRequest.java    # 修改用户请求DTO
│   │   └── UserResponse.java         # 用户响应DTO
│   └── exception/
│       ├── BusinessException.java    # 自定义业务异常
│       └── GlobalExceptionHandler.java # 全局异常处理器
└── src/main/resources/
    └── application.yml               # 配置文件
```

## 核心知识点

### 1. RESTful API规范
RESTful是一种API设计风格，核心是用HTTP方法表示操作：
| HTTP方法 | 操作 | 示例 | 说明 |
|----------|------|------|------|
| GET | 查询 | GET /api/users | 查询用户列表 |
| GET | 查询 | GET /api/users/{id} | 查询单个用户 |
| POST | 创建 | POST /api/users | 创建用户 |
| PUT | 修改 | PUT /api/users | 修改用户 |
| DELETE | 删除 | DELETE /api/users/{id} | 删除用户 |

规范要点：
- 路径使用名词，不要使用动词，比如 `/api/users` 而不是 `/api/getUser`
- 用HTTP状态码表示请求结果：200成功，400参数错误，404资源不存在，500服务器错误
- 请求和响应使用JSON格式
- 接口无状态，每个请求都包含所有需要的信息

### 2. 三层架构
我们的项目采用经典的三层架构，职责分离，易于维护：
| 层级 | 职责 | 对应类 |
|------|------|--------|
| Controller层/接口层 | 接收HTTP请求，参数校验，调用Service层，返回响应 | UserController |
| Service层/业务层 | 处理业务逻辑，参数校验，调用Dao层 | UserService |
| Dao层/数据访问层 | 与数据库交互，CRUD操作 | 本阶段用Map模拟，后面阶段会集成MyBatis/JPA |

#### DTO模式
DTO（Data Transfer Object）是数据传输对象，用于不同层之间的数据传递：
- 请求DTO：`CreateUserRequest`、`UpdateUserRequest`，接收前端传的参数，做参数校验
- 响应DTO：`UserResponse`，返回给前端的数据，隐藏敏感字段，裁剪不需要的字段
- 好处：解耦，前后端分离，避免直接暴露数据库实体，灵活定制返回内容

### 3. 统一响应结构
所有接口都返回统一的JSON格式，方便前端处理：
```json
{
  "code": 200,        // 状态码：200成功，其他失败
  "message": "操作成功", // 提示信息
  "data": {},         // 响应数据
  "success": true     // 是否成功
}
```
前端可以统一处理所有接口的响应，比如成功提示、失败提示、登录过期跳转等。

### 4. 全局异常处理
用`@RestControllerAdvice` + `@ExceptionHandler`实现全局异常捕获，所有异常都统一返回Result结构：
- 参数校验异常：返回400状态码和每个字段的错误信息
- 业务异常：返回自定义状态码和错误信息
- 系统异常：返回500状态码和通用提示，同时打印日志

好处：不需要在每个Controller方法里try-catch，统一处理异常，响应格式一致。

### 5. 参数校验
用`spring-boot-starter-validation`实现声明式参数校验，只需要在DTO字段上加注解：
| 注解 | 说明 |
|------|------|
| @NotBlank | 字符串不能为null、空串、空白串 |
| @NotNull | 不能为null |
| @Min/@Max | 数字大小范围 |
| @Email | 邮箱格式校验 |
| @Size | 字符串长度、集合大小范围 |

在Controller方法参数上加`@Valid`注解，就会自动校验参数，校验失败会抛出异常，由全局异常处理器处理。

## 前端对照
| 后端概念 | 前端对应 | 说明 |
|----------|----------|------|
| Controller层 | 后端API接口 | 前端调用的接口 |
| DTO | 接口的请求参数和响应类型 | TypeScript里定义的interface |
| 统一响应结构 | 前端封装的axios响应拦截器 | 统一处理接口返回 |
| 全局异常处理 | 前端的响应拦截器统一处理错误 | 统一提示错误信息 |
| 参数校验 | 前端表单校验 | 后端也需要校验，避免非法请求绕过前端 |

## 接口列表
| 接口 | 方法 | 说明 |
|------|------|------|
| /api/users | POST | 创建用户 |
| /api/users | GET | 查询用户列表 |
| /api/users/{id} | GET | 查询单个用户 |
| /api/users | PUT | 修改用户 |
| /api/users/{id} | DELETE | 删除用户 |

## 运行命令
```bash
# 启动项目
mvn spring-boot:run

# 打包
mvn package

# 运行打包后的jar包
java -jar target/stage-4-rest-api-1.0.0-SNAPSHOT.jar
```

## 测试示例
### 创建用户
```bash
curl -X POST http://localhost:8082/api/users -H "Content-Type: application/json" -d '{"username":"张三","age":20,"email":"zhangsan@example.com"}'
```

### 查询用户列表
```bash
curl http://localhost:8082/api/users
```

### 测试参数校验
```bash
curl -X POST http://localhost:8082/api/users -H "Content-Type: application/json" -d '{"username":"张","age":150,"email":"zhangsan"}'
```
返回：
```json
{"code":400,"message":"参数校验失败","data":{"email":"邮箱格式不正确","age":"年龄不能大于120","username":"用户名长度必须在2-20之间"},"success":false}
```

## 下一步
接下来我们会学习数据库访问，集成MyBatis/ Spring Data JPA，实现真正的数据库CRUD操作。
