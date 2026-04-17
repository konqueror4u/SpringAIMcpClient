package org.vis.mcpclient.service;

import io.modelcontextprotocol.client.McpAsyncClient;
import io.modelcontextprotocol.client.McpSyncClient;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.McpToolUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AIService {

    /*private final ChatClient chatClient;

    public AIService(ChatClient.Builder builder, McpAsyncClient mcpClient) {
        this.chatClient = builder
                // USE McpToolUtils to extract the tools from the client
                .defaultToolCallbacks(McpToolUtils.getToolCallbacksFromAsyncClients(List.of(mcpClient)))
                .build();
    }*/
}
