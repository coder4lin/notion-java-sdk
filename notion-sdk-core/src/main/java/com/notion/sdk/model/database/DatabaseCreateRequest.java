package com.notion.sdk.model.database;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.notion.sdk.model.common.Parent;

import java.util.Map;

/**
 * Request object for creating a new database.
 */
public class DatabaseCreateRequest {
    
    @JsonProperty("parent")
    private Parent parent;
    
    @JsonProperty("title")
    private Object[] title;
    
    @JsonProperty("description")
    private Object[] description;
    
    @JsonProperty("properties")
    private Map<String, Object> properties;
    
    @JsonProperty("icon")
    private Object icon;
    
    @JsonProperty("cover")
    private Object cover;
    
    @JsonProperty("is_inline")
    private Boolean isInline;
    
    public Parent getParent() {
        return parent;
    }
    
    public void setParent(Parent parent) {
        this.parent = parent;
    }
    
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
    
    public Boolean getIsInline() {
        return isInline;
    }
    
    public void setIsInline(Boolean isInline) {
        this.isInline = isInline;
    }
}
