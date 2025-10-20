package com.notion.sdk.service;

import com.notion.sdk.NotionClient;
import com.notion.sdk.model.comment.Comment;
import com.notion.sdk.model.comment.CommentCreateRequest;
import com.notion.sdk.model.comment.CommentListResponse;

import java.util.Map;

/**
 * Service for managing Notion comments.
 * 
 * Provides methods for creating, retrieving, and listing comments.
 */
public class CommentService extends BaseService {
    
    public CommentService(NotionClient client) {
        super(client);
    }
    
    /**
     * Creates a new comment.
     * 
     * @param request The comment creation request
     * @return The created comment
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Comment create(CommentCreateRequest request) throws com.notion.sdk.exception.NotionApiException {
        return post("/comments", request, Comment.class);
    }
    
    /**
     * Retrieves a comment by its ID.
     * 
     * @param commentId The ID of the comment to retrieve
     * @return The comment object
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Comment retrieve(String commentId) throws com.notion.sdk.exception.NotionApiException {
        return get("/comments/" + commentId, Comment.class);
    }
    
    /**
     * Lists comments for a block or page.
     * 
     * @param blockId The ID of the block to list comments for
     * @return The list of comments
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public CommentListResponse list(String blockId) throws com.notion.sdk.exception.NotionApiException {
        return get("/comments?block_id=" + blockId, CommentListResponse.class);
    }
    
    /**
     * Lists comments with pagination.
     * 
     * @param blockId The ID of the block to list comments for
     * @param startCursor The cursor for pagination
     * @param pageSize The number of comments to retrieve
     * @return The list of comments
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public CommentListResponse list(String blockId, String startCursor, Integer pageSize) throws com.notion.sdk.exception.NotionApiException {
        StringBuilder endpoint = new StringBuilder("/comments?block_id=" + blockId);
        
        if (startCursor != null) {
            endpoint.append("&start_cursor=").append(startCursor);
        }
        
        if (pageSize != null) {
            endpoint.append("&page_size=").append(pageSize);
        }
        
        return get(endpoint.toString(), CommentListResponse.class);
    }
}
