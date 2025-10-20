package com.notion.sdk.json;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;

/**
 * Jackson implementation of JsonProcessor.
 * 
 * This is the default JSON processor used by the SDK.
 */
public class JacksonJsonProcessor implements JsonProcessor {
    
    private final ObjectMapper objectMapper;
    
    public JacksonJsonProcessor() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.findAndRegisterModules();
    }
    
    public JacksonJsonProcessor(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
    
    @Override
    public String toJson(Object object) throws IOException {
        return objectMapper.writeValueAsString(object);
    }
    
    @Override
    public <T> T fromJson(String json, Class<T> clazz) throws IOException {
        return objectMapper.readValue(json, clazz);
    }
    
    @Override
    public String getLibraryName() {
        return "Jackson";
    }
    
    @Override
    public boolean isAvailable() {
        try {
            Class.forName("com.fasterxml.jackson.databind.ObjectMapper");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }
    
    /**
     * Gets the underlying ObjectMapper instance.
     * 
     * @return The ObjectMapper instance
     */
    public ObjectMapper getObjectMapper() {
        return objectMapper;
    }
}
