package com.notion.sdk.model.block;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.notion.sdk.model.common.ObjectType;
import lombok.Data;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;

/**
 * Represents a Notion block.
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Block {
    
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
    
    @JsonProperty("has_children")
    private Boolean hasChildren;
    
    @JsonProperty("archived")
    private Boolean archived;
    
    @JsonProperty("in_trash")
    private Boolean inTrash;
    
    @JsonProperty("type")
    private String type;
    
    @JsonProperty("paragraph")
    private Map<String, Object> paragraph;
    
    @JsonProperty("heading_1")
    private Map<String, Object> heading1;
    
    @JsonProperty("heading_2")
    private Map<String, Object> heading2;
    
    @JsonProperty("heading_3")
    private Map<String, Object> heading3;
    
    @JsonProperty("bulleted_list_item")
    private Map<String, Object> bulletedListItem;
    
    @JsonProperty("numbered_list_item")
    private Map<String, Object> numberedListItem;
    
    @JsonProperty("to_do")
    private Map<String, Object> toDo;
    
    @JsonProperty("toggle")
    private Map<String, Object> toggle;
    
    @JsonProperty("child_page")
    private Map<String, Object> childPage;
    
    @JsonProperty("child_database")
    private Map<String, Object> childDatabase;
    
    @JsonProperty("embed")
    private Map<String, Object> embed;
    
    @JsonProperty("image")
    private Map<String, Object> image;
    
    @JsonProperty("video")
    private Map<String, Object> video;
    
    @JsonProperty("file")
    private Map<String, Object> file;
    
    @JsonProperty("pdf")
    private Map<String, Object> pdf;
    
    @JsonProperty("bookmark")
    private Map<String, Object> bookmark;
    
    @JsonProperty("callout")
    private Map<String, Object> callout;
    
    @JsonProperty("quote")
    private Map<String, Object> quote;
    
    @JsonProperty("code")
    private Map<String, Object> code;
    
    @JsonProperty("equation")
    private Map<String, Object> equation;
    
    @JsonProperty("divider")
    private Map<String, Object> divider;
    
    @JsonProperty("table_of_contents")
    private Map<String, Object> tableOfContents;
    
    @JsonProperty("column_list")
    private Map<String, Object> columnList;
    
    @JsonProperty("column")
    private Map<String, Object> column;
    
    @JsonProperty("link_to_page")
    private Map<String, Object> linkToPage;
    
    @JsonProperty("table")
    private Map<String, Object> table;
    
    @JsonProperty("table_row")
    private Map<String, Object> tableRow;
    
    @JsonProperty("synced_block")
    private Map<String, Object> syncedBlock;
    
    @JsonProperty("template")
    private Map<String, Object> template;
    
    @JsonProperty("link_preview")
    private Map<String, Object> linkPreview;
    
    @JsonProperty("breadcrumb")
    private Map<String, Object> breadcrumb;
    
    @JsonProperty("unsupported")
    private Map<String, Object> unsupported;
}
