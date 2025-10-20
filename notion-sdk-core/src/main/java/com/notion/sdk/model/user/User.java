package com.notion.sdk.model.user;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.notion.sdk.model.common.ObjectType;
import lombok.Data;

import java.time.ZonedDateTime;
import java.util.Map;

/**
 * Represents a Notion user.
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class User {
    
    @JsonProperty("object")
    private ObjectType object;
    
    @JsonProperty("id")
    private String id;
    
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("avatar_url")
    private String avatarUrl;
    
    @JsonProperty("type")
    private String type;
    
    @JsonProperty("person")
    private Map<String, Object> person;
    
    @JsonProperty("bot")
    private Map<String, Object> bot;
}
