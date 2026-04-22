# 阶段 1：Java 语言基础

## 运行环境
确保已安装 JDK 17+，可以通过 `java -version` 检查。

## 目录结构
```
stage-1-java-basics/
├── pom.xml
├── src/main/java/com/learn/
│   ├── basics/              # 基础语法
│   │   ├── VariablesAndTypes.java    # 变量与数据类型
│   │   └── ControlFlow.java          # 控制流
│   ├── oop/                 # 面向对象
│   │   ├── Person.java               # 父类
│   │   ├── Student.java              # 子类（继承）
│   │   ├── Flyable.java              # 接口
│   │   ├── Bird.java                 # 实现接口
│   │   └── OopDemo.java              # 运行示例
│   ├── collection/          # 集合框架
│   │   └── CollectionDemo.java        # List/Map/Set 示例
│   └── stream/              # Stream & Lambda
│       └── StreamDemo.java            # Stream 操作示例
└── README.md
```

## 如何运行
在 IDE（IntelliJ IDEA / VS Code）中直接右键运行带有 `main` 方法的类即可；或在终端中执行：
```bash
cd stage-1-java-basics

# 编译并运行 VariablesAndTypes
javac -d target/classes src/main/java/com/learn/basics/VariablesAndTypes.java
java -cp target/classes com.learn.basics.VariablesAndTypes
```

---

## 1. 变量与数据类型 ([VariablesAndTypes.java](src/main/java/com/learn/basics/VariablesAndTypes.java))

### 前端对照
| JavaScript/TypeScript | Java | 说明 |
|-----------------------|------|------|
| `const` | `final` | 常量，赋值后不能修改 |
| `let/var` | 直接声明类型 `int age` | Java 是强类型语言，变量必须声明类型 |
| `string` | `String`（首字母大写） | 字符串类 |
| `number` | `int` / `double` / `long` | 细分整型和浮点型 |
| `boolean` | `boolean` | 布尔值 |
| `undefined` | `null` | 空值 |

### 示例代码解析
```java
int age = 25;              // 整型
double price = 99.99;      // 双精度浮点
boolean isActive = true;   // 布尔
String name = "Alice";     // 字符串
final int MAX_SIZE = 100;  // 常量
```

---

## 2. 控制流 ([ControlFlow.java](src/main/java/com/learn/basics/ControlFlow.java))

### 前端对照
| 前端 | Java |
|------|------|
| `if/else if/else` | 完全一致 |
| `switch` | 类似，支持 case 合并，记得 `break` |
| `for (let i = 0; i < 5; i++)` | `for (int i = 0; i < 5; i++)` |
| `while/do-while` | 完全一致 |

---

## 3. 面向对象 ([oop/](src/main/java/com/learn/oop/))

### 前端对照
| TypeScript/JavaScript | Java |
|-----------------------|------|
| `class Person {}` | `public class Person {}` |
| `private` / `public` | 一致，Java 还有 `protected` |
| `constructor()` | 与类同名的构造函数 |
| `extends` | 一致，Java 单继承 |
| `interface` | 更常用，强制实现所有方法 |
| `@override` 装饰器 | `@Override` 注解（可选但推荐） |

### 核心概念
- **封装**：`private` 变量 + `getter/setter` 访问器
- **继承**：`extends` 关键字，`super()` 调用父类构造
- **多态**：父类引用指向子类对象
- **接口**：`implements` 关键字，实现抽象方法

---

## 4. 集合框架 ([collection/](src/main/java/com/learn/collection/))

### 前端对照
| 前端 | Java | 说明 |
|------|------|------|
| `[]` 数组 | `List` (常用 `ArrayList`) | 有序，可重复 |
| `Set` (ES6) | `Set` (常用 `HashSet`) | 无序，不重复 |
| `Map` (ES6) / 普通对象 | `Map` (常用 `HashMap`) | 键值对 |

### 常用操作
```java
List<String> list = new ArrayList<>();
list.add("a");               // 添加
list.get(0);                 // 通过索引获取
list.size();                 // 长度
list.contains("a");          // 是否包含

Map<String, Integer> map = new HashMap<>();
map.put("key", 1);           // 设置
map.get("key");              // 获取
map.keySet();                // 所有键
```

---

## 5. Stream & Lambda ([stream/](src/main/java/com/learn/stream/))

### 前端对照
| JavaScript (数组方法) | Java Stream |
|------------------------|-------------|
| `[1,2,3].filter(n => n > 1)` | `list.stream().filter(n -> n > 1)` |
| `.map(n => n * 2)` | `.map(n -> n * 2)` |
| `.sort((a,b) => b - a)` | `.sorted(Comparator.reverseOrder())` |
| `.reduce((acc, n) => acc + n, 0)` | `.reduce(0, Integer::sum)` |
| `.forEach(n => ...)` | `.forEach(n -> ...)` |

### 示例
```java
List<Integer> result = numbers.stream()
    .filter(n -> n > 5)        // 过滤
    .map(n -> n * 2)           // 转换
    .sorted()                  // 排序
    .collect(Collectors.toList()); // 收集回 List
```

---

## 下一步
阶段 1 基础已完成，接下来我们进入阶段 2：构建工具与项目结构，学习 Maven 和标准目录结构。
