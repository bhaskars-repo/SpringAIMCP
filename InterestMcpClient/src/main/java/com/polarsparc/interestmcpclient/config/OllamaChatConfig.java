/*
 * Name:   OllamaChatConfig
 * Author: Bhaskar S
 * Date:   01/10/2026
 * Blog:   https://polarsparc.github.io
 */

package com.polarsparc.interestmcpclient.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OllamaChatConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger(OllamaChatConfig.class);

    private final SyncMcpToolCallbackProvider toolsCallbackProvider;

    public OllamaChatConfig(SyncMcpToolCallbackProvider syncMcpToolCallbackProvider) {
        this.toolsCallbackProvider = syncMcpToolCallbackProvider;
    }

    @Bean
    public ChatClient getOllamaChatClient(ChatClient.Builder chatClientBuilder) {
        if (toolsCallbackProvider == null) {
            LOGGER.warn("ToolCallbackProvider is null !!!");

            return chatClientBuilder.build(); // Without tools
        }

        ToolCallback[] tools = toolsCallbackProvider.getToolCallbacks();
        for (ToolCallback tool : tools) {
            LOGGER.info("\t---> {}", tool.getToolDefinition().toString());
        }

        return chatClientBuilder
                .defaultToolCallbacks(tools)
                .build();
    }
}
