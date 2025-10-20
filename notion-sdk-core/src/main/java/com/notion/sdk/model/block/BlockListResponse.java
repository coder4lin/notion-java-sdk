package com.notion.sdk.model.block;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Response object for listing blocks.
 */
public class BlockListResponse {
    
    @JsonProperty("object")
    private String object;
    
    @JsonProperty("results")
    private List<Block> results;
    
    @JsonProperty("next_cursor")
    private String nextCursor;
    
    @JsonProperty("has_more")
    private Boolean hasMore;
    
    @JsonProperty("type")
    private String type;
    
    @JsonProperty("block")
    private Object block;
    
    public String getObject() {
        return object;
    }
    
    public void setObject(String object) {
        this.object = object;
    }
    
    public List<Block> getResults() {
        return results;
    }
    
    public void setResults(List<Block> results) {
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
    
    public Object getBlock() {
        return block;
    }
    
    public void setBlock(Object block) {
        this.block = block;
    }
}
