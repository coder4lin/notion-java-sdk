package com.notion.sdk.model.database;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.notion.sdk.model.page.Page;

import java.util.List;

/**
 * Response object for database queries.
 */
public class DatabaseQueryResponse {
    
    @JsonProperty("object")
    private String object;
    
    @JsonProperty("results")
    private List<Page> results;
    
    @JsonProperty("next_cursor")
    private String nextCursor;
    
    @JsonProperty("has_more")
    private Boolean hasMore;
    
    @JsonProperty("type")
    private String type;
    
    @JsonProperty("page")
    private Object page;
    
    public String getObject() {
        return object;
    }
    
    public void setObject(String object) {
        this.object = object;
    }
    
    public List<Page> getResults() {
        return results;
    }
    
    public void setResults(List<Page> results) {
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
    
    public Object getPage() {
        return page;
    }
    
    public void setPage(Object page) {
        this.page = page;
    }
}
