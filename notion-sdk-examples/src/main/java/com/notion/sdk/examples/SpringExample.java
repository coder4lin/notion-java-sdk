package com.notion.sdk.examples;

import com.notion.sdk.NotionClient;
import com.notion.sdk.exception.NotionApiException;
import com.notion.sdk.model.page.Page;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

/**
 * Example demonstrating how to use NotionClient in a Spring application.
 * 
 * This example shows:
 * - Configuring NotionClient as a Spring bean
 * - Using dependency injection to access the client
 * - Spring-based configuration
 */
@Configuration
@ComponentScan
public class SpringExample {
    
    public static void main(String[] args) {
        // Set the API token as a system property or environment variable
        System.setProperty("notion.api-token", System.getenv("NOTION_API_TOKEN"));
        
        // Create Spring application context
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringExample.class);
        
        // Get the example service
        NotionServiceExample service = context.getBean(NotionServiceExample.class);
        
        try {
            service.runExample();
        } catch (Exception e) {
            LoggerFactory.getLogger(SpringExample.class).error("Error running Spring example", e);
        } finally {
            context.close();
        }
    }
}

/**
 * Example service that uses NotionClient through dependency injection.
 */
@Component
class NotionServiceExample {
    
    private static final Logger logger = LoggerFactory.getLogger(NotionServiceExample.class);
    
    @Autowired
    private NotionClient notionClient;
    
    public void runExample() throws NotionApiException {
        logger.info("=== Spring Integration Example ===");
        
        // The NotionClient is automatically configured and injected
        logger.info("NotionClient configured with base URL: {}", notionClient.getConfig().getBaseUrl());
        
        // Example: Retrieve a page
        String pageId = "your-page-id-here";
        try {
            Page page = notionClient.pages().retrieve(pageId);
            logger.info("Retrieved page: {}", page.getUrl());
        } catch (NotionApiException e) {
            logger.warn("Could not retrieve page (this is expected if page ID is not valid): {}", e.getMessage());
        }
        
        // Example: Use other services
        logger.info("Available services:");
        logger.info("- Pages: {}", notionClient.pages());
        logger.info("- Databases: {}", notionClient.databases());
        logger.info("- Blocks: {}", notionClient.blocks());
        logger.info("- Users: {}", notionClient.users());
        logger.info("- Search: {}", notionClient.search());
        logger.info("- Comments: {}", notionClient.comments());
    }
}
