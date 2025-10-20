package com.notion.sdk.exception;

/**
 * Exception thrown when a Notion API request fails.
 */
public class NotionApiException extends RuntimeException {
    
    private final int statusCode;
    private final String responseBody;
    
    public NotionApiException(String message) {
        super(message);
        this.statusCode = 0;
        this.responseBody = null;
    }
    
    public NotionApiException(String message, Throwable cause) {
        super(message, cause);
        this.statusCode = 0;
        this.responseBody = null;
    }
    
    public NotionApiException(String message, int statusCode, String responseBody) {
        super(message);
        this.statusCode = statusCode;
        this.responseBody = responseBody;
    }
    
    public NotionApiException(String message, int statusCode, String responseBody, Throwable cause) {
        super(message, cause);
        this.statusCode = statusCode;
        this.responseBody = responseBody;
    }
    
    public int getStatusCode() {
        return statusCode;
    }
    
    public String getResponseBody() {
        return responseBody;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        if (statusCode > 0) {
            sb.append(" [Status: ").append(statusCode).append("]");
        }
        if (responseBody != null && !responseBody.isEmpty()) {
            sb.append(" [Response: ").append(responseBody).append("]");
        }
        return sb.toString();
    }
}
