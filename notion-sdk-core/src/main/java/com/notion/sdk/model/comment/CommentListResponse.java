package com.notion.sdk.model.comment;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Response object for listing comments.
 */
public class CommentListResponse {
    
    @JsonProperty("object")
    private String object;
    
    @JsonProperty("results")
    private List<Comment> results;
    
    @JsonProperty("next_cursor")
    private String nextCursor;
    
    @JsonProperty("has_more")
    private Boolean hasMore;
    
    @JsonProperty("type")
    private String type;
    
    @JsonProperty("comment")
    private Object comment;
    
    public String getObject() {
        return object;
    }
    
    public void setObject(String object) {
        this.object = object;
    }
    
    public List<Comment> getResults() {
        return results;
    }
    
    public void setResults(List<Comment> results) {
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
    
    public Object getComment() {
        return comment;
    }
    
    public void setComment(Object comment) {
        this.comment = comment;
    }
}
