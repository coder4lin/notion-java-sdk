package com.notion.sdk.spring.boot.autoconfigure;

import com.notion.sdk.NotionClient;
import com.notion.sdk.config.NotionConfig;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Auto-configuration for NotionClient.
 * 
 * This configuration automatically creates a NotionClient bean when:
 * - NotionClient class is on the classpath
 * - notion.api-token property is configured
 * - No existing NotionClient bean is found
 */
@Configuration
@ConditionalOnClass(NotionClient.class)
@EnableConfigurationProperties(NotionProperties.class)
public class NotionAutoConfiguration {
    
    private final NotionProperties properties;
    
    public NotionAutoConfiguration(NotionProperties properties) {
        this.properties = properties;
    }
    
    @Bean
    @ConditionalOnMissingBean
    @ConditionalOnProperty(prefix = "notion", name = "api-token")
    public NotionConfig notionConfig() {
        NotionConfig.RetryConfig retryConfig = NotionConfig.RetryConfig.builder()
                .maxRetries(properties.getRetry().getMaxRetries())
                .initialDelay(properties.getRetry().getInitialDelay())
                .maxDelay(properties.getRetry().getMaxDelay())
                .backoffMultiplier(properties.getRetry().getBackoffMultiplier())
                .build();
        
        return NotionConfig.builder()
                .apiToken(properties.getApiToken())
                .baseUrl(properties.getBaseUrl())
                .connectTimeout(properties.getConnectTimeout())
                .readTimeout(properties.getReadTimeout())
                .writeTimeout(properties.getWriteTimeout())
                .enableLogging(properties.isEnableLogging())
                .retryConfig(retryConfig)
                .build();
    }
    
    @Bean
    @ConditionalOnMissingBean
    public NotionClient notionClient(NotionConfig notionConfig) {
        return new NotionClient(notionConfig);
    }
}
