package com.tengjiao.aicodehelper.ai;

import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;

import java.util.List;

/**
 * ai service
 *
 * @author tengjiao
 * @since 2025-09-18 18:29
 */
public interface AiCodeHelperService {

    @SystemMessage(fromResource = "system.prompt.txt")
    String chat(String message);

    @SystemMessage(fromResource = "system.prompt.txt")
    Report chatForReport(String message);

    // 学习报告
    record Report(String name, List<String> suggestionsList){}

    @SystemMessage(fromResource = "system.prompt.txt")
    Result<String> chatWithRag(String message);
}
