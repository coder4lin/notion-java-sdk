package com.notion.sdk.service;

import com.notion.sdk.NotionClient;
import com.notion.sdk.model.block.Block;
import com.notion.sdk.model.block.BlockListResponse;

import java.util.List;
import java.util.Map;

/**
 * Service for managing Notion blocks.
 * 
 * Provides methods for retrieving, updating, and deleting blocks.
 */
public class BlockService extends BaseService {
    
    public BlockService(NotionClient client) {
        super(client);
    }
    
    /**
     * Retrieves a block by its ID.
     * 
     * @param blockId The ID of the block to retrieve
     * @return The block object
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Block retrieve(String blockId) throws com.notion.sdk.exception.NotionApiException {
        return get("/blocks/" + blockId, Block.class);
    }
    
    /**
     * Updates a block.
     * 
     * @param blockId The ID of the block to update
     * @param blockData The block data to update
     * @return The updated block
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Block update(String blockId, Map<String, Object> blockData) throws com.notion.sdk.exception.NotionApiException {
        return patch("/blocks/" + blockId, blockData, Block.class);
    }
    
    /**
     * Deletes a block.
     * 
     * @param blockId The ID of the block to delete
     * @return The deleted block
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Block delete(String blockId) throws com.notion.sdk.exception.NotionApiException {
        return delete("/blocks/" + blockId, Block.class);
    }
    
    /**
     * Retrieves the children of a block.
     * 
     * @param blockId The ID of the parent block
     * @return The list of child blocks
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public BlockListResponse retrieveChildren(String blockId) throws com.notion.sdk.exception.NotionApiException {
        return get("/blocks/" + blockId + "/children", BlockListResponse.class);
    }
    
    /**
     * Retrieves the children of a block with pagination.
     * 
     * @param blockId The ID of the parent block
     * @param startCursor The cursor for pagination
     * @param pageSize The number of blocks to retrieve
     * @return The list of child blocks
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public BlockListResponse retrieveChildren(String blockId, String startCursor, Integer pageSize) throws com.notion.sdk.exception.NotionApiException {
        StringBuilder endpoint = new StringBuilder("/blocks/" + blockId + "/children");
        boolean hasParams = false;
        
        if (startCursor != null) {
            endpoint.append(hasParams ? "&" : "?").append("start_cursor=").append(startCursor);
            hasParams = true;
        }
        
        if (pageSize != null) {
            endpoint.append(hasParams ? "&" : "?").append("page_size=").append(pageSize);
        }
        
        return get(endpoint.toString(), BlockListResponse.class);
    }
    
    /**
     * Appends children to a block.
     * 
     * @param blockId The ID of the parent block
     * @param children The list of blocks to append
     * @return The updated block with children
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public BlockListResponse appendChildren(String blockId, List<Map<String, Object>> children) throws com.notion.sdk.exception.NotionApiException {
        Map<String, Object> requestBody = Map.of("children", children);
        return patch("/blocks/" + blockId + "/children", requestBody, BlockListResponse.class);
    }
    
    /**
     * Creates children for a block.
     * 
     * @param blockId The ID of the parent block
     * @param children The list of blocks to create
     * @return The created children blocks
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public BlockListResponse createChildren(String blockId, List<Map<String, Object>> children) throws com.notion.sdk.exception.NotionApiException {
        Map<String, Object> requestBody = Map.of("children", children);
        return post("/blocks/" + blockId + "/children", requestBody, BlockListResponse.class);
    }
}
