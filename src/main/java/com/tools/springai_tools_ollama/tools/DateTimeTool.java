package com.tools.springai_tools_ollama.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.time.ZoneId;
import java.time.ZonedDateTime;

@Component
public class DateTimeTool {

    @Tool(description = "Get current date and time for user's time zone")
    public String getCurrentDateTime(String timeZone){
        System.out.println("default time zone Date Time tool called.....");

        return ZonedDateTime.now(ZoneId.of(timeZone)).toString();
    }
}
