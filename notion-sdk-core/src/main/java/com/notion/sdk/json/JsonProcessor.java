package com.notion.sdk.json;

import java.io.IOException;

/**
 * Interface for JSON processing operations.
 * 
 * This interface provides a unified way to handle JSON serialization and deserialization
 * across different JSON libraries (Jackson, FastJSON, Gson).
 */
public interface JsonProcessor {
    
    /**
     * Serializes an object to JSON string.
     * 
     * @param object The object to serialize
     * @return JSON string representation
     * @throws IOException if serialization fails
     */
    String toJson(Object object) throws IOException;
    
    /**
     * Deserializes JSON string to an object of the specified type.
     * 
     * @param json The JSON string to deserialize
     * @param clazz The target class type
     * @param <T> The type of the object to deserialize to
     * @return The deserialized object
     * @throws IOException if deserialization fails
     */
    <T> T fromJson(String json, Class<T> clazz) throws IOException;
    
    /**
     * Gets the name of the JSON library being used.
     * 
     * @return The name of the JSON library (e.g., "Jackson", "FastJSON", "Gson")
     */
    String getLibraryName();
    
    /**
     * Checks if this JSON processor is available in the classpath.
     * 
     * @return true if the JSON library is available, false otherwise
     */
    boolean isAvailable();
}
