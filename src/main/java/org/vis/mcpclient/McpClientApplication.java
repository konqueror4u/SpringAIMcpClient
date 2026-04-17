package org.vis.mcpclient;

import io.modelcontextprotocol.client.McpAsyncClient;
import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.McpToolUtils;
import org.springframework.ai.mcp.client.webflux.transport.WebFluxSseClientTransport;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@SpringBootApplication(exclude = {
        org.springframework.ai.mcp.client.webflux.autoconfigure.StreamableHttpWebFluxTransportAutoConfiguration.class
})
public class McpClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(McpClientApplication.class, args);

    }
    @Bean
    public ChatClient chatClient(ChatClient.Builder builder, McpAsyncClient mcpClient) {
        return builder
                //.defaultTools(mcpClient) // Use the client directly as the provider
                .defaultToolCallbacks(McpToolUtils.getToolCallbacksFromAsyncClients(List.of(mcpClient)))
                .build();
    }

}
