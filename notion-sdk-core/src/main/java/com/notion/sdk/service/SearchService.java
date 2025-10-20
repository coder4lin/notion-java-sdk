package com.notion.sdk.service;

import com.notion.sdk.NotionClient;
import com.notion.sdk.model.search.SearchRequest;
import com.notion.sdk.model.search.SearchResponse;

/**
 * Service for searching Notion content.
 * 
 * Provides methods for searching pages and databases.
 */
public class SearchService extends BaseService {
    
    public SearchService(NotionClient client) {
        super(client);
    }
    
    /**
     * Searches for pages and databases.
     * 
     * @param request The search request
     * @return The search response with results
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public SearchResponse search(SearchRequest request) throws com.notion.sdk.exception.NotionApiException {
        return post("/search", request, SearchResponse.class);
    }
    
    /**
     * Searches for pages and databases with a simple query.
     * 
     * @param query The search query
     * @return The search response with results
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public SearchResponse search(String query) throws com.notion.sdk.exception.NotionApiException {
        SearchRequest request = new SearchRequest();
        request.setQuery(query);
        return search(request);
    }
    
    /**
     * Searches for pages and databases with pagination.
     * 
     * @param query The search query
     * @param startCursor The cursor for pagination
     * @param pageSize The number of results to retrieve
     * @return The search response with results
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public SearchResponse search(String query, String startCursor, Integer pageSize) throws com.notion.sdk.exception.NotionApiException {
        SearchRequest request = new SearchRequest();
        request.setQuery(query);
        request.setStartCursor(startCursor);
        request.setPageSize(pageSize);
        return search(request);
    }
}
