package com.notion.sdk.model.user;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Response object for listing users.
 */
public class UserListResponse {
    
    @JsonProperty("object")
    private String object;
    
    @JsonProperty("results")
    private List<User> results;
    
    @JsonProperty("next_cursor")
    private String nextCursor;
    
    @JsonProperty("has_more")
    private Boolean hasMore;
    
    @JsonProperty("type")
    private String type;
    
    @JsonProperty("user")
    private Object user;
    
    public String getObject() {
        return object;
    }
    
    public void setObject(String object) {
        this.object = object;
    }
    
    public List<User> getResults() {
        return results;
    }
    
    public void setResults(List<User> results) {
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
    
    public Object getUser() {
        return user;
    }
    
    public void setUser(Object user) {
        this.user = user;
    }
}
