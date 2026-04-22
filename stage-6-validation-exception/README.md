# 阶段6：参数校验与全局异常处理

## 核心概念讲解
### 1. 参数校验
使用`spring-boot-starter-validation`依赖实现声明式参数校验，只需要在DTO字段上添加校验注解，在Controller接口参数上添加`@Valid`注解，就会自动校验参数，校验失败抛出`MethodArgumentNotValidException`异常。
- 好处：不需要在业务代码里写大量的if判断校验参数，代码更简洁，校验逻辑和业务逻辑解耦。

### 2. 全局异常处理
使用`@RestControllerAdvice`注解实现全局异常捕获，所有Controller层抛出的异常都会被这里的方法捕获，统一返回标准的响应格式，避免把服务器的敏感信息（比如异常栈）返回给前端。
- 支持捕获的异常类型：
  - `MethodArgumentNotValidException`：参数校验失败异常，返回每个字段的错误信息
  - `BusinessException`：自定义业务异常，返回自定义错误码和消息
  - `Exception`：兜底异常，返回通用的系统错误提示

### 3. 统一响应结构
所有接口都返回统一的JSON格式，方便前端统一处理：
```json
{
  "code": 200, // 状态码：200成功，400参数错误，401未登录，403无权限，404资源不存在，500服务器错误
  "message": "操作成功", // 提示消息
  "data": {}, // 响应数据
  "success": true // 是否成功
}
```

## 项目结构
```
stage-6-validation-exception/
├── pom.xml # Maven配置，引入validation依赖
├── src/main/java/com/learn/
│   ├── ValidationApplication.java # 启动类
│   ├── common/
│   │   └── Result.java # 统一API响应结构
│   ├── controller/
│   │   └── UserController.java # 用户接口层
│   ├── service/
│   │   └── UserService.java # 用户业务层，业务逻辑和业务校验
│   ├── repository/
│   │   └── UserRepository.java # 数据访问层
│   ├── entity/
│   │   └── User.java # 用户实体类
│   ├── dto/ # 数据传输对象
│   │   ├── CreateUserRequest.java # 创建用户请求DTO，带校验注解
│   │   ├── UpdateUserRequest.java # 更新用户请求DTO，带校验注解
│   │   └── UserResponse.java # 用户响应DTO
│   └── exception/ # 异常处理
│       ├── BusinessException.java # 自定义业务异常
│       └── GlobalExceptionHandler.java # 全局异常处理器
└── src/main/resources/
    └── application.yml # 配置文件
```

## 常用校验注解说明
| 注解 | 作用 | 示例 |
|------|------|------|
| @NotBlank | 字符串不能为null、空串、全是空白字符 | @NotBlank(message = "用户名不能为空") |
| @NotNull | 不能为null，用于包装类型（Integer、Long等） | @NotNull(message = "年龄不能为空") |
| @Size | 字符串长度、集合大小范围 | @Size(min = 2, max = 20, message = "用户名长度必须在2-20之间") |
| @Min | 数字最小值 | @Min(value = 1, message = "年龄不能小于1岁") |
| @Max | 数字最大值 | @Max(value = 120, message = "年龄不能超过120岁") |
| @Email | 邮箱格式校验 | @Email(message = "邮箱格式不正确") |
| @Pattern | 正则表达式校验 | @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确") |

## 前端对照表
| 前端概念 | Spring Boot对应 | 说明 |
|----------|-----------------|------|
| 前端表单校验 | 后端参数校验 | 前端校验是为了用户体验，后端校验是为了安全，防止非法请求绕过前端 |
| 前端响应拦截器统一处理错误 | 全局异常处理器 | 统一处理所有异常，返回统一格式的错误提示 |
| TypeScript接口定义 | DTO类 | 定义接口的请求和响应参数格式 |
| Axios响应拦截器统一处理响应格式 | 统一响应结构 | 所有接口返回相同格式的响应，方便前端处理 |

## 接口列表
| 接口地址 | 请求方法 | 说明 |
|----------|----------|------|
| /api/users | POST | 创建用户，参数需要符合校验规则 |
| /api/users | GET | 查询所有用户列表 |
| /api/users/{id} | GET | 根据ID查询用户 |
| /api/users | PUT | 更新用户，参数需要符合校验规则 |
| /api/users/{id} | DELETE | 删除用户 |

## 运行命令
```bash
# 启动项目，端口8084
mvn spring-boot:run

# 打包成可执行jar包
mvn package

# 运行jar包
java -jar target/stage-6-validation-exception-1.0.0-SNAPSHOT.jar
```

## 测试场景示例
### 1. 参数校验失败场景（返回400错误和每个字段的错误信息）
```bash
curl -X POST http://localhost:8084/api/users -H "Content-Type: application/json" -d '{"username":"张","password":"12345","age":150,"email":"zhangsan","phone":"123"}'
```
返回：
```json
{
  "code": 400,
  "message": "参数校验失败",
  "data": {
    "password": "密码长度必须在6-20个字符之间",
    "phone": "手机号格式不正确",
    "age": "年龄不能超过120岁",
    "email": "邮箱格式不正确",
    "username": "用户名长度必须在2-20个字符之间"
  },
  "success": false
}
```

### 2. 业务异常场景（用户名已存在，返回400错误）
```bash
curl -X POST http://localhost:8084/api/users -H "Content-Type: application/json" -d '{"username":"张三","password":"123456","age":25,"email":"lisi@example.com","phone":"13800138001"}'
```
返回：
```json
{"code":400,"message":"用户名已存在","data":null,"success":false}
```

### 3. 资源不存在场景（查询不存在的用户ID，返回404错误）
```bash
curl http://localhost:8084/api/users/999
```
返回：
```json
{"code":404,"message":"用户不存在","data":null,"success":false}
```

### 4. 正常创建用户场景（返回200和用户信息）
```bash
curl -X POST http://localhost:8084/api/users -H "Content-Type: application/json" -d '{"username":"张三","password":"123456","age":25,"email":"zhangsan@example.com","phone":"13800138000"}'
```
返回：
```json
{
  "code":200,
  "message":"创建成功",
  "data":{
    "id":1,
    "username":"张三",
    "age":25,
    "email":"zhangsan@example.com",
    "phone":"13800138000",
    "createTime":"2026-04-22T17:57:54.870552",
    "updateTime":"2026-04-22T17:57:54.87058"
  },
  "success":true
}
```

## H2数据库控制台
访问地址：http://localhost:8084/h2-console
连接配置：
- JDBC URL：jdbc:h2:mem:testdb
- 用户名：sa
- 密码：空
