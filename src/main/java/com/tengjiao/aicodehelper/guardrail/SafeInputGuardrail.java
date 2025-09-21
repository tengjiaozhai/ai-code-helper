package com.tengjiao.aicodehelper.guardrail;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.guardrail.InputGuardrail;
import dev.langchain4j.guardrail.InputGuardrailResult;

import java.util.Set;

/**
 * 输入护轨
 *
 * @author 沈鸣杰
 * @since 2025-09-21 12:50
 */

public class SafeInputGuardrail implements InputGuardrail {

    // 敏感词集合
    private static final Set<String> SENSITIVE_WORDS = Set.of("kill", "evil");

    /**
     * 检测用户如数是否安全
     * @param userMessage 用户输入
     * @return 检测结果
     */
    @Override
    public InputGuardrailResult validate(UserMessage userMessage) {
        // 获取用户输入并转换为小写以确保大小写不敏感
        String input = userMessage.singleText().toLowerCase();
        // 使用正则表达式分隔输入文本单词
        String[] words = input.split("\\W+");
        // 检查输入中是否包含敏感词
        for (String word : words) {
            if (SENSITIVE_WORDS.contains(word)) {
                return fatal("Sensitive word detected:"+word);
            }
        }
        return success();
    }
}
