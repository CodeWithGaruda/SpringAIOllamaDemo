package com.rayala.aiDemo.controller;

import com.rayala.aiDemo.service.AIService;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    private AIService aiService;

    Controller(AIService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String msg) {
        return aiService.askAi(msg);
    }
}
