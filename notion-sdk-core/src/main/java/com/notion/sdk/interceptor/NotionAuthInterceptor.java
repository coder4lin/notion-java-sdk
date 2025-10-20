package com.notion.sdk.interceptor;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

/**
 * Interceptor for adding Notion API authentication headers.
 */
public class NotionAuthInterceptor implements Interceptor {
    
    private static final Logger logger = LoggerFactory.getLogger(NotionAuthInterceptor.class);
    
    private static final String AUTHORIZATION_HEADER = "Authorization";
    private static final String NOTION_VERSION_HEADER = "Notion-Version";
    private static final String NOTION_VERSION = "2022-06-28";
    private static final String CONTENT_TYPE_HEADER = "Content-Type";
    private static final String CONTENT_TYPE = "application/json";
    
    private final String apiToken;
    
    public NotionAuthInterceptor(String apiToken) {
        this.apiToken = apiToken;
    }
    
    @Override
    public Response intercept(Chain chain) throws IOException {
        Request originalRequest = chain.request();
        
        Request.Builder requestBuilder = originalRequest.newBuilder()
                .addHeader(AUTHORIZATION_HEADER, "Bearer " + apiToken)
                .addHeader(NOTION_VERSION_HEADER, NOTION_VERSION)
                .addHeader(CONTENT_TYPE_HEADER, CONTENT_TYPE);
        
        Request newRequest = requestBuilder.build();
        
        logger.debug("Making request to: {}", newRequest.url());
        
        return chain.proceed(newRequest);
    }
}
