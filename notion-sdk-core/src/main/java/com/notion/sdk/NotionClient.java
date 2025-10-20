package com.notion.sdk;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.notion.sdk.config.NotionConfig;
import com.notion.sdk.service.*;
import com.notion.sdk.interceptor.NotionAuthInterceptor;
import com.notion.sdk.interceptor.NotionLoggingInterceptor;
import com.notion.sdk.interceptor.NotionRetryInterceptor;
import okhttp3.OkHttpClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

/**
 * Main client for interacting with Notion API.
 * 
 * This client can be instantiated directly using the constructor or configured
 * as a Spring bean for dependency injection.
 * 
 * <p>Example usage (direct instantiation):</p>
 * <pre>{@code
 * NotionClient client = new NotionClient("your-api-token");
 * Page page = client.pages().retrieve("page-id");
 * }</pre>
 * 
 * <p>Example usage (Spring):</p>
 * <pre>{@code
 * @Autowired
 * private NotionClient notionClient;
 * }</pre>
 */
public class NotionClient {
    
    private static final Logger logger = LoggerFactory.getLogger(NotionClient.class);
    
    private final NotionConfig config;
    private final OkHttpClient httpClient;
    private final ObjectMapper objectMapper;
    
    // Service instances
    private final PageService pageService;
    private final DatabaseService databaseService;
    private final BlockService blockService;
    private final UserService userService;
    private final SearchService searchService;
    private final CommentService commentService;
    
    /**
     * Creates a new NotionClient with the provided API token.
     * 
     * @param apiToken The Notion API token
     */
    public NotionClient(String apiToken) {
        this(NotionConfig.builder()
                .apiToken(apiToken)
                .build());
    }
    
    /**
     * Creates a new NotionClient with the provided configuration.
     * 
     * @param config The Notion configuration
     */
    public NotionClient(NotionConfig config) {
        logger.info("Initializing NotionClient with configuration...");
        this.config = config;
        
        logger.debug("Creating HTTP client with timeouts - Connect: {}s, Read: {}s, Write: {}s", 
            config.getConnectTimeout(), config.getReadTimeout(), config.getWriteTimeout());
        this.httpClient = createHttpClient();
        
        logger.debug("Creating ObjectMapper for JSON processing");
        this.objectMapper = createObjectMapper();
        
        // Initialize services
        logger.debug("Initializing service instances...");
        this.pageService = new PageService(this);
        this.databaseService = new DatabaseService(this);
        this.blockService = new BlockService(this);
        this.userService = new UserService(this);
        this.searchService = new SearchService(this);
        this.commentService = new CommentService(this);
        
        logger.info("NotionClient successfully initialized with base URL: {} (Logging: {})", 
            config.getBaseUrl(), config.isEnableLogging());
    }
    
    private OkHttpClient createHttpClient() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder()
                .connectTimeout(Duration.ofSeconds(config.getConnectTimeout()))
                .readTimeout(Duration.ofSeconds(config.getReadTimeout()))
                .writeTimeout(Duration.ofSeconds(config.getWriteTimeout()))
                .addInterceptor(new NotionAuthInterceptor(config.getApiToken()));
        
        if (config.isEnableLogging()) {
            logger.debug("Adding logging interceptor");
            builder.addInterceptor(new NotionLoggingInterceptor());
        }
        
        if (config.getRetryConfig() != null) {
            logger.debug("Adding retry interceptor with max retries: {}", config.getRetryConfig().getMaxRetries());
            builder.addInterceptor(new NotionRetryInterceptor(config.getRetryConfig()));
        }
        
        return builder.build();
    }
    
    private ObjectMapper createObjectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.findAndRegisterModules();
        return mapper;
    }
    
    /**
     * Returns the Pages service for managing Notion pages.
     * 
     * @return PageService instance
     */
    public PageService pages() {
        return pageService;
    }
    
    /**
     * Returns the Databases service for managing Notion databases.
     * 
     * @return DatabaseService instance
     */
    public DatabaseService databases() {
        return databaseService;
    }
    
    /**
     * Returns the Blocks service for managing Notion blocks.
     * 
     * @return BlockService instance
     */
    public BlockService blocks() {
        return blockService;
    }
    
    /**
     * Returns the Users service for managing Notion users.
     * 
     * @return UserService instance
     */
    public UserService users() {
        return userService;
    }
    
    /**
     * Returns the Search service for searching Notion content.
     * 
     * @return SearchService instance
     */
    public SearchService search() {
        return searchService;
    }
    
    /**
     * Returns the Comments service for managing Notion comments.
     * 
     * @return CommentService instance
     */
    public CommentService comments() {
        return commentService;
    }
    
    // Getters for internal use
    public NotionConfig getConfig() {
        return config;
    }
    
    public OkHttpClient getHttpClient() {
        return httpClient;
    }
    
    public ObjectMapper getObjectMapper() {
        return objectMapper;
    }
}
