package com.notion.sdk.model.search;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/**
 * Request object for searching Notion content.
 */
public class SearchRequest {
    
    @JsonProperty("query")
    private String query;
    
    @JsonProperty("sorts")
    private List<Map<String, Object>> sorts;
    
    @JsonProperty("filter")
    private Map<String, Object> filter;
    
    @JsonProperty("start_cursor")
    private String startCursor;
    
    @JsonProperty("page_size")
    private Integer pageSize;
    
    public String getQuery() {
        return query;
    }
    
    public void setQuery(String query) {
        this.query = query;
    }
    
    public List<Map<String, Object>> getSorts() {
        return sorts;
    }
    
    public void setSorts(List<Map<String, Object>> sorts) {
        this.sorts = sorts;
    }
    
    public Map<String, Object> getFilter() {
        return filter;
    }
    
    public void setFilter(Map<String, Object> filter) {
        this.filter = filter;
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
