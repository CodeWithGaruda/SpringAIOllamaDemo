package com.rayala.aiDemo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class AIService {

    private final ChatClient chatClient;

    public AIService(@Qualifier("ollamaChatModel") ChatModel model) {
        this.chatClient = ChatClient.builder(model).build();
    }

    public String askAi(String message) {
        return chatClient.prompt(message)
                .call()
                .content();
    }
}
