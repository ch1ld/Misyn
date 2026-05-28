# SpringMVC





## 依赖



### spring-context 

Spring 核心

**依赖代码** 

```xml
<dependency>
    <groupId>org.springframework</groupId>
    <artifactId>spring-context</artifactId>
    <version>${spring.version}</version>
</dependency>
```

**作用**

Spring 最核心包，提供 **IOC 容器、Bean 管理、注解、AOP 基础、资源加载、事件监听** 等所有 Spring 基础能力。

- 负责创建、管理项目中所有对象（Controller、Service、Mapper、工具类）
- 支持`@Component`、`@Autowired`、`@Value`等常用注解
- 是整个项目的基石，**所有 Spring 项目必备**

---

### spring-webmvc

Web 层核心

**依赖代码** 

```xml
<dependency>
    <groupId>org.springframework</groupId>
    <artifactId>spring-webmvc</artifactId>
    <version>${spring.version}</version>
</dependency>
```

**作用** 

SpringMVC 核心包，**专门处理 Web 请求**，传统 MVC 架构的核心：

- 前端控制器`DispatcherServlet`、请求分发、视图解析
- 注解支持：`@Controller`、`@RequestMapping`、`@RequestParam`、`@ResponseBody`等 Web 专属注解
- 数据绑定、类型转换、异常处理器、拦截器、文件上传等 Web 功能

---

### spring-test

**依赖代码**

```xml
<dependency>
	<groupId>org.springframework</groupId>
	<artifactId>spring-test</artifactId>
	<version>${spring.version}</version>
	<scope>test</scope>
</dependency>
```

**作用**

- 让测试**拥有 Spring 环境**，可以自动注入 Service
- 加载你的 **Spring 核心配置文件**，包括连接数据库，事务以及注入mapper

---

### junit

**依赖代码**

```xml
<dependency>
    <groupId>junit</groupId>
    <artifactId>junit</artifactId>
    <version>4.13.2</version>
    <scope>test</scope>
</dependency>
```

**作用**

让你能在代码里写 @Test 方法，直接运行测试，不用写 main 方法

---

### spring-jdbc

**依赖代码**

```xml
<dependency>
    <groupId>org.springframework</groupId>
    <artifactId>spring-jdbc</artifactId>
    <version>${spring.version}</version>
</dependency>
```

**作用**

Spring 对 JDBC 的封装，同时提供**事务管理、数据源管理**能力：

- 简化原生 JDBC 繁琐的连接、关闭、异常处理代码

- 提供声明式事务底层支持（`@Transactional`注解依赖此包）

- 整合数据源（连接池），统一管理数据库连接

---

### mysql-connector-j

**依赖代码**

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>8.4.0</version>
</dependency>
```

**作用**

Java 程序连接 MySQL 数据库的驱动包，实现 JDBC 协议与 MySQL 服务端通信。

- MySQL8.x 专用驱动，支持新的认证协议、时区、SSL 等特性

---

### mybatis

**依赖代码**

```xml
<dependency>
    <groupId>org.mybatis</groupId>
    <artifactId>mybatis</artifactId>
    <version>3.5.16</version>
</dependency>
```

**作用**

主流持久层框架，替代原生 JDBC，负责 SQL 编写、参数映射、结果集封装：

- 自定义 XML / 注解 SQL，灵活操作数据库
- 实体类和数据库表字段自动映射
- 分页、动态 SQL、缓存等数据库增强功能

---

### mybatis-spring

**依赖代码**

```xml
<dependency>
    <groupId>org.mybatis</groupId>
    <artifactId>mybatis-spring</artifactId>
    <version>3.0.3</version>
</dependency>
```

**作用**

**桥梁包**，专门用来把 MyBatis 和 Spring 容器整合在一起

1. 让 Spring 接管`SqlSessionFactory`、`SqlSession`、Mapper 代理对象
2. Mapper 接口可以直接通过`@Autowired`注入，不用手动获取
3. 整合 Spring 事务，MyBatis 操作自动加入 Spring 事务管理

---

### HikariCP

**依赖代码**

```xml
<dependency>
    <groupId>com.zaxxer</groupId>
    <artifactId>HikariCP</artifactId>
    <version>5.0.1</version>
</dependency>
```

**作用**

数据库连接池

提前创建一批数据库连接，重复复用，避免频繁创建 / 销毁连接，提升性能

- Spring6 官方推荐的默认连接池，性能优于 C3P0、Druid
- 统一管理连接超时、最大连接数、空闲连接等参数

---

### spring-test

**依赖代码**

```xml
<dependency>
    <groupId>org.springframework</groupId>
    <artifactId>spring-test</artifactId>
    <version>${spring.version}</version>
    <scope>test</scope>
</dependency>
```

**作用**

用于在测试环境中**启动 Spring 容器**

测试项目中的 Service、Mapper、Controller、数据库操作、事务等功能

---

### jakarta.servlet-api

Servlet 规范 API

**依赖代码** 

```xml
<dependency>
    <groupId>jakarta.servlet</groupId>
    <artifactId>jakarta.servlet-api</artifactId>
    <version>6.0.0</version>
    <scope>provided</scope>
</dependency>
```

**作用** 

Java Web 标准规范包，定义了 Servlet、Filter、Listener、HttpServletRequest、HttpServletResponse 等 Web 核心接口。

- 项目编译时需要这套 API 做代码提示、语法校验
- **运行时由 Tomcat10 + 容器自身提供**，所以作用域设为 `provided`（只编译、不打包进 WAR）

---

### Lombok

**依赖代码 ** 

```xml
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <version>1.18.34</version>
    <optional>true</optional>
</dependency>
```

**作用** 

通过注解自动生成实体类的`getter/setter、构造器、toString`等方法，减少重复代码。

常用注解：`@Data`、`@NoArgsConstructor`、`@AllArgsConstructor` `@Slf4j`

---

### slf4j-api

**依赖代码**

```xml
<dependency>
    <groupId>org.slf4j</groupId>
    <artifactId>slf4j-api</artifactId>
    <version>2.0.9</version>
</dependency>
```

**作用**

定义打印日志的方式，即`logback`

---

### logback-classic

**依赖代码**

```xml
<dependency>
    <groupId>ch.qos.logback</groupId>
    <artifactId>logback-classic</artifactId>
    <version>1.4.15</version>
</dependency>
```

**作用**

真正打印日志的对象是logback

lombok的`@Slf4j`注解只是自动生成

`private static final Logger log = LoggerFactory.getLogger(xxx.class);`

----

### validation-api

**依赖代码**

```xml
<dependency>
    <groupId>javax.validation</groupId>
    <artifactId>validation-api</artifactId>
    <version>2.0.1.Final</version>
</dependency>
```

**作用**

它是 **Java 官方制定的参数校验规范（接口）**。

里面只定义了**一系列注解和标准** ：

- `@NotBlank` 
- `@NotNull` 
- `@Size` 
- `@Email ` 
- `@Valid` 

---

### hibernate-validator

**依赖代码**

```xml
<dependency>
    <groupId>org.hibernate</groupId>
    <artifactId>hibernate-validator</artifactId>
    <version>6.2.0.Final</version>
</dependency>
```

**作用**

它是 **validation-api 的官方实现** 

---

### jackson-core

**依赖代码**

```xml
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-core</artifactId>
    <version>2.13.5</version>
</dependency>
```

**作用** 

- 读取 JSON 字符串
- 写出 JSON 字符串
- 底层流处理、字符解析

---

### jackson-annotations

**依赖代码** 

```xml
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-annotations</artifactId>
    <version>2.13.5</version>
</dependency>
```

**作用** 

注解包

- `@JsonFormat` 日期格式化

- `@JsonIgnore` 忽略字段

- `@JsonProperty` 改字段名

- `@JsonSerialize` 自定义序列化

---

### jackson-databind

**依赖代码** 

```xml
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
    <version>2.13.5</version>
</dependency>
```

**作用** 

数据绑定，将 **json** 与 **对象** 相互转换

导入这个会自动导入其他的两个jackson依赖

---







## 插件

### jetty

```xml
<plugin>
    <groupId>org.eclipse.jetty</groupId>
    <artifactId>jetty-maven-plugin</artifactId>
    <version>11.0.26</version>
    <configuration>
        <!-- 热部署 (1 开启, 0关闭) -->
        <scan>1</scan>
        <webApp>
            <!-- api的公共前缀 -->
            <contextPath>/</contextPath>
        </webApp>
        <httpConnector>
            <port>8080</port>
        </httpConnector>
    </configuration>
</plugin>
```









## xml配置



### web.xml 

```xml
<?xml version="1.0" encoding="UTF-8"?>
<web-app xmlns="https://jakarta.ee/xml/ns/jakartaee"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="https://jakarta.ee/xml/ns/jakartaee
         https://jakarta.ee/xml/ns/jakartaee/web-app_6_0.xsd"
         version="6.0">

    <!-- 配置 Spring 核心配置文件位置 -->
    <context-param>
        <param-name>contextConfigLocation</param-name>
        <param-value>classpath:spring/applicationContext.xml</param-value>
    </context-param>

    <!-- 启动 Spring 容器的监听器 -->
    <listener>
        <listener-class>org.springframework.web.context.ContextLoaderListener</listener-class>
    </listener>

    <!-- 配置 SpringMVC 前端控制器 -->
    <servlet>
        <servlet-name>springmvc</servlet-name>
        <servlet-class>org.springframework.web.servlet.DispatcherServlet</servlet-class>
        <init-param>
            <param-name>contextConfigLocation</param-name>
            <param-value>classpath:spring/springmvc.xml</param-value>
        </init-param>
        <load-on-startup>1</load-on-startup>
    </servlet>

    <!-- 拦截所有请求，交给 SpringMVC 处理 -->
    <servlet-mapping>
        <servlet-name>springmvc</servlet-name>
        <url-pattern>/</url-pattern>
    </servlet-mapping>

</web-app>
```

---

### applicationContext.xml

```xml
<?xml version="1.0" encoding="UTF-8"?>
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xmlns:context="http://www.springframework.org/schema/context"
       xmlns:tx="http://www.springframework.org/schema/tx"
       xsi:schemaLocation="
        http://www.springframework.org/schema/beans
        http://www.springframework.org/schema/beans/spring-beans.xsd
        http://www.springframework.org/schema/context
        http://www.springframework.org/schema/context/spring-context.xsd
        http://www.springframework.org/schema/tx
        http://www.springframework.org/schema/tx/spring-tx.xsd">


    <!-- 自动扫描包 -->
    <!-- 让Spring自动找 @Service @Repository 等注解 -->
    <context:component-scan base-package="com.example">
        <!-- 不扫描Controller -->
        <context:exclude-filter type="annotation" expression="org.springframework.stereotype.Controller"/>
    </context:component-scan>


    <!-- 数据库连接池（HikariCP） -->
    <!-- 连接MySQL数据库 -->
    <bean id="dataSource" class="com.zaxxer.hikari.HikariDataSource" destroy-method="close">
        <!-- 数据库驱动（MySQL8 必须带 cj） -->
        <property name="driverClassName" value="com.mysql.cj.jdbc.Driver"/>
        <!-- 数据库地址 -->
        <property name="jdbcUrl" value="jdbc:mysql://localhost:3306/你的数据库名?useSSL=false&amp;serverTimezone=Asia/Shanghai"/>
        <!-- 数据库账号 -->
        <property name="username" value="数据库账号"/>
        <!-- 数据库密码 -->
        <property name="password" value="数据库密码"/>
    </bean>


    <!-- MyBatis 核心工厂 SqlSessionFactory -->
    <!-- 作用：整合 MyBatis + Spring -->
    <bean id="sqlSessionFactory" class="org.mybatis.spring.SqlSessionFactoryBean">
        <!-- 数据库连接 -->
        <property name="dataSource" ref="dataSource"/>
        <!-- 实体类包（自动别名） -->
        <property name="typeAliasesPackage" value="com.example.entity"/>
        <!-- Mapper XML 文件位置 -->
        <property name="mapperLocations" value="classpath:mapper/*.xml"/>
    </bean>


    <!-- 自动扫描 Mapper 接口 -->
    <!-- 让Spring自动找到所有Mapper -->
    <bean class="org.mybatis.spring.mapper.MapperScannerConfigurer">
        <property name="basePackage" value="com.example.mapper"/>
    </bean>

    <!-- 事务管理器 -->
    <bean id="transactionManager" class="org.springframework.jdbc.datasource.DataSourceTransactionManager">
        <property name="dataSource" ref="dataSource"/>
    </bean>


    <!-- 开启注解事务 @Transactional -->
    <tx:annotation-driven transaction-manager="transactionManager"/>

</beans>
```

---

### springmvc.xml

```xml
<?xml version="1.0" encoding="UTF-8"?>
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xmlns:context="http://www.springframework.org/schema/context"
       xmlns:mvc="http://www.springframework.org/schema/mvc"
       xsi:schemaLocation="
        http://www.springframework.org/schema/beans
        http://www.springframework.org/schema/beans/spring-beans.xsd
        http://www.springframework.org/schema/context
        http://www.springframework.org/schema/context/spring-context.xsd
        http://www.springframework.org/schema/mvc
        http://www.springframework.org/schema/mvc/spring-mvc.xsd">


    <!-- 只扫描 @Controller 注解 -->
    <context:component-scan base-package="com.example.controller"/>


    <!-- 开启 SpringMVC 注解驱动 -->
    <!-- 支持 @GetMapping @PostMapping @RestController 返回 JSON -->
    <mvc:annotation-driven/>

    <!-- 放行静态资源 -->
    <mvc:default-servlet-handler/>
    
    <!-- 跨域配置：允许所有前端请求 -->
	<mvc:cors>
    	<mvc:mapping path="/**"
                 	 allowed-origins="*"
                 	 allowed-methods="GET,POST,PUT,DELETE,OPTIONS"
                 	 allowed-headers="*"
                 	 allow-credentials="false"/>
	</mvc:cors>
</beans>
```

---

### logback.xml

```xml
<?xml version="1.0" encoding="UTF-8"?>
<configuration scan="true" scanPeriod="60 seconds" debug="false">

    <property name="LOG_PATH" value="logs"/>
    <property name="LOG_FILE" value="project"/>
    <property name="ENCODING" value="UTF-8"/>


    <!-- 控制台输出 -->
    <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
        <encoder class="ch.qos.logback.classic.encoder.PatternLayoutEncoder">
            <pattern>%d{yyyy-MM-dd HH:mm:ss} [%thread] %highlight(%-5level) %cyan(%logger{36}) - %msg%n</pattern>
            <charset>${ENCODING}</charset>
        </encoder>
    </appender>
    
    <!-- 文件输出 -->
    <appender name="FILE" class="ch.qos.logback.core.rolling.RollingFileAppender">
        <!-- 当前日志文件路径 -->
        <file>${LOG_PATH}/${LOG_FILE}.log</file>

        <!-- 滚动策略：按天切割 -->
        <rollingPolicy class="ch.qos.logback.core.rolling.TimeBasedRollingPolicy">
            <!-- 日志命名规则 -->
            <fileNamePattern>${LOG_PATH}/${LOG_FILE}-%d{yyyy-MM-dd}.log</fileNamePattern>

            <!-- 日志保留天数：10天 -->
            <maxHistory>10</maxHistory>
            <!-- 总日志大小上限：1GB -->
            <totalSizeCap>1GB</totalSizeCap>
            <!-- 启动时清理过期日志 -->
            <cleanHistoryOnStart>true</cleanHistoryOnStart>
        </rollingPolicy>

        <!-- 日志输出格式 -->
        <encoder>
            <pattern>%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n</pattern>
            <charset>${ENCODING}</charset>
        </encoder>
    </appender>

    <!-- 根日志配置 -->
    <root level="INFO">
        <appender-ref ref="CONSOLE"/>
        <appender-ref ref="FILE"/>
    </root>


    <!-- 自定义包日志级别 -->
    <logger name="com.zust.qyf.UserManger.mapper" level="DEBUG"/>
</configuration>
```

---





## 注解



























## 开发技巧



### 打印日志

#### 依赖项

```xml
<artifactId>slf4j-api</artifactId>
<artifactId>logback-classic</artifactId>
<artifactId>lombok</artifactId>
```

#### XML 配置

在`resources` 目录下新建 `logback.xml`

#### 使用示例

```java
@Slf4j // 只需这一个注解
@Service
public class UserService {
    public void login(String username, String password) {
        // 1. 普通信息日志
        log.info("用户开始登录，用户名：{}", username);
        try {
            // 业务逻辑
            if ("admin".equals(username) && "123456".equals(password)) {
                log.info("用户【{}】登录成功", username);
            } else {
                log.warn("用户【{}】登录失败，密码错误", username);
            }
        } catch (Exception e) {
            // 2. 错误日志 + 打印异常堆栈
            log.error("用户登录出现异常，用户名：{}", username, e);
        }
    }
}
```







### service 测试

#### 依赖项 

```xml
<artifactId>junit</artifactId>
<artifactId>spring-test</artifactId>
```

#### 使用示例

```java
package com.project.service;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = "classpath:spring/applicationContext.xml")
@Slf4j
public class UserServiceTest {

    @Autowired
    private UserService userService;

    // 正常业务
    @Test
    public void testLogin_Success() {
        log.info("======= 测试：登录成功 =======");
        String result = userService.login("admin", "123456");
        log.info("返回结果：{}", result);
        Assert.assertEquals("登录成功", result);
    }


    // 测试：业务异常
    @Test
    public void testLogin_PasswordError() {
        log.info("======= 测试：密码错误 → 抛全局异常 =======");
        try {
            userService.login("admin", "111111");
            Assert.fail("预期抛出全局异常，但未抛出！");
        } catch (GlobalException e) {
            log.info("捕获全局异常：{}", e.getMessage());
            Assert.assertEquals("密码错误", e.getMessage());
        }
    }

    // 测试：极简版异常
    @Test(expected = GlobalException.class)
    public void testLogin_QuickException() {
        log.info("======= 测试：极简版全局异常 =======");
        userService.login("不存在的用户", "123456");
    }

    // 测试：空参数非法请求
    @Test
    public void testLogin_NullParam() {
        log.info("======= 测试：空参数异常 =======");
        try {
            userService.login(null, null);
            Assert.fail("预期抛出异常");
        } catch (GlobalException e) {
            log.info("捕获异常：{}", e.getMessage());
        }
    }
}
```



### 统一返回结果

```java
@Data
public class Result<T> {

    private Integer code;
    private String msg;
    private T data;

    // ====================== 【成功】 ======================
    // 成功 + 带数据
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg("操作成功");
        result.setData(data);
        return result;
    }

    // 成功 + 自定义提示 + 带数据
    public static <T> Result<T> success(String msg, T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg(msg);
        result.setData(data);
        return result;
    }

    // ====================== 【失败】 ======================
    // 通用失败（自定义状态码 + 提示）
    public static <T> Result<T> fail(int code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        result.setData(null);
        return result;
    }

    // 参数错误（固定400）
    public static <T> Result<T> badRequest(String msg) {
        return fail(400, msg);
    }

    // 服务器错误（固定500）
    public static <T> Result<T> serverError() {
        return fail(500, "服务器繁忙，请稍后再试");
    }
}
```







### 参数校验

#### 依赖项

```xml
<artifactId>hibernate-validator</artifactId>
<artifactId>validation-api</artifactId>
```

#### XML 配置

再`springmvc.xml`中添加下列配置实现异常自动捕获

```xml
<!-- 删除原有的 <mvc:annotation-driven/> -->
<mvc:annotation-driven validator="validator"/>

<bean id="validator" class="org.springframework.validation.beanvalidation.LocalValidatorFactoryBean">
    <property name="providerClass" value="org.hibernate.validator.HibernateValidator"/>
</bean>
```

#### 使用示例

**实体类** 上加注解

```java
@Data
public class User {
    @NotBlank(message = "用户名不能为空")
    private String username;

    @NotBlank(message = "密码不能为空")
    private String password;
}
```

**Controller** 只需要加 `@Valid` 

```java
@PostMapping("/login")
public Result login(@Valid @RequestBody User user) {
    return Result.success("成功");
}
```

**全局异常捕获类** 需要添加参数校验异常





### 异常处理

不想写try - catch，用一个 **异常捕获类** 捕获整个项目的所有异常

#### 状态码

```
200   操作成功
500   服务器异常（系统错误）
400   参数校验失败（@Valid 不通过）
404   接口不存在
405   请求方式错误（GET/POST 乱用）
401   未登录（Token 无效）
403   无权限（禁止访问）
```

#### 异常捕获类

```java
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // 参数校验异常 → 固定返回 400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<?> valid(MethodArgumentNotValidException e) {
        String msg = e.getBindingResult().getFieldError().getDefaultMessage();
        log.error("【参数校验异常】：{}", msg, e);
        return Result.badRequest(msg);
    }

    // 业务异常 → 固定返回 500
    @ExceptionHandler(BusinessException.class)
    public Result<?> business(BusinessException e) {
        log.error("【业务异常】：{}", e.getMessage(), e);
        return Result.fail(500, e.getMessage());
    }

    // 系统未知异常 → 固定返回 500
    @ExceptionHandler(Exception.class)
    public Result<?> exception(Exception e) {
        log.error("【系统未知异常】：", e);
        return Result.fail(500, "服务器繁忙，请稍后再试");
    }
}
```





## 一些功能



### 邮箱注册

### github/weichat 登录

### websocket

### AI







