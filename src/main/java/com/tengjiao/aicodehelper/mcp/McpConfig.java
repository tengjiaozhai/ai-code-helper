package com.tengjiao.aicodehelper.mcp;

import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.mcp.client.DefaultMcpClient;
import dev.langchain4j.mcp.client.McpClient;
import dev.langchain4j.mcp.client.transport.McpTransport;
import dev.langchain4j.mcp.client.transport.http.HttpMcpTransport;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * mcp 配置类
 *
 * @author 沈鸣杰
 * @since 2025-09-21 10:43
 */
@Configuration
public class McpConfig {

    @Value("${bigmodel.api-key}")
    private String apiKey;

    @Bean
    public McpToolProvider mcpToolProvider(){
        // 和 Mcp服务通讯
        McpTransport transport = new HttpMcpTransport.Builder()
                .sseUrl("https://open.bigmodel.cn/api/mcp/web_search/sse?Authorization="+ apiKey)
                .logRequests(true) // 如果你想在日志中查看流量
                .logResponses(true)
                .build();
        // 创建Mcp客户端
        McpClient mcpClient = new DefaultMcpClient.Builder()
                .key("tengjiaoMapClient")
                .transport(transport)
                .build();
        // 从MCP客户端中获取工具列表
        McpToolProvider mcpToolProvider = new McpToolProvider.Builder()
                .mcpClients(mcpClient)
                .build();
        return mcpToolProvider;
    }

}
