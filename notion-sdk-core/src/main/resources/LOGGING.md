# Notion Java SDK 日志配置指南

## 概述

Notion Java SDK 提供了全面的日志记录功能，帮助开发者调试和监控 API 调用。日志系统基于 SLF4J 和 Logback，支持多种日志级别和输出方式。

## 日志级别说明

### INFO 级别
- NotionClient 初始化信息
- 服务操作开始和完成（如页面创建、更新等）
- 重试成功信息
- JSON 处理器选择信息

### DEBUG 级别
- HTTP 请求详情（URL、方法）
- 请求和响应时间
- 服务操作详细信息
- JSON 序列化/反序列化信息

### TRACE 级别
- 完整的请求和响应体内容
- 详细的 JSON 数据

### WARN 级别
- 重试操作
- 非致命错误

### ERROR 级别
- API 请求失败
- 重试失败
- 配置错误

## 配置方式

### 1. 使用 Logback 配置文件

将 `logback-spring.xml` 复制到你的项目的 `src/main/resources` 目录下，并根据需要调整日志级别。

### 2. 使用 application.properties

```properties
# 设置 Notion SDK 日志级别
logging.level.com.notion.sdk=INFO

# 设置 HTTP 请求日志级别
logging.level.com.notion.sdk.interceptor.NotionLoggingInterceptor=DEBUG

# 设置重试日志级别
logging.level.com.notion.sdk.interceptor.NotionRetryInterceptor=INFO

# 设置服务操作日志级别
logging.level.com.notion.sdk.service=INFO

# 设置 JSON 处理日志级别
logging.level.com.notion.sdk.json=DEBUG
```

### 3. 使用 application.yml

```yaml
logging:
  level:
    com.notion.sdk: INFO
    com.notion.sdk.interceptor.NotionLoggingInterceptor: DEBUG
    com.notion.sdk.interceptor.NotionRetryInterceptor: INFO
    com.notion.sdk.service: INFO
    com.notion.sdk.json: DEBUG
```

## 日志输出示例

### 客户端初始化
```
2024-01-15 10:30:00.123 [main] INFO  com.notion.sdk.NotionClient - Initializing NotionClient with configuration...
2024-01-15 10:30:00.125 [main] DEBUG com.notion.sdk.NotionClient - Creating HTTP client with timeouts - Connect: 30s, Read: 60s, Write: 60s
2024-01-15 10:30:00.130 [main] DEBUG com.notion.sdk.NotionClient - Adding logging interceptor
2024-01-15 10:30:00.135 [main] DEBUG com.notion.sdk.NotionClient - Adding retry interceptor with max retries: 3
2024-01-15 10:30:00.140 [main] INFO  com.notion.sdk.NotionClient - NotionClient successfully initialized with base URL: https://api.notion.com/v1 (Logging: true)
```

### API 请求
```
2024-01-15 10:30:01.000 [main] INFO  com.notion.sdk.service.PageService - Retrieving page with ID: 12345678-1234-1234-1234-123456789012
2024-01-15 10:30:01.001 [main] DEBUG com.notion.sdk.service.BaseService - Making GET request to endpoint: /pages/12345678-1234-1234-1234-123456789012
2024-01-15 10:30:01.002 [main] DEBUG com.notion.sdk.interceptor.NotionLoggingInterceptor - Request: GET https://api.notion.com/v1/pages/12345678-1234-1234-1234-123456789012
2024-01-15 10:30:01.500 [main] DEBUG com.notion.sdk.interceptor.NotionLoggingInterceptor - Response: 200 OK (498ms)
2024-01-15 10:30:01.501 [main] DEBUG com.notion.sdk.service.BaseService - Request completed in 500ms with status: 200
2024-01-15 10:30:01.502 [main] DEBUG com.notion.sdk.service.PageService - Successfully retrieved page: 12345678-1234-1234-1234-123456789012 - URL: https://www.notion.so/12345678-1234-1234-1234-123456789012
```

### 重试操作
```
2024-01-15 10:30:02.000 [main] WARN  com.notion.sdk.interceptor.NotionRetryInterceptor - Server error 500 on attempt 1/4, retrying in 1000ms for: https://api.notion.com/v1/pages/12345678-1234-1234-1234-123456789012
2024-01-15 10:30:03.000 [main] INFO  com.notion.sdk.interceptor.NotionRetryInterceptor - Request succeeded on attempt 2/4 for: https://api.notion.com/v1/pages/12345678-1234-1234-1234-123456789012
```

## 性能考虑

- **生产环境**：建议使用 INFO 或 WARN 级别，避免过多的 DEBUG 日志
- **开发环境**：可以使用 DEBUG 级别进行详细调试
- **文件日志**：建议配置日志轮转，避免日志文件过大

## 自定义日志配置

你可以根据需要自定义日志配置：

1. **修改日志格式**：调整 `pattern` 中的格式字符串
2. **添加新的输出目标**：如数据库、远程日志服务等
3. **设置不同的日志级别**：为不同的包或类设置不同的日志级别
4. **配置日志过滤**：添加过滤器来过滤敏感信息

## 注意事项

1. **敏感信息**：日志中不会记录 API Token，但会记录请求 URL 和响应内容
2. **性能影响**：TRACE 级别会产生大量日志，可能影响性能
3. **存储空间**：确保有足够的磁盘空间存储日志文件
4. **日志轮转**：建议配置日志轮转策略，避免日志文件过大
