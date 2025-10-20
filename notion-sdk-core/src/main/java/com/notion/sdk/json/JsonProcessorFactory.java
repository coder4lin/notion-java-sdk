package com.notion.sdk.json;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Factory class for creating JsonProcessor instances.
 * 
 * This factory automatically detects available JSON libraries and creates
 * the appropriate processor instance.
 */
public class JsonProcessorFactory {
    
    private static final Logger logger = LoggerFactory.getLogger(JsonProcessorFactory.class);
    
    /**
     * Creates a JsonProcessor instance based on the specified type.
     * 
     * @param type The type of JSON processor to create
     * @return JsonProcessor instance
     * @throws IllegalArgumentException if the specified type is not available
     */
    public static JsonProcessor create(JsonLibraryType type) {
        switch (type) {
            case JACKSON:
                JacksonJsonProcessor jacksonProcessor = new JacksonJsonProcessor();
                if (!jacksonProcessor.isAvailable()) {
                    throw new IllegalArgumentException("Jackson is not available in the classpath");
                }
                logger.debug("Created Jackson JSON processor");
                return jacksonProcessor;
                
            case FASTJSON:
                FastJsonProcessor fastJsonProcessor = new FastJsonProcessor();
                if (!fastJsonProcessor.isAvailable()) {
                    throw new IllegalArgumentException("FastJSON is not available in the classpath");
                }
                logger.debug("Created FastJSON processor");
                return fastJsonProcessor;
                
            case GSON:
                GsonJsonProcessor gsonProcessor = new GsonJsonProcessor();
                if (!gsonProcessor.isAvailable()) {
                    throw new IllegalArgumentException("Gson is not available in the classpath");
                }
                logger.debug("Created Gson processor");
                return gsonProcessor;
                
            default:
                throw new IllegalArgumentException("Unsupported JSON library type: " + type);
        }
    }
    
    /**
     * Creates a JsonProcessor instance using auto-detection.
     * The factory will try to create processors in the following order:
     * 1. Jackson (default)
     * 2. FastJSON
     * 3. Gson
     * 
     * @return JsonProcessor instance
     * @throws IllegalStateException if no JSON library is available
     */
    public static JsonProcessor create() {
        // Try Jackson first (default)
        try {
            JsonProcessor processor = create(JsonLibraryType.JACKSON);
            logger.info("Using Jackson as JSON processor");
            return processor;
        } catch (IllegalArgumentException e) {
            logger.debug("Jackson not available, trying alternatives");
        }
        
        // Try FastJSON
        try {
            JsonProcessor processor = create(JsonLibraryType.FASTJSON);
            logger.info("Using FastJSON as JSON processor");
            return processor;
        } catch (IllegalArgumentException e) {
            logger.debug("FastJSON not available, trying Gson");
        }
        
        // Try Gson
        try {
            JsonProcessor processor = create(JsonLibraryType.GSON);
            logger.info("Using Gson as JSON processor");
            return processor;
        } catch (IllegalArgumentException e) {
            logger.debug("Gson not available");
        }
        
        throw new IllegalStateException("No JSON library is available in the classpath. " +
                "Please add at least one of: Jackson, FastJSON, or Gson");
    }
    
    /**
     * Checks which JSON libraries are available in the classpath.
     * 
     * @return Array of available JSON library types
     */
    public static JsonLibraryType[] getAvailableLibraries() {
        java.util.List<JsonLibraryType> available = new java.util.ArrayList<>();
        
        if (new JacksonJsonProcessor().isAvailable()) {
            available.add(JsonLibraryType.JACKSON);
        }
        
        if (new FastJsonProcessor().isAvailable()) {
            available.add(JsonLibraryType.FASTJSON);
        }
        
        if (new GsonJsonProcessor().isAvailable()) {
            available.add(JsonLibraryType.GSON);
        }
        
        return available.toArray(new JsonLibraryType[0]);
    }
    
    /**
     * Enum representing supported JSON libraries.
     */
    public enum JsonLibraryType {
        JACKSON("Jackson"),
        FASTJSON("FastJSON"),
        GSON("Gson");
        
        private final String displayName;
        
        JsonLibraryType(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
        
        @Override
        public String toString() {
            return displayName;
        }
    }
}
