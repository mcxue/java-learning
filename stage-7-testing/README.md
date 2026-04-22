# 阶段7：单元测试与集成测试

## 核心概念讲解
### 什么是测试？
测试是软件开发中非常重要的环节，用来验证代码的功能是否符合预期，提前发现bug，保证代码质量，方便后续迭代和重构。
Java生态中最常用的测试框架是JUnit 5，配合Mockito做依赖模拟，MockMvc做接口测试。

### 测试分层
通常我们把测试分为三层：
1. **单元测试（Unit Test）**：测试单个组件的功能，比如测试一个Service的方法，依赖的其他组件（比如Repository、其他Service）都用模拟的对象（Mock）替代，只测试当前组件的逻辑。单元测试不启动Spring容器，速度非常快。
2. **集成测试（Integration Test）**：测试多个组件之间的交互，比如测试Controller的接口，需要启动Spring容器，注入真实的组件，或者部分组件用模拟的。
3. **数据库测试（Repository Test）**：专门测试数据访问层的SQL是否正确，通常使用内存数据库（比如H2）来做测试，测试完成后数据自动清理，不会污染真实数据库。

### 核心注解说明
#### JUnit 5 常用注解
| 注解 | 作用 |
|------|------|
| `@Test` | 标记这是一个测试方法 |
| `@ExtendWith(MockitoExtension.class)` | 启用Mockito注解支持，用来做依赖模拟 |
| `@SpringBootTest` | 启动Spring容器，用来做集成测试 |
| `@DataJpaTest` | 专门用来测试Repository层的注解，自动配置H2内存数据库，自动回滚测试数据 |
| `@AutoConfigureMockMvc` | 自动配置MockMvc，用来模拟发送HTTP请求测试接口 |
| `@Mock` | 创建一个模拟的对象，用来模拟依赖 |
| `@InjectMocks` | 把模拟的对象注入到要测试的对象中 |
| `@MockBean` | 替换Spring容器中的真实对象为模拟对象，用在集成测试中 |

#### 常用断言方法
| 方法 | 作用 |
|------|------|
| `assertEquals(expected, actual)` | 断言两个值相等 |
| `assertTrue(condition)` | 断言条件为真 |
| `assertFalse(condition)` | 断言条件为假 |
| `assertNotNull(object)` | 断言对象不为空 |
| `assertThrows(Exception.class, executable)` | 断言执行代码会抛出指定异常 |
| `assertDoesNotThrow(executable)` | 断言执行代码不会抛出异常 |

### Mockito 常用方法
| 方法 | 作用 |
|------|------|
| `when(mock.method()).thenReturn(value)` | 模拟方法的返回值 |
| `when(mock.method()).thenThrow(Exception.class)` | 模拟方法抛出异常 |
| `verify(mock, times(n)).method()` | 验证方法被调用了n次 |
| `verify(mock, never()).method()` | 验证方法从来没有被调用 |
| `any(Class.class)` | 匹配任意该类型的参数 |

### 前端对照
| 前端概念 | Java对应 | 说明 |
|----------|----------|------|
| Jest / Vitest | JUnit 5 | 测试框架，用来写测试用例 |
| vi.mock() / jest.mock() | @Mock / @MockBean | 模拟依赖对象 |
| @testing-library/react | MockMvc | 模拟请求，测试接口 |
| 测试用例的 describe / it | @Test 注解标记的测试方法 |
| beforeEach钩子 | @BeforeEach注解的方法 | 每个测试方法执行前运行，做初始化 |
| 测试覆盖率 Istanbul | JaCoCo | 统计测试代码的覆盖率 |

## 项目结构
```
stage-7-testing/
├── pom.xml # 项目依赖配置，spring-boot-starter-test已经包含了所有测试需要的依赖
├── src/
│   ├── main/
│   │   ├── java/com/learn/
│   │   │   ├── TestingApplication.java # 启动类
│   │   │   ├── common/
│   │   │   │   └── Result.java # 统一返回结构
│   │   │   ├── controller/
│   │   │   │   └── UserController.java # 用户接口
│   │   │   ├── dto/
│   │   │   │   ├── CreateUserRequest.java
│   │   │   │   ├── UpdateUserRequest.java
│   │   │   │   └── UserResponse.java
│   │   │   ├── entity/
│   │   │   │   └── User.java # 用户实体
│   │   │   ├── exception/
│   │   │   │   ├── BusinessException.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   ├── repository/
│   │   │   │   └── UserRepository.java # 数据访问层
│   │   │   └── service/
│   │   │       └── UserService.java # 业务层
│   │   └── resources/
│   └── test/
│       ├── java/com/learn/
│       │   ├── controller/
│       │   │   └── UserControllerTest.java # Controller层集成测试
│       │   ├── repository/
│       │   │   └── UserRepositoryTest.java # Repository层数据库测试
│       │   └── service/
│       │       └── UserServiceTest.java # Service层单元测试
│       └── resources/
│           └── application-test.yml # 测试环境配置
└── README.md
```

## 测试内容说明
### 1. Service层单元测试 `UserServiceTest.java`
- 不需要启动Spring容器，速度快
- 依赖的UserRepository用@Mock模拟
- 测试场景包括：
  - 创建用户成功
  - 创建用户失败（用户名已存在）
  - 根据ID查询用户成功
  - 根据ID查询用户失败（用户不存在）
  - 查询用户列表
  - 删除用户成功
  - 删除用户失败（用户不存在）

### 2. Controller层集成测试 `UserControllerTest.java`
- 启动Spring容器，用MockMvc模拟发送HTTP请求
- UserService用@MockBean模拟
- 测试场景包括：
  - 创建用户成功
  - 创建用户参数校验失败
  - 根据ID查询用户成功
  - 查询用户列表成功
  - 删除用户成功

### 3. Repository层数据库测试 `UserRepositoryTest.java`
- 用@DataJpaTest注解，自动配置H2内存数据库
- 每个测试方法都是事务的，测试结束后自动回滚，不会互相影响
- 测试场景包括：
  - 保存用户
  - 根据ID查询用户
  - 根据用户名查询用户
  - 根据邮箱查询用户
  - 根据年龄大于等于查询用户列表
  - 更新用户
  - 删除用户

## 运行方式
### 命令行运行所有测试
```bash
mvn test
```

### 运行单个测试类
```bash
mvn test -Dtest=UserServiceTest
```

### 运行单个测试方法
```bash
mvn test -Dtest=UserServiceTest#testCreateUserSuccess
```

### IDE运行
在IDEA或者VS Code中，直接点击测试方法或者测试类旁边的运行按钮即可。

## 测试报告
测试运行完成后，报告会生成在`target/surefire-reports`目录下。

## 常用命令
```bash
# 运行测试并生成覆盖率报告（需要配置JaCoCo插件）
mvn test jacoco:report

# 跳过测试运行打包
mvn package -DskipTests
```

## 测试最佳实践
1. **测试用例要覆盖所有分支**：包括正常场景、异常场景、边界条件
2. **单元测试要快**：不要依赖外部资源，所有依赖都模拟
3. **测试方法要独立**：每个测试方法不要依赖其他测试方法的运行结果
4. **测试命名要清晰**：比如`testCreateUserSuccess`、`testCreateUserUsernameExist`，一看就知道测的是什么场景
5. **Given-When-Then模式**：每个测试方法分三部分：准备测试数据（Given）、调用要测试的方法（When）、断言结果（Then）

## 下一步
你已经掌握了Spring Boot测试的核心技能，接下来可以学习安全认证（Spring Security + JWT），或者进入项目实战阶段，综合运用前面所学的知识开发完整的后端项目。
