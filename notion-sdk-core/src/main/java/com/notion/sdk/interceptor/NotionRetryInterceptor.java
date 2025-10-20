package com.notion.sdk.interceptor;

import com.notion.sdk.config.NotionConfig;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/**
 * Interceptor for handling request retries with exponential backoff.
 */
public class NotionRetryInterceptor implements Interceptor {
    
    private static final Logger logger = LoggerFactory.getLogger(NotionRetryInterceptor.class);
    
    private final NotionConfig.RetryConfig retryConfig;
    
    public NotionRetryInterceptor(NotionConfig.RetryConfig retryConfig) {
        this.retryConfig = retryConfig;
    }
    
    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        Response response = null;
        IOException lastException = null;
        
        logger.debug("Starting request to: {} with max retries: {}", 
            request.url(), retryConfig.getMaxRetries());
        
        for (int attempt = 0; attempt <= retryConfig.getMaxRetries(); attempt++) {
            try {
                if (response != null) {
                    response.close();
                }
                
                if (attempt > 0) {
                    logger.debug("Retry attempt {}/{} for request to: {}", 
                        attempt, retryConfig.getMaxRetries(), request.url());
                }
                
                response = chain.proceed(request);
                
                // If successful or client error (4xx), don't retry
                if (response.isSuccessful() || response.code() >= 400 && response.code() < 500) {
                    if (attempt > 0) {
                        logger.info("Request succeeded on attempt {}/{} for: {}", 
                            attempt + 1, retryConfig.getMaxRetries() + 1, request.url());
                    }
                    return response;
                }
                
                // For server errors (5xx), retry
                if (attempt < retryConfig.getMaxRetries()) {
                    long delay = calculateDelay(attempt);
                    logger.warn("Server error {} on attempt {}/{}, retrying in {}ms for: {}", 
                        response.code(), attempt + 1, retryConfig.getMaxRetries() + 1, delay, request.url());
                    
                    try {
                        Thread.sleep(delay);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        logger.error("Retry interrupted for request to: {}", request.url());
                        throw new IOException("Retry interrupted", ie);
                    }
                } else {
                    logger.error("Max retries ({}) exceeded for request to: {} with status: {}", 
                        retryConfig.getMaxRetries(), request.url(), response.code());
                }
                
            } catch (IOException e) {
                lastException = e;
                
                if (attempt < retryConfig.getMaxRetries()) {
                    long delay = calculateDelay(attempt);
                    logger.warn("IOException on attempt {}/{}, retrying in {}ms for: {} - Error: {}", 
                        attempt + 1, retryConfig.getMaxRetries() + 1, delay, request.url(), e.getMessage());
                    
                    try {
                        Thread.sleep(delay);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        logger.error("Retry interrupted for request to: {}", request.url());
                        throw new IOException("Retry interrupted", ie);
                    }
                } else {
                    logger.error("Max retries ({}) exceeded for request to: {} due to IOException: {}", 
                        retryConfig.getMaxRetries(), request.url(), e.getMessage());
                }
            }
        }
        
        if (lastException != null) {
            logger.error("All retry attempts failed for request to: {}", request.url());
            throw lastException;
        }
        
        return response;
    }
    
    private long calculateDelay(int attempt) {
        long delay = retryConfig.getInitialDelay().toMillis();
        delay = (long) (delay * Math.pow(retryConfig.getBackoffMultiplier(), attempt));
        delay = Math.min(delay, retryConfig.getMaxDelay().toMillis());
        return delay;
    }
}
