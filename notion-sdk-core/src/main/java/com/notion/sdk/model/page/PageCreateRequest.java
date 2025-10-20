package com.notion.sdk.model.page;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.notion.sdk.model.common.Parent;

import java.util.Map;

/**
 * Request object for creating a new page.
 */
public class PageCreateRequest {
    
    @JsonProperty("parent")
    private Parent parent;
    
    @JsonProperty("properties")
    private Map<String, Object> properties;
    
    @JsonProperty("children")
    private Object[] children;
    
    @JsonProperty("icon")
    private Object icon;
    
    @JsonProperty("cover")
    private Object cover;
    
    public Parent getParent() {
        return parent;
    }
    
    public void setParent(Parent parent) {
        this.parent = parent;
    }
    
    public Map<String, Object> getProperties() {
        return properties;
    }
    
    public void setProperties(Map<String, Object> properties) {
        this.properties = properties;
    }
    
    public Object[] getChildren() {
        return children;
    }
    
    public void setChildren(Object[] children) {
        this.children = children;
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
