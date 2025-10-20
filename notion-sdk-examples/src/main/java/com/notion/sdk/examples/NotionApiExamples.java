package com.notion.sdk.examples;

import com.notion.sdk.NotionClient;
import com.notion.sdk.exception.NotionApiException;
import com.notion.sdk.model.common.Parent;
import com.notion.sdk.model.page.Page;
import com.notion.sdk.model.page.PageCreateRequest;
import com.notion.sdk.model.page.PageUpdateRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

/**
 * 完整的 Notion API 使用示例
 * 
 * 这个示例展示了如何正确使用 Notion Java SDK 进行各种操作
 */
public class NotionApiExamples {
    
    private static final Logger logger = LoggerFactory.getLogger(NotionApiExamples.class);
    
    public static void main(String[] args) {
        // 替换为你的实际 Notion API Token
        String apiToken = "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";
        
        if (apiToken == null || apiToken.trim().isEmpty()) {
            logger.error("请设置 NOTION_API_TOKEN 环境变量");
            return;
        }
        
        try {
            // 创建客户端
            NotionClient client = new NotionClient(apiToken);
            
            // 示例 1: 获取页面信息
            retrievePageExample(client);
            
            // 示例 2: 创建页面（需要有效的数据库 ID）
            createPageExample(client);
            
            // 示例 3: 更新页面（需要有效的页面 ID）
            updatePageExample(client);
            
            // 示例 4: 搜索内容
            searchExample(client);
            
        } catch (Exception e) {
            logger.error("运行示例时发生错误", e);
        }
    }
    
    /**
     * 示例 1: 获取页面信息
     */
    private static void retrievePageExample(NotionClient client) {
        logger.info("=== 示例 1: 获取页面信息 ===");
        
        String pageId = "2725ee575bb380f9a2a5c1ddb5c12203";
        
        try {
            Page page = client.pages().retrieve(pageId);
            logger.info("✅ 成功获取页面:");
            logger.info("   - ID: {}", page.getId());
            logger.info("   - URL: {}", page.getUrl());
            logger.info("   - 创建时间: {}", page.getCreatedTime());
            logger.info("   - 最后编辑时间: {}", page.getLastEditedTime());
            logger.info("   - 是否已归档: {}", page.getArchived());
        } catch (NotionApiException e) {
            logger.warn("❌ 无法获取页面 (使用测试 ID): {}", e.getMessage());
        }
    }
    
    /**
     * 示例 2: 创建页面
     * 注意：需要有效的数据库 ID 才能成功创建页面
     */
    private static void createPageExample(NotionClient client) {
        logger.info("=== 示例 2: 创建页面 ===");
        
        // 注意：这里使用的是测试数据库 ID，实际使用时需要替换为真实的数据库 ID
        String databaseId = "2725ee575bb380f9a2a5c1ddb5c12203";
        
        try {
            // 创建父对象（数据库）
            Parent parent = NotionApiHelper.createDatabaseParent(databaseId);
            
            // 创建页面属性
            Map<String, Object> properties = new HashMap<>();
            properties.put("Name", NotionApiHelper.createTitleProperty("Notion Java SDK 测试页面"));
            properties.put("Description", NotionApiHelper.createRichTextProperty("这是一个通过 Notion Java SDK 创建的测试页面"));
            properties.put("Priority", NotionApiHelper.createSelectProperty("High"));
            properties.put("Completed", NotionApiHelper.createCheckboxProperty(false));
            properties.put("Progress", NotionApiHelper.createNumberProperty(25));
            
            // 创建页面请求
            PageCreateRequest request = new PageCreateRequest();
            request.setParent(parent);
            request.setProperties(properties);
            
            Page page = client.pages().create(request);
            logger.info("✅ 成功创建页面:");
            logger.info("   - ID: {}", page.getId());
            logger.info("   - URL: {}", page.getUrl());
            
        } catch (NotionApiException e) {
            logger.warn("❌ 无法创建页面 (使用测试数据库 ID): {}", e.getMessage());
            logger.info("💡 提示：要成功创建页面，请:");
            logger.info("   1. 在 Notion 中创建一个数据库");
            logger.info("   2. 获取数据库的 ID（从 URL 中）");
            logger.info("   3. 将 databaseId 变量替换为真实的数据库 ID");
            logger.info("   4. 确保你的集成有访问该数据库的权限");
        }
    }
    
    /**
     * 示例 3: 更新页面
     * 注意：需要有效的页面 ID 才能成功更新页面
     */
    private static void updatePageExample(NotionClient client) {
        logger.info("=== 示例 3: 更新页面 ===");
        
        String pageId = "2725ee575bb380f9a2a5c1ddb5c12203";
        
        try {
            // 创建更新属性
            Map<String, Object> properties = new HashMap<>();
            properties.put("Name", NotionApiHelper.createTitleProperty("已更新的页面标题"));
            properties.put("Description", NotionApiHelper.createRichTextProperty("这个页面已经被 Notion Java SDK 更新了"));
            properties.put("Completed", NotionApiHelper.createCheckboxProperty(true));
            properties.put("Progress", NotionApiHelper.createNumberProperty(100));
            
            // 创建更新请求
            PageUpdateRequest request = new PageUpdateRequest();
            request.setProperties(properties);
            
            Page page = client.pages().update(pageId, request);
            logger.info("✅ 成功更新页面:");
            logger.info("   - ID: {}", page.getId());
            logger.info("   - URL: {}", page.getUrl());
            logger.info("   - 最后编辑时间: {}", page.getLastEditedTime());
            
        } catch (NotionApiException e) {
            logger.warn("❌ 无法更新页面 (使用测试页面 ID): {}", e.getMessage());
            logger.info("💡 提示：要成功更新页面，请:");
            logger.info("   1. 获取一个真实页面的 ID");
            logger.info("   2. 将 pageId 变量替换为真实的页面 ID");
            logger.info("   3. 确保你的集成有编辑该页面的权限");
        }
    }
    
    /**
     * 示例 4: 搜索内容
     */
    private static void searchExample(NotionClient client) {
        logger.info("=== 示例 4: 搜索内容 ===");
        
        try {
            // 搜索所有内容
            var searchResponse = client.search().search("");
            logger.info("✅ 搜索完成:");
            logger.info("   - 找到 {} 个结果", searchResponse.getResults().size());
            logger.info("   - 是否有更多结果: {}", searchResponse.getHasMore());
            
            if (!searchResponse.getResults().isEmpty()) {
                var firstResult = searchResponse.getResults().get(0);
            }
            
        } catch (NotionApiException e) {
            logger.warn("❌ 搜索失败: {}", e.getMessage());
        }
    }
}
