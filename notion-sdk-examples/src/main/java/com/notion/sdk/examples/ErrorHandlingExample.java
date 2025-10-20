package com.notion.sdk.examples;

import com.notion.sdk.NotionClient;
import com.notion.sdk.exception.NotionApiException;
import com.notion.sdk.model.page.Page;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 错误处理最佳实践示例
 * 
 * 这个示例展示了如何正确处理 Notion API 的各种错误情况
 */
public class ErrorHandlingExample {
    
    private static final Logger logger = LoggerFactory.getLogger(ErrorHandlingExample.class);
    
    public static void main(String[] args) {
        String apiToken = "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";
        
        try {
            NotionClient client = new NotionClient(apiToken);
            
            // 示例 1: 处理无效的页面 ID
            handleInvalidPageId(client);
            
            // 示例 2: 处理无效的数据库 ID
            handleInvalidDatabaseId(client);
            
            // 示例 3: 处理权限错误
            handlePermissionError(client);
            
            // 示例 4: 处理网络错误
            handleNetworkError(client);
            
        } catch (Exception e) {
            logger.error("程序执行失败", e);
        }
    }
    
    /**
     * 示例 1: 处理无效的页面 ID
     */
    private static void handleInvalidPageId(NotionClient client) {
        logger.info("=== 示例 1: 处理无效的页面 ID ===");
        
        String invalidPageId = "invalid-page-id-12345";
        
        try {
            Page page = client.pages().retrieve(invalidPageId);
            logger.info("成功获取页面: {}", page.getUrl());
        } catch (NotionApiException e) {
            logger.error("获取页面失败:");
            logger.error("   - 状态码: {}", e.getStatusCode());
            logger.error("   - 错误信息: {}", e.getMessage());
            logger.error("   - 响应内容: {}", e.getResponseBody());
            
            // 根据状态码进行不同的处理
            switch (e.getStatusCode()) {
                case 400:
                    logger.info("💡 建议: 检查页面 ID 格式是否正确");
                    break;
                case 401:
                    logger.info("💡 建议: 检查 API Token 是否有效");
                    break;
                case 403:
                    logger.info("💡 建议: 检查是否有访问该页面的权限");
                    break;
                case 404:
                    logger.info("💡 建议: 页面不存在，请检查页面 ID");
                    break;
                case 429:
                    logger.info("💡 建议: API 请求过于频繁，请稍后重试");
                    break;
                case 500:
                case 502:
                case 503:
                case 504:
                    logger.info("💡 建议: 服务器错误，请稍后重试");
                    break;
                default:
                    logger.info("💡 建议: 未知错误，请检查 API 文档");
            }
        }
    }
    
    /**
     * 示例 2: 处理无效的数据库 ID
     */
    private static void handleInvalidDatabaseId(NotionClient client) {
        logger.info("=== 示例 2: 处理无效的数据库 ID ===");
        
        String invalidDatabaseId = "invalid-database-id-12345";
        
        try {
            // 尝试获取数据库
            var database = client.databases().retrieve(invalidDatabaseId);
            logger.info("成功获取数据库: {}", database.getTitle());
        } catch (NotionApiException e) {
            logger.error("获取数据库失败:");
            logger.error("   - 状态码: {}", e.getStatusCode());
            logger.error("   - 错误信息: {}", e.getMessage());
            
            if (e.getStatusCode() == 400) {
                logger.info("💡 建议: 数据库 ID 格式不正确");
                logger.info("   - 数据库 ID 应该是 32 位十六进制字符串");
                logger.info("   - 例如: 12345678-1234-1234-1234-123456789012");
            } else if (e.getStatusCode() == 404) {
                logger.info("💡 建议: 数据库不存在或已被删除");
            }
        }
    }
    
    /**
     * 示例 3: 处理权限错误
     */
    private static void handlePermissionError(NotionClient client) {
        logger.info("=== 示例 3: 处理权限错误 ===");
        
        // 使用一个可能没有权限访问的页面 ID
        String restrictedPageId = "2725ee575bb380f9a2a5c1ddb5c12203";
        
        try {
            Page page = client.pages().retrieve(restrictedPageId);
            logger.info("成功获取页面: {}", page.getUrl());
        } catch (NotionApiException e) {
            if (e.getStatusCode() == 403) {
                logger.error("权限错误:");
                logger.error("   - 错误信息: {}", e.getMessage());
                logger.error("   - 响应内容: {}", e.getResponseBody());
                
                logger.info("💡 解决权限问题的方法:");
                logger.info("   1. 检查集成是否有访问该页面的权限");
                logger.info("   2. 在 Notion 中邀请集成到工作区");
                logger.info("   3. 确保页面/数据库已与集成共享");
                logger.info("   4. 检查页面的访问权限设置");
            } else {
                logger.error("其他错误: {}", e.getMessage());
            }
        }
    }
    
    /**
     * 示例 4: 处理网络错误
     */
    private static void handleNetworkError(NotionClient client) {
        logger.info("=== 示例 4: 处理网络错误 ===");
        
        // 创建一个配置了重试的客户端
        var config = com.notion.sdk.config.NotionConfig.builder()
                .apiToken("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")
                .retryConfig(com.notion.sdk.config.NotionConfig.RetryConfig.builder()
                        .maxRetries(3)
                        .initialDelay(java.time.Duration.ofMillis(1000))
                        .maxDelay(java.time.Duration.ofSeconds(10))
                        .backoffMultiplier(2.0)
                        .build())
                .build();
        
        NotionClient retryClient = new NotionClient(config);
        
        try {
            // 尝试获取页面（可能会遇到网络问题）
            Page page = retryClient.pages().retrieve("2725ee575bb380f9a2a5c1ddb5c12203");
            logger.info("成功获取页面: {}", page.getUrl());
        } catch (NotionApiException e) {
            logger.error("网络请求失败:");
            logger.error("   - 错误信息: {}", e.getMessage());
            
            if (e.getCause() instanceof java.net.ConnectException) {
                logger.info("💡 建议: 网络连接问题");
                logger.info("   1. 检查网络连接");
                logger.info("   2. 检查防火墙设置");
                logger.info("   3. 检查代理配置");
            } else if (e.getCause() instanceof java.net.SocketTimeoutException) {
                logger.info("💡 建议: 请求超时");
                logger.info("   1. 增加超时时间");
                logger.info("   2. 检查网络速度");
                logger.info("   3. 稍后重试");
            } else {
                logger.info("💡 建议: 其他网络问题，请检查网络配置");
            }
        }
    }
    
    /**
     * 通用的错误处理方法
     */
    public static void handleNotionApiException(NotionApiException e, String operation) {
        logger.error("{} 操作失败:", operation);
        logger.error("   - 状态码: {}", e.getStatusCode());
        logger.error("   - 错误信息: {}", e.getMessage());
        
        if (e.getResponseBody() != null && !e.getResponseBody().isEmpty()) {
            logger.error("   - 响应内容: {}", e.getResponseBody());
        }
        
        // 根据状态码提供具体的建议
        String suggestion = getSuggestionForStatusCode(e.getStatusCode());
        if (suggestion != null) {
            logger.info("💡 建议: {}", suggestion);
        }
    }
    
    /**
     * 根据状态码获取建议
     */
    private static String getSuggestionForStatusCode(int statusCode) {
        switch (statusCode) {
            case 400:
                return "请求参数错误，请检查请求格式和参数";
            case 401:
                return "认证失败，请检查 API Token";
            case 403:
                return "权限不足，请检查访问权限";
            case 404:
                return "资源不存在，请检查 ID 是否正确";
            case 409:
                return "资源冲突，请检查资源状态";
            case 429:
                return "请求过于频繁，请稍后重试";
            case 500:
            case 502:
            case 503:
            case 504:
                return "服务器错误，请稍后重试";
            default:
                return "未知错误，请查看 API 文档";
        }
    }
}
