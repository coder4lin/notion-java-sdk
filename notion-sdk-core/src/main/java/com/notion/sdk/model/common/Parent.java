package com.notion.sdk.model.common;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a parent object in Notion (page or database).
 */
public class Parent {
    
    @JsonProperty("type")
    private String type;
    
    @JsonProperty("page_id")
    private String pageId;
    
    @JsonProperty("database_id")
    private String databaseId;
    
    @JsonProperty("workspace")
    private Boolean workspace;
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public String getPageId() {
        return pageId;
    }
    
    public void setPageId(String pageId) {
        this.pageId = pageId;
    }
    
    public String getDatabaseId() {
        return databaseId;
    }
    
    public void setDatabaseId(String databaseId) {
        this.databaseId = databaseId;
    }
    
    public Boolean getWorkspace() {
        return workspace;
    }
    
    public void setWorkspace(Boolean workspace) {
        this.workspace = workspace;
    }
}
