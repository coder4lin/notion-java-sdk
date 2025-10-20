package com.notion.sdk.examples;

import com.notion.sdk.NotionClient;
import com.notion.sdk.config.NotionConfig;
import com.notion.sdk.exception.NotionApiException;
import com.notion.sdk.model.page.Page;
import com.notion.sdk.model.page.PageCreateRequest;
import com.notion.sdk.model.page.PageUpdateRequest;
import com.notion.sdk.model.common.Parent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

/**
 * Example demonstrating how to use NotionClient in a pure Java application.
 * 
 * This example shows:
 * - Creating a NotionClient instance directly
 * - Configuring the client with custom settings
 * - Basic page operations (retrieve, create, update)
 */
public class JavaExample {
    
    private static final Logger logger = LoggerFactory.getLogger(JavaExample.class);

    // 注意：这些是示例 ID，实际使用时需要替换为真实的 Notion 页面和数据库 ID
    private static final String pageId = "2725ee575bb380f9a2a5c1ddb5c12203";
    private static final String databaseId = "2725ee575bb38076821bd1d0f7aaa4f1";
    
    public static void main(String[] args) {
        // Replace with your actual Notion API token
        //String apiToken = System.getenv("NOTION_API_TOKEN");
        String apiToken = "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";
        if (apiToken == null || apiToken.trim().isEmpty()) {
            logger.error("Please set NOTION_API_TOKEN environment variable");
            return;
        }
        
        try {
            // Example 1: Simple client creation
            simpleClientExample(apiToken);
            
            // Example 2: Advanced client configuration
            advancedClientExample(apiToken);
            
        } catch (Exception e) {
            logger.error("Error running examples", e);
        }
    }
    
    /**
     * Example of creating a simple NotionClient with just an API token.
     */
    private static void simpleClientExample(String apiToken) throws NotionApiException {
        logger.info("=== Simple Client Example ===");
        
        // Create client with just API token
        NotionClient client = new NotionClient(apiToken);
        
        // Retrieve a page (replace with actual page ID)
        try {
            Page page = client.pages().retrieve(pageId);
            logger.info("Retrieved page: {}", page.getUrl());
        } catch (NotionApiException e) {
            logger.warn("Could not retrieve page (this is expected if page ID is not valid): {}", e.getMessage());
            logger.info("提示：请将 pageId 替换为真实的 Notion 页面 ID");
        }
    }
    
    /**
     * Example of creating a NotionClient with advanced configuration.
     */
    private static void advancedClientExample(String apiToken) throws NotionApiException {
        logger.info("=== Advanced Client Example ===");
        
        // Create client with custom configuration
        NotionConfig config = NotionConfig.builder()
                .apiToken(apiToken)
                .baseUrl("https://api.notion.com/v1")
                .connectTimeout(30)
                .readTimeout(60)
                .writeTimeout(60)
                .enableLogging(true)
                .retryConfig(NotionConfig.RetryConfig.builder()
                        .maxRetries(3)
                        .initialDelay(java.time.Duration.ofMillis(1000))
                        .maxDelay(java.time.Duration.ofSeconds(10))
                        .backoffMultiplier(2.0)
                        .build())
                .build();
        
        NotionClient client = new NotionClient(config);
        
        // Example: Create a new page
        createPageExample(client);
        
        // Example: Update a page
        updatePageExample(client);
    }
    
    /**
     * Example of creating a new page.
     */
    private static void createPageExample(NotionClient client) throws NotionApiException {
        logger.info("=== Create Page Example ===");
        
        // 使用辅助类创建正确的 parent 对象
        Parent parent = NotionApiHelper.createDatabaseParent(databaseId);
        
        // 创建页面属性
        Map<String, Object> properties = new HashMap<>();
        
        // 使用辅助类创建标题属性
        properties.put("Name", NotionApiHelper.createTitleProperty("Hello from Notion Java SDK!"));
        
        // 添加其他属性示例
        properties.put("Description", NotionApiHelper.createRichTextProperty("This is a test page created by Notion Java SDK"));
        properties.put("Priority", NotionApiHelper.createSelectProperty("High"));
        properties.put("Completed", NotionApiHelper.createCheckboxProperty(false));
        
        // Create the page request
        PageCreateRequest request = new PageCreateRequest();
        request.setParent(parent);
        request.setProperties(properties);
        
        try {
            Page page = client.pages().create(request);
            logger.info("Created page: {}", page.getUrl());
        } catch (NotionApiException e) {
            logger.warn("Could not create page (this is expected if database ID is not valid): {}", e.getMessage());
            logger.info("提示：请将 databaseId 替换为真实的 Notion 数据库 ID");
        }
    }
    
    /**
     * Example of updating a page.
     */
    private static void updatePageExample(NotionClient client) throws NotionApiException {
        logger.info("=== Update Page Example ===");
        
        // 创建更新属性
        Map<String, Object> properties = new HashMap<>();
        
        // 使用辅助类更新标题
        properties.put("Name", NotionApiHelper.createTitleProperty("Updated title from Notion Java SDK!"));
        
        // 更新其他属性
        properties.put("Description", NotionApiHelper.createRichTextProperty("This page has been updated by Notion Java SDK"));
        properties.put("Completed", NotionApiHelper.createCheckboxProperty(true));
        
        // Create the update request
        PageUpdateRequest request = new PageUpdateRequest();
        request.setProperties(properties);
        
        try {
            Page page = client.pages().update(pageId, request);
            logger.info("Updated page: {}", page.getUrl());
        } catch (NotionApiException e) {
            logger.warn("Could not update page (this is expected if page ID is not valid): {}", e.getMessage());
            logger.info("提示：请将 pageId 替换为真实的 Notion 页面 ID");
        }
    }
}
