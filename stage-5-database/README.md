# 阶段5：数据库访问（Spring Data JPA）

## 核心概念讲解
### 1. ORM是什么？
ORM（Object-Relational Mapping，对象关系映射）是一种编程技术，它把面向对象编程语言里的类和关系数据库里的表建立映射关系，这样开发者就可以用操作对象的方式来操作数据库，不需要手写复杂的SQL语句。

类比前端：相当于你在前端定义了一个用户的类/接口，ORM自动帮你把这个类映射成数据库里的用户表，你操作这个类的对象，ORM自动帮你转成SQL语句执行。

### 2. JPA是什么？
JPA（Java Persistence API）是Java官方定义的ORM规范，它定义了一套标准的接口，让不同的ORM框架（比如Hibernate、EclipseLink）都实现这套接口，这样开发者只需要学习JPA的API，就可以使用任何实现了JPA的ORM框架，不需要关心底层实现。

### 3. Spring Data JPA是什么？
Spring Data JPA是Spring框架提供的对JPA的增强封装，它可以在几乎不用写实现代码的情况下，轻松实现对数据库的访问和操作。你只需要定义一个Repository接口，继承JpaRepository，Spring Data JPA就会自动帮你实现CRUD、分页、排序、条件查询等常用功能，极大提高开发效率。

类比前端：相当于Prisma、TypeORM这样的ORM框架，你定义模型，框架自动帮你生成CRUD接口，不需要手写SQL。

## 项目结构
```
stage-5-database/
├── pom.xml # Maven配置，引入了JPA、H2数据库等依赖
├── src/main/java/com/learn/
│   ├── DatabaseApplication.java # 启动类
│   ├── common/
│   │   └── Result.java # 统一响应结构
│   ├── controller/
│   │   └── UserController.java # 接口层，接收HTTP请求
│   ├── service/
│   │   └── UserService.java # 业务层，处理业务逻辑
│   ├── repository/
│   │   └── UserRepository.java # 数据访问层，继承JpaRepository，自动拥有CRUD功能
│   ├── entity/
│   │   └── User.java # 实体类，和数据库表映射
│   ├── dto/ # 数据传输对象，用于接口参数和返回值
│   │   ├── CreateUserRequest.java
│   │   ├── UpdateUserRequest.java
│   │   └── UserResponse.java
│   └── exception/ # 异常处理
│       ├── BusinessException.java
│       └── GlobalExceptionHandler.java
└── src/main/resources/
    └── application.yml # 配置文件，配置数据库、JPA等
```

## 核心代码解释
### 1. 实体类User
```java
@Data
@Entity // 标记这是一个JPA实体类，会自动和数据库表映射
@Table(name = "t_user", uniqueConstraints = {
        @UniqueConstraint(columnNames = "username"),
        @UniqueConstraint(columnNames = "email")
}) // 自定义表名，设置唯一约束
public class User {
    @Id // 标记这是主键
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 主键自增
    private Long id;
    
    @Column(nullable = false, length = 20) // 字段约束：非空，长度20
    private String username;
    
    private Integer age;
    
    @Column(nullable = false, length = 50)
    private String email;
    
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
```
Spring Boot启动时，JPA会自动根据这个实体类创建数据库表，不需要手动建表。

### 2. Repository接口
```java
public interface UserRepository extends JpaRepository<User, Long> {
    // 方法命名查询：Spring Data JPA自动根据方法名生成SQL
    // 相当于：SELECT * FROM t_user WHERE username = ?
    User findByUsername(String username);
    
    User findByEmail(String email);
    
    // 相当于：SELECT * FROM t_user WHERE age >= ?
    List<User> findByAgeGreaterThanEqual(Integer age);
    
    // 模糊查询：SELECT * FROM t_user WHERE username LIKE '%?%'
    List<User> findByUsernameContaining(String keyword);
    
    // 自定义JPQL查询
    @Query("SELECT u FROM User u WHERE u.age BETWEEN :minAge AND :maxAge ORDER BY u.age ASC")
    List<User> findByAgeRange(@Param("minAge") Integer minAge, @Param("maxAge") Integer maxAge);
    
    // 原生SQL查询
    @Query(value = "SELECT COUNT(*) FROM t_user WHERE age >= :age", nativeQuery = true)
    Long countByAgeGte(@Param("age") Integer age);
}
```
不需要写任何实现代码，Spring Data JPA自动生成实现类，自动实现所有方法。

## H2内存数据库介绍
本项目使用H2内存数据库，它是一个轻量级的Java数据库，不需要单独安装配置，数据存在内存中，重启项目数据会清空，非常适合学习测试。
- H2控制台访问地址：http://localhost:8083/h2-console
- 连接信息：JDBC URL填`jdbc:h2:mem:testdb`，用户名`sa`，密码空，点击连接就可以查看数据库表和数据。

## 接口列表
| 接口地址 | 请求方法 | 说明 | 示例 |
|----------|----------|------|------|
| /api/users | POST | 创建用户 | `curl -X POST http://localhost:8083/api/users -H "Content-Type: application/json" -d '{"username":"张三","age":25,"email":"zhangsan@example.com"}'` |
| /api/users | GET | 查询所有用户 | `curl http://localhost:8083/api/users` |
| /api/users/{id} | GET | 根据ID查询用户 | `curl http://localhost:8083/api/users/1` |
| /api/users | PUT | 修改用户 | `curl -X PUT http://localhost:8083/api/users -H "Content-Type: application/json" -d '{"id":1,"username":"张三修改","age":26,"email":"zhangsan_new@example.com"}'` |
| /api/users/{id} | DELETE | 删除用户 | `curl -X DELETE http://localhost:8083/api/users/1` |
| /api/users/search?keyword=张 | GET | 用户名模糊查询 | `curl http://localhost:8083/api/users/search?keyword=张` |
| /api/users/age-range?minAge=20&maxAge=30 | GET | 年龄区间查询 | `curl http://localhost:8083/api/users/age-range?minAge=20&maxAge=30` |
| /api/users/count-age-gte?age=18 | GET | 查询年龄>=18的用户数量 | `curl http://localhost:8083/api/users/count-age-gte?age=18` |

## 运行命令
```bash
# 启动项目
mvn spring-boot:run

# 打包成可执行jar
mvn package

# 运行jar包
java -jar target/stage-5-database-1.0.0-SNAPSHOT.jar
```

## 前端对照
| 前端概念 | Spring Data JPA对应 | 说明 |
|----------|---------------------|------|
| TypeScript接口/类 | Entity实体类 | 定义数据模型，和数据库表映射 |
| Prisma Schema | JPA实体注解 | 定义表结构、字段约束、关联关系 |
| Prisma Client | Repository接口 | 自动生成CRUD方法，操作数据库 |
| Prisma查询API | JPA方法命名查询、@Query查询 | 不需要手写SQL，用方法名或者注解写查询 |

## 后续扩展
如果需要连接真实的MySQL数据库，只需要修改application.yml配置：
```yaml
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://localhost:3306/your_database?useUnicode=true&characterEncoding=utf8&serverTimezone=GMT%2B8
    username: root
    password: your_password
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.MySQL8Dialect
```
然后在pom.xml里引入MySQL驱动依赖即可。
