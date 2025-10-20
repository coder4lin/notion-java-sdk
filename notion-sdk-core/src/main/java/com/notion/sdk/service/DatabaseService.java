package com.notion.sdk.service;

import com.notion.sdk.NotionClient;
import com.notion.sdk.model.database.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service for managing Notion databases.
 * 
 * Provides methods for creating, retrieving, updating, and querying databases.
 */
public class DatabaseService extends BaseService {
    
    private static final Logger logger = LoggerFactory.getLogger(DatabaseService.class);
    
    public DatabaseService(NotionClient client) {
        super(client);
    }
    
    /**
     * Retrieves a database by its ID.
     * 
     * @param databaseId The ID of the database to retrieve
     * @return The database object
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Database retrieve(String databaseId) throws com.notion.sdk.exception.NotionApiException {
        logger.info("Retrieving database with ID: {}", databaseId);
        Database database = get("/databases/" + databaseId, Database.class);
        logger.debug("Successfully retrieved database: {} - Title: {}", databaseId, database.getTitle());
        return database;
    }
    
    /**
     * Creates a new database.
     * 
     * @param request The database creation request
     * @return The created database
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Database create(DatabaseCreateRequest request) throws com.notion.sdk.exception.NotionApiException {
        return post("/databases", request, Database.class);
    }
    
    /**
     * Updates an existing database.
     * 
     * @param databaseId The ID of the database to update
     * @param request The database update request
     * @return The updated database
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Database update(String databaseId, DatabaseUpdateRequest request) throws com.notion.sdk.exception.NotionApiException {
        return patch("/databases/" + databaseId, request, Database.class);
    }
    
    /**
     * Queries a database for pages.
     * 
     * @param databaseId The ID of the database to query
     * @param request The query request
     * @return The query response with pages
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public DatabaseQueryResponse query(String databaseId, DatabaseQueryRequest request) throws com.notion.sdk.exception.NotionApiException {
        return post("/databases/" + databaseId + "/query", request, DatabaseQueryResponse.class);
    }
    
    /**
     * Queries a database for pages with default parameters.
     * 
     * @param databaseId The ID of the database to query
     * @return The query response with pages
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public DatabaseQueryResponse query(String databaseId) throws com.notion.sdk.exception.NotionApiException {
        return query(databaseId, new DatabaseQueryRequest());
    }
    
    /**
     * Archives a database.
     * 
     * @param databaseId The ID of the database to archive
     * @return The archived database
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Database archive(String databaseId) throws com.notion.sdk.exception.NotionApiException {
        DatabaseUpdateRequest request = new DatabaseUpdateRequest();
        request.setArchived(true);
        return update(databaseId, request);
    }
    
    /**
     * Unarchives a database.
     * 
     * @param databaseId The ID of the database to unarchive
     * @return The unarchived database
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Database unarchive(String databaseId) throws com.notion.sdk.exception.NotionApiException {
        DatabaseUpdateRequest request = new DatabaseUpdateRequest();
        request.setArchived(false);
        return update(databaseId, request);
    }
}
