package com.tengjiao.aicodehelper.ai;

import com.tengjiao.aicodehelper.tools.InterviewQuestionTool;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * ai service 工程
 *
 * @author tengjiao
 * @since 2025-09-18 18:32
 */
@Configuration
public class AiCodeHelperFactory {

    @Resource
    private ChatModel qwenChatModel;
    @Resource
    private ContentRetriever contentRetriever;

    @Bean
    public AiCodeHelperService aiCodeHelperService() {
        // 会话记忆
        MessageWindowChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);
        AiCodeHelperService aiCodeHelperService = AiServices.builder(AiCodeHelperService.class)
                .chatMemory(chatMemory)
                .chatModel(qwenChatModel)
                .contentRetriever(contentRetriever) // rag检索生成器
                .tools(new InterviewQuestionTool()) // 自定义工具
                .build();
        return aiCodeHelperService;
    }
}
