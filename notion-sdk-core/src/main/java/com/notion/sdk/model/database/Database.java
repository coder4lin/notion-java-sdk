package com.notion.sdk.model.database;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.notion.sdk.model.common.ObjectType;
import com.notion.sdk.model.common.Parent;
import com.notion.sdk.model.common.PropertyValue;
import lombok.Data;

import java.time.ZonedDateTime;
import java.util.Map;

/**
 * Represents a Notion database.
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Database {
    
    @JsonProperty("object")
    private ObjectType object;
    
    @JsonProperty("id")
    private String id;
    
    @JsonProperty("created_time")
    private ZonedDateTime createdTime;
    
    @JsonProperty("last_edited_time")
    private ZonedDateTime lastEditedTime;
    
    @JsonProperty("created_by")
    private Map<String, Object> createdBy;
    
    @JsonProperty("last_edited_by")
    private Map<String, Object> lastEditedBy;
    
    @JsonProperty("cover")
    private Object cover;
    
    @JsonProperty("icon")
    private Object icon;
    
    @JsonProperty("parent")
    private Parent parent;
    
    @JsonProperty("archived")
    private Boolean archived;
    
    @JsonProperty("in_trash")
    private Boolean inTrash;
    
    @JsonProperty("title")
    private Object[] title;
    
    @JsonProperty("description")
    private Object[] description;
    
    @JsonProperty("properties")
    private Map<String, PropertyValue> properties;
    
    @JsonProperty("url")
    private String url;
    
    @JsonProperty("public_url")
    private String publicUrl;
    
    @JsonProperty("is_inline")
    private Boolean isInline;
}
