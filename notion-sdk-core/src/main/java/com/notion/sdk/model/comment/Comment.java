package com.notion.sdk.model.comment;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.notion.sdk.model.common.ObjectType;
import lombok.Data;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;

/**
 * Represents a Notion comment.
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Comment {
    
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
    
    @JsonProperty("parent")
    private Map<String, Object> parent;
    
    @JsonProperty("discussion_id")
    private String discussionId;
    
    @JsonProperty("rich_text")
    private List<Map<String, Object>> richText;
}
