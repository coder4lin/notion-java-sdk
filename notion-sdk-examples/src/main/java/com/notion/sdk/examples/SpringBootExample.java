package com.notion.sdk.examples;

import com.notion.sdk.NotionClient;
import com.notion.sdk.exception.NotionApiException;
import com.notion.sdk.model.page.Page;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

/**
 * Example demonstrating how to use NotionClient in a Spring Boot application.
 * 
 * This example shows:
 * - Spring Boot auto-configuration
 * - Using application.properties for configuration
 * - CommandLineRunner for demonstration
 */
@SpringBootApplication
public class SpringBootExample {
    
    public static void main(String[] args) {
        SpringApplication.run(SpringBootExample.class, args);
    }
}

/**
 * Example service that runs when the Spring Boot application starts.
 */
@Component
class NotionBootServiceExample implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(NotionBootServiceExample.class);
    
    @Autowired
    private NotionClient notionClient;
    
    @Override
    public void run(String... args) throws Exception {
        logger.info("=== Spring Boot Integration Example ===");
        
        // The NotionClient is automatically configured from application.properties
        logger.info("NotionClient configured with base URL: {}", notionClient.getConfig().getBaseUrl());
        logger.info("Retry configuration: max retries = {}", 
                notionClient.getConfig().getRetryConfig() != null ? 
                notionClient.getConfig().getRetryConfig().getMaxRetries() : "not configured");
        
        // Example: Retrieve a page
        String pageId = "2725ee575bb380f9a2a5c1ddb5c12203";
        try {
            Page page = notionClient.pages().retrieve(pageId);
            logger.info("Retrieved page: {}", page.getUrl());
        } catch (NotionApiException e) {
            logger.warn("Could not retrieve page (this is expected if page ID is not valid): {}", e.getMessage());
        }
        
        // Example: Demonstrate all available services
        demonstrateServices();
    }
    
    private void demonstrateServices() {
        logger.info("=== Available Notion Services ===");
        logger.info("Pages service: {}", notionClient.pages().getClass().getSimpleName());
        logger.info("Databases service: {}", notionClient.databases().getClass().getSimpleName());
        logger.info("Blocks service: {}", notionClient.blocks().getClass().getSimpleName());
        logger.info("Users service: {}", notionClient.users().getClass().getSimpleName());
        logger.info("Search service: {}", notionClient.search().getClass().getSimpleName());
        logger.info("Comments service: {}", notionClient.comments().getClass().getSimpleName());
    }
}
