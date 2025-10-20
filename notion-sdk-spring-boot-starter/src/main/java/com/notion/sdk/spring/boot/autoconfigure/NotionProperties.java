package com.notion.sdk.spring.boot.autoconfigure;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

/**
 * Configuration properties for Notion SDK.
 * 
 * These properties can be configured in application.properties or application.yml
 * with the prefix "notion".
 */
@Data
@ConfigurationProperties(prefix = "notion")
public class NotionProperties {
    
    /**
     * Notion API token (required)
     */
    private String apiToken;
    
    /**
     * Base URL for Notion API (default: https://api.notion.com/v1)
     */
    private String baseUrl = "https://api.notion.com/v1";
    
    /**
     * Connection timeout in seconds (default: 30)
     */
    private int connectTimeout = 30;
    
    /**
     * Read timeout in seconds (default: 60)
     */
    private int readTimeout = 60;
    
    /**
     * Write timeout in seconds (default: 60)
     */
    private int writeTimeout = 60;
    
    /**
     * Enable/disable logging (default: true)
     */
    private boolean enableLogging = true;
    
    /**
     * Retry configuration
     */
    private Retry retry = new Retry();
    
    /**
     * Retry configuration properties
     */
    @Data
    public static class Retry {
        /**
         * Maximum number of retries (default: 3)
         */
        private int maxRetries = 3;
        
        /**
         * Initial delay in milliseconds (default: 1000)
         */
        private Duration initialDelay = Duration.ofMillis(1000);
        
        /**
         * Maximum delay in milliseconds (default: 10000)
         */
        private Duration maxDelay = Duration.ofMillis(10000);
        
        /**
         * Backoff multiplier (default: 2.0)
         */
        private double backoffMultiplier = 2.0;
    }
}
