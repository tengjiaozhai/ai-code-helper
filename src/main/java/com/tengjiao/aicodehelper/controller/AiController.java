package com.tengjiao.aicodehelper.controller;

import com.tengjiao.aicodehelper.ai.AiCodeHelperService;
import jakarta.annotation.Resource;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;


/**
 * ai 控制层
 *
 * @author 沈鸣杰
 * @since 2025-09-21 14:54
 */
@RestController
@RequestMapping("/ai")
public class AiController {

    @Resource
    private AiCodeHelperService aiCodeHelperService;

    @GetMapping("/chat")
    public Flux<ServerSentEvent<String>> chat(
            @RequestParam("memoryId") String memoryId, 
            @RequestParam(value = "messageId", required = false) String messageId,
            @RequestParam(value = "message", required = false) String message){
        
        // 如果没有传递 message 参数，返回错误
        if (message == null || message.trim().isEmpty()) {
            return Flux.error(new IllegalArgumentException("Message parameter is required"));
        }
        
        // 将 memoryId 转换为 int
        int memoryIdInt = convertMemoryIdToInt(memoryId);
        
        return aiCodeHelperService.chatWithStream(memoryIdInt, message)
                .map(e -> ServerSentEvent.<String>builder().data(e).build());
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }

    /**
     * 将字符串格式的 memoryId 转换为 int
     * 使用一致的哈希算法确保相同的字符串总是产生相同的数字
     */
    private int convertMemoryIdToInt(String memoryId) {
        if (memoryId == null || memoryId.trim().isEmpty()) {
            return 1; // 默认值
        }
        
        // 尝试直接解析为数字
        try {
            return Integer.parseInt(memoryId);
        } catch (NumberFormatException e) {
            // 如果不是纯数字，使用 hashCode 并确保为正数
            return Math.abs(memoryId.hashCode()) % Integer.MAX_VALUE;
        }
    }

}
