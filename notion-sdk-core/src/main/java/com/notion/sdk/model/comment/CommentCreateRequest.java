package com.notion.sdk.model.comment;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/**
 * Request object for creating a comment.
 */
public class CommentCreateRequest {
    
    @JsonProperty("parent")
    private Map<String, Object> parent;
    
    @JsonProperty("rich_text")
    private List<Map<String, Object>> richText;
    
    public Map<String, Object> getParent() {
        return parent;
    }
    
    public void setParent(Map<String, Object> parent) {
        this.parent = parent;
    }
    
    public List<Map<String, Object>> getRichText() {
        return richText;
    }
    
    public void setRichText(List<Map<String, Object>> richText) {
        this.richText = richText;
    }
}
