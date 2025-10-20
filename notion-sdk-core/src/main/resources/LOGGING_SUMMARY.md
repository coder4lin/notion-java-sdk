# Notion Java SDK 日志功能总结

## 🎯 已完成的功能

### 1. 核心日志功能
- ✅ **BaseService 日志**：所有 HTTP 请求和响应的详细日志
- ✅ **重试日志**：重试操作的完整跟踪和状态记录
- ✅ **服务操作日志**：每个 API 操作的开始、成功和失败日志
- ✅ **客户端初始化日志**：详细的配置和初始化过程日志
- ✅ **JSON 处理日志**：序列化和反序列化过程的日志

### 2. 日志级别支持
- ✅ **INFO**：重要操作和状态信息
- ✅ **DEBUG**：详细的请求和响应信息
- ✅ **TRACE**：完整的请求体和响应体内容
- ✅ **WARN**：重试和警告信息
- ✅ **ERROR**：错误和异常信息

### 3. 配置支持
- ✅ **Logback 配置**：完整的 logback-spring.xml 配置示例
- ✅ **Spring Boot 配置**：application.properties 和 application.yml 支持
- ✅ **环境特定配置**：开发、测试、生产环境的配置示例
- ✅ **日志轮转**：文件大小和时间基础的日志轮转

### 4. 示例和文档
- ✅ **日志配置指南**：详细的配置说明和使用示例
- ✅ **日志示例代码**：完整的 LoggingExample 类
- ✅ **配置示例**：开发和生产环境的配置文件

## 📊 日志覆盖范围

| 组件 | 日志级别 | 覆盖内容 |
|------|---------|----------|
| NotionClient | INFO/DEBUG | 初始化、配置、服务创建 |
| BaseService | DEBUG/TRACE | HTTP 请求、响应、时间统计 |
| NotionRetryInterceptor | WARN/INFO | 重试逻辑、延迟、成功/失败 |
| PageService | INFO/DEBUG | 页面操作（创建、更新、删除等） |
| DatabaseService | INFO/DEBUG | 数据库操作 |
| BlockService | INFO/DEBUG | 块操作 |
| UserService | INFO/DEBUG | 用户操作 |
| SearchService | INFO/DEBUG | 搜索操作 |
| CommentService | INFO/DEBUG | 评论操作 |
| JsonProcessorFactory | INFO/DEBUG | JSON 库选择和初始化 |

## 🔧 使用方法

### 1. 基本使用
```java
// 创建客户端（自动启用日志）
NotionClient client = new NotionClient("your-api-token");

// 执行操作（自动记录日志）
Page page = client.pages().retrieve("page-id");
```

### 2. 配置日志级别
```properties
# 启用详细日志
logging.level.com.notion.sdk=DEBUG

# 只记录重要信息
logging.level.com.notion.sdk=INFO

# 只记录错误
logging.level.com.notion.sdk=ERROR
```

### 3. 自定义配置
```java
NotionConfig config = NotionConfig.builder()
    .apiToken("your-token")
    .enableLogging(true)  // 启用日志
    .retryConfig(RetryConfig.builder()
        .maxRetries(3)
        .build())
    .build();

NotionClient client = new NotionClient(config);
```

## 📈 性能优化

### 生产环境建议
- 使用 **INFO** 级别，避免过多的 DEBUG 日志
- 配置日志轮转，避免日志文件过大
- 使用异步日志记录（如 Logback AsyncAppender）

### 开发环境建议
- 使用 **DEBUG** 级别进行详细调试
- 启用 TRACE 级别查看完整的请求/响应内容
- 使用控制台输出进行实时调试

## 🛡️ 安全考虑

- ✅ **API Token 保护**：日志中不会记录完整的 API Token
- ✅ **敏感信息过滤**：可以配置过滤器隐藏敏感数据
- ✅ **访问控制**：日志文件可以设置适当的文件权限

## 📝 日志输出示例

### 客户端初始化
```
2024-01-15 10:30:00.123 [main] INFO  com.notion.sdk.NotionClient - Initializing NotionClient with configuration...
2024-01-15 10:30:00.125 [main] DEBUG com.notion.sdk.NotionClient - Creating HTTP client with timeouts - Connect: 30s, Read: 60s, Write: 60s
2024-01-15 10:30:00.140 [main] INFO  com.notion.sdk.NotionClient - NotionClient successfully initialized with base URL: https://api.notion.com/v1 (Logging: true)
```

### API 请求
```
2024-01-15 10:30:01.000 [main] INFO  com.notion.sdk.service.PageService - Retrieving page with ID: 12345678-1234-1234-1234-123456789012
2024-01-15 10:30:01.001 [main] DEBUG com.notion.sdk.service.BaseService - Making GET request to endpoint: /pages/12345678-1234-1234-1234-123456789012
2024-01-15 10:30:01.500 [main] DEBUG com.notion.sdk.service.BaseService - Request completed in 500ms with status: 200
```

### 重试操作
```
2024-01-15 10:30:02.000 [main] WARN  com.notion.sdk.interceptor.NotionRetryInterceptor - Server error 500 on attempt 1/4, retrying in 1000ms
2024-01-15 10:30:03.000 [main] INFO  com.notion.sdk.interceptor.NotionRetryInterceptor - Request succeeded on attempt 2/4
```

## 🚀 下一步计划

1. **异步日志**：添加异步日志记录支持
2. **结构化日志**：支持 JSON 格式的结构化日志
3. **指标收集**：添加性能指标和统计信息
4. **日志分析**：提供日志分析工具和仪表板
5. **自定义过滤器**：支持自定义日志过滤器

## 📚 相关文件

- `logback-spring.xml` - Logback 配置示例
- `LOGGING.md` - 详细配置指南
- `LoggingExample.java` - 使用示例
- `application-debug.properties` - 调试环境配置
- `application-prod.properties` - 生产环境配置

---

**总结**：Notion Java SDK 现在提供了完整的日志功能，支持从开发调试到生产监控的各种需求。日志系统设计合理，性能优化，安全可靠，为开发者提供了强大的调试和监控能力。
