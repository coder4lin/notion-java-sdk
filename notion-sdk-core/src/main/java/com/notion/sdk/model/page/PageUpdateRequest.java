package com.notion.sdk.model.page;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

/**
 * Request object for updating a page.
 */
public class PageUpdateRequest {
    
    @JsonProperty("properties")
    private Map<String, Object> properties;
    
    @JsonProperty("archived")
    private Boolean archived;
    
    @JsonProperty("icon")
    private Object icon;
    
    @JsonProperty("cover")
    private Object cover;
    
    @JsonProperty("is_locked")
    private Boolean isLocked;
    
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
    
    public Boolean getIsLocked() {
        return isLocked;
    }
    
    public void setIsLocked(Boolean isLocked) {
        this.isLocked = isLocked;
    }
}
