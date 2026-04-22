# Java & Spring Boot 学习计划

> 面向前端开发工程师，从零到能独立开发 REST API

---

## 学习路线总览

| 阶段 | 主题 | 核心目标 |
|------|------|----------|
| 1 | Java 语言基础 | 掌握 Java 语法与面向对象思想 |
| 2 | 构建工具与项目结构 | 理解 Maven 项目管理与标准目录结构 |
| 3 | Spring Boot 入门 | 理解 IoC / DI，跑通第一个 API |
| 4 | REST API 开发 | 独立设计并实现 CRUD 接口 |
| 5 | 数据库访问 | 使用 Spring Data JPA 操作数据库 |
| 6 | 参数校验与异常处理 | 编写健壮的 API |
| 7 | 测试 | 单元测试与集成测试 |
| 8 | 安全与认证 | Spring Security + JWT |
| 9 | 项目实战 | 综合运用，完成一个完整后端项目 |

---

## 阶段 1：Java 语言基础

### 学习目标
- 理解 Java 的编译运行机制（JDK / JVM / JRE）
- 掌握基本语法：变量、数据类型、运算符、控制流
- 理解面向对象：类、对象、继承、接口、多态
- 熟悉常用集合：List、Map、Set
- 理解异常处理机制
- 了解 Java 8+ 特性：Lambda、Stream API

### 对照前端理解
| 前端概念 | Java 对应 |
|----------|-----------|
| `const/let/var` | `final` / 声明类型 |
| `class` (ES6) | `class`（Java 原生，更严格） |
| `interface` (TS) | `interface`（Java 强制实现） |
| `Array` | `List` / `ArrayList` |
| `Object` / `Map` | `Map` / `HashMap` |
| `Promise` | `CompletableFuture` |
| `arrow function` | `Lambda 表达式` |
| `Array.map/filter` | `Stream API` |

### 练习代码目录
```
stage-1-java-basics/
├── src/main/java/com/learn/
│   ├── basics/          # 基础语法
│   ├── oop/             # 面向对象
│   ├── collection/      # 集合框架
│   └── stream/          # Stream & Lambda
```

---

## 阶段 2：构建工具与项目结构

### 学习目标
- 理解 Maven 的作用（类比 npm）
- 掌握 `pom.xml` 核心配置（类比 `package.json`）
- 理解标准目录结构约定
- 了解依赖管理与生命周期

### 对照前端理解
| 前端概念 | Java 对应 |
|----------|-----------|
| `npm / yarn / pnpm` | `Maven / Gradle` |
| `package.json` | `pom.xml` |
| `node_modules` | 本地 Maven 仓库 (`~/.m2`) |
| `npm install` | `mvn install` |
| `npm run build` | `mvn package` |
| `npm run dev` | `mvn spring-boot:run` |

### 练习代码目录
```
stage-2-maven-project/
├── pom.xml
├── src/
│   ├── main/java/com/learn/
│   ├── main/resources/
│   └── test/java/com/learn/
```

---

## 阶段 3：Spring Boot 入门

### 学习目标
- 理解 Spring 框架核心概念：IoC（控制反转）与 DI（依赖注入）
- 理解注解驱动开发模式
- 使用 Spring Initializr 创建项目
- 理解自动配置原理
- 跑通第一个 Hello World API

### 对照前端理解
| 前端概念 | Spring Boot 对应 |
|----------|-----------------|
| React 组件 | Spring Bean（`@Component`） |
| `useContext` / Provider | 依赖注入（`@Autowired`） |
| 中间件 | Filter / Interceptor |
| `.env` 配置 | `application.yml` |
| `create-react-app` | Spring Initializr |
| Express 路由 | `@RestController` + `@GetMapping` |

### 练习代码目录
```
stage-3-spring-boot-hello/
├── pom.xml
├── src/main/java/com/learn/
│   ├── HelloApplication.java
│   └── controller/HelloController.java
└── src/main/resources/application.yml
```

---

## 阶段 4：REST API 开发

### 学习目标
- 掌握 RESTful API 设计规范
- 熟练使用 `@RestController`、`@RequestMapping` 系列注解
- 理解请求参数绑定：`@PathVariable`、`@RequestParam`、`@RequestBody`
- 理解响应封装与 HTTP 状态码
- 使用 Postman / curl 测试接口

### 对照前端理解
| 前端概念 | Spring Boot 对应 |
|----------|-----------------|
| `fetch('/api/users')` | `@GetMapping("/api/users")` |
| `fetch(url, { method: 'POST', body })` | `@PostMapping` + `@RequestBody` |
| `axios.put(url, data)` | `@PutMapping` + `@RequestBody` |
| `axios.delete(url)` | `@DeleteMapping` |
| JSON 响应 | 自动序列化（Jackson） |

### 练习代码目录
```
stage-4-rest-api/
├── src/main/java/com/learn/
│   ├── controller/UserController.java
│   ├── model/User.java
│   ├── dto/UserRequest.java
│   ├── dto/UserResponse.java
│   └── service/UserService.java
```

---

## 阶段 5：数据库访问

### 学习目标
- 理解 ORM 概念，对比前端数据建模
- 使用 Spring Data JPA 操作数据库
- 定义 Entity 与 Repository
- 掌握常用查询方式：方法命名查询、`@Query`
- 理解数据库迁移（Flyway / Liquibase）
- 使用 H2 内存数据库做开发测试

### 对照前端理解
| 前端概念 | Java 对应 |
|----------|-----------|
| 数据模型（TS interface） | Entity（`@Entity`） |
| API 调用层 | Repository（`@Repository`） |
| `localStorage` | 数据库（H2 / MySQL） |
| Prisma / TypeORM | Spring Data JPA |

### 练习代码目录
```
stage-5-database/
├── src/main/java/com/learn/
│   ├── entity/User.java
│   ├── repository/UserRepository.java
│   ├── service/UserService.java
│   └── controller/UserController.java
├── src/main/resources/
│   ├── application.yml
│   └── db/migration/        # Flyway 迁移脚本
```

---

## 阶段 6：参数校验与异常处理

### 学习目标
- 使用 `spring-boot-starter-validation` 校验请求参数
- 掌握常用校验注解：`@NotNull`、`@Size`、`@Email`、`@Pattern`
- 统一异常处理：`@ControllerAdvice` + `@ExceptionHandler`
- 设计统一的 API 响应格式

### 对照前端理解
| 前端概念 | Java 对应 |
|----------|-----------|
| `zod` / `yup` 校验 | `@Valid` + Bean Validation |
| `try/catch` 全局错误 | `@ControllerAdvice` |
| 表单错误提示 | `BindingResult` / `FieldError` |
| 统一 Toast 提示 | 统一响应封装 `ApiResponse<T>` |

### 练习代码目录
```
stage-6-validation-exception/
├── src/main/java/com/learn/
│   ├── dto/UserRequest.java       # 含校验注解
│   ├── exception/GlobalExceptionHandler.java
│   ├── exception/BusinessException.java
│   └── common/ApiResponse.java    # 统一响应
```

---

## 阶段 7：测试

### 学习目标
- 理解 Java 测试体系：JUnit 5 + Mockito + Spring Boot Test
- 编写单元测试（Service 层）
- 编写集成测试（Controller 层，MockMvc）
- 使用 `@MockBean` 模拟依赖
- 理解测试生命周期与常用注解

### 对照前端理解
| 前端概念 | Java 对应 |
|----------|-----------|
| Jest / Vitest | JUnit 5 |
| `vi.mock()` | `@MockBean` / Mockito |
| `@testing-library/react` | MockMvc |
| `describe / it` | `@Test` |
| `beforeEach` | `@BeforeEach` |
| 覆盖率 Istanbul | JaCoCo |

### 练习代码目录
```
stage-7-testing/
├── src/test/java/com/learn/
│   ├── service/UserServiceTest.java       # 单元测试
│   └── controller/UserControllerTest.java # 集成测试
```

---

## 阶段 8：安全与认证

### 学习目标
- 理解 Spring Security 核心概念
- 实现 JWT 认证流程（登录 → 获取 Token → 携带 Token 访问）
- 理解过滤器链
- 实现基于角色的权限控制
- 密码加密存储（BCrypt）

### 对照前端理解
| 前端概念 | Java 对应 |
|----------|-----------|
| `localStorage.setItem('token')` | JWT 生成与验证 |
| `axios.interceptors` | Spring Security Filter Chain |
| 路由守卫 | `@PreAuthorize` / `hasRole()` |
| 登录页 | `/auth/login` 接口 |
| `bcryptjs` | `BCryptPasswordEncoder` |

### 练习代码目录
```
stage-8-security/
├── src/main/java/com/learn/
│   ├── security/
│   │   ├── JwtTokenProvider.java
│   │   ├── JwtAuthFilter.java
│   │   └── SecurityConfig.java
│   ├── controller/AuthController.java
│   └── entity/User.java
```

---

## 阶段 9：项目实战

### 学习目标
- 综合运用前面所学，完成一个完整的后端项目
- 项目选题：**个人博客后端 API**
- 功能模块：用户注册登录、文章 CRUD、分类管理、评论系统
- 技术栈：Spring Boot + JPA + MySQL + JWT + Validation + 全局异常处理

### 项目结构
```
stage-9-blog-project/
├── pom.xml
├── src/main/java/com/learn/blog/
│   ├── BlogApplication.java
│   ├── common/
│   │   ├── ApiResponse.java
│   │   └── PageResult.java
│   ├── config/
│   │   └── SecurityConfig.java
│   ├── security/
│   │   ├── JwtTokenProvider.java
│   │   └── JwtAuthFilter.java
│   ├── exception/
│   │   ├── BusinessException.java
│   │   └── GlobalExceptionHandler.java
│   ├── user/
│   │   ├── entity/User.java
│   │   ├── repository/UserRepository.java
│   │   ├── service/UserService.java
│   │   ├── controller/UserController.java
│   │   └── dto/
│   ├── post/
│   │   ├── entity/Post.java
│   │   ├── repository/PostRepository.java
│   │   ├── service/PostService.java
│   │   ├── controller/PostController.java
│   │   └── dto/
│   ├── category/
│   │   ├── entity/Category.java
│   │   ├── repository/CategoryRepository.java
│   │   ├── service/CategoryService.java
│   │   └── controller/CategoryController.java
│   └── comment/
│       ├── entity/Comment.java
│       ├── repository/CommentRepository.java
│       ├── service/CommentService.java
│       └── controller/CommentController.java
├── src/main/resources/
│   ├── application.yml
│   └── db/migration/
└── src/test/java/com/learn/blog/
```

---

## 学习建议

1. **每个阶段独立成项目**：每个 stage 是一个独立的 Spring Boot 项目，可以单独运行
2. **先运行再理解**：先让代码跑起来，再逐行理解，符合前端开发者习惯
3. **善用对照表**：每个阶段都提供了前端概念对照，帮助快速建立心智模型
4. **动手为主**：每个阶段都有对应的练习代码，边写边学
5. **循序渐进**：严格按阶段顺序学习，每个阶段是下一个阶段的基础

---

## 环境准备

在开始之前，请确保已安装：

- [ ] **JDK 17+**（推荐 JDK 21 LTS）
- [ ] **Maven 3.8+**（或使用项目自带的 Maven Wrapper）
- [ ] **IDE**：IntelliJ IDEA（推荐）或 VS Code + Extension Pack for Java
- [ ] **Postman** 或类似 API 测试工具
- [ ] **MySQL 8.0+**（阶段 5 之后需要，开发阶段可用 H2 内存数据库替代）

---

*学习计划制定完成，接下来我们将从阶段 1 开始，逐步生成代码并详细讲解。*
