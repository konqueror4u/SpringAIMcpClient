package org.vis.mcpclient.controller;

import io.modelcontextprotocol.client.McpAsyncClient;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.McpToolUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.List;

@RestController
public class AccountController {
    private final ChatClient chatClient;
    private final McpAsyncClient mcpClient;

    public AccountController(ChatClient.Builder chat, McpAsyncClient mcpClient) {
        this.chatClient = chat.defaultSystem("You are a helpful assistant with access to tools. " +
                "If you need to use a tool, respond ONLY with the tool call metadata. " +
                "Do not wrap tool calls in markdown or code blocks.").build();
        this.mcpClient = mcpClient;
    }
    @GetMapping("/ask")
    public Flux<String> ask(@RequestParam("q") String question) {
        return Flux.defer(() -> {
                    // 1. Get tool callbacks
                    var toolCallbacks = McpToolUtils.getToolCallbacksFromAsyncClients(List.of(mcpClient));

                    // 2. Return the CONTENT stream, not the SPEC
                    return chatClient.prompt(question)
                            .toolCallbacks(toolCallbacks)
                            .stream()
                            .content(); // This turns the spec into a Flux<String>
                })
                .subscribeOn(Schedulers.boundedElastic());
    }
}
