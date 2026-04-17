package org.vis.mcpclient.config;

import io.modelcontextprotocol.client.McpAsyncClient;
import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.json.McpJsonMapper;
import io.modelcontextprotocol.json.jackson3.JacksonMcpJsonMapper;
import io.modelcontextprotocol.spec.McpSchema;
import org.springframework.ai.mcp.client.webflux.transport.WebClientStreamableHttpTransport;
import org.springframework.ai.mcp.client.webflux.transport.WebFluxSseClientTransport;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.json.JsonMapper;

@Configuration
public class McpClientConfig {

    @Bean
    public McpAsyncClient mcpAsyncClient(WebClient.Builder webClientBuilder) {
        // 1. Setup Jackson 3 Mapper
        var jsonMapper = new JacksonMcpJsonMapper(JsonMapper.builder().build());

        // 2. Pass webClientBuilder directly into the static builder method
        var transport = WebClientStreamableHttpTransport.builder(WebClient.builder().baseUrl("http://localhost:9060"))
                .jsonMapper(jsonMapper)
                .endpoint("/mcp") // Optional: defaults to /mcp
                .build();

        // 3. Build and Initialize
        var mcpClient = McpClient.async(transport)
                .clientInfo(new McpSchema.Implementation("my-app", "1.0.0"))
                .build();

        mcpClient.initialize().subscribe();

        return mcpClient;
    }
}
