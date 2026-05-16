# 理财管理系统 AGENTS 文档

## 项目概述

理财管理系统是一个基于 Spring Boot + Vue.js 的前后端分离Web应用，旨在帮助用户进行个人财务管理，包括收入支出记录、理财计划管理、统计分析等功能。

### 项目信息

| 项目名称 | 理财管理系统 |
|----------|-----------------|
| 项目类型 | 前后端分离Web应用 |
| 基础框架 | Spring Boot + Vue.js |
| 文档版本 | V1.0 |

### 功能模块

- **用户管理**：用户注册、登录、信息管理
- **账单管理**：收入账单、支出账单的记录与查询
- **理财计划**：财务规划的制定与管理
- **统计分析**：财务数据的统计与可视化
- **备忘录**：重要事项的提醒记录
- **预警系统**：风险预警规则与记录管理

---

## 环境

### 开发环境

| 环境 | 要求 |
|------|------|
| Java | JDK 1.8+ |
| Node.js | 14.x+ |
| 数据库 | MySQL 8.0+ |
| 构建工具 | Maven 3.6+ |

### 技术栈

| 层级 | 技术 | 说明 |
|------|------|------|
| 前端框架 | Vue.js 2.x | 渐进式JavaScript框架 |
| 前端UI | Element UI | 基于Vue的组件库 |
| 后端框架 | Spring Boot 2.7.x | 简化Spring应用开发 |
| ORM框架 | MyBatis Plus 3.5.x | 简化CRUD操作 |
| 数据库 | MySQL | 关系型数据库 |

---

## 项目结构

```
shixun/
├── back/                    # 后端项目
│   ├── src/main/java/       # Java源代码
│   ├── src/main/resources/  # 配置文件
│   └── pom.xml              # Maven配置
├── front/                   # 前端项目
│   ├── src/                 # Vue源代码
│   ├── public/              # 静态资源
│   └── package.json         # npm配置
├── sql/                     # 数据库脚本
└── skill/                   # 文档目录
    ├── ADCH.md              # 架构设计文档
    ├── AGENTS.md            # 代理/开发指南文档
    └── PRD.md               # 需求说明文档
```

---

## 重要内容

### 前端项目结构

```
front/src/
├── api/                     # API接口封装
│   ├── yonghu.js            # 用户管理接口
│   ├── shouruzhangdan.js    # 收入账单接口
│   ├── zhichuzhangdan.js    # 支出账单接口
│   ├── licaijihua.js        # 理财计划接口
│   ├── tongjifenxi.js       # 统计分析接口
│   ├── beiwanglu.js         # 备忘录接口
│   ├── yujingGuize.js       # 预警规则接口
│   ├── yujingJilu.js        # 预警记录接口
│   ├── yonghuFengxian.js    # 用户风险接口
│   ├── zhangdanleixing.js   # 账单类型接口
│   └── shishiJiankong.js    # 实时监控接口
├── components/              # 公共组件
│   └── Pagination.vue       # 分页组件
├── router/                  # 路由配置
│   └── index.js             # 路由定义
├── utils/                   # 工具函数
│   └── request.js           # HTTP请求封装
└── views/                   # 页面视图
    ├── login/               # 登录注册页面
    ├── personal/            # 个人中心
    ├── yonghu/              # 用户管理
    ├── shouruzhangdan/      # 收入账单
    ├── zhichuzhangdan/      # 支出账单
    ├── licaijihua/          # 理财计划
    ├── tongjifenxi/         # 统计分析
    ├── beiwanglu/           # 备忘录
    ├── yujingGuize/         # 预警规则
    ├── yujingJilu/          # 预警记录
    ├── yonghuFengxian/      # 用户风险
    ├── zhangdanleixing/     # 账单类型
    ├── shishiJiankong/      # 实时监控
    ├── Layout.vue           # 布局组件
    └── Home.vue             # 首页
```

### 后端项目结构

```
back/src/main/java/com/example/licai/
├── LicaiApplication.java    # 启动类
├── controller/              # 控制层
│   ├── YonghuController.java
│   ├── ShouruzhangdanController.java
│   ├── ZhichuzhangdanController.java
│   ├── LicaijihuaController.java
│   ├── TongjifenxiController.java
│   ├── BeiwangluController.java
│   ├── YujingGuizeController.java
│   ├── YujingJiluController.java
│   ├── YonghuFengxianController.java
│   ├── ZhangdanleixingController.java
│   └── ShishiJiankongController.java
├── service/                 # 服务层
│   ├── impl/                # 服务实现
│   └── *.java               # 服务接口
├── mapper/                  # 数据访问层
│   └── *.java               # Mapper接口
├── entity/                  # 实体层
│   └── *.java               # 数据实体
└── config/                  # 配置类
    ├── CorsConfig.java      # 跨域配置
    └── MybatisPlusConfig.java # MyBatis配置
```

---

## 编码规范

### 命名规范

| 类型 | 规范 | 示例 |
|------|------|------|
| Java类名 | UpperCamelCase | YonghuController |
| Java方法名 | lowerCamelCase | getUserById |
| Java变量名 | lowerCamelCase | userName |
| 数据库表名 | 小写下划线 | yonghu |
| 数据库字段名 | 小写下划线 | zhanghao |
| Vue组件名 | PascalCase | Pagination.vue |
| Vue方法名 | camelCase | loadData |
| API文件名 | kebab-case | shouruzhangdan.js |

### 文件命名规范

| 文件类型 | 规范 | 示例 |
|----------|------|------|
| 列表页面 | list.vue | views/yonghu/list.vue |
| 编辑页面 | add-or-update.vue | views/yonghu/add-or-update.vue |
| API接口 | 模块名.js | api/yonghu.js |
| 组件文件 | 组件名.vue | components/Pagination.vue |

### 代码分层规范

**前端：**
- **视图层**：负责页面展示和用户交互
- **API层**：封装后端接口调用
- **工具层**：通用工具函数
- **组件层**：可复用的UI组件

**后端：**
- **控制层**：接收请求、参数校验、调用服务层、返回响应
- **服务层**：业务逻辑实现、事务管理
- **数据访问层**：数据库CRUD操作
- **实体层**：数据模型定义

---

## 代码风格

### Java代码风格

```java
// 控制层示例
@RestController
@RequestMapping("/yonghu")
public class YonghuController {
    
    @Autowired
    private YonghuService yonghuService;
    
    @GetMapping("/list")
    public Map<String, Object> list(@RequestParam Map<String, Object> params) {
        // 参数校验
        // 调用服务层
        // 返回响应
    }
}
```

### Vue代码风格

```vue
<template>
  <div class="container">
    <!-- 页面结构 -->
  </div>
</template>

<script>
export default {
  name: 'ComponentName',
  data() {
    return {
      // 响应式数据
    }
  },
  methods: {
    // 方法定义
  }
}
</script>

<style scoped>
/* 样式定义 */
</style>
```

### SQL代码风格

```sql
-- 使用参数化查询
SELECT * FROM yonghu 
WHERE zhanghao = #{zhanghao} 
  AND mima = #{mima}
```

---

## 边界

### 数据边界

| 边界类型 | 说明 |
|----------|------|
| 用户隔离 | 普通用户只能访问自己的数据 |
| 权限边界 | 管理员可以访问所有数据，普通用户只能访问个人数据 |
| 数据范围 | 查询结果分页限制，默认每页10条 |
| 日期范围 | 日期查询支持开始日期到结束日期的范围查询 |

### 业务边界

| 边界类型 | 说明 |
|----------|------|
| 金额精度 | 使用BigDecimal处理金额，保留两位小数 |
| 数据校验 | 前端表单验证 + 后端参数校验 |
| 异常处理 | 统一异常处理，返回规范错误信息 |
| 并发控制 | 使用数据库事务保证数据一致性 |

### 安全边界

| 边界类型 | 说明 |
|----------|------|
| 认证边界 | 登录用户才能访问系统资源 |
| 输入过滤 | 防止SQL注入、XSS攻击 |
| 密码加密 | 用户密码使用MD5或BCrypt加密存储 |
| 跨域限制 | 配置允许的跨域来源 |

---

**文档信息**
- 文档名称：理财管理系统 AGENTS 文档
- 创建日期：2026-05-16
- 版本：V1.0