package com.notion.sdk.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.notion.sdk.NotionClient;
import com.notion.sdk.exception.NotionApiException;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Base service class providing common functionality for all Notion API services.
 */
public abstract class BaseService {
    
    private static final Logger logger = LoggerFactory.getLogger(BaseService.class);
    
    protected final NotionClient client;
    protected final OkHttpClient httpClient;
    protected final ObjectMapper objectMapper;
    protected final String baseUrl;
    
    protected BaseService(NotionClient client) {
        this.client = client;
        this.httpClient = client.getHttpClient();
        this.objectMapper = client.getObjectMapper();
        this.baseUrl = client.getConfig().getBaseUrl();
    }
    
    /**
     * Makes a GET request to the specified endpoint.
     */
    protected <T> T get(String endpoint, Class<T> responseType) throws NotionApiException {
        logger.debug("Making GET request to endpoint: {}", endpoint);
        
        Request request = new Request.Builder()
                .url(baseUrl + endpoint)
                .get()
                .build();
        
        return executeRequest(request, responseType);
    }
    
    /**
     * Makes a POST request to the specified endpoint with the given body.
     */
    protected <T> T post(String endpoint, Object body, Class<T> responseType) throws NotionApiException {
        logger.debug("Making POST request to endpoint: {}", endpoint);
        
        try {
            String jsonBody = objectMapper.writeValueAsString(body);
            logger.trace("POST request body: {}", jsonBody);
            
            RequestBody requestBody = RequestBody.create(
                    jsonBody, 
                    MediaType.get("application/json; charset=utf-8")
            );
            
            Request request = new Request.Builder()
                    .url(baseUrl + endpoint)
                    .post(requestBody)
                    .build();
            
            return executeRequest(request, responseType);
        } catch (Exception e) {
            logger.error("Failed to create POST request to endpoint: {}", endpoint, e);
            throw new NotionApiException("Failed to create POST request", e);
        }
    }
    
    /**
     * Makes a PATCH request to the specified endpoint with the given body.
     */
    protected <T> T patch(String endpoint, Object body, Class<T> responseType) throws NotionApiException {
        logger.debug("Making PATCH request to endpoint: {}", endpoint);
        
        try {
            String jsonBody = objectMapper.writeValueAsString(body);
            logger.trace("PATCH request body: {}", jsonBody);
            
            RequestBody requestBody = RequestBody.create(
                    jsonBody, 
                    MediaType.get("application/json; charset=utf-8")
            );
            
            Request request = new Request.Builder()
                    .url(baseUrl + endpoint)
                    .patch(requestBody)
                    .build();
            
            return executeRequest(request, responseType);
        } catch (Exception e) {
            logger.error("Failed to create PATCH request to endpoint: {}", endpoint, e);
            throw new NotionApiException("Failed to create PATCH request", e);
        }
    }
    
    /**
     * Makes a DELETE request to the specified endpoint.
     */
    protected <T> T delete(String endpoint, Class<T> responseType) throws NotionApiException {
        logger.debug("Making DELETE request to endpoint: {}", endpoint);
        
        Request request = new Request.Builder()
                .url(baseUrl + endpoint)
                .delete()
                .build();
        
        return executeRequest(request, responseType);
    }
    
    /**
     * Executes the HTTP request and handles the response.
     */
    private <T> T executeRequest(Request request, Class<T> responseType) throws NotionApiException {
        long startTime = System.currentTimeMillis();
        
        try (Response response = httpClient.newCall(request).execute()) {
            long duration = System.currentTimeMillis() - startTime;
            String responseBody = response.body() != null ? response.body().string() : "";
            
            logger.debug("Request completed in {}ms with status: {}", duration, response.code());
            
            if (!response.isSuccessful()) {
                logger.error("API request failed with status {}: {} - Response: {}", 
                    response.code(), response.message(), responseBody);
                throw new NotionApiException(
                        "API request failed with status " + response.code() + ": " + response.message(),
                        response.code(),
                        responseBody
                );
            }
            
            if (responseType == String.class) {
                @SuppressWarnings("unchecked")
                T result = (T) responseBody;
                return result;
            }
            
            if (responseBody.isEmpty()) {
                logger.debug("Empty response body received");
                return null;
            }

            logger.trace("Response body: {}", responseBody);
            return objectMapper.readValue(responseBody, responseType);
        } catch (Exception e) {
            long duration = System.currentTimeMillis() - startTime;
            logger.error("Failed to execute API request after {}ms", duration, e);
            throw new NotionApiException("Failed to execute API request", e);
        }
    }
}
