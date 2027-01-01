package com.tools.springai_tools_ollama.controller;


import com.tools.springai_tools_ollama.service.ToolsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ToolsController {

    private ToolsService toolsService;

    public ToolsController(ToolsService toolsService) {
        this.toolsService = toolsService;
    }

    @GetMapping("/api/getInfo")
    public String getInfo(@RequestParam(value = "question") String question){

        return toolsService.getInfo(question);
    }

    @GetMapping("/api/getCurrentDateTime")
    public String getCurrentDateTime(@RequestParam(value = "question") String question){
        return toolsService.getCurrentDateTime(question);
    }

    @GetMapping("/api/getNews")
    public String getLatestNews(@RequestParam(value = "question") String question){
        return  toolsService.getNews(question);
    }

}
