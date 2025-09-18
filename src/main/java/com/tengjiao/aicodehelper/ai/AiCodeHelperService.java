package com.tengjiao.aicodehelper.ai;

import dev.langchain4j.service.SystemMessage;

/**
 * ai service
 *
 * @author tengjiao
 * @since 2025-09-18 18:29
 */
public interface AiCodeHelperService {

    @SystemMessage(fromResource = "system.prompt.txt")
    String chat(String message);
}
