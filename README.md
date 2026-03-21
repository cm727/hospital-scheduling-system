# 医院智能排班管理系统

## 项目介绍

医院智能排班管理系统是一个基于Java Spring Boot、Vue.js和Redis的多端智能排班解决方案，旨在提高医院排班效率，优化人力资源配置，提升医院管理水平。

系统支持PC端和微信小程序端，实现了智能排班、角色权限管理、调班申请与审核、排班问题反馈等核心功能。

## 技术栈

### 后端
- **框架**：Java Spring Boot
- **ORM**：MyBatis
- **数据库**：MySQL
- **缓存**：Redis
- **安全**：Spring Security

### 前端
- **框架**：Vue.js
- **UI组件库**：Element UI
- **构建工具**：Vue CLI

### 小程序
- **框架**：uni-app
- **UI组件库**：uView UI

### 核心算法
- **智能排班**：贪心算法

## 功能特性

### 1. 智能排班
- 基于贪心算法自动生成排班方案
- 考虑医生专业特长、工作负荷、休假需求等因素
- 提高排班效率约40%

### 2. 多角色权限管理
- **医院职工**：查看个人排班、提交调班申请、反馈排班问题
- **科室主任**：创建/编辑科室排班、审核调班申请、自定义班型
- **管理员**：用户管理、系统配置、查看全医院排班汇总

### 3. 调班管理
- 职工提交调班申请
- 科室主任在线审核
- 系统自动更新排班

### 4. 排班查询
- 支持按日/周/月筛选个人排班表
- 多端同步，随时查看

### 5. 问题反馈
- 职工可反馈排班问题
- 管理员及时处理与回复

### 6. 系统配置
- 初始化基础班型
- 设置数据备份周期

## 项目结构

```
hospitalRegistePublic-master/
├── hospital-registration-back-end/  # 后端代码
│   ├── pipilin-admin/             # 后台管理模块
│   ├── pipilin-common/            # 公共模块
│   ├── pipilin-framework/         # 框架模块
│   └── pipilin-system/            # 系统核心模块
├── hospital-registration-front-end/  # 前端代码
│   ├── public/                    # 静态资源
│   └── src/                       # 源代码
│       ├── assets/                # 资源文件
│       ├── components/            # 组件
│       ├── views/                 # 页面
│       └── main.js                # 入口文件
└── hospital-registration-wx/      # 小程序代码
    ├── public/                    # 静态资源
    └── src/                       # 源代码
        ├── pages/                 # 页面
        └── main.js                # 入口文件
```

## 安装部署

### 后端部署
1. 克隆项目到本地
   ```bash
   git clone https://github.com/cm727/hospital-scheduling-system.git
   ```

2. 配置数据库
   - 创建MySQL数据库，导入数据库脚本
   - 修改 `application.yml` 中的数据库配置

3. 构建项目
   ```bash
   cd hospital-registration-back-end
   mvn clean package
   ```

4. 运行项目
   ```bash
   java -jar pipilin-admin/target/pipilin-admin-3.8.5.jar
   ```

### 前端部署
1. 安装依赖
   ```bash
   cd hospital-registration-front-end
   npm install
   ```

2. 开发环境运行
   ```bash
   npm run dev
   ```

3. 生产环境构建
   ```bash
   npm run build
   ```

### 小程序部署
1. 安装依赖
   ```bash
   cd hospital-registration-wx
   npm install
   ```

2. 运行项目
   - 使用HBuilderX打开项目
   - 运行到微信小程序模拟器

## 核心功能使用

### 智能排班
1. 进入排班管理页面
2. 点击"智能排班"按钮
3. 选择开始日期、结束日期、科室等参数
4. 点击"执行智能排班"生成排班方案

### 调班申请
1. 进入调班申请页面
2. 填写调班日期、班次、原因等信息
3. 提交申请
4. 等待科室主任审核

### 排班查询
1. 进入排班记录页面
2. 使用时间筛选按钮（按日/周/月）
3. 查看筛选结果

### 系统配置
1. 进入系统设置页面
2. 点击"初始化基础班型"创建默认班型
3. 点击"设置数据备份周期"配置备份频率和时间

## 系统截图

### 前端页面
- 排班管理页面
- 智能排班页面
- 调班申请页面
- 系统配置页面

### 小程序页面
- 排班记录页面
- 调班申请页面
- 排班问题反馈页面

## 注意事项

1. 确保MySQL数据库已启动
2. 确保Redis服务已启动
3. 前端和小程序需要配置正确的后端API地址
4. 小程序需要在微信开发者工具中运行

## 许可证

MIT
