package com.tools.springai_tools_ollama.service;

import com.tools.springai_tools_ollama.tools.DateTimeTool;
import com.tools.springai_tools_ollama.tools.NewsTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ToolsService {

    private ChatClient chatClient;

    private DateTimeTool currentDateTimeTool;

    private NewsTool newsTool;

    public ToolsService(ChatClient.Builder builder, DateTimeTool currentDateTimeTool, NewsTool newsTool) {
        this.chatClient = builder.build();
        this.currentDateTimeTool = currentDateTimeTool;
        this.newsTool = newsTool;
    }


    public String getInfo(String question) {
        return  chatClient.prompt(question)
                .call()
                .content();
    }

    public  String getCurrentDateTime(String question){
        return chatClient.prompt(question)
                .tools(currentDateTimeTool)
                .call()
                .content();

    }

    public String getNews(String question){
        return chatClient.prompt(question)
                .tools(newsTool)
                .call()
                .content();
    }

}
