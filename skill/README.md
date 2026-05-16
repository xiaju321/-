# 理财管理系统 - 后端项目启动指南

## 项目结构

```
back/
├── .idea/                  # IDEA 配置目录
│   ├── misc.xml
│   ├── modules.xml
│   └── workspace.xml
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/licai/
│       │       ├── LicaiApplication.java        # 启动类
│       │       ├── controller/                   # 控制器层
│       │       ├── entity/                       # 实体层
│       │       ├── mapper/                       # 数据访问层
│       │       └── service/                      # 服务层
│       │           └── impl/
│       └── resources/
│           └── application.yml                  # 配置文件
├── pom.xml                 # Maven 配置文件
├── licai.iml              # IDEA 模块文件
└── .gitignore
```

## IDEA 启动步骤

### 1. 打开项目

1. 启动 IntelliJ IDEA
2. 选择 `File → Open`
3. 选择 `d:\存储在D区\系统文件夹\桌面\shixun\back` 目录
4. 点击 `OK`

### 2. 等待 Maven 依赖加载

- IDEA 会自动识别 Maven 项目
- 右下角会显示 Maven 依赖下载进度
- 等待所有依赖下载完成

### 3. 配置数据库

打开 `src/main/resources/application.yml`，修改数据库配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/licai_db?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root          # 修改为你的 MySQL 用户名
    password: root          # 修改为你的 MySQL 密码
```

### 4. 创建数据库

1. 打开 MySQL 客户端或 Navicat 等工具
2. 执行 `sql/licai_db.sql` 脚本：
   ```bash
   mysql -u root -p < sql/licai_db.sql
   ```
3. 或手动导入 SQL 脚本

### 5. 启动项目

方法一：右键启动
1. 找到 `src/main/java/com/example/licai/LicaiApplication.java`
2. 右键点击文件
3. 选择 `Run 'LicaiApplication'`

方法二：Maven 命令
```bash
cd back
mvn spring-boot:run
```

### 6. 验证启动成功

- 控制台显示：`Started LicaiApplication in X.XXX seconds`
- 访问 `http://localhost:8080` 检查服务是否正常

## 常见问题

### Q: 找不到 Maven 依赖？
A: 点击右侧 Maven 面板 → 点击刷新按钮（Reload All Maven Projects）

### Q: 提示找不到 JDK？
A: `File → Project Structure → Project` 设置正确的 JDK（建议 JDK 8 或 11）

### Q: 数据库连接失败？
A: 
1. 确认 MySQL 服务已启动
2. 检查 `application.yml` 中的用户名密码
3. 确认数据库已创建（执行 SQL 脚本）

## 技术栈

- **框架**: Spring Boot 2.7.14
- **ORM**: MyBatis Plus 3.5.3.1
- **数据库**: MySQL 8.0
- **构建工具**: Maven

## 项目端口

- 后端: 8080
- 前端: 8081
