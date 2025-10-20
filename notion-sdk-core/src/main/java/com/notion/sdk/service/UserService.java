package com.notion.sdk.service;

import com.notion.sdk.NotionClient;
import com.notion.sdk.model.user.User;
import com.notion.sdk.model.user.UserListResponse;

/**
 * Service for managing Notion users.
 * 
 * Provides methods for retrieving user information.
 */
public class UserService extends BaseService {
    
    public UserService(NotionClient client) {
        super(client);
    }
    
    /**
     * Retrieves a user by their ID.
     * 
     * @param userId The ID of the user to retrieve
     * @return The user object
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public User retrieve(String userId) throws com.notion.sdk.exception.NotionApiException {
        return get("/users/" + userId, User.class);
    }
    
    /**
     * Retrieves the current user (bot token owner).
     * 
     * @return The current user object
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public User retrieveMe() throws com.notion.sdk.exception.NotionApiException {
        return get("/users/me", User.class);
    }
    
    /**
     * Lists all users in the workspace.
     * 
     * @return The list of users
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public UserListResponse list() throws com.notion.sdk.exception.NotionApiException {
        return get("/users", UserListResponse.class);
    }
    
    /**
     * Lists users with pagination.
     * 
     * @param startCursor The cursor for pagination
     * @param pageSize The number of users to retrieve
     * @return The list of users
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public UserListResponse list(String startCursor, Integer pageSize) throws com.notion.sdk.exception.NotionApiException {
        StringBuilder endpoint = new StringBuilder("/users");
        boolean hasParams = false;
        
        if (startCursor != null) {
            endpoint.append(hasParams ? "&" : "?").append("start_cursor=").append(startCursor);
            hasParams = true;
        }
        
        if (pageSize != null) {
            endpoint.append(hasParams ? "&" : "?").append("page_size=").append(pageSize);
        }
        
        return get(endpoint.toString(), UserListResponse.class);
    }
}
