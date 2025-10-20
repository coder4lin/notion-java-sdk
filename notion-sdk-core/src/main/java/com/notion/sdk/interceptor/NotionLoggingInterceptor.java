package com.notion.sdk.interceptor;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

/**
 * Interceptor for logging HTTP requests and responses.
 */
public class NotionLoggingInterceptor implements Interceptor {
    
    private static final Logger logger = LoggerFactory.getLogger(NotionLoggingInterceptor.class);
    
    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        
        long startTime = System.currentTimeMillis();
        
        logger.debug("Request: {} {}", request.method(), request.url());
        
        Response response = chain.proceed(request);
        
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        
        ResponseBody responseBody = response.body();
        String responseBodyString = null;
        
        if (responseBody != null) {
            responseBodyString = responseBody.string();
            // Create a new response body with the same content
            response = response.newBuilder()
                    .body(ResponseBody.create(responseBodyString, responseBody.contentType()))
                    .build();
        }
        
        logger.debug("Response: {} {} ({}ms)", 
                response.code(), 
                response.message(), 
                duration);
        
        if (logger.isTraceEnabled() && responseBodyString != null) {
            logger.trace("Response body: {}", responseBodyString);
        }
        
        return response;
    }
}
