# Notion API 错误解决方案

## 🚨 问题描述

在使用 Notion Java SDK 时，您可能遇到以下错误：

### 1. 创建页面时的 Parent 对象错误
```
body.parent.page_id should be a string or not present, instead was `null`.
body.parent.workspace should be not present or `true`, instead was `null`.
body.parent.data_source_id should be defined, instead was `undefined`.
```

### 2. 更新页面时的 Title 属性错误
```
body.properties.Name.title[0].text should be defined, instead was `undefined`.
body.properties.Name.title[0].mention should be defined, instead was `undefined`.
body.properties.Name.title[0].equation should be defined, instead was `undefined`.
```

## ✅ 解决方案

### 1. 使用 NotionApiHelper 辅助类

我们创建了 `NotionApiHelper` 类来帮助构建正确的 Notion API 请求：

```java
// 创建数据库父对象
Parent parent = NotionApiHelper.createDatabaseParent(databaseId);

// 创建标题属性
Map<String, Object> titleProperty = NotionApiHelper.createTitleProperty("页面标题");

// 创建富文本属性
Map<String, Object> descriptionProperty = NotionApiHelper.createRichTextProperty("页面描述");

// 创建选择属性
Map<String, Object> priorityProperty = NotionApiHelper.createSelectProperty("High");

// 创建复选框属性
Map<String, Object> completedProperty = NotionApiHelper.createCheckboxProperty(false);
```

### 2. 正确的 Parent 对象创建

```java
// ❌ 错误的方式
Parent parent = new Parent();
parent.setType("database_id");
parent.setDatabaseId(databaseId);
// 缺少必要的字段设置

// ✅ 正确的方式
Parent parent = NotionApiHelper.createDatabaseParent(databaseId);
// 或者手动创建
Parent parent = new Parent();
parent.setType("database_id");
parent.setDatabaseId(databaseId);
// 确保不设置其他不需要的字段
```

### 3. 正确的 Title 属性创建

```java
// ❌ 错误的方式
Map<String, Object> titleProperty = new HashMap<>();
titleProperty.put("type", "title");
Map<String, Object> titleContent = new HashMap<>();
titleContent.put("content", "标题内容");  // 缺少 type 和 text 结构
titleProperty.put("title", new Object[]{titleContent});

// ✅ 正确的方式
Map<String, Object> titleProperty = NotionApiHelper.createTitleProperty("标题内容");
// 或者手动创建
Map<String, Object> titleProperty = new HashMap<>();
titleProperty.put("type", "title");

Map<String, Object> titleText = new HashMap<>();
titleText.put("type", "text");
titleText.put("text", Map.of("content", "标题内容"));

titleProperty.put("title", new Object[]{titleText});
```

## 📚 完整的示例

### 创建页面示例

```java
public void createPageExample(NotionClient client, String databaseId) {
    try {
        // 1. 创建父对象
        Parent parent = NotionApiHelper.createDatabaseParent(databaseId);
        
        // 2. 创建页面属性
        Map<String, Object> properties = new HashMap<>();
        properties.put("Name", NotionApiHelper.createTitleProperty("新页面标题"));
        properties.put("Description", NotionApiHelper.createRichTextProperty("页面描述"));
        properties.put("Priority", NotionApiHelper.createSelectProperty("High"));
        properties.put("Completed", NotionApiHelper.createCheckboxProperty(false));
        properties.put("Progress", NotionApiHelper.createNumberProperty(25));
        
        // 3. 创建页面请求
        PageCreateRequest request = new PageCreateRequest();
        request.setParent(parent);
        request.setProperties(properties);
        
        // 4. 执行创建
        Page page = client.pages().create(request);
        System.out.println("页面创建成功: " + page.getUrl());
        
    } catch (NotionApiException e) {
        System.err.println("创建页面失败: " + e.getMessage());
    }
}
```

### 更新页面示例

```java
public void updatePageExample(NotionClient client, String pageId) {
    try {
        // 1. 创建更新属性
        Map<String, Object> properties = new HashMap<>();
        properties.put("Name", NotionApiHelper.createTitleProperty("更新后的标题"));
        properties.put("Description", NotionApiHelper.createRichTextProperty("更新后的描述"));
        properties.put("Completed", NotionApiHelper.createCheckboxProperty(true));
        properties.put("Progress", NotionApiHelper.createNumberProperty(100));
        
        // 2. 创建更新请求
        PageUpdateRequest request = new PageUpdateRequest();
        request.setProperties(properties);
        
        // 3. 执行更新
        Page page = client.pages().update(pageId, request);
        System.out.println("页面更新成功: " + page.getUrl());
        
    } catch (NotionApiException e) {
        System.err.println("更新页面失败: " + e.getMessage());
    }
}
```

## 🛠️ 可用的辅助方法

`NotionApiHelper` 类提供了以下方法：

| 方法 | 描述 | 示例 |
|------|------|------|
| `createDatabaseParent(String databaseId)` | 创建数据库父对象 | `NotionApiHelper.createDatabaseParent("db-id")` |
| `createPageParent(String pageId)` | 创建页面父对象 | `NotionApiHelper.createPageParent("page-id")` |
| `createWorkspaceParent()` | 创建工作区父对象 | `NotionApiHelper.createWorkspaceParent()` |
| `createTitleProperty(String title)` | 创建标题属性 | `NotionApiHelper.createTitleProperty("标题")` |
| `createRichTextProperty(String content)` | 创建富文本属性 | `NotionApiHelper.createRichTextProperty("内容")` |
| `createNumberProperty(Number number)` | 创建数字属性 | `NotionApiHelper.createNumberProperty(100)` |
| `createSelectProperty(String optionName)` | 创建选择属性 | `NotionApiHelper.createSelectProperty("High")` |
| `createMultiSelectProperty(String... options)` | 创建多选属性 | `NotionApiHelper.createMultiSelectProperty("Tag1", "Tag2")` |
| `createDateProperty(String date)` | 创建日期属性 | `NotionApiHelper.createDateProperty("2024-01-01")` |
| `createCheckboxProperty(boolean checked)` | 创建复选框属性 | `NotionApiHelper.createCheckboxProperty(true)` |
| `createUrlProperty(String url)` | 创建 URL 属性 | `NotionApiHelper.createUrlProperty("https://example.com")` |
| `createEmailProperty(String email)` | 创建邮箱属性 | `NotionApiHelper.createEmailProperty("user@example.com")` |
| `createPhoneNumberProperty(String phone)` | 创建电话号码属性 | `NotionApiHelper.createPhoneNumberProperty("+1234567890")` |

## 🔍 调试技巧

### 1. 启用详细日志

```properties
# 在 application.properties 中
logging.level.com.notion.sdk=DEBUG
logging.level.com.notion.sdk.service.BaseService=TRACE
```

### 2. 检查请求内容

```java
// 在发送请求前，打印请求内容
ObjectMapper mapper = new ObjectMapper();
String requestJson = mapper.writeValueAsString(request);
logger.debug("Request JSON: {}", requestJson);
```

### 3. 使用错误处理示例

参考 `ErrorHandlingExample.java` 来了解如何处理各种错误情况。

## 📖 相关文件

- `NotionApiHelper.java` - API 请求构建辅助类
- `NotionApiExamples.java` - 完整的 API 使用示例
- `ErrorHandlingExample.java` - 错误处理最佳实践
- `JavaExample.java` - 修复后的基础示例

## 🎯 总结

通过使用 `NotionApiHelper` 辅助类，您可以：

1. ✅ 避免常见的 API 请求格式错误
2. ✅ 快速构建符合 Notion API 规范的请求
3. ✅ 减少调试时间
4. ✅ 提高代码可读性和维护性

记住：始终使用辅助类来构建 API 请求，这样可以确保请求格式的正确性！
