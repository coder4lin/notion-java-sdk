package com.notion.sdk.json;

import java.io.IOException;

/**
 * FastJSON implementation of JsonProcessor.
 * 
 * This processor uses Alibaba's FastJSON2 library for JSON operations.
 */
public class FastJsonProcessor implements JsonProcessor {
    
    @Override
    public String toJson(Object object) throws IOException {
        try {
            return com.alibaba.fastjson2.JSON.toJSONString(object);
        } catch (Exception e) {
            throw new IOException("Failed to serialize object to JSON using FastJSON", e);
        }
    }
    
    @Override
    public <T> T fromJson(String json, Class<T> clazz) throws IOException {
        try {
            return com.alibaba.fastjson2.JSON.parseObject(json, clazz);
        } catch (Exception e) {
            throw new IOException("Failed to deserialize JSON to object using FastJSON", e);
        }
    }
    
    @Override
    public String getLibraryName() {
        return "FastJSON";
    }
    
    @Override
    public boolean isAvailable() {
        try {
            Class.forName("com.alibaba.fastjson2.JSON");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }
}
