package com.tools.springai_tools_ollama.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class NewsTool {

    @Tool(description = "Get latest news and current headlines")
    public String getLatestNews(String topic){

        System.out.println("News Tool called....");

        String API_KEY = "09d20b60363c4b57ac402ab2eddeae4b";

        RestTemplate restTemplate = new RestTemplate();

        String url = "https://newsapi.org/v2/everything?q="+topic + "&apiKey="+API_KEY;

        String news = restTemplate.getForObject(url, String.class);

        return news;
    }
}
