# CLAUDE.md

## 项目名称

FocusLife - 个人效率统计助手

------

# 项目简介

FocusLife 是一款基于 Android 平台开发的个人效率管理应用，帮助用户进行任务规划、专注学习、时间管理和效率分析。

本项目采用：

- Android Studio
- Java
- MVVM 架构
- Room 本地数据库
- Retrofit 网络请求
- Material Design UI

所有用户数据均存储在本地设备，不需要服务器。

------

# 项目目标

帮助用户实现：

1. 任务管理
2. 番茄钟专注
3. 天气查看
4. 效率统计分析

通过记录用户的专注行为和任务完成情况，生成可视化数据统计，提升个人时间管理能力。

------

# 技术栈要求

## 开发环境

- Android Studio Latest Stable
- JDK 17
- Gradle Kotlin DSL

## 编程语言

Java

禁止使用：

- Kotlin
- Flutter
- React Native

------

# 架构设计

采用 MVVM 架构。

项目目录结构：

app
├── ui
│ ├── activity
│ ├── fragment
│ ├── adapter
│ └── dialog
│
├── viewmodel
│
├── repository
│
├── database
│ ├── dao
│ ├── entity
│ └── AppDatabase
│
├── network
│ ├── api
│ └── retrofit
│
├── utils
│
└── model

------

# 功能模块

## 1. 首页模块

### 功能

展示用户今日概览数据。

### 首页内容

- 当前天气
- 今日任务数量
- 已完成任务数量
- 今日专注时长
- 今日番茄钟次数

### 快捷入口

- 开始专注
- 添加任务
- 查看统计

------

# 2. 番茄钟模块

## 功能描述

实现经典番茄工作法。

默认配置：

- 专注 25 分钟
- 休息 5 分钟

支持用户自定义：

- 专注时间
- 短休息时间
- 长休息时间
- 循环次数

------

## 番茄钟状态

- 未开始
- 进行中
- 暂停
- 已完成

------

## 功能需求

### 开始专注

记录：

- 开始时间
- 关联任务

### 暂停专注

保留剩余时间。

### 结束专注

生成专注记录。

保存：

- 日期
- 时长
- 对应任务

------

## 专注记录

保存历史记录。

字段：

- id
- taskId
- startTime
- endTime
- duration
- createDate

------

# 3. 任务管理模块

## 功能描述

用于管理每日待办事项。

------

## 任务字段

- id
- title
- description
- priority
- status
- deadline
- createTime

------

## 优先级

### 高

显示红色标识。

### 中

显示橙色标识。

### 低

显示绿色标识。

------

## 任务状态

- 待完成
- 进行中
- 已完成

------

## 功能需求

### 添加任务

用户输入：

- 标题
- 描述
- 截止时间
- 优先级

------

### 编辑任务

允许修改：

- 标题
- 描述
- 优先级
- 截止时间

------

### 删除任务

支持删除任务。

------

### 完成任务

勾选后：

状态更新为：

已完成

记录完成时间。

------

# 4. 天气模块

## 功能描述

展示用户当前位置天气。

------

## 数据来源

推荐使用：

和风天气 API

备用：

OpenWeather API

------

## 显示内容

### 实时天气

- 城市名称
- 温度
- 天气状态
- 湿度
- 风速

------

### 未来天气

未来三天天气预报：

- 日期
- 温度
- 天气图标

------

## 网络要求

使用：

- Retrofit
- Gson

获取天气数据。

天气数据不需要持久化存储。

------

# 5. 数据统计模块

## 功能描述

统计用户效率数据。

------

# 专注统计

统计：

- 今日专注时长
- 本周专注时长
- 本月专注时长

------

# 番茄钟统计

统计：

- 今日番茄数
- 本周番茄数
- 本月番茄数

------

# 任务统计

统计：

- 总任务数
- 已完成任务数
- 未完成任务数

计算：

完成率

公式：

完成率 = 已完成任务 / 总任务 × 100%

------

# 分类统计

统计不同任务分类：

- 学习
- 工作
- 阅读
- 运动
- 其他

使用柱状图展示。

------

# 效率指数

定义效率评分。

评分范围：

0 ~ 100

计算公式：

效率指数 =
(任务完成率 × 0.5)
+
(专注时长达标率 × 0.3)
+
(连续打卡率 × 0.2)

------

# 数据可视化

推荐使用：

MPAndroidChart

图表类型：

## 折线图

展示：

每日专注时长趋势

------

## 柱状图

展示：

任务分类统计

------

## 饼图

展示：

任务完成情况

------

# 数据库设计

使用：

Room Database

------

## TaskEntity

字段：

- id
- title
- description
- priority
- status
- deadline
- category
- createTime

------

## FocusRecordEntity

字段：

- id
- taskId
- startTime
- endTime
- duration
- createDate

------

## DailyStatsEntity

字段：

- id
- date
- focusMinutes
- completedTasks
- pomodoroCount
- efficiencyScore

------

# UI设计规范

采用：

Material Design 3

------

# Bottom Navigation

包含四个页面：

1. 首页
2. 任务
3. 专注
4. 统计

------

# 主题

支持：

- 浅色模式
- 深色模式

------

# 后续扩展功能

## 每日签到

记录连续使用天数。

------

## 成就系统

示例：

- 完成第一个番茄钟
- 连续专注7天
- 累计专注100小时
- 完成100个任务



------

# MVP开发顺序

第一阶段：

1. Room数据库
2. 任务管理
3. 番茄钟
4. 专注记录

第二阶段：

1. 天气模块
2. 数据统计
3. 图表展示

第三阶段：

1. 深色模式
2. 成就系统
3. 数据导出

------

# 验收标准

必须实现：

✓ 任务新增、编辑、删除

✓ 番茄钟开始、暂停、结束

✓ 专注记录保存

✓ 天气实时展示

✓ 数据统计分析

✓ 本地数据库持久化

✓ Material Design UI

✓ MVVM架构

✓ Java实现

✓ Android Studio可直接运行

项目不依赖后端服务器，所有用户数据存储于本地 Room 数据库。



# 数据库ER图设计

## 实体关系说明

系统主要包含三个核心实体：

1. Task（任务）
2. FocusRecord（专注记录）
3. DailyStats（每日统计）

关系如下：

```
Task
 │
 │ 1
 │
 │ N
FocusRecord

DailyStats
(独立统计表)
```

说明：

- 一个任务可以对应多个番茄钟记录
- 一个番茄钟记录只能属于一个任务
- 每日统计表用于缓存统计结果，提高查询效率

------

# ER图

```
┌─────────────────────┐
│       Task          │
├─────────────────────┤
│ PK id               │
│ title               │
│ description         │
│ priority            │
│ status              │
│ category            │
│ deadline            │
│ createTime          │
└──────────┬──────────┘
           │
           │ 1
           │
           │
           │ N
┌──────────▼──────────┐
│    FocusRecord      │
├─────────────────────┤
│ PK id               │
│ FK taskId           │
│ startTime           │
│ endTime             │
│ duration            │
│ createDate          │
└─────────────────────┘


┌─────────────────────┐
│     DailyStats      │
├─────────────────────┤
│ PK id               │
│ date                │
│ focusMinutes        │
│ completedTasks      │
│ pomodoroCount       │
│ efficiencyScore     │
└─────────────────────┘
```

------

# Room Entity关系

TaskEntity

```
@OneToMany
TaskEntity
    |
    |---- FocusRecordEntity
```

对应关系：

```
public class TaskWithFocusRecords {

    @Embedded
    public TaskEntity task;

    @Relation(
        parentColumn = "id",
        entityColumn = "taskId"
    )
    public List<FocusRecordEntity> records;
}
```

------

# 数据库表设计

## Task表

```
task_table
```

| 字段        | 类型    | 说明     |
| ----------- | ------- | -------- |
| id          | INTEGER | 主键     |
| title       | TEXT    | 任务名称 |
| description | TEXT    | 任务描述 |
| priority    | INTEGER | 优先级   |
| status      | INTEGER | 状态     |
| category    | TEXT    | 分类     |
| deadline    | LONG    | 截止时间 |
| createTime  | LONG    | 创建时间 |

------

## FocusRecord表

```
focus_record_table
```

| 字段       | 类型    | 说明     |
| ---------- | ------- | -------- |
| id         | INTEGER | 主键     |
| taskId     | INTEGER | 外键     |
| startTime  | LONG    | 开始时间 |
| endTime    | LONG    | 结束时间 |
| duration   | INTEGER | 专注分钟 |
| createDate | TEXT    | 日期     |

------

## DailyStats表

```
daily_stats_table
```

| 字段            | 类型    | 说明       |
| --------------- | ------- | ---------- |
| id              | INTEGER | 主键       |
| date            | TEXT    | 日期       |
| focusMinutes    | INTEGER | 专注时长   |
| completedTasks  | INTEGER | 完成任务数 |
| pomodoroCount   | INTEGER | 番茄钟次数 |
| efficiencyScore | FLOAT   | 效率指数   |

------

# Activity与Fragment架构设计

采用：

```
Single Activity + Multiple Fragment
```

推荐架构：

```
MainActivity
    │
    ├── HomeFragment
    ├── TaskFragment
    ├── FocusFragment
    └── StatisticsFragment
```

优点：

- 生命周期管理简单
- 符合Jetpack推荐方案
- 方便后期扩展

------

# 页面流程图

## 应用启动流程

```
┌──────────────┐
│ SplashActivity│
└──────┬───────┘
       │
       ▼
┌──────────────┐
│ MainActivity │
└──────┬───────┘
       │
       ▼
┌────────────────────┐
│ Bottom Navigation  │
└────────────────────┘
```

------

# 主页面结构

```
MainActivity
│
├── HomeFragment
│
├── TaskFragment
│
├── FocusFragment
│
└── StatisticsFragment
```

------

# 首页流程

```
HomeFragment
│
├── 天气卡片
│
├── 今日任务
│
├── 今日专注时长
│
├── 今日番茄数
│
└── 快速开始专注
```

点击：

```
开始专注
      │
      ▼
FocusFragment
```

------

# 任务管理流程

```
TaskFragment
│
├── 任务列表
│
├── 搜索任务
│
├── 分类筛选
│
└── 添加任务
```

点击新增：

```
TaskFragment
       │
       ▼
AddTaskActivity
       │
       ▼
保存任务
       │
       ▼
TaskFragment刷新
```

------

# 编辑任务流程

```
TaskFragment
       │
点击任务
       │
       ▼
TaskDetailActivity
       │
       ├── 编辑
       ├── 删除
       └── 完成
```

------

# 番茄钟流程

```
FocusFragment
│
├── 当前任务
├── 倒计时
├── 开始
├── 暂停
└── 停止
```

工作流：

```
选择任务
     │
     ▼
开始专注
     │
     ▼
倒计时进行
     │
     ▼
完成专注
     │
     ▼
生成FocusRecord
     │
     ▼
写入数据库
     │
     ▼
更新统计数据
```

------

# 数据统计流程

```
StatisticsFragment
│
├── 今日统计
├── 周统计
├── 月统计
│
├── 折线图
├── 柱状图
└── 饼图
```

数据来源：

```
Task Table
     │
     ▼
Repository
     │
     ▼
StatisticsViewModel
     │
     ▼
StatisticsFragment
```

------

# ViewModel设计

```
HomeViewModel

TaskViewModel

FocusViewModel

StatisticsViewModel
```

------

# Repository设计

```
TaskRepository

FocusRepository

WeatherRepository

StatisticsRepository
```

------

# 完整导航结构图

```
SplashActivity
      │
      ▼
MainActivity
      │
      ├───────────────┐
      │               │
      ▼               ▼
HomeFragment     TaskFragment
      │               │
      │               ├────► AddTaskActivity
      │               │
      │               └────► TaskDetailActivity
      │
      ▼
FocusFragment
      │
      ▼
StatisticsFragment
```

# 和风天气配置

## 天气服务供应商

使用和风天气（QWeather）作为默认天气数据来源。

## 项目配置

开发环境配置：

```
QWEATHER_PROJECT_ID=342J497BAD
QWEATHER_CREDENTIAL_ID=TB5C925RJF
QWEATHER_API_KEY=YOUR_API_KEY
```

## 安全要求

禁止将真实 API Key 写入：

- Git 仓库
- CLAUDE.md
- README.md
- Java 源代码

应通过 local.properties 注入：

```
QWEATHER_API_KEY=xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
```

然后在 app/build.gradle 中读取：

```
buildConfigField "String", "QWEATHER_API_KEY", "\"${QWEATHER_API_KEY}\""
```

## 天气接口功能

### 实时天气

获取：

- 当前温度
- 天气状况
- 风速
- 湿度
- 体感温度

### 3天天气预报

获取：

- 日期
- 最高温度
- 最低温度
- 天气图标
- 天气描述

## 网络框架

使用：

- Retrofit
- OkHttp
- Gson

## Repository设计

```
WeatherRepository
```

职责：

- 获取实时天气
- 获取未来天气预报
- 处理网络异常
- 缓存最近一次天气数据

## 缓存策略

天气数据不存入 Room 数据库。

使用 SharedPreferences 缓存：

```
city
temperature
weatherText
updateTime
```

APP启动时：

1. 优先显示缓存天气
2. 后台请求最新天气
3. 更新界面

## 权限要求

AndroidManifest.xml：

```
<uses-permission android:name="android.permission.INTERNET"/>

<uses-permission
    android:name="android.permission.ACCESS_FINE_LOCATION"/>

<uses-permission
    android:name="android.permission.ACCESS_COARSE_LOCATION"/>
```

## 定位方案

优先：

GPS定位

备用：

网络定位

获取城市后请求天气接口。

## 异常处理

网络失败：

- 显示缓存天气
- 提示用户刷新

定位失败：

- 默认显示用户上次选择城市

API请求失败：

- 显示“天气获取失败”
- 不影响其他功能运行

