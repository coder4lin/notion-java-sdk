package com.notion.sdk.config;

import com.notion.sdk.json.JsonProcessorFactory;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;
import java.time.Duration;

/**
 * Configuration class for NotionClient.
 * 
 * Provides a builder pattern for configuring the Notion client with various options
 * such as API token, timeouts, retry policies, and custom base URL.
 */
@Getter
@Builder
public class NotionConfig {
    
    @NonNull
    private final String apiToken;
    
    @Builder.Default
    private final String baseUrl = "https://api.notion.com/v1";
    
    @Builder.Default
    private final int connectTimeout = 30;
    
    @Builder.Default
    private final int readTimeout = 60;
    
    @Builder.Default
    private final int writeTimeout = 60;
    
    private final RetryConfig retryConfig;
    
    @Builder.Default
    private final boolean enableLogging = true;
    
    @Builder.Default
    private final JsonProcessorFactory.JsonLibraryType jsonLibraryType = JsonProcessorFactory.JsonLibraryType.JACKSON;
    
    
    /**
     * Retry configuration for handling failed requests.
     */
    @Getter
    @Builder
    public static class RetryConfig {
        
        @Builder.Default
        private final int maxRetries = 3;
        
        @Builder.Default
        private final Duration initialDelay = Duration.ofMillis(1000);
        
        @Builder.Default
        private final Duration maxDelay = Duration.ofSeconds(10);
        
        @Builder.Default
        private final double backoffMultiplier = 2.0;
    }
}
