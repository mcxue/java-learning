# 阶段 2：Maven 构建工具与标准项目结构

## 目录结构
```
stage-2-maven-project/
├── pom.xml                     # 项目配置文件，类似 package.json
├── src/
│   ├── main/
│   │   ├── java/               # 生产代码目录
│   │   │   └── com/
│   │   │       └── learn/
│   │   │           └── App.java # 主类入口
│   │   └── resources/          # 配置文件、静态资源等
│   └── test/
│       └── java/               # 测试代码目录
│           └── com/
│               └── learn/
│                   └── AppTest.java # 单元测试
└── target/                     # 编译和打包输出目录（自动生成）
```

## Maven 核心概念 vs npm 对照
| Maven 概念 | 对应 npm 概念 | 说明 |
|-----------|--------------|------|
| `pom.xml` | `package.json` | 项目配置、依赖管理、脚本配置 |
| `groupId` | `scope`（比如 `@babel`） | 组织/公司唯一标识 |
| `artifactId` | `name` | 项目/包名称 |
| `version` | `version` | 版本号 |
| `<dependencies>` | `dependencies` | 生产依赖 |
| `<scope>test</scope>` | `devDependencies` | 测试/开发依赖 |
| `<plugins>` | `devDependencies` + `scripts` | 构建插件和任务配置 |
| `~/.m2/repository` | `~/.npm` | 本地依赖缓存目录 |

## 常用命令对照表
| Maven 命令 | 对应 npm 命令 | 说明 |
|-----------|--------------|------|
| `mvn clean` | `npm run clean` | 清除输出目录 |
| `mvn compile` | `npm run build` | 编译代码 |
| `mvn test` | `npm run test` | 运行单元测试 |
| `mvn exec:java` | `npm run dev` | 运行主程序 |
| `mvn package` | `npm run build:prod` | 打包成可执行 jar 包 |
| `mvn install` | `npm install -g` | 把当前包安装到本地仓库 |
| `mvn dependency:tree` | `npm ls` | 查看依赖树 |

## 运行方式
### 方式 1：用 Maven 运行
```bash
mvn exec:java
```

### 方式 2：打包后运行
```bash
mvn package
java -cp target/stage-2-maven-project-1.0.0-SNAPSHOT.jar com.learn.App
```

## 核心知识点
1. **约定大于配置**：Maven 约定了标准的目录结构，不需要额外配置就可以自动识别代码和资源位置。
2. **依赖传递**：引入一个依赖时，Maven 会自动下载它的所有依赖，类似 npm 的依赖解析。
3. **生命周期**：Maven 有一套标准的构建生命周期（clean → validate → compile → test → package → install → deploy），执行后面的命令会自动执行前面的所有阶段。
4. **坐标系统**：每个 Jar 包都有唯一的坐标 `groupId:artifactId:version`，通过坐标就可以唯一确定一个依赖。

## 下一步
阶段 2 已经掌握了 Maven 的基本使用，接下来进入 **阶段 3：Spring Boot 入门**，学习如何创建第一个 Spring Boot Web 项目，跑通第一个接口。
