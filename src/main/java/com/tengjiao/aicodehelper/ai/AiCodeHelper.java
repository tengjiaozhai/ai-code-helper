package com.tengjiao.aicodehelper.ai;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * ai编程助手
 *
 * @author tengjiao
 * @since 2025-09-16 18:48
 */
@Service
@Slf4j
public class AiCodeHelper {

    @Resource
    private ChatModel qwenChatModel;

    // 简单对话
    public String chat(String message){
        UserMessage userMessage = UserMessage.from(message);
        ChatResponse chat = qwenChatModel.chat(userMessage);
        AiMessage aiMessage = chat.aiMessage();
        log.info("ai回复："+aiMessage.text());
        return aiMessage.text();
    }

    // 自定义对话
    public String fixChat(UserMessage userMessage){
        ChatResponse chat = qwenChatModel.chat(userMessage);
        AiMessage aiMessage = chat.aiMessage();
        log.info("ai回复："+aiMessage.text());
        return aiMessage.text();
    }
}
