package com.notion.sdk.model.search;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.notion.sdk.model.database.Database;
import com.notion.sdk.model.page.Page;

import java.util.List;

/**
 * Response object for search operations.
 */
public class SearchResponse {
    
    @JsonProperty("object")
    private String object;
    
    @JsonProperty("results")
    private List<Object> results; // Can be Page or Database objects
    
    @JsonProperty("next_cursor")
    private String nextCursor;
    
    @JsonProperty("has_more")
    private Boolean hasMore;
    
    @JsonProperty("type")
    private String type;
    
    @JsonProperty("page_or_database")
    private Object pageOrDatabase;
    
    public String getObject() {
        return object;
    }
    
    public void setObject(String object) {
        this.object = object;
    }
    
    public List<Object> getResults() {
        return results;
    }
    
    public void setResults(List<Object> results) {
        this.results = results;
    }
    
    public String getNextCursor() {
        return nextCursor;
    }
    
    public void setNextCursor(String nextCursor) {
        this.nextCursor = nextCursor;
    }
    
    public Boolean getHasMore() {
        return hasMore;
    }
    
    public void setHasMore(Boolean hasMore) {
        this.hasMore = hasMore;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public Object getPageOrDatabase() {
        return pageOrDatabase;
    }
    
    public void setPageOrDatabase(Object pageOrDatabase) {
        this.pageOrDatabase = pageOrDatabase;
    }
}
