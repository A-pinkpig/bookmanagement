# 图书管理系统

基于Spring Boot + MyBatis + Thymeleaf实现的图书信息管理系统。

## 技术栈

- Spring Boot 4.0.1
- MyBatis 4.0.1
- Thymeleaf
- MySQL 8.0
- Lombok
- Spring Validation

## 功能特性

1.  图书信息查询（支持按书号、书名、作者、类别条件查询）
2.  新增图书信息（带数据校验）
3.  编辑图书信息
4.  删除图书信息
5.  美观的UI界面，响应式设计

## 数据库配置

### 1. 创建数据库

执行 `database.sql` 文件中的SQL语句创建数据库和表：

```sql
-- 在MySQL中执行
source database.sql
```

或者直接在MySQL客户端中执行 `database.sql` 文件。

### 2. 数据库连接配置

数据库连接信息已配置在 `application.properties` 中：
- 数据库名：bookmanagement
- 用户名：root
- 密码：123456
- 端口：3306

如需修改，请编辑 `src/main/resources/application.properties` 文件。

## 运行项目

### 前置条件

1. JDK 25（或根据pom.xml中的Java版本调整）
2. Maven 3.6+
3. MySQL 8.0

### 运行步骤

1. 确保MySQL服务已启动
2. 执行 `database.sql` 创建数据库和表
3. 在项目根目录执行：
   ```bash
   mvn spring-boot:run
   ```
4. 访问 http://localhost:8080

## 项目结构

```
bookmanagement/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/bookmanagement/
│   │   │       ├── BookmanagementApplication.java  # 主应用类
│   │   │       ├── controller/                      # 控制器层
│   │   │       │   ├── BookController.java
│   │   │       │   └── IndexController.java
│   │   │       ├── service/                         # 服务层
│   │   │       │   ├── BookService.java
│   │   │       │   └── impl/
│   │   │       │       └── BookServiceImpl.java
│   │   │       ├── mapper/                          # 数据访问层
│   │   │       │   └── BookMapper.java
│   │   │       └── entity/                          # 实体类
│   │   │           └── Book.java
│   │   └── resources/
│   │       ├── application.properties               # 配置文件
│   │       ├── mapper/                              # MyBatis映射文件
│   │       │   └── BookMapper.xml
│   │       ├── static/                              # 静态资源
│   │       │   └── css/
│   │       │       └── style.css
│   │       └── templates/                           # Thymeleaf模板
│   │           ├── book-list.html
│   │           ├── book-add.html
│   │           └── book-edit.html
│   └── test/                                        # 测试代码
├── database.sql                                     # 数据库脚本
├── pom.xml                                          # Maven配置
└── README.md                                        # 项目说明
```

## 使用说明

### 查询图书

1. 访问 http://localhost:8080/book/list
2. 在搜索表单中输入查询条件（书号、书名、作者、类别）
3. 点击"查询"按钮进行搜索
4. 点击"重置"按钮清空查询条件

### 新增图书

1. 点击"新增图书"按钮
2. 填写必填字段（标有*的字段）
3. 点击"提交"按钮保存
4. 系统会自动校验数据格式和书号唯一性

### 编辑图书

1. 在图书列表中点击"编辑"按钮
2. 修改图书信息
3. 点击"更新"按钮保存修改

### 删除图书

1. 在图书列表中点击"删除"按钮
2. 确认删除操作
3. 图书将被永久删除

## 数据校验

系统对以下字段进行校验：

- **书号**：必填，最大长度50字符，必须唯一
- **书名**：必填，最大长度200字符
- **作者**：必填，最大长度100字符
- **价格**：必填，必须大于等于0，支持两位小数
- **出版社**：必填，最大长度100字符
- **类别**：必填，最大长度50字符
- **摘要**：可选，最大长度1000字符

## 注意事项

1. 确保MySQL服务正常运行
2. 确保数据库连接信息正确
3. 首次运行前请先执行 `database.sql` 创建数据库表
4. 如果Java版本不匹配，请修改 `pom.xml` 中的 `java.version` 属性

## 开发环境

- IDE: IntelliJ IDEA
- JDK: 25
- Spring Boot: 4.0.1
- MySQL: 8.0

"# bookmanagement" 
