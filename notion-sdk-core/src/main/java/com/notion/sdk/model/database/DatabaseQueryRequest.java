package com.notion.sdk.model.database;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/**
 * Request object for querying a database.
 */
public class DatabaseQueryRequest {
    
    @JsonProperty("filter")
    private Map<String, Object> filter;
    
    @JsonProperty("sorts")
    private List<Map<String, Object>> sorts;
    
    @JsonProperty("start_cursor")
    private String startCursor;
    
    @JsonProperty("page_size")
    private Integer pageSize;
    
    public Map<String, Object> getFilter() {
        return filter;
    }
    
    public void setFilter(Map<String, Object> filter) {
        this.filter = filter;
    }
    
    public List<Map<String, Object>> getSorts() {
        return sorts;
    }
    
    public void setSorts(List<Map<String, Object>> sorts) {
        this.sorts = sorts;
    }
    
    public String getStartCursor() {
        return startCursor;
    }
    
    public void setStartCursor(String startCursor) {
        this.startCursor = startCursor;
    }
    
    public Integer getPageSize() {
        return pageSize;
    }
    
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
}
