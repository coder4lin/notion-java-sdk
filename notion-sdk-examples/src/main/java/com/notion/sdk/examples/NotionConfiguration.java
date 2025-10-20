package com.notion.sdk.examples;

import com.notion.sdk.spring.boot.autoconfigure.NotionAutoConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

/**
 * Manual configuration to import NotionAutoConfiguration for testing.
 */
@Configuration
@Import(NotionAutoConfiguration.class)
public class NotionConfiguration {
}
