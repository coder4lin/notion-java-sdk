package com.notion.sdk.json;

import java.io.IOException;
import java.lang.reflect.Type;

/**
 * Gson implementation of JsonProcessor.
 * 
 * This processor uses Google's Gson library for JSON operations.
 */
public class GsonJsonProcessor implements JsonProcessor {
    
    private final com.google.gson.Gson gson;
    
    public GsonJsonProcessor() {
        this.gson = new com.google.gson.GsonBuilder()
                .setDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
                .create();
    }
    
    public GsonJsonProcessor(com.google.gson.Gson gson) {
        this.gson = gson;
    }
    
    @Override
    public String toJson(Object object) throws IOException {
        try {
            return gson.toJson(object);
        } catch (Exception e) {
            throw new IOException("Failed to serialize object to JSON using Gson", e);
        }
    }
    
    @Override
    public <T> T fromJson(String json, Class<T> clazz) throws IOException {
        try {
            return gson.fromJson(json, clazz);
        } catch (Exception e) {
            throw new IOException("Failed to deserialize JSON to object using Gson", e);
        }
    }
    
    @Override
    public String getLibraryName() {
        return "Gson";
    }
    
    @Override
    public boolean isAvailable() {
        try {
            Class.forName("com.google.gson.Gson");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }
    
    /**
     * Gets the underlying Gson instance.
     * 
     * @return The Gson instance
     */
    public com.google.gson.Gson getGson() {
        return gson;
    }
    
    /**
     * Deserializes JSON string to an object of the specified type.
     * This method provides additional type safety for generic types.
     * 
     * @param json The JSON string to deserialize
     * @param typeOfT The type of the object to deserialize to
     * @param <T> The type of the object to deserialize to
     * @return The deserialized object
     * @throws IOException if deserialization fails
     */
    public <T> T fromJson(String json, Type typeOfT) throws IOException {
        try {
            return gson.fromJson(json, typeOfT);
        } catch (Exception e) {
            throw new IOException("Failed to deserialize JSON to object using Gson", e);
        }
    }
}
