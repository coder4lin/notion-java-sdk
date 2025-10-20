package com.notion.sdk.model.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Enumeration of Notion object types.
 */
public enum ObjectType {
    PAGE("page"),
    DATABASE("database"),
    BLOCK("block"),
    USER("user"),
    COMMENT("comment");
    
    private final String value;
    
    ObjectType(String value) {
        this.value = value;
    }
    
    @JsonValue
    public String getValue() {
        return value;
    }
    
    @JsonCreator
    public static ObjectType fromValue(String value) {
        for (ObjectType type : ObjectType.values()) {
            if (type.value.equals(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown ObjectType: " + value);
    }
    
    @Override
    public String toString() {
        return value;
    }
}
