package com.notion.sdk.service;

import com.notion.sdk.NotionClient;
import com.notion.sdk.model.page.Page;
import com.notion.sdk.model.page.PageCreateRequest;
import com.notion.sdk.model.page.PageUpdateRequest;
import com.notion.sdk.model.page.PageListResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service for managing Notion pages.
 * 
 * Provides methods for creating, retrieving, updating, and listing pages.
 */
public class PageService extends BaseService {
    
    private static final Logger logger = LoggerFactory.getLogger(PageService.class);
    
    public PageService(NotionClient client) {
        super(client);
    }
    
    /**
     * Retrieves a page by its ID.
     * 
     * @param pageId The ID of the page to retrieve
     * @return The page object
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Page retrieve(String pageId) throws com.notion.sdk.exception.NotionApiException {
        logger.info("Retrieving page with ID: {}", pageId);
        Page page = get("/pages/" + pageId, Page.class);
        logger.debug("Successfully retrieved page: {} - URL: {}", pageId, page.getUrl());
        return page;
    }
    
    /**
     * Creates a new page.
     * 
     * @param request The page creation request
     * @return The created page
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Page create(PageCreateRequest request) throws com.notion.sdk.exception.NotionApiException {
        logger.info("Creating new page with parent: {}", request.getParent());
        Page page = post("/pages", request, Page.class);
        logger.info("Successfully created page: {} - URL: {}", page.getId(), page.getUrl());
        return page;
    }
    
    /**
     * Updates an existing page.
     * 
     * @param pageId The ID of the page to update
     * @param request The page update request
     * @return The updated page
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Page update(String pageId, PageUpdateRequest request) throws com.notion.sdk.exception.NotionApiException {
        logger.info("Updating page with ID: {}", pageId);
        Page page = patch("/pages/" + pageId, request, Page.class);
        logger.debug("Successfully updated page: {} - URL: {}", pageId, page.getUrl());
        return page;
    }
    
    /**
     * Archives a page.
     * 
     * @param pageId The ID of the page to archive
     * @return The archived page
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Page archive(String pageId) throws com.notion.sdk.exception.NotionApiException {
        logger.info("Archiving page with ID: {}", pageId);
        PageUpdateRequest request = new PageUpdateRequest();
        request.setArchived(true);
        Page page = update(pageId, request);
        logger.info("Successfully archived page: {}", pageId);
        return page;
    }
    
    /**
     * Unarchives a page.
     * 
     * @param pageId The ID of the page to unarchive
     * @return The unarchived page
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Page unarchive(String pageId) throws com.notion.sdk.exception.NotionApiException {
        logger.info("Unarchiving page with ID: {}", pageId);
        PageUpdateRequest request = new PageUpdateRequest();
        request.setArchived(false);
        Page page = update(pageId, request);
        logger.info("Successfully unarchived page: {}", pageId);
        return page;
    }
    
    /**
     * Locks a page.
     * 
     * @param pageId The ID of the page to lock
     * @return The locked page
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Page lock(String pageId) throws com.notion.sdk.exception.NotionApiException {
        logger.info("Locking page with ID: {}", pageId);
        PageUpdateRequest request = new PageUpdateRequest();
        request.setIsLocked(true);
        Page page = update(pageId, request);
        logger.info("Successfully locked page: {}", pageId);
        return page;
    }
    
    /**
     * Unlocks a page.
     * 
     * @param pageId The ID of the page to unlock
     * @return The unlocked page
     * @throws com.notion.sdk.exception.NotionApiException if the request fails
     */
    public Page unlock(String pageId) throws com.notion.sdk.exception.NotionApiException {
        logger.info("Unlocking page with ID: {}", pageId);
        PageUpdateRequest request = new PageUpdateRequest();
        request.setIsLocked(false);
        Page page = update(pageId, request);
        logger.info("Successfully unlocked page: {}", pageId);
        return page;
    }
}
