package com.tengjiao.aicodehelper.ai;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * AI programming assistant
 *
 * @author tengjiao
 * @since 2025-09-16 18:48
 */
@Service
@Slf4j
public class AiCodeHelper {

    @Resource
    private ChatModel qwenChatModel;
    
    private static final String SYSTEM_MESSAGE = "You are a programming assistant that helps users with programming learning and job interview questions. " +
            "Focus on 4 main areas: " +
            "1. Clear programming learning roadmaps " +
            "2. Project learning suggestions " +
            "3. Complete job search guidance (resume optimization, application tips) " +
            "4. High-frequency interview questions and interview skills " +
            "Please answer in clear and easy-to-understand language to help users learn and find jobs efficiently.";

    // Simple chat
    public String chat(String message){
        SystemMessage systemMessage = SystemMessage.from(SYSTEM_MESSAGE);
        UserMessage userMessage = UserMessage.from(message);
        ChatResponse chat = qwenChatModel.chat(systemMessage, userMessage);
        AiMessage aiMessage = chat.aiMessage();
        log.info("AI reply: " + aiMessage.text());
        return aiMessage.text();
    }

    // Custom chat
    public String fixChat(UserMessage userMessage){
        ChatResponse chat = qwenChatModel.chat(userMessage);
        AiMessage aiMessage = chat.aiMessage();
        log.info("AI reply: " + aiMessage.text());
        return aiMessage.text();
    }
}