package com.notion.sdk.examples;

import com.notion.sdk.NotionClient;
import com.notion.sdk.config.NotionConfig;
import com.notion.sdk.exception.NotionApiException;
import com.notion.sdk.model.page.Page;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 示例：演示 Notion SDK 的日志功能
 * 
 * 这个示例展示了如何配置和使用 Notion SDK 的日志功能。
 * 运行此示例时，你会看到详细的日志输出，包括：
 * - 客户端初始化日志
 * - HTTP 请求和响应日志
 * - 服务操作日志
 * - 错误和重试日志
 */
public class LoggingExample {
    
    private static final Logger logger = LoggerFactory.getLogger(LoggingExample.class);
    
    public static void main(String[] args) {
        // 替换为你的实际 Notion API Token
        String apiToken = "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";
        
        if (apiToken == null || apiToken.trim().isEmpty()) {
            logger.error("请设置 NOTION_API_TOKEN 环境变量");
            return;
        }
        
        try {
            // 示例 1: 基本日志配置
            basicLoggingExample(apiToken);
            
            // 示例 2: 详细日志配置
            detailedLoggingExample(apiToken);
            
            // 示例 3: 错误处理日志
            errorHandlingExample(apiToken);
            
        } catch (Exception e) {
            logger.error("运行日志示例时发生错误", e);
        }
    }
    
    /**
     * 示例 1: 基本日志配置
     * 使用默认配置，只显示 INFO 级别的日志
     */
    private static void basicLoggingExample(String apiToken) throws NotionApiException {
        logger.info("=== 基本日志配置示例 ===");
        
        // 创建客户端（会显示初始化日志）
        NotionClient client = new NotionClient(apiToken);
        
        // 尝试获取页面（会显示操作日志）
        String pageId = "2725ee575bb380f9a2a5c1ddb5c12203";
        try {
            Page page = client.pages().retrieve(pageId);
            logger.info("成功获取页面: {}", page.getUrl());
        } catch (NotionApiException e) {
            logger.warn("无法获取页面 (这是预期的，因为使用了测试 ID): {}", e.getMessage());
        }
    }
    
    /**
     * 示例 2: 详细日志配置
     * 启用详细日志，显示 HTTP 请求详情
     */
    private static void detailedLoggingExample(String apiToken) throws NotionApiException {
        logger.info("=== 详细日志配置示例 ===");
        
        // 创建带有详细日志配置的客户端
        NotionConfig config = NotionConfig.builder()
                .apiToken(apiToken)
                .enableLogging(true)  // 启用日志
                .retryConfig(NotionConfig.RetryConfig.builder()
                        .maxRetries(2)
                        .initialDelay(java.time.Duration.ofMillis(500))
                        .maxDelay(java.time.Duration.ofSeconds(5))
                        .backoffMultiplier(2.0)
                        .build())
                .build();
        
        NotionClient client = new NotionClient(config);
        
        // 尝试获取页面（会显示详细的 HTTP 请求日志）
        String pageId = "2725ee575bb380f9a2a5c1ddb5c12203";
        try {
            Page page = client.pages().retrieve(pageId);
            logger.info("成功获取页面: {}", page.getUrl());
        } catch (NotionApiException e) {
            logger.warn("无法获取页面 (这是预期的，因为使用了测试 ID): {}", e.getMessage());
        }
    }
    
    /**
     * 示例 3: 错误处理日志
     * 演示错误和重试的日志记录
     */
    private static void errorHandlingExample(String apiToken) throws NotionApiException {
        logger.info("=== 错误处理日志示例 ===");
        
        // 创建带有重试配置的客户端
        NotionConfig config = NotionConfig.builder()
                .apiToken(apiToken)
                .enableLogging(true)
                .retryConfig(NotionConfig.RetryConfig.builder()
                        .maxRetries(3)
                        .initialDelay(java.time.Duration.ofMillis(1000))
                        .maxDelay(java.time.Duration.ofSeconds(10))
                        .backoffMultiplier(2.0)
                        .build())
                .build();
        
        NotionClient client = new NotionClient(config);
        
        // 尝试使用无效的页面 ID（会触发错误日志）
        String invalidPageId = "invalid-page-id";
        try {
            Page page = client.pages().retrieve(invalidPageId);
            logger.info("成功获取页面: {}", page.getUrl());
        } catch (NotionApiException e) {
            logger.error("获取页面失败 - 状态码: {}, 响应: {}", 
                e.getStatusCode(), e.getResponseBody());
        }
    }
}
