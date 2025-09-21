package com.tengjiao.aicodehelper.ai;

import com.tengjiao.aicodehelper.guardrail.SafeInputGuardrail;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.guardrail.InputGuardrails;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 * ai service
 *
 * @author tengjiao
 * @since 2025-09-18 18:29
 */
@InputGuardrails({ SafeInputGuardrail.class})
public interface AiCodeHelperService {

    @SystemMessage(fromResource = "system.prompt.txt")
    String chat(String message);

    @SystemMessage(fromResource = "system.prompt.txt")
    Report chatForReport(String message);

    // 学习报告
    class Report {
        private String name;
        private List<String> suggestionsList;
        
        public Report(String name, List<String> suggestionsList) {
            this.name = name;
            this.suggestionsList = suggestionsList;
        }
        
        public String getName() {
            return name;
        }
        
        public List<String> getSuggestionsList() {
            return suggestionsList;
        }
    }

    @SystemMessage(fromResource = "system.prompt.txt")
    Result<String> chatWithRag(String message);

    @SystemMessage(fromResource = "system.prompt.txt")
    Flux<String> chatWithStream(@MemoryId int memoryId,@UserMessage String message);
}
