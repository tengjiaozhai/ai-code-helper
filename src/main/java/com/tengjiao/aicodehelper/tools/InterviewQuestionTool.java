package com.tengjiao.aicodehelper.tools;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * 面试题工具调用
 *
 * @author 沈鸣杰
 * @since 2025-09-21 08:48
 */
@Slf4j
public class InterviewQuestionTool {
    /**
     * 从面试鸭网站获取关键词相关的面试题列表
     *
     * @param keyword 关键词
     * @return 面试题列表
     */
    @Tool(name = "interviewQuestionSearch",value = """
            Retrieves relevant interview questions from mianshiya.com based on a keyword.
            Use this tool when the user asks for interview questions about specific technologies,
            programming concepts, or job-related topics. The input should be a clear search term
            """)
    public static String getQuestions(@P(value = "the keyword to search") String keyword) {
        List<String> questions = new ArrayList<>();
        // 构建搜索url
        String encodedKeyword = URLEncoder.encode(keyword, StandardCharsets.UTF_8);
        String url = "https://www.mianshiya.com/search/all?searchText=" + encodedKeyword;
        // 发送请求并解析有点忙
        Document doc;
        try {
            doc = Jsoup.connect(url)
                    .timeout(5000)
                    .userAgent("Mozilla/5.0")
                    .get();
        }catch (Exception e){
            log.error("请求面试鸭网站失败", e);
            return e.getMessage();
        }
        // 提取面试题
        Elements elements = doc.select(".ant-table-cell > a");
        elements.forEach(element -> questions.add(element.text().trim()));
        return String.join("\n", questions);
    }
}
