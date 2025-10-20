package com.notion.sdk.model.database;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

/**
 * Request object for updating a database.
 */
public class DatabaseUpdateRequest {
    
    @JsonProperty("title")
    private Object[] title;
    
    @JsonProperty("description")
    private Object[] description;
    
    @JsonProperty("properties")
    private Map<String, Object> properties;
    
    @JsonProperty("archived")
    private Boolean archived;
    
    @JsonProperty("icon")
    private Object icon;
    
    @JsonProperty("cover")
    private Object cover;
    
    public Object[] getTitle() {
        return title;
    }
    
    public void setTitle(Object[] title) {
        this.title = title;
    }
    
    public Object[] getDescription() {
        return description;
    }
    
    public void setDescription(Object[] description) {
        this.description = description;
    }
    
    public Map<String, Object> getProperties() {
        return properties;
    }
    
    public void setProperties(Map<String, Object> properties) {
        this.properties = properties;
    }
    
    public Boolean getArchived() {
        return archived;
    }
    
    public void setArchived(Boolean archived) {
        this.archived = archived;
    }
    
    public Object getIcon() {
        return icon;
    }
    
    public void setIcon(Object icon) {
        this.icon = icon;
    }
    
    public Object getCover() {
        return cover;
    }
    
    public void setCover(Object cover) {
        this.cover = cover;
    }
}
