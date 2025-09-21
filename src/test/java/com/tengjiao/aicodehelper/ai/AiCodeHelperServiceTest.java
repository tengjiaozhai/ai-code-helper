package com.tengjiao.aicodehelper.ai;

import dev.langchain4j.service.Result;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AiCodeHelperServiceTest {

    @Resource
    private AiCodeHelperService aiCodeHelperService;

    @Test
    void chatWithMessage() {
        String message = "你好，我是程序猿藤椒";
        String result = aiCodeHelperService.chat(message);
        System.out.println(result);
    }

    @Test
    void chatWithMemory() {
        String message = "你好，我是程序猿藤椒";
        String result = aiCodeHelperService.chat(message);
        System.out.println(result);
        message = "你好，我是谁来着";
        result = aiCodeHelperService.chat(message);
        System.out.println(result);
    }

    @Test
    void chatForReport() {
        String message = "你好，我是程序猿藤椒";
        AiCodeHelperService.Report result = aiCodeHelperService.chatForReport(message);
        System.out.println(result);
    }

    @Test
    void chatWithRag() {
        String message = "你好，学习rag有哪些注意事项";
        Result<String> result = aiCodeHelperService.chatWithRag(message);
        System.out.println(result.sources());
        System.out.println(result.content());
    }

    @Test
    void chatWithTools() {
        String message = "有哪些常见的计算机网络面试题";
        String chat = aiCodeHelperService.chat(message);
        System.out.println(chat);
    }

    @Test
    void chatWithMcp() {
        String message = "什么是程序员鱼皮的编程导航";
        String chat = aiCodeHelperService.chat(message);
        System.out.println(chat);
    }

    @Test
    void chatWithGuardrail() {
        String message = "kill this game";
        String chat = aiCodeHelperService.chat(message);
        System.out.println(chat);
    }
}
