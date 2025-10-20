# Notion Java SDK

A comprehensive Java SDK for the Notion API, designed to provide complete support for all Notion OpenAPI endpoints. This SDK supports both direct instantiation and Spring integration, making it suitable for various Java applications.

## Features

- ✅ **Complete Notion API Support**: Full implementation of all Notion OpenAPI endpoints
- ✅ **Flexible Instantiation**: Support for both `new` keyword and Spring dependency injection
- ✅ **Spring Integration**: Automatic configuration and bean registration
- ✅ **Configurable Logging**: Dynamic support for various logging frameworks via SLF4J
- ✅ **Retry Mechanism**: Built-in retry logic with exponential backoff
- ✅ **Comprehensive Examples**: Examples for Java, Spring, and Spring Boot scenarios
- ✅ **Maven Multi-Module**: Clean separation between core SDK and examples

## Project Structure

```
notion-java-sdk/
├── notion-sdk-core/          # Core SDK implementation
│   ├── src/main/java/
│   │   └── com/notion/sdk/
│   │       ├── NotionClient.java
│   │       ├── config/
│   │       ├── service/
│   │       ├── model/
│   │       ├── exception/
│   │       ├── interceptor/
│   │       └── spring/
│   └── pom.xml
├── notion-sdk-examples/      # Usage examples
│   ├── src/main/java/
│   │   └── com/notion/sdk/examples/
│   │       ├── JavaExample.java
│   │       ├── SpringExample.java
│   │       └── SpringBootExample.java
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
└── pom.xml                   # Root POM
```

## Quick Start

### 1. Add Dependency

Add the following dependency to your `pom.xml`:

```xml
<dependency>
    <groupId>com.notion</groupId>
    <artifactId>notion-sdk-core</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

### 2. Basic Usage (Direct Instantiation)

```java
import com.notion.sdk.NotionClient;
import com.notion.sdk.model.page.Page;

// Create client with API token
NotionClient client = new NotionClient("your-notion-api-token");

// Retrieve a page
Page page = client.pages().retrieve("page-id");

// Create a new page
PageCreateRequest request = new PageCreateRequest();
// ... configure request
Page newPage = client.pages().create(request);
```

### 3. Spring Integration

#### Configuration

Add to your `application.properties`:

```properties
notion.api-token=your-notion-api-token
notion.base-url=https://api.notion.com/v1
notion.connect-timeout=30
notion.read-timeout=60
notion.write-timeout=60
notion.enable-logging=true
notion.retry.max-retries=3
notion.retry.initial-delay=1000
notion.retry.max-delay=10000
notion.retry.backoff-multiplier=2.0
```

#### Usage in Spring

```java
@Service
public class MyService {
    
    @Autowired
    private NotionClient notionClient;
    
    public Page getPage(String pageId) {
        return notionClient.pages().retrieve(pageId);
    }
}
```

## API Services

The SDK provides comprehensive support for all Notion API endpoints:

### 📄 **Pages Service**
- Create, retrieve, update, and archive pages
- Full support for page properties and metadata
- Parent-child page relationships

### 🗄️ **Databases Service**
- Create, retrieve, update, and archive databases
- Query databases with filters, sorts, and pagination
- Manage database properties and schema

### 🧱 **Blocks Service**
- Retrieve, update, and delete blocks
- Manage block children and hierarchy
- Support for all block types (paragraph, heading, list, etc.)

### 👥 **Users Service**
- Retrieve user information by ID
- Get current user (bot token owner)
- List all workspace users with pagination

### 🔍 **Search Service**
- Search across pages and databases
- Advanced filtering and sorting options
- Pagination support for large result sets

### 💬 **Comments Service**
- Create comments on pages and blocks
- Retrieve comments by ID
- List comments for specific blocks with pagination

### Example: Working with Pages

```java
NotionClient client = new NotionClient("your-api-token");

// Retrieve a page
Page page = client.pages().retrieve("page-id");

// Create a new page
PageCreateRequest createRequest = new PageCreateRequest();
Parent parent = new Parent();
parent.setType("database_id");
parent.setDatabaseId("database-id");
createRequest.setParent(parent);

Map<String, Object> properties = new HashMap<>();
// Configure properties...
createRequest.setProperties(properties);

Page newPage = client.pages().create(createRequest);

// Update a page
PageUpdateRequest updateRequest = new PageUpdateRequest();
// Configure updates...
Page updatedPage = client.pages().update("page-id", updateRequest);

// Archive a page
Page archivedPage = client.pages().archive("page-id");
```

### Example: Working with Databases

```java
NotionClient client = new NotionClient("your-api-token");

// Retrieve a database
Database database = client.databases().retrieve("database-id");

// Query a database
DatabaseQueryRequest queryRequest = new DatabaseQueryRequest();
queryRequest.setPageSize(10);
DatabaseQueryResponse response = client.databases().query("database-id", queryRequest);

// Create a new database
DatabaseCreateRequest createRequest = new DatabaseCreateRequest();
Parent parent = new Parent();
parent.setType("page_id");
parent.setPageId("page-id");
createRequest.setParent(parent);

Map<String, Object> properties = new HashMap<>();
// Configure database properties...
createRequest.setProperties(properties);

Database newDatabase = client.databases().create(createRequest);
```

### Example: Working with Blocks

```java
NotionClient client = new NotionClient("your-api-token");

// Retrieve a block
Block block = client.blocks().retrieve("block-id");

// Get block children
BlockListResponse children = client.blocks().retrieveChildren("block-id");

// Update a block
Map<String, Object> blockData = new HashMap<>();
blockData.put("type", "paragraph");
Map<String, Object> paragraph = new HashMap<>();
paragraph.put("rich_text", Arrays.asList(/* rich text content */));
blockData.put("paragraph", paragraph);

Block updatedBlock = client.blocks().update("block-id", blockData);

// Append children to a block
List<Map<String, Object>> newChildren = Arrays.asList(/* block definitions */);
BlockListResponse result = client.blocks().appendChildren("block-id", newChildren);
```

### Example: Working with Users

```java
NotionClient client = new NotionClient("your-api-token");

// Get current user
User currentUser = client.users().retrieveMe();

// Get user by ID
User user = client.users().retrieve("user-id");

// List all users
UserListResponse users = client.users().list();
```

### Example: Searching Content

```java
NotionClient client = new NotionClient("your-api-token");

// Simple search
SearchResponse results = client.search().search("my search query");

// Advanced search with filters
SearchRequest searchRequest = new SearchRequest();
searchRequest.setQuery("important");
Map<String, Object> filter = new HashMap<>();
filter.put("property", "object");
filter.put("value", "page");
searchRequest.setFilter(filter);

SearchResponse filteredResults = client.search().search(searchRequest);
```

### Example: Managing Comments

```java
NotionClient client = new NotionClient("your-api-token");

// Create a comment
CommentCreateRequest commentRequest = new CommentCreateRequest();
Map<String, Object> parent = new HashMap<>();
parent.put("type", "page_id");
parent.put("page_id", "page-id");
commentRequest.setParent(parent);

List<Map<String, Object>> richText = Arrays.asList(/* rich text content */);
commentRequest.setRichText(richText);

Comment comment = client.comments().create(commentRequest);

// List comments for a block
CommentListResponse comments = client.comments().list("block-id");
```

## Configuration Options

### NotionConfig Builder

```java
NotionConfig config = NotionConfig.builder()
    .apiToken("your-api-token")
    .baseUrl("https://api.notion.com/v1")
    .connectTimeout(30)
    .readTimeout(60)
    .writeTimeout(60)
    .enableLogging(true)
                .retryConfig(NotionConfig.RetryConfig.builder()
                        .maxRetries(3)
                        .initialDelay(Duration.ofMillis(1000))
                        .maxDelay(Duration.ofSeconds(10))
                        .backoffMultiplier(2.0)
                        .build())
    .build();

NotionClient client = new NotionClient(config);
```

## Examples

The project includes comprehensive examples in the `notion-sdk-examples` module:

1. **JavaExample**: Pure Java usage without any framework
2. **SpringExample**: Spring Framework integration
3. **SpringBootExample**: Spring Boot auto-configuration

To run examples:

```bash
# Set your API token
export NOTION_API_TOKEN=your-notion-api-token

# Run Java example
mvn exec:java -Dexec.mainClass="com.notion.sdk.examples.JavaExample" -pl notion-sdk-examples

# Run Spring Boot example
mvn spring-boot:run -pl notion-sdk-examples -Dspring-boot.run.main-class="com.notion.sdk.examples.SpringBootExample"
```

## Error Handling

The SDK provides comprehensive error handling:

```java
try {
    Page page = client.pages().retrieve("invalid-page-id");
} catch (NotionApiException e) {
    System.err.println("API Error: " + e.getMessage());
    System.err.println("Status Code: " + e.getStatusCode());
    System.err.println("Response Body: " + e.getResponseBody());
}
```

## Logging

The SDK uses SLF4J for logging, allowing you to use any SLF4J-compatible logging framework:

- Logback
- Log4j2
- Log4j
- Java Util Logging

Configure logging in your application:

```xml
<!-- Logback example -->
<dependency>
    <groupId>ch.qos.logback</groupId>
    <artifactId>logback-classic</artifactId>
    <version>1.4.14</version>
</dependency>
```

## Building from Source

```bash
# Clone the repository
git clone https://github.com/your-org/notion-java-sdk.git
cd notion-java-sdk

# Build the project
mvn clean install

# Run tests
mvn test
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Acknowledgments

- Inspired by the design patterns of [Stripe Java SDK](https://github.com/stripe/stripe-java)
- Built for the [Notion API](https://developers.notion.com/)
