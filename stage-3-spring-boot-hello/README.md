# 阶段 3：Spring Boot 入门

## 项目结构
```
stage-3-spring-boot-hello/
├── pom.xml # Maven 配置文件，类似前端的 package.json
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── learn/
│   │   │           ├── HelloApplication.java # Spring Boot 启动类，项目入口
│   │   │           └── controller/ # 控制器层，处理 HTTP 请求
│   │   │               └── HelloController.java
│   │   └── resources/
│   │       └── application.yml # 配置文件，类似前端的 .env 文件
│   └── test/ # 测试代码目录
└── target/ # 编译输出目录
```

## 核心概念讲解

### 1. Spring Boot 是什么？
Spring Boot 是 Spring 框架的脚手架，目的是简化 Spring 应用的开发，提供了自动配置、起步依赖、内嵌服务器等特性，让开发者不需要关心繁杂的配置，专注于业务逻辑开发。

类比前端的话，Spring Boot 就像是 Vite、Next.js 这样的框架，提供了开箱即用的开发体验，不需要自己配置 Webpack、Babel 等工具。

### 2. 启动类 @SpringBootApplication 注解
这个注解是组合注解，包含三个核心功能：
- `@Configuration`：标记这个类是配置类，可以在这里定义 Bean
- `@EnableAutoConfiguration`：开启自动配置，Spring Boot 会根据 classpath 下的依赖自动配置项目，比如引入了 spring-boot-starter-web，就会自动配置 Tomcat 和 Spring MVC
- `@ComponentScan`：自动扫描当前包及子包下的 Spring 组件（Controller、Service、Component 等），把它们注册到 Spring 容器中

### 3. @RestController 注解
这个注解也是组合注解：
- `@Controller`：标记这个类是 Spring MVC 的控制器，用来处理 HTTP 请求
- `@ResponseBody`：所有方法的返回值直接作为 HTTP 响应体，默认会序列化为 JSON 格式

类比前端的话，Controller 就像是 Node.js 里的路由处理函数，处理不同的请求路径。

### 4. @RequestMapping、@GetMapping 注解
- `@RequestMapping`：可以配置类或者方法的请求路径，还可以指定请求方法、请求参数等
- `@GetMapping`：是 `@RequestMapping(method = RequestMethod.GET)` 的简写，用来处理 GET 请求
- 类似的还有 `@PostMapping`、`@PutMapping`、`@DeleteMapping` 等，对应不同的 HTTP 方法

### 5. 参数接收注解
- `@PathVariable`：接收路径参数，比如 /api/hello/{name} 中的 name
- `@RequestParam`：接收查询参数，比如 /api/greet?name=xxx 中的 name
- `@RequestBody`：接收请求体中的 JSON 数据，通常用于 POST、PUT 请求

### 6. Spring 容器与 IoC/DI
IoC（Inversion of Control，控制反转）：对象的创建和依赖管理交给 Spring 容器来处理，开发者不需要自己 new 对象。
DI（Dependency Injection，依赖注入）：Spring 容器自动把对象需要的依赖注入进去，不需要手动赋值。

类比前端的话，就像是 Vue/React 的状态管理工具提供的依赖注入，或者是 Node.js 里的 IoC 容器（比如 NestJS 里的模块依赖注入），不需要手动创建实例，框架会自动管理。

## 与前端概念对照表
| Spring Boot 概念 | 前端对应概念 | 说明 |
|-----------------|--------------|------|
| pom.xml | package.json | 项目依赖管理、脚本配置 |
| Starter 依赖 | npm 包 | 比如 spring-boot-starter-web 就像是前端的 express 包，提供了 Web 开发的能力 |
| application.yml | .env 文件 | 项目配置文件 |
| @RestController + @GetMapping | 后端路由 | 类似 Express 的 app.get('/api/xxx', handler) |
| @ResponseBody | res.json() | 返回 JSON 响应 |
| Spring 容器 | 前端依赖注入容器 | 管理对象的生命周期和依赖关系 |
| 内嵌 Tomcat | 前端开发服务器（比如 Vite dev server） | 不需要单独部署服务器，直接运行即可 |

## 常用命令
```bash
# 启动项目，类似 npm run dev
mvn spring-boot:run

# 编译打包，类似 npm run build，会在 target 目录生成 jar 包
mvn package

# 运行打包后的 jar 包
java -jar target/stage-3-spring-boot-hello-1.0.0-SNAPSHOT.jar

# 清理编译产物
mvn clean
```

## 接口列表
| 接口地址 | 请求方法 | 说明 | 示例 |
|----------|----------|------|------|
| /api/hello | GET | 无参数 Hello 接口 | http://localhost:8081/api/hello |
| /api/hello/{name} | GET | 带路径参数的 Hello 接口 | http://localhost:8081/api/hello/张三 |
| /api/greet | GET | 带查询参数的接口 | http://localhost:8081/api/greet?name=张三&age=20 |

## 运行效果
访问上面的接口，会返回 JSON 格式的响应：
```json
{
  "code": 200,
  "message": "Hello Spring Boot!",
  "success": true
}
```

## 下一步
你已经掌握了 Spring Boot 的基本使用，接下来可以学习：
1. 如何设计 RESTful API
2. 如何连接数据库，实现数据的增删改查
3. 参数校验与全局异常处理
4. 接口文档生成
5. 单元测试与集成测试
