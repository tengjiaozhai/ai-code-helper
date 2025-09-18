package com.tengjiao.aicodehelper.ai;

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
}
